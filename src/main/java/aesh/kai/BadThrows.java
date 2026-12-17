package aesh.kai;

import aesh.kai.config.Configs;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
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

	public static double triangleEdgeDistribution(double maxValue, double minValue, double scaler) {
		if(scaler == 0D) return RandomUtils.insecure().randomInt(0, 2) == 0 ? maxValue : minValue;
		final double span = (maxValue - minValue) * scaler;
		final double r1 = RandomUtils.insecure().randomDouble(0D, 1D);
		final double r2 = RandomUtils.insecure().randomDouble(0D, 1D);
		return (r1 >= r2 ? minValue : maxValue) + (r1 - r2) * span * 0.5D;
	}

	public static float triangleEdgeDistribution(float maxValue, float minValue, float scaler) {
		if(scaler == 0F) return RandomUtils.insecure().randomInt(0, 2) == 0 ? maxValue : minValue;
		final float span = (maxValue - minValue) * scaler;
		final float r1 = RandomUtils.insecure().randomFloat(0F, 1F);
		final float r2 = RandomUtils.insecure().randomFloat(0F, 1F);
		return (r1 >= r2 ? minValue : maxValue) + (r1 - r2) * span * 0.5F;
	}

	public static double singleTriangleEdgeDistribution(double maxValue, double minValue, double scaler, boolean preferHigher) {
		final double span = maxValue - minValue;
		final double r1 = RandomUtils.insecure().randomDouble(0D, 1D);
		final double r2 = RandomUtils.insecure().randomDouble(0D, 1D);
		// Right triangle dist from [0, 1) preferring values closer to 0.
		double offset = Math.abs(r1 - r2) * span * scaler;
		// reflect about x=minValue for values out of range. Reflecting here flattens the tail-end of the distribution
		if(offset > span) offset = 2D * span - offset;

		return preferHigher ? maxValue - offset : minValue + offset;
	}

	public static float singleTriangleEdgeDistribution(float maxValue, float minValue, float scaler, boolean preferHigher) {
		final float span = maxValue - minValue;
		final float r1 = RandomUtils.insecure().randomFloat(0F, 1F);
		final float r2 = RandomUtils.insecure().randomFloat(0F, 1F);
		float offset = Math.abs(r1 - r2) * span * scaler;
		if(offset > span) offset = 2F * span - offset;

		return preferHigher ? maxValue - offset : minValue + offset;
	}
}
