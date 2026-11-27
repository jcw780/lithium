package net.caffeinemc.mods.lithium.mixin.entity.position_based_entity_searches;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import net.caffeinemc.mods.lithium.common.entity.shrinkable_entity_searches.PositionSearchAABB;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.EntitySection;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntitySection.class)
public class EntitySectionMixin {
    @WrapOperation(method = "getEntities(Lnet/minecraft/world/phys/AABB;Lnet/minecraft/util/AbortableIterationConsumer;)Lnet/minecraft/util/Continuation;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;intersects(Lnet/minecraft/world/phys/AABB;)Z"))
    private boolean checkPositionContainedInstead(AABB instance, AABB aabb, Operation<Boolean> original,
                                                  @Local(name = "entity") LocalRef<EntityAccess> entity) {
        if (!(aabb instanceof PositionSearchAABB) || !(entity.get() instanceof Entity)) {
            return original.call(instance, aabb);
        }

        return aabb.contains(((Entity) entity.get()).position());
    }

    @WrapOperation(method = "getEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Lnet/minecraft/util/AbortableIterationConsumer;)Lnet/minecraft/util/Continuation;",
    at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;intersects(Lnet/minecraft/world/phys/AABB;)Z"))
    private boolean checkPositionContainedInsteadTyped(AABB instance, AABB aabb, Operation<Boolean> original,
                                                  @Local(name = "entity") LocalRef<EntityAccess> entity) {
        if (!(aabb instanceof PositionSearchAABB) || !(entity.get() instanceof Entity)) {
            return original.call(instance, aabb);
        }

        return aabb.contains(((Entity) entity.get()).position());
    }
}
