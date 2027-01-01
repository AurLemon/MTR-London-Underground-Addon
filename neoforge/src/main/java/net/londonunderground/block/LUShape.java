package net.londonunderground.block;

import java.util.EnumMap;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.mtr.block.IBlock;

/** Local north-facing selection boxes, in sixteenths of a block. */
public enum LUShape {
	FULL(new Box(0, 0, 0, 16, 16, 16)),
	LU_PLATFORM(
			new Box(0, 0, 5.05, 16, 16, 16),
			new Box(0, 13, 0, 16, 16, 5.05)),
	EXIT_SIGN(
			new Box(0, 7.5, 0, 16, 15, 8)),
	TUNNEL_BLOCK_0(
			new Box(0, 0, 6, 16, 0.83333, 8),
			new Box(0, 2.66667, 0, 16, 3.66667, 4),
			new Box(0, 0, 5, 16, 1.83333, 6),
			new Box(0, 4.66667, 0, 16, 6, 1.66667),
			new Box(0, 3.66667, 0, 16, 4.66667, 3),
			new Box(0, 0, 0, 16, 2.66667, 5),
			new Box(0, 6, 0, 16, 6.83333, 1)),
	TUNNEL_A0(TUNNEL_BLOCK_0),
	TUNNEL_A1(
			new Box(0, 15, 5.16667, 16, 16, 16),
			new Box(0, 12.5, 4.16667, 16, 15, 16),
			new Box(0, 11, 3.16667, 16, 12.5, 16),
			new Box(0, 8.83333, 2.16667, 16, 11, 16),
			new Box(0, 6.83333, 0, 16, 7.83333, 16),
			new Box(0, 7.83333, 1, 16, 8.83333, 16),
			new Box(0, 0, 0, 16, 6.83333, 16)),
	TUNNEL_A1_DUEL(
			new Box(0, 6.83333, 8, 16, 7.83333, 16),
			new Box(0, 7.83333, 8, 16, 8.83333, 15),
			new Box(0, 8.83333, 8, 16, 11, 13.83333),
			new Box(0, 11, 8, 16, 12.5, 12.83333),
			new Box(0, 12.5, 8, 16, 15, 11.83333),
			new Box(0, 15, 8, 16, 16, 10.83333),
			new Box(0, 0, 8, 16, 6.83333, 16),
			new Box(0, 6.83333, 0, 16, 7.83333, 8),
			new Box(0, 7.83333, 1, 16, 8.83333, 8),
			new Box(0, 8.83333, 2.16667, 16, 11, 8),
			new Box(0, 11, 3.16667, 16, 12.5, 8),
			new Box(0, 12.5, 4.16667, 16, 15, 8),
			new Box(0, 15, 5.16667, 16, 16, 8),
			new Box(0, 0, 0, 16, 6.83333, 8)),
	TUNNEL_A2(
			new Box(0, 0, 0, 16, 16, 11)),
	TUNNEL_A2_NO_WIRES(
			new Box(0, 0, 0, 16, 3, 10.83333),
			new Box(0, 3, 0, 16, 7, 9.83333),
			new Box(0, 7, 0, 16, 15, 9),
			new Box(0, 15, 0, 16, 16, 9.83333)),
	TUNNEL_A2_LIGHT(
			new Box(0, 0, 0, 16, 3, 10.83333),
			new Box(0, 3, 0, 16, 7, 9.83333),
			new Box(0, 7, 0, 16, 15, 9),
			new Box(0, 15, 0, 16, 16, 9.83333)),
	TUNNEL_A2_DUEL(
			new Box(0, 0, 5.175, 16, 15, 10.825),
			new Box(0, 15, 6.2, 16, 16, 9.8)),
	TUNNEL_A3(
			new Box(0, 15.16667, -1, 16, 16, 0),
			new Box(0, 15.16667, 0, 16, 16, 16),
			new Box(0, 14.16667, 0, 16, 16, 16),
			new Box(0, 14.16667, 0, 16, 15.16667, 16),
			new Box(0, 13.16667, 1, 16, 14.16667, 16),
			new Box(0, 11, 2.16667, 16, 13.16667, 16),
			new Box(0, 9.5, 3.16667, 16, 11, 16),
			new Box(0, 7, 4.16667, 16, 9.5, 16),
			new Box(0, 3, 5.16667, 16, 7, 16),
			new Box(0, 0, 4.5, 16, 3, 16)),
	TUNNEL_A3_NO_WIRES(
			new Box(0, 15.16667, -1, 16, 16, 0),
			new Box(0, 15.16667, 0, 16, 16, 16),
			new Box(0, 14.16667, 0, 16, 16, 16),
			new Box(0, 14.16667, 0, 16, 15.16667, 16),
			new Box(0, 13.16667, 1, 16, 14.16667, 16),
			new Box(0, 11, 2.16667, 16, 13.16667, 16),
			new Box(0, 9.5, 3.16667, 16, 11, 16),
			new Box(0, 7, 4.16667, 16, 9.5, 16),
			new Box(0, 3, 5.16667, 16, 7, 16),
			new Box(0, 0, 6.16667, 16, 3, 16)),
	TUNNEL_WIRES(
			// Three cable bundles and the clips attaching them to the wall.
			new Box(0, 4.175, 0.725, 16, 6.6, 1.225),
			new Box(0, 8.14167, 0.76667, 16, 10.51667, 1.26667),
			new Box(0, 12.20833, 0.83334, 16, 14.58333, 1.33334),
			new Box(12.8125, 4.05785, 0, 13.1875, 6.94167, 1.9768),
			new Box(2.8125, 7.18285, 0, 3.1875, 10.69167, 1.87683),
			new Box(7.8125, 11.55785, 0, 8.1875, 14.85833, 2.1)),
	TUNNEL_A3_DUEL(
			new Box(0, 0, 6.16667, 16, 3, 8),
			new Box(0, 3, 5.16667, 16, 7, 8),
			new Box(0, 7, 4.16667, 16, 9.5, 8),
			new Box(0, 9.5, 3.16667, 16, 11, 8),
			new Box(0, 11, 2.16667, 16, 13.16667, 8),
			new Box(0, 14.16667, 0, 16, 15.16667, 8),
			new Box(0, 13.16667, 1, 16, 14.16667, 8),
			new Box(0, 15.16667, 0, 16, 16, 8),
			new Box(0, 15.16667, -1, 16, 16, 0),
			new Box(0, 0, 8, 16, 3, 9.83333),
			new Box(0, 3, 8, 16, 7, 10.83333),
			new Box(0, 7, 8, 16, 9.5, 11.83333),
			new Box(0, 9.5, 8, 16, 11, 12.83333),
			new Box(0, 11, 8, 16, 13.16667, 13.83333),
			new Box(0, 14.16667, 8, 16, 15.16667, 16),
			new Box(0, 13.16667, 8, 16, 14.16667, 15),
			new Box(0, 15.16667, 8, 16, 16, 16),
			new Box(0, 15.16667, 16, 16, 16, 17),
			new Box(0, 0, 8, 16, 3, 11.83333),
			new Box(0, 0, 4.16667, 16, 3, 8)),
	TUNNEL_A4(
			new Box(0, 8, 0, 16, 16, 4),
			new Box(0, 7, 4, 16, 16, 6.5),
			new Box(0, 6, 6.5, 16, 16, 8),
			new Box(0, 5, 8, 16, 16, 10),
			new Box(0, 2, 12, 16, 3, 16),
			new Box(0, 4, 10, 16, 16, 11),
			new Box(0, 0, 14.3333, 16, 1, 16),
			new Box(0, 1, 13, 16, 2, 16),
			new Box(0, 3, 11, 16, 16, 16)),
	TUNNEL_A5(
			new Box(0, 9.16667, 0, 4, 16, 16),
			new Box(4, 10, 0, 12, 16, 16),
			new Box(12, 9.16667, 0, 16, 16, 16)),
	// The old tunnel IDs use a half-turn in their blockstate models.
	TUNNEL_BLOCK_1(TUNNEL_A1),
	TUNNEL_BLOCK_3(TUNNEL_A3),
	TUNNEL_BLOCK_3_DUEL(TUNNEL_A3_DUEL),
	TUNNEL_BLOCK_4(TUNNEL_A4),
	TUNNEL_A2_SIGNAL(new Box(0, 0, 0, 12, 16, 16)),
	WALL_ROUNDEL(new Box(0, 0, 0, 16, 16, 1)),
	WALL_ROUNDEL_BIG(new Box(-8, 0, 0, 24, 32, 1)),
	WALL_ROUNDEL_BIG_EVEN(new Box(0, 0, 0, 32, 32, 1)),
	BRITISH_RAIL_UNDERGROUND(new Box(0, 0, 0, 16, 23, 1)),
	ROUNDEL_POLE(
			new Box(5, 0, 5, 11, 2, 11),
			new Box(6.75, 1, 6.5, 9.25, 18, 9.5),
			new Box(2, 9.5, 4, 14, 11.6, 12),
			new Box(-4, 0, 2.6, 20, 21, 4.6),
			new Box(-4, 0, 11.15, 20, 21, 13.15)),
	ROUNDEL_POLE_SHORT(
			new Box(5, 0, 5, 11, 2, 11),
			new Box(6.75, 1, 6.5, 9.25, 18, 9.5),
			new Box(2, 9.5, 4, 14, 11.6, 12),
			new Box(-4, 0.325, 2.5, 20, 19.85, 4.5),
			new Box(-4.05, 0.25, 11.15, 19.95, 19.875, 13.15)),
	STATION_A1(
			new Box(0, 0, 0, 16, 1, 15),
			new Box(0, 1, 0, 16, 3, 14),
			new Box(0, 3, 0, 16, 5, 13),
			new Box(0, 5, 0, 16, 7, 12),
			new Box(0, 7, 0, 16, 9, 11),
			new Box(0, 9, 0, 16, 12, 10),
			new Box(0, 12, 0, 16, 16, 9)),
	STATION_A2(
			new Box(0, 0, 8, 16, 1, 9),
			new Box(0, 0, 7, 16, 7, 8),
			new Box(0, 0, 6, 16, 16, 7),
			new Box(0, 0, 5, 16, 16, 6),
			new Box(0, 0, 4, 16, 16, 5),
			new Box(0, 0, 0, 16, 16, 4)),
	STATION_A3_STOP_MARKER(
			new Box(0, 15, 0, 16, 16, 9),
			new Box(0, 9, 0, 16, 15, 8),
			new Box(0, 0, 0, 16, 9, 7),
			new Box(0, 0, 11, 16, 0.25, 12),
			new Box(0, 4.75, 11, 16, 5, 12),
			new Box(0, 0.25, 11, 16, 4.75, 12),
			new Box(7, 1.75, 6.25, 9, 2.75, 11.25)),
	STATION_A3(
			new Box(0, 15, 0, 16, 16, 9),
			new Box(0, 9, 0, 16, 15, 8),
			new Box(0, 0, 0, 16, 9, 7)),
	STATION_A4(
			new Box(0, 0, 0, 16, 4, 9),
			new Box(0, 4, 0, 16, 7, 10),
			new Box(0, 7, 0, 16, 9, 11),
			new Box(0, 9, 0, 16, 11, 12),
			new Box(0, 11, 0, 16, 13, 13),
			new Box(0, 13, 0, 16, 15, 14),
			new Box(0, 15, 0, 16, 16, 15)),
	STATION_A5(
			new Box(0, 0, 0, 16, 1, 15),
			new Box(0, 1, 0, 16, 16, 16)),
	STATION_A6(
			new Box(0, 4, 0, 16, 6, 2),
			new Box(0, 6, 0, 16, 7, 3),
			new Box(0, 7, 0, 16, 8, 4),
			new Box(0, 8, 0, 16, 9, 5),
			new Box(0, 10, 0, 16, 12, 7),
			new Box(0, 14, 0, 16, 15, 10),
			new Box(0, 12, 0, 16, 13, 8),
			new Box(0, 15, 0, 16, 16, 11),
			new Box(0, 13, 0, 16, 14, 9),
			new Box(0, 9, 0, 16, 10, 6),
			new Box(0, 2, 0, 16, 4, 1)),
	STATION_A7(
			new Box(0, 3, 0, 16, 16, 16),
			new Box(0, 2, 0, 16, 3, 15),
			new Box(0, 0, 0, 16, 1, 12),
			new Box(0, 1, 0, 16, 2, 13)),
	STATION_A8(
			new Box(0, 4, 0, 16, 5, 2),
			new Box(0, 5, 0, 16, 6, 4),
			new Box(0, 6, 0, 16, 7, 5),
			new Box(0, 7, 0, 16, 8, 7),
			new Box(0, 8, 0, 16, 9, 9),
			new Box(0, 9, 0, 16, 10, 11),
			new Box(0, 10, 0, 16, 11, 14),
			new Box(0, 11, 0, 16, 16, 16)),
	STATION_A9(
			new Box(0, 12, 0, 16, 13, 2),
			new Box(0, 13, 0, 16, 14, 7),
			new Box(0, 14, 0, 16, 15, 11),
			new Box(0, 15, 0, 16, 16, 16)),
	BLOCK_PIDS_POLE_STATION(
			new Box(0, 12, 0, 16, 13, 2),
			new Box(0, 13, 0, 16, 14, 7),
			new Box(0, 14, 0, 16, 15, 11),
			new Box(0, 15, 0, 16, 16, 16),
			new Box(7.5, 0, 12.5, 8.5, 16, 13.5)),
	BLOCK_LU_CROSSBAR(
			new Box(0, 2, 5, 16, 3, 11),
			new Box(0, 0, 7, 16, 2, 9)),
	MORDEN_STEPS(
			new Box(0, 0, 12, 16, 16, 16),
			new Box(0, 0, 8, 16, 12, 12),
			new Box(0, 0, 4, 16, 8, 8),
			new Box(0, 0, 0, 16, 4, 4));

	private final EnumMap<Direction, VoxelShape> byDirection = new EnumMap<>(Direction.class);

	LUShape(LUShape opposite) {
		for (Direction direction : Direction.Plane.HORIZONTAL) {
			// Do not add collision in neighbouring blocks for the old tunnel models' overhanging lips.
			byDirection.put(direction, Shapes.join(opposite.facing(direction.getOpposite()), Shapes.block(), BooleanOp.AND));
		}
	}

	LUShape(Box... boxes) {
		for (Direction direction : Direction.Plane.HORIZONTAL) {
			VoxelShape shape = Shapes.empty();
			for (Box box : boxes) {
				shape = Shapes.or(shape, IBlock.getVoxelShapeByDirection(
						box.x1, box.y1, box.z1, box.x2, box.y2, box.z2, direction));
			}
			byDirection.put(direction, shape);
		}
	}

	public VoxelShape facing(Direction direction) {
		return byDirection.get(direction);
	}

	private record Box(double x1, double y1, double z1, double x2, double y2, double z2) {
	}
}
