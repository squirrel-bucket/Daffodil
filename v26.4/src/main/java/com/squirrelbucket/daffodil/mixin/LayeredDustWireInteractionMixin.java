package com.squirrelbucket.daffodil.mixin;

import com.squirrelbucket.daffodil.core.ModBlocks;
import com.squirrelbucket.daffodil.core.ModItems;
import com.squirrelbucket.daffodil.core.customBlocks.LayeredDustWireBlock;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedstoneWireBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class LayeredDustWireInteractionMixin {
    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void daffodil$layerOppositeDust(ItemStack itemStack, Level level, Player player, InteractionHand hand,
                                           BlockHitResult hitResult,
                                           CallbackInfoReturnable<InteractionResult> callbackInfo) {
        BlockState state = (BlockState) (Object) this;
        boolean existingCharged = state.is(ModBlocks.CHARGED_GLOWSTONE_WIRE.get());
        boolean existingRedstone = state.is(Blocks.REDSTONE_WIRE);
        boolean heldCharged = itemStack.is(ModItems.CHARGED_GLOWSTONE_DUST.get());
        boolean heldRedstone = itemStack.is(Items.REDSTONE);
        if (!(existingCharged && heldRedstone || existingRedstone && heldCharged)
                || !player.getAbilities().mayBuild) {
            return;
        }

        Direction.Axis existingAxis = LayeredDustWireBlock.inferAxis(state, player.getDirection());
        Direction.Axis redstoneAxis = existingCharged
                ? LayeredDustWireBlock.perpendicular(existingAxis)
                : existingAxis;
        BlockState layeredState = ModBlocks.LAYERED_DUST_WIRE.get().defaultBlockState()
                .setValue(LayeredDustWireBlock.REDSTONE_AXIS, redstoneAxis)
                .setValue(LayeredDustWireBlock.REDSTONE_POWER,
                        existingRedstone ? state.getValue(RedstoneWireBlock.POWER) : 0)
                .setValue(LayeredDustWireBlock.CHARGED_POWER,
                        existingCharged ? state.getValue(RedstoneWireBlock.POWER) : 0);

        if (level.isClientSide()) {
            callbackInfo.setReturnValue(InteractionResult.SUCCESS);
            return;
        }

        if (level.setBlock(hitResult.getBlockPos(), layeredState, Block.UPDATE_ALL)) {
            if (!player.getAbilities().instabuild) {
                itemStack.shrink(1);
            }
            callbackInfo.setReturnValue(InteractionResult.SUCCESS);
        }
    }
}