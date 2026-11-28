package net.caffeinemc.mods.lithium.mixin.entity.position_based_entity_searches.nearest_attackable_target;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.caffeinemc.mods.lithium.common.entity.shrinkable_entity_searches.PositionSearchAABB;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(NearestAttackableTargetGoal.class)
public class NearestAttackableTargetGoalMixin {
    @WrapOperation(method = "findTarget", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/ai/goal/target/NearestAttackableTargetGoal;getTargetSearchArea(D)Lnet/minecraft/world/phys/AABB;"))
    private AABB getTargetSearchArea(NearestAttackableTargetGoal<?> instance, double followDistance, Operation<AABB> original) {
        /*[[Vanilla Copy]] Everything that passes the TargetCondition test later must make it through this
        * Target conditions picks the max of 2 or the follow distance modified by the visibility to test distance.
        */

        if (followDistance <= 2) {
            return original.call(instance, followDistance);
        }

        double xMin = instance.mob.getX() - followDistance - 1E-7;
        double xMax = instance.mob.getX() + followDistance + 1E-7;
        double yMin = instance.mob.getY() - followDistance - 1E-7;
        double yMax = instance.mob.getY() + followDistance + 1E-7;
        double zMin = instance.mob.getZ() - followDistance - 1E-7;
        double zMax = instance.mob.getZ() + followDistance + 1E-7;

        return new PositionSearchAABB(xMin, yMin, zMin, xMax, yMax, zMax);
    }
}
