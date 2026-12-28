package aesh.kai.mixin;

import aesh.kai.BadThrows;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static aesh.kai.config.Configs.syncedConfig;

@Mixin(Containers.class)
public abstract class BadContainers {
    @Inject(
            method = "dropItemStack",
            at = @At(value = "HEAD"),
            cancellable = true
    )
    private static void aesh$badDropItemStack(Level level, double x, double y, double z, ItemStack itemStack, CallbackInfo ci) {
        if(!syncedConfig.doContainersLogic || !syncedConfig.globalToggle) return;
        overwriteBlock(level, x, y, z, itemStack);
        ci.cancel();
    }

    /*
    ORIGINAL:
    double size = (double) EntityTypes.ITEM.getWidth();
    double centerRange = (double)1.0F - size;
    double halfSize = size / (double)2.0F;
    RandomSource random = level.getRandom();
    double xo = Math.floor(x) + random.nextDouble() * centerRange + halfSize;
    double yo = Math.floor(y) + random.nextDouble() * centerRange;
    double zo = Math.floor(z) + random.nextDouble() * centerRange + halfSize;

    while(!itemStack.isEmpty()) {
        ItemEntity entity = new ItemEntity(level, xo, yo, zo, itemStack.split(random.nextInt(21) + 10));
        float pow = 0.05F; // what
        entity.setDeltaMovement(
                // (double)0.0F is exactly 0D
                random.triangle((double)0.0F, 0.11485000171139836),
                random.triangle(0.2, 0.11485000171139836),
                random.triangle((double)0.0F, 0.11485000171139836)
        );
        level.addFreshEntity(entity);
    }
    */
    @Unique
    private static void overwriteBlock(Level level, double x, double y, double z, ItemStack itemStack) {
        final double size = EntityTypes.ITEM.getWidth();
        final double centerRange = (double)1.0F - size;
        final double halfSize = size / (double)2.0F;
        final RandomSource random = level.getRandom();

        final double xo =
                Math.floor(x)
                        + BadThrows.singleTriangleEdgeDistribution(0D, Math.nextDown(1D), syncedConfig.directionScaler, true)
                        * centerRange + halfSize;
        final double yo =
                Math.floor(y)
                        + BadThrows.singleTriangleEdgeDistribution(0D, Math.nextDown(1D), syncedConfig.directionScaler, true)
                        * centerRange;
        final double zo =
                Math.floor(z)
                        + BadThrows.singleTriangleEdgeDistribution(0D, Math.nextDown(1D), syncedConfig.directionScaler, true)
                        * centerRange + halfSize;

        final double magic = Math.nextDown(0.11485000171139836D);

        while(!itemStack.isEmpty()) {
            ItemEntity entity = new ItemEntity(
                    level, xo, yo, zo,
                    itemStack.count() > 30 ?
                            itemStack.split(random.nextInt(21) + 10) :
                            itemStack.split(10)
            );

            entity.setDeltaMovement(
                    BadThrows.triangleEdgeDistribution(-magic, magic, syncedConfig.magnitudeScaler),
                    BadThrows.triangleEdgeDistribution(0.2 - magic, 0.2 + magic, syncedConfig.magnitudeScaler),
                    BadThrows.triangleEdgeDistribution(-magic, magic, syncedConfig.magnitudeScaler)
            );
            level.addFreshEntity(entity);
        }
    }
}