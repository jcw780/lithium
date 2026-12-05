package net.caffeinemc.mods.lithium.mixin.entity.position_based_entity_searches;

import com.llamalad7.mixinextras.sugar.Local;
import net.caffeinemc.mods.lithium.common.entity.position_based_entity_searches.PositionSearchAABB;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.EntitySectionStorage;
import net.minecraft.world.phys.AABB;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

@Mixin(EntitySectionStorage.class)
public class EntitySectionStorageMixin<T extends EntityAccess> {
    @ModifyConstant(method = "forEachAccessibleNonEmptySection",
    slice = @Slice(
            from = @At(value = "FIELD", target = "Lnet/minecraft/world/phys/AABB;minX:D", opcode = Opcodes.GETFIELD),
            to = @At(value = "INVOKE", target = "Lnet/minecraft/core/SectionPos;asLong(III)J", ordinal = 0)
    ),
    constant = @Constant(doubleValue = 2.0))
    private double modifyXZExpansion(double constant, @Local(name = "bb", argsOnly = true) AABB bb) {
        return bb instanceof PositionSearchAABB ? 0.0: constant;
    }

    @ModifyConstant(method = "forEachAccessibleNonEmptySection",
    slice = @Slice(
            from = @At(value = "FIELD", target = "Lnet/minecraft/world/phys/AABB;minY:D", opcode = Opcodes.GETFIELD),
            to = @At(value = "FIELD", target = "Lnet/minecraft/world/phys/AABB;maxY:D", opcode = Opcodes.GETFIELD)
    ),
    constant = @Constant(doubleValue = 4.0))
    private double modifyYExpansion(double constant, @Local(name = "bb", argsOnly = true) AABB bb) {
        return bb instanceof PositionSearchAABB ? 0.0 : constant;
    }
}
