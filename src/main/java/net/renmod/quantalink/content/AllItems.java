package net.renmod.quantalink.content;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.renmod.quantalink.Quantalink;

public class AllItems {
    private static final Registrate REGISTRATE = Quantalink.REGISTRATE;

    public static final ItemEntry<Item> STEEL_INGOT = REGISTRATE.item("steel_ingot", Item::new)
            .defaultModel()
            .lang("Steel Ingot")
            .register();

    public static final ItemEntry<Item> STAINLESS_STEEL_INGOT = REGISTRATE.item("stainless_steel_ingot", Item::new)
            .defaultModel()
            .lang("Stainless Steel Ingot")
            .register();

    public static final ItemEntry<Item> VOIDITE_INGOT = REGISTRATE.item("voidite_ingot", Item::new)
            .defaultModel()
            .lang("Voidite Ingot")
            .register();

    public static final ItemEntry<Item> CUVOIDIUM_INGOT = REGISTRATE.item("cuvoidium_ingot", Item::new)
            .defaultModel()
            .lang("Cuvoidium Ingot")
            .register();

    public static final ItemEntry<Item> AUVOIDITE_INGOT = REGISTRATE.item("auvoidite_ingot", Item::new)
            .defaultModel()
            .lang("Auvoidite Ingot")
            .register();

    public static final ItemEntry<Item> DIMENSIONAL_NAVIGATOR = REGISTRATE.item("dimensional_navigator", Item::new)
            .defaultModel()
            .lang("Dimensional Navigator")
            .register();

    public static void register() {
    }
}
