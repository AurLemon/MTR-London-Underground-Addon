package net.londonunderground.registry;

import net.londonunderground.init.MainNeoForge;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class LUSounds {
	private static final DeferredRegister<SoundEvent> EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, MainNeoForge.MOD_ID);
	public static final DeferredHolder<SoundEvent, SoundEvent> CITY_AMBIENT = sound("cityambient");
	public static final DeferredHolder<SoundEvent, SoundEvent> STATION_AMBIENT = sound("ambient1");
	public static final DeferredHolder<SoundEvent, SoundEvent> SEE_IT_SAY_IT = sound("seeitsayitsorted");

	private LUSounds() {
	}

	private static DeferredHolder<SoundEvent, SoundEvent> sound(String name) {
		return EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(MainNeoForge.MOD_ID, name)));
	}

	public static void register(IEventBus modEventBus) {
		EVENTS.register(modEventBus);
	}
}
