package net.londonunderground.init;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.londonunderground.registry.LUBlockEntities;
import net.londonunderground.registry.LUBlocks;
import net.londonunderground.registry.LUCreativeTabs;
import net.londonunderground.registry.LUSounds;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MainNeoForge.MOD_ID)
public class MainNeoForge {

	public static final String MOD_ID = "londonunderground";
	private static final Logger LOGGER = LoggerFactory.getLogger("MTR London Underground Addon");

	public MainNeoForge(IEventBus modEventBus) {
		LUSounds.register(modEventBus);
		LUBlocks.register(modEventBus);
		NeoForge.EVENT_BUS.addListener(PanelCommand::register);
		LUBlockEntities.register(modEventBus);
		LUCreativeTabs.register(modEventBus);
		LOGGER.info("MTR London Underground Addon NeoForge blocks registered");
	}
}
