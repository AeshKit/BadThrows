package aesh.kai.config;

import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedDouble;
import net.minecraft.resources.Identifier;

import static aesh.kai.BadThrows.MOD_ID;

public class ServerConfig extends Config {
    public ServerConfig() {
        super(Identifier.fromNamespaceAndPath(MOD_ID, "bad_config"));
    }

    public boolean globalToggle = true;
    public boolean doProjectileLogic = true;
    public boolean doLivingEntityLogic = true;
    public boolean doItemEntityLogic = true;
    public boolean doDropperLogic = true;

    @ValidatedDouble.Restrict(min = 0D, max = 1D)
    public double directionVariance = 0.04D;
    @ValidatedDouble.Restrict(min = 0D, max = 1D)
    public double magnitudeVariance = 0.05D;

    @Override
    public int defaultPermLevel() {
        return 2;
    }
}
