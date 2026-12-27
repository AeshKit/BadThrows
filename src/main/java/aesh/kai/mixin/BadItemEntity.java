package aesh.kai.mixin;

import aesh.kai.BadThrows;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static aesh.kai.config.Configs.syncedConfig;

@Mixin(ItemEntity.class)
public class BadItemEntity {
    @ModifyExpressionValue(
            method = "<init>(Lnet/minecraft/world/level/Level;DDDLnet/minecraft/world/item/ItemStack;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextDouble()D")
    )
    private double aesh$badDouble(double original) {
        if(syncedConfig.doItemEntityLogic && syncedConfig.globalToggle)
            return BadThrows.triangleEdgeDistribution(Math.nextDown(1D), 0, syncedConfig.magnitudeScaler);
        return original;
    }

    /*
    Original:
		this.setDeltaMovement(this.random.nextDouble() * 0.2 - 0.1, 0.2, this.random.nextDouble() * 0.2 - 0.1);
     */
}
