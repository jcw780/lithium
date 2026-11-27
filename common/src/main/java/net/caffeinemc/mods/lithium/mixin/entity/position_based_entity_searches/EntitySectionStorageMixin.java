package net.caffeinemc.mods.lithium.mixin.entity.position_based_entity_searches;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import net.caffeinemc.mods.lithium.common.entity.shrinkable_entity_searches.PositionSearchAABB;
import net.minecraft.util.AbortableIterationConsumer;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.EntitySection;
import net.minecraft.world.level.entity.EntitySectionStorage;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntitySectionStorage.class)
public class EntitySectionStorageMixin<T extends EntityAccess> {
    @Inject(method = "forEachAccessibleNonEmptySection", at = @At(value = "HEAD"))
    private void checkPositionSearch(AABB bb, AbortableIterationConsumer<EntitySection<T>> output, CallbackInfo ci,
                                     @Share("isPositionSearch") LocalBooleanRef isPositionSearch) {
        isPositionSearch.set(bb instanceof PositionSearchAABB);
    }

    // TODO: Find something more robust than these ordinals
    @ModifyConstant(method = "forEachAccessibleNonEmptySection", constant = @Constant(doubleValue = 2.0, ordinal = 0))
    private double modifyXMin(double constant, @Share("isPositionSearch") LocalBooleanRef isPositionSearch) {
        return isPositionSearch.get() ? 0.0: constant;
    }

    @ModifyConstant(method = "forEachAccessibleNonEmptySection", constant = @Constant(doubleValue = 2.0, ordinal = 1))
    private double modifyZMin(double constant, @Share("isPositionSearch") LocalBooleanRef isPositionSearch) {
        return isPositionSearch.get() ? 0.0: constant;
    }

    @ModifyConstant(method = "forEachAccessibleNonEmptySection", constant = @Constant(doubleValue = 2.0, ordinal = 2))
    private double modifyXMax(double constant, @Share("isPositionSearch") LocalBooleanRef isPositionSearch) {
        return isPositionSearch.get() ? 0.0: constant;
    }

    @ModifyConstant(method = "forEachAccessibleNonEmptySection", constant = @Constant(doubleValue = 2.0, ordinal = 3))
    private double modifyZMax(double constant, @Share("isPositionSearch") LocalBooleanRef isPositionSearch) {
        return isPositionSearch.get() ? 0.0: constant;
    }

    @ModifyConstant(method = "forEachAccessibleNonEmptySection", constant = @Constant(doubleValue = 4.0, ordinal = 0))
    private double modifyYMin(double constant, @Share("isPositionSearch") LocalBooleanRef isPositionSearch) {
        return isPositionSearch.get() ? 0.0 : constant;
    }
}
