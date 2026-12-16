package vectorwing.farmersdelight.common.network;

import vectorwing.farmersdelight.common.network.payload.FlipSkilletPacket;
import vectorwing.farmersdelight.common.network.payload.RichSoilBoostParticlesPacket;
import vectorwing.farmersdelight.common.network.payload.SendRecipeBookValuesPacket;
import jerrylu086.backporting_lib.networking.UnlimitedNetworks;

public class ModNetworking {
    public static void init() {
		UnlimitedNetworks.register(new FlipSkilletPacket.Decoder());
		UnlimitedNetworks.register(new SendRecipeBookValuesPacket.Decoder());
		UnlimitedNetworks.register(new RichSoilBoostParticlesPacket.Decoder());
    }
}
