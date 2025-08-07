package me.lukiiy.luckyCubes.def;

import me.lukiiy.luckyCubes.Consequence;
import me.lukiiy.luckyCubes.ConsequenceContext;
import org.bukkit.Material;
import org.bukkit.block.data.type.NoteBlock;

public class JustANoteblock implements Consequence {
    @Override
    public String id() {
        return "noteblock";
    }

    @Override
    public void effect(ConsequenceContext context) {
        context.block().setType(Material.NOTE_BLOCK);

        NoteBlock noteBlock = (NoteBlock) context.block().getBlockData();
        context.world().playNote(context.location(), noteBlock.getInstrument(), noteBlock.getNote());
    }
}
