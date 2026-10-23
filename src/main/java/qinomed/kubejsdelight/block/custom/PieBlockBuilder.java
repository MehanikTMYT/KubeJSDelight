package qinomed.kubejsdelight.block.custom;

import dev.latvian.mods.kubejs.block.BlockBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public class PieBlockBuilder extends BlockBuilder {
    public transient Identifier sliceItem;
    public transient int bites;

    public PieBlockBuilder(Identifier i) {
        super(i);
        sliceItem = Identifier.parse("minecraft:air");
        bites = 4;
    }

    public PieBlockBuilder sliceItem(Identifier s) {
        this.sliceItem = s;
        return this;
    }

    public PieBlockBuilder bites(int i) {
        this.bites = i;
        return this;
    }

    @Override
    public Block createObject() {
        return new BasicPieBlockJS(this);
    }
}
