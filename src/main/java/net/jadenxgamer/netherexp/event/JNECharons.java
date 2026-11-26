package net.jadenxgamer.netherexp.event;

import net.jadenxgamer.elysium_api.api.charon.*;
import net.jadenxgamer.netherexp.NetherExp;
import net.jadenxgamer.netherexp.core.entity.Vessel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

@CharonEventBoat(modid = NetherExp.MOD_ID, dist = CharonDist.COMMON)
public class JNECharons {

    @CharonEvent(target = LivingEntity.class, method = "tick", at = @Toll("HEAD"))
    public static void onLivingTick(CharonContext ctx) {
        
    }
}