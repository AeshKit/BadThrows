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

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static double triangleEdgeDistribution(double maxValue, double minValue, double variance) {
		if(variance <= 0D) return maxValue;
		final double span = (maxValue - minValue) * variance;
		final double r1 = RandomUtils.insecure().randomDouble(0D, 1D);
		final double r2 = RandomUtils.insecure().randomDouble(0D, 1D);
		return (r1 >= r2 ? minValue : maxValue) + (r1 - r2) * span * 0.5D;
	}

	public static float triangleEdgeDistribution(float maxValue, float minValue, float variance) {
		if(variance <= 0F) return maxValue;
		final float span = (maxValue - minValue) * variance;
		final float r1 = RandomUtils.insecure().randomFloat(0F, 1F);
		final float r2 = RandomUtils.insecure().randomFloat(0F, 1F);
		return (r1 >= r2 ? minValue : maxValue) + (r1 - r2) * span * 0.5F;
	}
}
