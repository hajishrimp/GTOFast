package com.gtofast.mixin;

import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gtofast.GTOFast;
import com.gtofast.config.GTOFastConfig;
import com.gtolib.api.machine.feature.IOverclockConfigMachine;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = RecipeLogic.class, remap = false)
public abstract class RecipeLogicMixin {
    @Shadow @Final public IRecipeLogicMachine machine;
    @Shadow protected int duration;

    @Inject(method = "setupRecipe", at = @At("RETURN"), remap = false)
    private void gtofast$scaleDuration(RecipeHandlerUnit unit, GTRecipe recipe,
                                       CallbackInfoReturnable<Boolean> callback) {
        if (!callback.getReturnValueZ() || duration <= 0) return;
        if ("gtohjs".equals(machine.self().getDefinition().getId().getNamespace())) return;
        if (machine instanceof IOverclockConfigMachine configurable && configurable.hasOverclockConfig()) return;
        GTRecipeType type = machine.getRecipeType();
        if (type == null || GTOFast.isGeneratorRecipeType(type.registryName.toString()) || recipe.getOutputEUt() > 0) return;
        duration = GTOFastConfig.scaleDuration(duration);
    }
}
