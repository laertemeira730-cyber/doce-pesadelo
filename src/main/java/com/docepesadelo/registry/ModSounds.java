package com.docepesadelo.registry;

import com.docepesadelo.DocePesadelo;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, DocePesadelo.MOD_ID);

    public static final RegistryObject<SoundEvent> FOFINHO_AMBIENT = register("fofinho_ambient");
    public static final RegistryObject<SoundEvent> FOFINHO_HURT = register("fofinho_hurt");
    public static final RegistryObject<SoundEvent> FOFINHO_DEATH = register("fofinho_death");
    public static final RegistryObject<SoundEvent> FOFINHO_TAME = register("fofinho_tame");
    public static final RegistryObject<SoundEvent> PESADELO_AMBIENT = register("pesadelo_ambient");
    public static final RegistryObject<SoundEvent> PESADELO_HURT = register("pesadelo_hurt");
    public static final RegistryObject<SoundEvent> PESADELO_DEATH = register("pesadelo_death");
    public static final RegistryObject<SoundEvent> TRANSFORM_HORROR = register("transform_horror");
    public static final RegistryObject<SoundEvent> WHISPER = register("whisper");
    public static final RegistryObject<SoundEvent> STEP_CREEP = register("step_creep");
    public static final RegistryObject<SoundEvent> MAE_ROAR = register("mae_roar");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(
                new ResourceLocation(DocePesadelo.MOD_ID, name)));
    }
}
