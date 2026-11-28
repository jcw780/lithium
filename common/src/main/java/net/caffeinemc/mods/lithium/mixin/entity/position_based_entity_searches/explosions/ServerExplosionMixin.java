package net.caffeinemc.mods.lithium.mixin.entity.position_based_entity_searches.explosions;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import net.caffeinemc.mods.lithium.common.entity.shrinkable_entity_searches.PositionSearchAABB;
import net.minecraft.world.level.ServerExplosion;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerExplosion.class)
public class ServerExplosionMixin {
    @Shadow
    private Vec3 center;

    @WrapOperation(method = "hurtEntities", at = @At(value = "NEW", target = "net/minecraft/world/phys/AABB"))
    private AABB init(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, Operation<AABB> original,
                      @Local(name = "doubleRadius") LocalFloatRef doubleRadius) {
        // [[Vanilla Copy]] Everything that normally makes it past the distance check must be returned by getEntities
        final double x0 = this.center.x - doubleRadius.get() - 1E-7;
        final double y0 = this.center.y - doubleRadius.get() - 1E-7;
        final double z0 = this.center.z - doubleRadius.get() - 1E-7;
        final double x1 = this.center.x + doubleRadius.get() + 1E-7;
        final double y1 = this.center.y + doubleRadius.get() + 1E-7;
        final double z1 = this.center.z + doubleRadius.get() + 1E-7;

        return new PositionSearchAABB(x0, y0, z0, x1, y1, z1);
    }
}
