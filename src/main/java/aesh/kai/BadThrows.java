package aesh.kai;

import aesh.kai.config.Configs;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import org.apache.commons.lang3.RandomUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BadThrows implements ModInitializer {
	public static final String MOD_ID = "bad-throws";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
	public void onInitialize() {
		Configs.init();
		LOGGER.info("Is dat lebrawnn jaems?");
	}

	@SuppressWarnings("unused")
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static double triangleEdgeDistribution(double minInclusive, double maxInclusive, double scaler) {
		final double span = (maxInclusive - minInclusive) * scaler;
		final double r1 = RandomUtils.insecure().randomDouble(0D, Math.nextUp(1D));
		final double r2 = RandomUtils.insecure().randomDouble(0D, Math.nextUp(1D));
		final double offset = Math.abs(r1 - r2) * span * 0.5D;
		return Math.clamp(
				RandomUtils.insecure().randomBoolean() ? minInclusive + offset : maxInclusive - offset,
				minInclusive, maxInclusive
		);
	}

	public static float triangleEdgeDistribution(float minInclusive, float maxInclusive, double scaler) {
		return Math.clamp(
				(float)triangleEdgeDistribution((double) minInclusive, maxInclusive, scaler),
				minInclusive, maxInclusive
		);
	}

	public static double syncedTriangleEdge(double minInclusive, double maxInclusive, double scaler, RandomSource randomSource) {
		final double span = (maxInclusive - minInclusive) * scaler;
		// What's excluded here is the tail-end of the two triangles
		// E.G. if scaler is 1, dist. is 2 right triangles from min ~ max, meeting in the center
		// Here, the value cannot be the value directly between min & max in this case, whereas in triangleEdgeDistribution it could be.
		final double r1 = randomSource.nextDouble();
		final double r2 = randomSource.nextDouble();
		final double offset = Math.abs(r1 - r2) * span * 0.5D;
		return Math.clamp(
				randomSource.nextIntBetweenInclusive(0, 1) == 0 ? minInclusive + offset : maxInclusive - offset,
				minInclusive, maxInclusive
		);
	}

	public static float syncedTriangleEdge(float minInclusive, float maxInclusive, double scaler, RandomSource randomSource) {
		return Math.clamp(
				(float)syncedTriangleEdge((double)minInclusive, maxInclusive, scaler, randomSource),
				minInclusive, maxInclusive
		);
	}

	public static double singleTriangleEdgeDistribution(double minInclusive, double maxInclusive, double scaler, boolean preferHigher) {
		final double span = maxInclusive - minInclusive;
		final double r1 = RandomUtils.insecure().randomFloat(0F, Math.nextUp(1F));
		final double r2 = RandomUtils.insecure().randomFloat(0F, Math.nextUp(1F));
		// Right triangle dist from [0, 1] preferring values closer to 0.
		double offset = Math.abs(r1 - r2) * span * scaler;
		// reflect about x=minValue for values out of range. Reflecting here flattens the tail-end of the distribution
		if(offset > span) offset = 2F * span - offset;

		return Math.clamp(
				preferHigher ? maxInclusive - offset : minInclusive + offset,
				minInclusive, maxInclusive
		);
	}

	public static float singleTriangleEdgeDistribution(float minInclusive, float maxInclusive, double scaler, boolean preferHigher) {
		return Math.clamp(
				(float)singleTriangleEdgeDistribution((double)minInclusive, maxInclusive, scaler, preferHigher),
				minInclusive, maxInclusive
		);
	}
}
