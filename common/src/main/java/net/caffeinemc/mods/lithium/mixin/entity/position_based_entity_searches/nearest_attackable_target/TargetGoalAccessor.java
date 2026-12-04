package net.caffeinemc.mods.lithium.mixin.entity.position_based_entity_searches.nearest_attackable_target;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(TargetGoal.class)
public interface TargetGoalAccessor {
    @Accessor("mob")
    Mob getMob();
}
