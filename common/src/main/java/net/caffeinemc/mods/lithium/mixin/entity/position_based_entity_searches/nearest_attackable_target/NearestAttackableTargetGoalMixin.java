package net.caffeinemc.mods.lithium.mixin.entity.position_based_entity_searches.nearest_attackable_target;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.caffeinemc.mods.lithium.common.entity.position_based_entity_searches.PositionSearchAABB;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(NearestAttackableTargetGoal.class)
public abstract class NearestAttackableTargetGoalMixin extends TargetGoal {
    public NearestAttackableTargetGoalMixin(Mob mob, boolean mustSee) {
        super(mob, mustSee);
    }

    @WrapOperation(method = "getTargetSearchArea", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;inflate(DDD)Lnet/minecraft/world/phys/AABB;"))
    private AABB replaceTargetSearchArea(AABB instance, double xAdd, double yAdd, double zAdd, Operation<AABB> original) {
        /*[[Vanilla Copy]] Everything that passes the TargetCondition test later must make it through this
         * Target conditions picks the max of 2 or the follow distance modified by the visibility to test distance.
         */

        if (xAdd != yAdd || yAdd != zAdd || xAdd <= 2.0) {
            return original.call(instance, xAdd, yAdd, zAdd);
        }

        final Mob mob = this.mob;

        double xMin = mob.getX() - xAdd - 1E-7;
        double xMax = mob.getX() + xAdd + 1E-7;
        double yMin = mob.getY() - yAdd - 1E-7;
        double yMax = mob.getY() + yAdd + 1E-7;
        double zMin = mob.getZ() - zAdd - 1E-7;
        double zMax = mob.getZ() + zAdd + 1E-7;

        return new PositionSearchAABB(xMin, yMin, zMin, xMax, yMax, zMax);
    }
}
