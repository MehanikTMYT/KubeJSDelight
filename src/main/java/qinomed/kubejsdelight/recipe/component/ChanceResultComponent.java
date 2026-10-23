package qinomed.kubejsdelight.recipe.component;

import net.minecraft.resources.ResourceKey;

import com.mojang.serialization.Codec;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.kubejs.recipe.filter.RecipeMatchContext;
import dev.latvian.mods.kubejs.recipe.match.ItemMatch;
import dev.latvian.mods.kubejs.recipe.match.ReplacementMatchInfo;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.Identifier;
import qinomed.kubejsdelight.KubeJSDelight;
import vectorwing.farmersdelight.common.crafting.ingredient.ChanceResult;

public record ChanceResultComponent(ResourceKey<RecipeComponentType<?>> type) implements RecipeComponent<ChanceResult> {
    // PORT(KubeJS 8): component types are registry keys; registered with registry.unit(TYPE, CHANCE_RESULT)
    public static final ResourceKey<RecipeComponentType<?>> TYPE = RecipeComponentType.key(Identifier.fromNamespaceAndPath(KubeJSDelight.MODID, "chance_result"));
    public static final ChanceResultComponent CHANCE_RESULT = new ChanceResultComponent(TYPE);

    @Override
    public Codec<ChanceResult> codec() {
        return ChanceResult.CODEC;
    }

    @Override
    public TypeInfo typeInfo() {
        return TypeInfo.of(ChanceResult.class);
    }

    @Override
    public boolean matches(RecipeMatchContext cx, ChanceResult value, ReplacementMatchInfo match) {
        if (match.match() instanceof ItemMatch itemMatch) {
            return !value.stack().isEmpty() && itemMatch.matches(cx, value.stack(), match.exact());
        }

        return false;
    }

    @Override
    public boolean isEmpty(ChanceResult value) {
        return value.stack().isEmpty();
    }

    @Override
    public String toString() {
        return "chance_result";
    }
}
