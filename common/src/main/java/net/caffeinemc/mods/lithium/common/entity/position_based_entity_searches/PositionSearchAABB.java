package net.caffeinemc.mods.lithium.common.entity.position_based_entity_searches;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Marker AABB for Position Entity Searches
 */
final public class PositionSearchAABB extends AABB {
    public PositionSearchAABB(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        super(minX, minY, minZ, maxX, maxY, maxZ);
    }

    public PositionSearchAABB(final BlockPos pos) {
        super(pos);
    }

    public PositionSearchAABB(final Vec3 begin, final Vec3 end) {
        super(begin, end);
    }
}
