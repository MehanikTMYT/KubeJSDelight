package qinomed.kubejsdelight.recipe.component;

import net.minecraft.resources.ResourceKey;

import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import qinomed.kubejsdelight.KubeJSDelight;

public record SoundEventComponent(ResourceKey<RecipeComponentType<?>> type) implements RecipeComponent<SoundEvent> {
    // PORT(KubeJS 8): component types are registry keys; registered with registry.unit(TYPE, SOUND)
    public static final ResourceKey<RecipeComponentType<?>> TYPE = RecipeComponentType.key(Identifier.fromNamespaceAndPath(KubeJSDelight.MODID, "sound"));
    public static final SoundEventComponent SOUND = new SoundEventComponent(TYPE);

    @Override
    public Codec<SoundEvent> codec() {
        return SoundEvent.DIRECT_CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(SoundEvent.class);
    }

    @Override
    public boolean isEmpty(SoundEvent value) {
        return value.equals(SoundEvents.EMPTY);
    }
}
