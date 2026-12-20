package com.example.cheatmenu.mixin;

import com.example.cheatmenu.XRay;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class BlockMixin {
    /** Рентген: рисуем грани только у выбранных руд, остальные блоки невидимы. */
    @Inject(method = "shouldRenderFace", at = @At("HEAD"), cancellable = true)
    private static void cheatmenu$xray(BlockState state, BlockState neighbor, Direction direction,
                                       CallbackInfoReturnable<Boolean> cir) {
        if (XRay.active) {
            cir.setReturnValue(XRay.isVisible(state.getBlock()));
        }
    }
}
