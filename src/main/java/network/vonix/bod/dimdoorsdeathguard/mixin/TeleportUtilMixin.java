package network.vonix.bod.dimdoorsdeathguard.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Guards DimensionalDoors 6.2.2's teleport utility from body-replacement null entities. */
@Mixin(targets = "org.dimdev.dimdoors.api.util.TeleportUtil", remap = false)
public abstract class TeleportUtilMixin {
    @Inject(method = "teleportRandom", at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private static void vonix$skipNullRandomTeleport(Entity entity, Level level, double range,
                                                      CallbackInfoReturnable<Entity> cir) {
        if (entity == null) {
            cir.setReturnValue(null);
        }
    }

    @Inject(
            method = "teleport(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/Vec3;F)Lnet/minecraft/world/entity/Entity;",
            at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private static void vonix$skipNullTeleport(Entity entity, Level level, Vec3 destination, float yaw,
                                                CallbackInfoReturnable<Entity> cir) {
        if (entity == null) {
            cir.setReturnValue(null);
        }
    }
}