package qinomed.kubejsdelight.item.custom;

import dev.latvian.mods.kubejs.item.custom.HandheldItemBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.tag.ModTags;

public class KnifeItemBuilder extends HandheldItemBuilder {
    public KnifeItemBuilder(Identifier i) {
        super(i, 0.5f, -2f);
        tag(new Identifier[] { ModTags.Items.KNIVES.location(), Identifier.parse("c:tools/knife")});
    }

    @Override
    public Item createObject() {
        // PORT(26.1): same as FD's ModItems.knifeItem — tool component (mineable with knife) + attributes from the material
        var material = toolTier.build();
        return new KnifeItem(material, material.applyToolProperties(createItemProperties(), ModTags.Blocks.MINEABLE_WITH_KNIFE,
                attackDamageBaseline, speedBaseline, 0F));
    }
}
