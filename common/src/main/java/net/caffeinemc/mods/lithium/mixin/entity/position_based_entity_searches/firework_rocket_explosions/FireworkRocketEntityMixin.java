package net.caffeinemc.mods.lithium.mixin.entity.position_based_entity_searches.firework_rocket_explosions;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.caffeinemc.mods.lithium.common.entity.shrinkable_entity_searches.PositionSearchAABB;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FireworkRocketEntity.class)
public class FireworkRocketEntityMixin {
    @WrapOperation(method = "dealExplosionDamage", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/FireworkRocketEntity;getBoundingBox()Lnet/minecraft/world/phys/AABB;"))
    public AABB getBoundingBox(FireworkRocketEntity instance, Operation<AABB> original) {
        return null;
    }

    @WrapOperation(method = "dealExplosionDamage", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;inflate(D)Lnet/minecraft/world/phys/AABB;"))
    public AABB inflateBoundingBox(AABB instance, double amountToAddInAllDirections, Operation<AABB> original) {
        Vec3 pos = ((Entity) (Object) this).position();
        final double minX = pos.x - 1E-7 - amountToAddInAllDirections;
        final double maxX = pos.x + 1E-7 + amountToAddInAllDirections;
        final double minY = pos.y - 1E-7 - amountToAddInAllDirections;
        final double maxY = pos.y + 1E-7 + amountToAddInAllDirections;
        final double minZ = pos.z - 1E-7 - amountToAddInAllDirections;
        final double maxZ = pos.z + 1E-7 + amountToAddInAllDirections;

        return new PositionSearchAABB(minX, minY, minZ, maxX, maxY, maxZ);
    }
}
