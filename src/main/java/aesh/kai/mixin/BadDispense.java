package aesh.kai.mixin;

import aesh.kai.BadThrows;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import static aesh.kai.config.Configs.syncedConfig;

@Mixin(DropItemDispenseBehavior.class)
public class BadDispense {

    @WrapOperation(
            method = "spawnItem(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;ILnet/minecraft/core/Direction;Lnet/minecraft/core/Position;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/item/ItemEntity;setDeltaMovement(DDD)V"
            )
    )
    private static void aesh$badSpawnItem(
            ItemEntity entity, double x, double y, double z,
            Operation<Void> original,
            @Local(argsOnly = true, name = "accuracy") int accuracy,
            @Local(argsOnly = true, name = "direction") Direction direction
    ) {
        if(syncedConfig.doDropperLogic && syncedConfig.globalToggle) badBlock(entity, accuracy, direction);
        else original.call(entity, x, y, z);
    }

    @Unique
    private static void badBlock(ItemEntity entity, double accuracy, Direction direction) {
        double x;
        double z;
        double y;

        // double pow = random.nextDouble() * 0.1 + 0.2;
        // Result of Math.nextDown(1.0) * 0.1 + 0.2 is exactly 0.3 in Java
        final double pow = BadThrows.triangleEdgeDistribution(0.3D, 0.2D, syncedConfig.magnitudeScaler);

        // Triangle Dist: Mean + Spread * (double on (-1, 1))
        // x as ((double)direction.getStepX() * pow) + 0.0172275 * (double)accuracy * (-1, 1)
        x = Math.nextDown(((double)direction.getStepX() * pow) + (0.0172275 * accuracy));
        x = BadThrows.triangleEdgeDistribution(x, -x, syncedConfig.directionScaler);

        // y as 0.2 + 0.0172275 * (double)accuracy * (-1, 1)
        y = Math.nextDown(0.2 + (0.0172275 * accuracy));
        y = BadThrows.triangleEdgeDistribution(y, -y, syncedConfig.directionScaler);

        // z as (double)direction.getStepZ() * pow + 0.0172275 * (double)accuracy * (-1, 1)
        z = Math.nextDown(((double)direction.getStepZ() * pow) + (0.0172275 * accuracy));
        z = BadThrows.triangleEdgeDistribution(z, -z, syncedConfig.directionScaler);
        entity.setDeltaMovement(x, y, z);
    }
}