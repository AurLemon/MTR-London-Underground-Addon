package net.londonunderground.registry;

import net.londonunderground.block.AmbientSoundBlock;
import net.londonunderground.block.LUFacingBlock;
import net.londonunderground.block.LUPlatformBlock;
import net.londonunderground.block.LUPoleBlock;
import net.londonunderground.block.LUShape;
import net.londonunderground.block.MordenStairBlock;
import net.londonunderground.block.StationLightBlock;
import net.londonunderground.block.TunnelDarknessBlock;
import net.londonunderground.block.MordenSignBlock;
import net.londonunderground.block.MordenSignDlrBlock;
import net.londonunderground.block.MordenSignOvergroundBlock;
import net.londonunderground.block.NorthernPIDSBlock;
import net.londonunderground.block.NameProjectorBlock;
import net.londonunderground.block.ElizabethSignBlock;
import net.londonunderground.block.MetropolitanSignBlock;
import net.londonunderground.block.SignDlrBlock;
import net.londonunderground.block.SignLizzyBlock;
import net.londonunderground.block.SignMetroBlock;
import net.londonunderground.block.SignOvergroundBlock;
import net.londonunderground.block.SignPoppyBlock;
import net.londonunderground.block.SignPrideBlock;
import net.londonunderground.block.SignRiverBlock;
import net.londonunderground.block.SignTramsBlock;
import net.londonunderground.block.SignUndergroundBlock;
import net.londonunderground.block.StationRoundelBlock;
import net.londonunderground.block.TunnelA2SignalBlock;
import net.londonunderground.block.TunnelSignalBlock;
import net.londonunderground.block.WallRoundelBlock;
import net.londonunderground.init.MainNeoForge;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.mtr.block.BlockPIDSPole;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class LUBlocks {

	private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MainNeoForge.MOD_ID);
	private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MainNeoForge.MOD_ID);
	private static final Map<String, DeferredItem<BlockItem>> BLOCK_ITEMS = new LinkedHashMap<>();

	public static final DeferredBlock<Block> PIDS_NORTHERN =
			register("pids_northern", () -> new NorthernPIDSBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.PIDS_NORTHERN.get()));
	public static final DeferredBlock<Block> PIDS_POLE =
			register("pids_pole", () -> new BlockPIDSPole(baseProperties()));
	public static final DeferredBlock<Block> TUNNEL_A2_SIGNAL =
			register("tunnel_a2_signal", () -> new TunnelA2SignalBlock(baseProperties(), () -> LUBlockEntities.TUNNEL_A2_SIGNAL.get()));
	// Upstream crossed these IDs. New placements here are plain, old NeoForge signals retain their NBT.
	public static final DeferredBlock<Block> TUNNEL_BLOCK_2_SIGNAL =
			register("tunnel_block_2_signal", () -> new TunnelSignalBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.TUNNEL_BLOCK_2_SIGNAL.get(), false));
	public static final DeferredBlock<Block> NAME_PROJECTOR =
			register("name_projector", () -> new NameProjectorBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.NAME_PROJECTOR.get()));
	public static final DeferredBlock<Block> SIGN_UNDERGROUND =
			register("sign_underground", () -> new SignUndergroundBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_UNDERGROUND.get()));
	public static final DeferredBlock<Block> SIGN_OVERGROUND =
			register("sign_overground", () -> new SignOvergroundBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_OVERGROUND.get()));
	public static final DeferredBlock<Block> SIGN_DLR =
			register("sign_dlr", () -> new SignDlrBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_DLR.get()));
	public static final DeferredBlock<Block> SIGN_TRAMS =
			register("sign_trams", () -> new SignTramsBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_TRAMS.get()));
	public static final DeferredBlock<Block> SIGN_POPPY =
			register("sign_poppy", () -> new SignPoppyBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_POPPY.get()));
	public static final DeferredBlock<Block> SIGN_METRO =
			register("sign_metro", () -> new SignMetroBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_METRO.get()));
	public static final DeferredBlock<Block> SIGN_LIZZY =
			register("sign_lizzy", () -> new SignLizzyBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_LIZZY.get()));
	public static final DeferredBlock<Block> SIGN_PRIDE =
			register("sign_pride", () -> new SignPrideBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_PRIDE.get()));
	public static final DeferredBlock<Block> SIGN_RIVER =
			register("sign_river", () -> new SignRiverBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.SIGN_RIVER.get()));
	public static final DeferredBlock<Block> MORDEN_SIGN =
			register("morden_sign", () -> new MordenSignBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.MORDEN_SIGN.get()));
	public static final DeferredBlock<Block> MORDEN_SIGN_DLR =
			register("morden_sign_dlr", () -> new MordenSignDlrBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.MORDEN_SIGN_DLR.get()));
	public static final DeferredBlock<Block> MORDEN_SIGN_OVERGROUND =
			register("morden_sign_overground", () -> new MordenSignOvergroundBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.MORDEN_SIGN_OVERGROUND.get()));
	public static final DeferredBlock<Block> METROPOLITAN_SIGN =
			register("metropolitan_sign", () -> new MetropolitanSignBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.METROPOLITAN_SIGN.get()));
	public static final DeferredBlock<Block> ELIZABETH_SIGN =
			register("elizabeth_sign", () -> new ElizabethSignBlock(baseProperties(), () -> LUBlockEntities.ELIZABETH_SIGN.get()));
	public static final DeferredBlock<Block> BRITISH_RAIL_UNDERGROUND =
			register("british_rail_underground", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BRITISH_RAIL_UNDERGROUND.get(), LUShape.BRITISH_RAIL_UNDERGROUND));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_1 =
			register("block_roundel_1", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_1.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_NLE =
			register("block_roundel_nle", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_NLE.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_1_BIG =
			register("block_roundel_1_big", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_1_BIG.get(), LUShape.WALL_ROUNDEL_BIG));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_1_BIG_EVEN =
			register("block_roundel_1_big_even", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_1_BIG_EVEN.get(), LUShape.WALL_ROUNDEL_BIG_EVEN));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_2 =
			register("block_roundel_2", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_2.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_2_BIG =
			register("block_roundel_2_big", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_2_BIG.get(), LUShape.WALL_ROUNDEL_BIG));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_2_BIG_EVEN =
			register("block_roundel_2_big_even", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_2_BIG_EVEN.get(), LUShape.WALL_ROUNDEL_BIG_EVEN));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_3 =
			register("block_roundel_3", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_3.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_3_BIG =
			register("block_roundel_3_big", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_3_BIG.get(), LUShape.WALL_ROUNDEL_BIG));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_3_BIG_EVEN =
			register("block_roundel_3_big_even", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_3_BIG_EVEN.get(), LUShape.WALL_ROUNDEL_BIG_EVEN));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_4 =
			register("block_roundel_4", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_4.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_4_BIG =
			register("block_roundel_4_big", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_4_BIG.get(), LUShape.WALL_ROUNDEL_BIG));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_4_BIG_EVEN =
			register("block_roundel_4_big_even", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_4_BIG_EVEN.get(), LUShape.WALL_ROUNDEL_BIG_EVEN));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_5 =
			register("block_roundel_5", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_5.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_5_BIG =
			register("block_roundel_5_big", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_5_BIG.get(), LUShape.WALL_ROUNDEL_BIG));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_5_BIG_EVEN =
			register("block_roundel_5_big_even", () -> new WallRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_5_BIG_EVEN.get(), LUShape.WALL_ROUNDEL_BIG_EVEN));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_STATION =
			register("block_roundel_station", () -> new StationRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_STATION.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_STATION_TYPE_B =
			register("block_roundel_station_type_b", () -> new StationRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_STATION_TYPE_B.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_STATION_TYPE_C =
			register("block_roundel_station_type_c", () -> new StationRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_STATION_TYPE_C.get()));
	public static final DeferredBlock<Block> BLOCK_ROUNDEL_STATION_TOP =
			register("block_roundel_station_top", () -> new StationRoundelBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.BLOCK_ROUNDEL_STATION_TOP.get()));

	public static final DeferredBlock<Block> PLATFORM_TFL_1 =
			register("platform_tfl_1", () -> new LUPlatformBlock(baseProperties()));
	public static final DeferredBlock<Block> PLATFORM_TFL_ISLAND =
			register("platform_tfl_island", () -> new LUPlatformBlock(baseProperties()));
	public static final DeferredBlock<Block> PLATFORM_TFL_GAP =
			register("platform_tfl_gap", () -> new LUPlatformBlock(baseProperties()));
	public static final DeferredBlock<Block> PLATFORM_BLOCK =
			register("platform_block", () -> new Block(baseProperties()));
	public static final DeferredBlock<Block> PLATFORM_VARIANT =
			register("platform_variant", () -> new Block(baseProperties()));
	public static final DeferredBlock<Block> TUNNEL_DARKNESS =
			register("tunnel_darkness", () -> new TunnelDarknessBlock(baseProperties().noOcclusion()));
	public static final DeferredBlock<Block> TFL_BLOCK =
			register("tfl_block", () -> new Block(baseProperties()));
	public static final DeferredBlock<Block> SOUND_OUTSIDE_AMBIENCE =
			register("sounds/outside_ambience", () -> new AmbientSoundBlock(baseProperties(), LUSounds.CITY_AMBIENT, 5, 8040));
	public static final DeferredBlock<Block> TUBE_STATION_AMBIENCE1 =
			register("sounds/tube_station_ambience1", () -> new AmbientSoundBlock(baseProperties(), LUSounds.STATION_AMBIENT, 5, 3820));
	public static final DeferredBlock<Block> SOUND_SEE_IT_SAY_IT_SORTED =
			register("sounds/see_it_say_it_sorted", () -> new AmbientSoundBlock(baseProperties(), LUSounds.SEE_IT_SAY_IT, 3, 6000));
	public static final DeferredBlock<Block> STATION_LIGHT =
			register("station_light", () -> new StationLightBlock(baseProperties().lightLevel(state -> 15)));
	public static final DeferredBlock<Block> EXIT_SIGN =
			register("exit_sign", () -> new LUFacingBlock.Waterlogged(baseProperties().lightLevel(state -> 15), LUShape.EXIT_SIGN, false));
	public static final DeferredBlock<Block> TUNNEL_ENTRANCE_1 =
			register("tunnel_entrance_1", () -> new Block(baseProperties()));
	public static final DeferredBlock<Block> TUNNEL_A0 =
			register("tunnel_a0", () -> new LUFacingBlock(baseProperties().noCollission().noOcclusion(), LUShape.TUNNEL_A0, true));
	public static final DeferredBlock<Block> TUNNEL_A0_MORDEN =
			register("tunnel_a0_morden", () -> new LUFacingBlock(baseProperties().noCollission().noOcclusion(), LUShape.TUNNEL_A0, true));
	public static final DeferredBlock<Block> TUNNEL_A1 =
			register("tunnel_a1", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A1, true));
	public static final DeferredBlock<Block> TUNNEL_A1_MORDEN =
			register("tunnel_a1_morden", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A1, true));
	public static final DeferredBlock<Block> TUNNEL_A1_DUEL =
			register("tunnel_a1_duel", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A1_DUEL, false));
	public static final DeferredBlock<Block> TUNNEL_A2 =
			register("tunnel_a2", () -> new LUFacingBlock(baseProperties(), LUShape.TUNNEL_A2, false));
	public static final DeferredBlock<Block> TUNNEL_A2_NOWIRES =
			register("tunnel_a2_nowires", () -> new LUFacingBlock(baseProperties(), LUShape.TUNNEL_A2_NO_WIRES, false));
	public static final DeferredBlock<Block> TUNNEL_A2_LIGHT =
			register("tunnel_a2_light", () -> new LUFacingBlock(baseProperties().lightLevel(state -> 15), LUShape.TUNNEL_A2_LIGHT, false));
	public static final DeferredBlock<Block> TUNNEL_A2_LIGHT_WHITE =
			register("tunnel_a2_light_white", () -> new LUFacingBlock(baseProperties().lightLevel(state -> 15), LUShape.TUNNEL_A2_LIGHT, false));
	public static final DeferredBlock<Block> TUNNEL_A2_NOWIRES_MORDEN =
			register("tunnel_a2_nowires_morden", () -> new LUFacingBlock(baseProperties(), LUShape.TUNNEL_A2_NO_WIRES, false));
	public static final DeferredBlock<Block> TUNNEL_A2_DUEL =
			register("tunnel_a2_duel", () -> new LUFacingBlock(baseProperties(), LUShape.TUNNEL_A2_DUEL, false));
	public static final DeferredBlock<Block> TUNNEL_A3 =
			register("tunnel_a3", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A3, true));
	public static final DeferredBlock<Block> TUNNEL_A3_NOWIRES =
			register("tunnel_a3_nowires", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A3_NO_WIRES, true));
	public static final DeferredBlock<Block> TUNNEL_A3_NOWIRES_MORDEN =
			register("tunnel_a3_nowires_morden", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A3_NO_WIRES, true));
	public static final DeferredBlock<Block> TUNNEL_WIRES =
			register("tunnel_wires", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_WIRES, false));
	public static final DeferredBlock<Block> TUNNEL_A3_DUEL =
			register("tunnel_a3_duel", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A3_DUEL, false));
	public static final DeferredBlock<Block> TUNNEL_A4 =
			register("tunnel_a4", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A4, true));
	public static final DeferredBlock<Block> TUNNEL_A5 =
			register("tunnel_a5", () -> new LUFacingBlock(baseProperties(), LUShape.TUNNEL_A5, false));
	public static final DeferredBlock<Block> STATION_A1 =
			register("station_a1", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A1, false));
	public static final DeferredBlock<Block> STATION_A2 =
			register("station_a2", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A2, false));
	public static final DeferredBlock<Block> STATION_A3_GREEN =
			register("station_a3_green", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A3_STOP_MARKER, false));
	public static final DeferredBlock<Block> STATION_A3 =
			register("station_a3", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A3, false));
	public static final DeferredBlock<Block> STATION_A4 =
			register("station_a4", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A4, false));
	public static final DeferredBlock<Block> STATION_A5 =
			register("station_a5", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A5, false));
	public static final DeferredBlock<Block> STATION_A6 =
			register("station_a6", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A6, false));
	public static final DeferredBlock<Block> STATION_A7 =
			register("station_a7", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A7, false));
	public static final DeferredBlock<Block> STATION_A8 =
			register("station_a8", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A8, false));
	public static final DeferredBlock<Block> STATION_A9 =
			register("station_a9", () -> new LUFacingBlock(baseProperties().lightLevel(state -> 2), LUShape.STATION_A9, false));
	public static final DeferredBlock<Block> STATION_A9_PIDPOLE =
			register("station_a9_pidpole", () -> new LUFacingBlock(baseProperties().lightLevel(state -> 2), LUShape.BLOCK_PIDS_POLE_STATION, false));
	public static final DeferredBlock<Block> STATION_A1B =
			register("station_a1b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A1, false));
	public static final DeferredBlock<Block> STATION_A2B =
			register("station_a2b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A2, false));
	public static final DeferredBlock<Block> STATION_A3B_GREEN =
			register("station_a3b_green", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A3_STOP_MARKER, false));
	public static final DeferredBlock<Block> STATION_A3B =
			register("station_a3b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A3, false));
	public static final DeferredBlock<Block> STATION_A4B =
			register("station_a4b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A4, false));
	public static final DeferredBlock<Block> STATION_A5B =
			register("station_a5b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A5, false));
	public static final DeferredBlock<Block> STATION_A6B =
			register("station_a6b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A6, false));
	public static final DeferredBlock<Block> STATION_A7B =
			register("station_a7b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A7, false));
	public static final DeferredBlock<Block> STATION_A8B =
			register("station_a8b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A8, false));
	public static final DeferredBlock<Block> STATION_A9B =
			register("station_a9b", () -> new LUFacingBlock(baseProperties(), LUShape.STATION_A9, false));
	public static final DeferredBlock<Block> STATION_A9B_PIDPOLE =
			register("station_a9b_pidpole", () -> new LUFacingBlock(baseProperties().lightLevel(state -> 2), LUShape.BLOCK_PIDS_POLE_STATION, false));
	public static final DeferredBlock<Block> TUBE_0 =
			register("tube_0", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_0_SLAB =
			register("tube_0_slab", () -> new SlabBlock(baseProperties().noOcclusion()));
	public static final DeferredBlock<Block> TUBE_0B =
			register("tube_0b", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_0B_SLAB =
			register("tube_0b_slab", () -> new SlabBlock(baseProperties().noOcclusion()));
	public static final DeferredBlock<Block> ROUNDEL_POLE =
			register("roundel_pole", () -> new LUFacingBlock.Waterlogged(baseProperties().noOcclusion().lightLevel(state -> 15), LUShape.ROUNDEL_POLE, false));
	public static final DeferredBlock<Block> ROUNDEL_POLE_DLR =
			register("roundel_pole_dlr", () -> new LUFacingBlock.Waterlogged(baseProperties().noOcclusion().lightLevel(state -> 15), LUShape.ROUNDEL_POLE_SHORT, false));
	public static final DeferredBlock<Block> ROUNDEL_POLE_LIZ =
			register("roundel_pole_liz", () -> new LUFacingBlock.Waterlogged(baseProperties().noOcclusion().lightLevel(state -> 15), LUShape.ROUNDEL_POLE_SHORT, false));
	public static final DeferredBlock<Block> ROUNDEL_POLE_OVERGROUND =
			register("roundel_pole_overground", () -> new LUFacingBlock.Waterlogged(baseProperties().noOcclusion().lightLevel(state -> 15), LUShape.ROUNDEL_POLE_SHORT, false));
	public static final DeferredBlock<Block> MORDEN_STAIRS =
			register("morden_stairs", () -> new MordenStairBlock(baseProperties(), false));
	public static final DeferredBlock<Block> MORDEN_STONE =
			register("morden_stone", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> MORDEN_SLAB =
			register("morden_slab", () -> new SlabBlock(baseProperties().noOcclusion()));
	public static final DeferredBlock<Block> MORDEN_COBBLE_SLAB =
			register("morden_cobble_slab", () -> new SlabBlock(baseProperties().noOcclusion()));
	public static final DeferredBlock<Block> MORDEN_COBBLESTONE =
			register("morden_cobblestone", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> MORDEN_ARCH_NEW =
			register("morden_arch_new", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A4, true));
	public static final DeferredBlock<Block> MORDEN_ARCH_ROOF =
			register("morden_arch_roof", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A5, false));
	public static final DeferredBlock<Block> LU_POLE =
			register("lu_pole", () -> new LUPoleBlock(baseProperties().noOcclusion()));
	public static final DeferredBlock<Block> LU_CROSSBAR =
			register("lu_crossbar", () -> new LUFacingBlock.Waterlogged(baseProperties().noOcclusion(), LUShape.BLOCK_LU_CROSSBAR, false));
	public static final DeferredBlock<Block> MORDEN_STEPS_LEFT =
			register("morden_steps_left", () -> new LUFacingBlock.Waterlogged(baseProperties(), LUShape.MORDEN_STEPS, true));
	public static final DeferredBlock<Block> MORDEN_STEPS_MIDDLE =
			register("morden_steps_middle", () -> new LUFacingBlock.Waterlogged(baseProperties(), LUShape.MORDEN_STEPS, true));
	public static final DeferredBlock<Block> MORDEN_STEPS_RIGHT =
			register("morden_steps_right", () -> new LUFacingBlock.Waterlogged(baseProperties(), LUShape.MORDEN_STEPS, true));
	public static final DeferredBlock<Block> TRACK_1 =
			register("track_1", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TRACK_2 =
			register("track_2", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_1 =
			register("tube_1", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_1_STOP =
			register("tube_1_stop", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_1_DUEL =
			register("tube_1_duel", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_2 =
			register("tube_2", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_2_DUEL =
			register("tube_2_duel", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_3 =
			register("tube_3", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_1B =
			register("tube_1b", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_1B_STOP =
			register("tube_1b_stop", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_1B_DUEL =
			register("tube_1b_duel", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_2B =
			register("tube_2b", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_2B_DUEL =
			register("tube_2b_duel", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUBE_3B =
			register("tube_3b", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> MORDEN_ARCH =
			register("morden_arch", () -> new MordenStairBlock(baseProperties().noOcclusion(), true));
	public static final DeferredBlock<Block> MORDEN_STEPS =
			register("morden_steps", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.FULL, false));
	public static final DeferredBlock<Block> TUNNEL_BLOCK_0 =
			register("tunnel_block_0", () -> new LUFacingBlock(baseProperties().noCollission().noOcclusion(), LUShape.TUNNEL_BLOCK_0, false));
	public static final DeferredBlock<Block> TUNNEL_BLOCK_1 =
			register("tunnel_block_1", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_BLOCK_1, false));
	public static final DeferredBlock<Block> TUNNEL_BLOCK_1_DUEL =
			register("tunnel_block_1_duel", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A1_DUEL, false));
	public static final DeferredBlock<Block> TUNNEL_BLOCK_2 =
			register("tunnel_block_2", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A2, false));
	// The duel ID is the original functioning signal, rotated clockwise on placement.
	public static final DeferredBlock<Block> TUNNEL_BLOCK_2_DUEL =
			register("tunnel_block_2_duel", () -> new TunnelSignalBlock(baseProperties().noOcclusion(), () -> LUBlockEntities.TUNNEL_BLOCK_2_SIGNAL.get(), true));
	public static final DeferredBlock<Block> TUNNEL_BLOCK_3 =
			register("tunnel_block_3", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_BLOCK_3, false));
	public static final DeferredBlock<Block> TUNNEL_BLOCK_3_DUEL =
			register("tunnel_block_3_duel", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_BLOCK_3_DUEL, false));
	public static final DeferredBlock<Block> TUNNEL_BLOCK_4 =
			register("tunnel_block_4", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_BLOCK_4, false));
	public static final DeferredBlock<Block> TUNNEL_BLOCK_5 =
			register("tunnel_block_5", () -> new LUFacingBlock(baseProperties().noOcclusion(), LUShape.TUNNEL_A5, false));

	private LUBlocks() {
	}

	public static void register(IEventBus modEventBus) {
		BLOCKS.register(modEventBus);
		ITEMS.register(modEventBus);
	}

	public static void addCreativeTabItems(Consumer<Item> consumer) {
		BLOCK_ITEMS.values().forEach(item -> consumer.accept(item.get()));
	}

	public static void addBlocksTabItems(Consumer<Item> consumer) {
		consumer.accept(PLATFORM_TFL_1.asItem());
		consumer.accept(PLATFORM_TFL_ISLAND.asItem());
		consumer.accept(PLATFORM_TFL_GAP.asItem());
		consumer.accept(PLATFORM_BLOCK.asItem());
		consumer.accept(PLATFORM_VARIANT.asItem());
		consumer.accept(TUNNEL_DARKNESS.asItem());
		consumer.accept(TFL_BLOCK.asItem());
		consumer.accept(SOUND_OUTSIDE_AMBIENCE.asItem());
		consumer.accept(TUBE_STATION_AMBIENCE1.asItem());
		consumer.accept(SOUND_SEE_IT_SAY_IT_SORTED.asItem());
		consumer.accept(STATION_LIGHT.asItem());
		consumer.accept(EXIT_SIGN.asItem());
		consumer.accept(PIDS_POLE.asItem());
		consumer.accept(PIDS_NORTHERN.asItem());
		consumer.accept(MORDEN_STAIRS.asItem());
		consumer.accept(MORDEN_STONE.asItem());
		consumer.accept(MORDEN_SLAB.asItem());
		consumer.accept(MORDEN_COBBLE_SLAB.asItem());
		consumer.accept(MORDEN_COBBLESTONE.asItem());
		consumer.accept(LU_POLE.asItem());
		consumer.accept(LU_CROSSBAR.asItem());
		consumer.accept(MORDEN_STEPS_LEFT.asItem());
		consumer.accept(MORDEN_STEPS_MIDDLE.asItem());
		consumer.accept(MORDEN_STEPS_RIGHT.asItem());
		consumer.accept(NAME_PROJECTOR.asItem());
	}

	public static void addStationTabItems(Consumer<Item> consumer) {
		consumer.accept(TUNNEL_ENTRANCE_1.asItem());
		consumer.accept(TUNNEL_A0.asItem());
		consumer.accept(TUNNEL_A0_MORDEN.asItem());
		consumer.accept(TUNNEL_A1.asItem());
		consumer.accept(TUNNEL_A1_MORDEN.asItem());
		consumer.accept(TUNNEL_A1_DUEL.asItem());
		consumer.accept(TUNNEL_A2.asItem());
		consumer.accept(TUNNEL_A2_NOWIRES.asItem());
		consumer.accept(TUNNEL_A2_LIGHT.asItem());
		consumer.accept(TUNNEL_A2_LIGHT_WHITE.asItem());
		consumer.accept(TUNNEL_A2_NOWIRES_MORDEN.asItem());
		consumer.accept(TUNNEL_A2_SIGNAL.asItem());
		consumer.accept(TUNNEL_A2_DUEL.asItem());
		consumer.accept(TUNNEL_A3.asItem());
		consumer.accept(TUNNEL_A3_NOWIRES.asItem());
		consumer.accept(TUNNEL_A3_NOWIRES_MORDEN.asItem());
		consumer.accept(TUNNEL_WIRES.asItem());
		consumer.accept(TUNNEL_A3_DUEL.asItem());
		consumer.accept(TUNNEL_A4.asItem());
		consumer.accept(TUNNEL_A5.asItem());
		consumer.accept(STATION_A1.asItem());
		consumer.accept(STATION_A2.asItem());
		consumer.accept(STATION_A3_GREEN.asItem());
		consumer.accept(STATION_A3.asItem());
		consumer.accept(STATION_A4.asItem());
		consumer.accept(STATION_A5.asItem());
		consumer.accept(STATION_A6.asItem());
		consumer.accept(STATION_A7.asItem());
		consumer.accept(STATION_A8.asItem());
		consumer.accept(STATION_A9.asItem());
		consumer.accept(STATION_A9_PIDPOLE.asItem());
		consumer.accept(STATION_A1B.asItem());
		consumer.accept(STATION_A2B.asItem());
		consumer.accept(STATION_A3B_GREEN.asItem());
		consumer.accept(STATION_A3B.asItem());
		consumer.accept(STATION_A4B.asItem());
		consumer.accept(STATION_A5B.asItem());
		consumer.accept(STATION_A6B.asItem());
		consumer.accept(STATION_A7B.asItem());
		consumer.accept(STATION_A8B.asItem());
		consumer.accept(STATION_A9B.asItem());
		consumer.accept(STATION_A9B_PIDPOLE.asItem());
		consumer.accept(TUBE_0.asItem());
		consumer.accept(TUBE_0_SLAB.asItem());
		consumer.accept(TUBE_0B.asItem());
		consumer.accept(TUBE_0B_SLAB.asItem());
		consumer.accept(MORDEN_ARCH_NEW.asItem());
		consumer.accept(MORDEN_ARCH_ROOF.asItem());
	}

	public static void addSignsTabItems(Consumer<Item> consumer) {
		consumer.accept(ROUNDEL_POLE.asItem());
		consumer.accept(ROUNDEL_POLE_DLR.asItem());
		consumer.accept(ROUNDEL_POLE_LIZ.asItem());
		consumer.accept(ROUNDEL_POLE_OVERGROUND.asItem());
		consumer.accept(MORDEN_SIGN.asItem());
		consumer.accept(MORDEN_SIGN_DLR.asItem());
		consumer.accept(MORDEN_SIGN_OVERGROUND.asItem());
		consumer.accept(METROPOLITAN_SIGN.asItem());
		consumer.accept(ELIZABETH_SIGN.asItem());
		consumer.accept(SIGN_RIVER.asItem());
		consumer.accept(SIGN_OVERGROUND.asItem());
		consumer.accept(SIGN_DLR.asItem());
		consumer.accept(SIGN_TRAMS.asItem());
		consumer.accept(SIGN_POPPY.asItem());
		consumer.accept(SIGN_METRO.asItem());
		consumer.accept(SIGN_LIZZY.asItem());
		consumer.accept(SIGN_UNDERGROUND.asItem());
		consumer.accept(SIGN_PRIDE.asItem());
		consumer.accept(BLOCK_ROUNDEL_1.asItem());
		consumer.accept(BLOCK_ROUNDEL_NLE.asItem());
		consumer.accept(BRITISH_RAIL_UNDERGROUND.asItem());
		consumer.accept(BLOCK_ROUNDEL_1_BIG.asItem());
		consumer.accept(BLOCK_ROUNDEL_1_BIG_EVEN.asItem());
		consumer.accept(BLOCK_ROUNDEL_2.asItem());
		consumer.accept(BLOCK_ROUNDEL_2_BIG.asItem());
		consumer.accept(BLOCK_ROUNDEL_2_BIG_EVEN.asItem());
		consumer.accept(BLOCK_ROUNDEL_3.asItem());
		consumer.accept(BLOCK_ROUNDEL_3_BIG.asItem());
		consumer.accept(BLOCK_ROUNDEL_3_BIG_EVEN.asItem());
		consumer.accept(BLOCK_ROUNDEL_4.asItem());
		consumer.accept(BLOCK_ROUNDEL_4_BIG.asItem());
		consumer.accept(BLOCK_ROUNDEL_4_BIG_EVEN.asItem());
		consumer.accept(BLOCK_ROUNDEL_5.asItem());
		consumer.accept(BLOCK_ROUNDEL_5_BIG.asItem());
		consumer.accept(BLOCK_ROUNDEL_5_BIG_EVEN.asItem());
	}

	private static DeferredBlock<Block> register(String name, Supplier<? extends Block> supplier) {
		final DeferredBlock<Block> block = BLOCKS.register(name, supplier);
		BLOCK_ITEMS.put(name, ITEMS.registerSimpleBlockItem(name, block));
		return block;
	}

	private static BlockBehaviour.Properties baseProperties() {
		// MTR 4.0 createDefaultBlockSettings(true) also forced solid material independently of collision.
		return BlockBehaviour.Properties.of().pushReaction(PushReaction.BLOCK).forceSolidOn().strength(3.0F);
	}
}
