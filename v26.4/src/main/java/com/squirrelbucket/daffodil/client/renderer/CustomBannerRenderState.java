package com.squirrelbucket.daffodil.client.renderer;

import com.squirrelbucket.daffodil.client.CustomDyeColors;
import net.minecraft.client.renderer.blockentity.state.BannerRenderState;

public class CustomBannerRenderState extends BannerRenderState {
    public CustomDyeColors daffodilColor;
    public int[] customPatternColors = new int[0];
}
