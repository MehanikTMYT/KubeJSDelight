package qinomed.kubejsdelight.recipe.component;

import net.minecraft.resources.ResourceKey;

import dev.latvian.mods.kubejs.recipe.component.EnumComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import qinomed.kubejsdelight.KubeJSDelight;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;

public class FDRecipeBookTabComponent {
    public static final ResourceKey<RecipeComponentType<?>> TYPE = RecipeComponentType.key(Identifier.fromNamespaceAndPath(KubeJSDelight.MODID, "cooking_pot_recipe_book_tab"));
    public static final EnumComponent<CookingPotRecipeBookTab> RECIPE_BOOK_TAB_COMPONENT = EnumComponent.create(TYPE,
            CookingPotRecipeBookTab.class, StringRepresentable.fromEnum(CookingPotRecipeBookTab::values));
}
