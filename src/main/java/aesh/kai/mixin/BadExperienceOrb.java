package aesh.kai.mixin;

import aesh.kai.BadThrows;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ExperienceOrb;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import static aesh.kai.config.Configs.syncedConfig;

@Mixin(ExperienceOrb.class)
public abstract class BadExperienceOrb {
    @ModifyExpressionValue(
            method = "<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;I)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/util/RandomSource;nextDouble()D"
            )
    )
    private double aesh$badOrb(double original) {
        if(!syncedConfig.globalToggle || !syncedConfig.doExperienceOrbLogic) return original;

        return BadThrows.triangleEdgeDistribution(0D, Math.nextDown(1D), syncedConfig.magnitudeScaler);
    }

    /*
    ORIGINAL:
    this.setDeltaMovement(
            (double)((this.synchronizedRandom.nextFloat() - this.synchronizedRandom.nextFloat()) * 0.2F),
            (double)0.2F,
            (double)((this.synchronizedRandom.nextFloat() - this.synchronizedRandom.nextFloat()) * 0.2F)
    );
     */
    @Shadow @Final
    private RandomSource synchronizedRandom;

    @WrapOperation(
            method = "tick()V",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/ExperienceOrb;setDeltaMovement(DDD)V")
    )
    private void aesh$badLavaBounce(ExperienceOrb instance, double v, double v1, double v2, Operation<Void> original) {
        if(syncedConfig.globalToggle && syncedConfig.doExperienceOrbLogic) {
            final float scale = Math.nextDown(1F);
            v  = BadThrows.syncedTriangleEdge(-(float)scale, scale, syncedConfig.magnitudeScaler, synchronizedRandom) * 0.2F;
            v2 = BadThrows.syncedTriangleEdge(-(float)scale, scale, syncedConfig.magnitudeScaler, synchronizedRandom) * 0.2F;
        }
        original.call(instance, v, v1, v2);
    }
}
