package net.dagrion.ancient_alchemist.util;

import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;
import java.util.Map;

public class ShapeUtil {

    public static VoxelShape rotateY(VoxelShape shape, int times) {
        VoxelShape[] buffer = {shape, Shapes.empty()};
        for (int i = 0; i < times; i++) {
            buffer[0].forAllBoxes((minX, minY, minZ, maxX, maxY, maxZ) ->
                    buffer[1] = Shapes.or(buffer[1],
                            Shapes.box(1 - maxZ, minY, minX, 1 - minZ, maxY, maxX)));
            buffer[0] = buffer[1];
            buffer[1] = Shapes.empty();
        }
        return buffer[0];
    }

    public static Map<Direction, VoxelShape> horizontalShapes(VoxelShape north) {
        Map<Direction, VoxelShape> map = new EnumMap<>(Direction.class);
        map.put(Direction.NORTH, north);
        map.put(Direction.EAST, rotateY(north, 1));
        map.put(Direction.SOUTH, rotateY(north, 2));
        map.put(Direction.WEST, rotateY(north, 3));
        return map;
    }

    public static VoxelShape clipToBlock(VoxelShape shape) {
        return Shapes.join(shape, Shapes.block(), BooleanOp.AND);
    }
}