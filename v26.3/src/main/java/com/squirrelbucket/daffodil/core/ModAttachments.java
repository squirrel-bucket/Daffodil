package com.squirrelbucket.daffodil.core;

import com.mojang.serialization.Codec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public final class ModAttachments {
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, "daffodil");

    public static final Supplier<AttachmentType<Integer>> CUSTOM_SHEEP_WOOL_COLOR = ATTACHMENT_TYPES.register(
            "custom_sheep_wool_color", () -> AttachmentType.builder(() -> -1)
                    .serialize(Codec.INT.fieldOf("color"))
                    .sync(ByteBufCodecs.VAR_INT)
                    .build());

    public static final Supplier<AttachmentType<Integer>> CUSTOM_COLLAR_COLOR = ATTACHMENT_TYPES.register(
            "custom_collar_color", () -> AttachmentType.builder(() -> -1)
                    .serialize(Codec.INT.fieldOf("color"))
                    .sync(ByteBufCodecs.VAR_INT)
                    .build());

    public static final Supplier<AttachmentType<Integer>> CUSTOM_SHULKER_COLOR = ATTACHMENT_TYPES.register(
            "custom_shulker_color", () -> AttachmentType.builder(() -> -1)
                    .serialize(Codec.INT.fieldOf("color"))
                    .sync(ByteBufCodecs.VAR_INT)
                    .build());

    private ModAttachments() {}

    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }
}