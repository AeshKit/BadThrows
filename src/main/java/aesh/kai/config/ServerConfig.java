package aesh.kai.config;

import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.validation.number.ValidatedDouble;
import net.minecraft.resources.Identifier;

import static aesh.kai.BadThrows.MOD_ID;

public class ServerConfig extends Config {
    public ServerConfig() {
        super(Identifier.fromNamespaceAndPath(MOD_ID, "bad_config"));
    }

    // bad practice to access directly; I'm just lazy. Read fzzy docs for info on get()
    public boolean globalToggle = false;
    public boolean doProjectileLogic = true;
    public boolean doLivingEntityLogic = true;
    public boolean doItemEntityLogic = true;
    public boolean doDropperLogic = true;
    public boolean doContainersLogic = true;
    public boolean doFishingLogic = true;
    public boolean doExperienceOrbLogic = true;

    @ValidatedDouble.Restrict(min = 0D, max = 2D)
    public double directionScaler = 1.1D;
    @ValidatedDouble.Restrict(min = 0D, max = 2D)
    public double magnitudeScaler = 0.8D;

    @Override
    public int defaultPermLevel() {
        return 2;
    }
}
