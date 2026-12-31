package net.londonunderground.init;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomModelData;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public final class PanelCommand {
	private PanelCommand() {
	}

	public static void register(RegisterCommandsEvent event) {
		for (String command : new String[]{MainNeoForge.MOD_ID, "mtrlu", "lumtr"}) {
			event.getDispatcher().register(Commands.literal(command)
					.requires(source -> source.hasPermission(2))
					.then(Commands.literal("panel").then(Commands.argument("custom", IntegerArgumentType.integer()).executes(context -> {
						ServerPlayer player = context.getSource().getPlayerOrException();
						ItemStack panel = new ItemStack(Items.IRON_INGOT);
						panel.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(IntegerArgumentType.getInteger(context, "custom")));
						if (!player.addItem(panel)) {
							player.drop(panel, false);
						}
						return 1;
					}))));
		}
	}
}
