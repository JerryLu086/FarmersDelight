package vectorwing.farmersdelight.common.networking;

import vectorwing.farmersdelight.common.networking.packets.FlipSkilletPacket;
import vectorwing.farmersdelight.common.networking.packets.RichSoilBoostParticlesPacket;
import vectorwing.farmersdelight.common.networking.packets.SendRecipeBookValuesPacket;
import jerrylu086.backporting_lib.networking.UnlimitedNetworks;

public class ModNetworking {
    public static void init() {
		UnlimitedNetworks.register(new FlipSkilletPacket.Decoder());
		UnlimitedNetworks.register(new SendRecipeBookValuesPacket.Decoder());
		UnlimitedNetworks.register(new RichSoilBoostParticlesPacket.Decoder());
    }
}
