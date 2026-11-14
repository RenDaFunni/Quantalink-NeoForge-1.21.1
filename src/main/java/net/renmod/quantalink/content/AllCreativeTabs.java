package net.renmod.quantalink.content;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.renmod.quantalink.Quantalink;

public class AllCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Quantalink.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = CREATIVE_TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("tab." + Quantalink.MOD_ID + ".main"))
            .icon(AllItems.DIMENSIONAL_NAVIGATOR::asStack)
            .displayItems((p, out) -> {
                out.accept(AllItems.STEEL_INGOT);
                out.accept(AllItems.STAINLESS_STEEL_INGOT);
                out.accept(AllItems.VOIDITE_INGOT);
                out.accept(AllItems.CUVOIDIUM_INGOT);
                out.accept(AllItems.AUVOIDITE_INGOT);
                out.accept(AllItems.DIMENSIONAL_NAVIGATOR);
                out.accept(AllBlocks.STEEL_BLOCK);
                out.accept(AllBlocks.STAINLESS_STEEL_BLOCK);
                out.accept(AllBlocks.PRLSCP);
                out.accept(AllBlocks.MAGNET_ASSEMBLER);
                out.accept(AllBlocks.VOIDITE_BLOCK);
                out.accept(AllBlocks.CUVOIDIUM_BLOCK);
                out.accept(AllBlocks.AUVOIDITE_BLOCK);
                out.accept(AllBlocks.COPPER_MAGNET);
                out.accept(AllBlocks.CUVOIDIUM_MAGNET);
                out.accept(AllBlocks.AUVOIDITE_MAGNET);
                out.accept(AllBlocks.AMETHYST_CORE);
                out.accept(AllBlocks.QUARTZ_CORE);
                out.accept(AllBlocks.HARMONIC_QUARTZ_CORE);
                out.accept(AllBlocks.VOIDSLAG);
                out.accept(AllBlocks.VOIDITE_ORE);
                out.accept(AllBlocks.LEAKING_VOIDSLAG);
                out.accept(AllBlocks.VOIDSLAG_COAL_ORE);
                out.accept(AllBlocks.VOIDSLAG_COPPER_ORE);
                out.accept(AllBlocks.VOIDSLAG_IRON_ORE);
                out.accept(AllBlocks.VOIDSLAG_GOLD_ORE);
                out.accept(AllBlocks.VOIDSLAG_DIAMOND_ORE);
                out.accept(AllBlocks.VOIDSLAG_LAPIS_ORE);
                out.accept(AllBlocks.VOIDSLAG_EMERALD_ORE);
                out.accept(AllBlocks.VOIDSLAG_REDSTONE_ORE);
                out.accept(AllBlocks.VOIDSLAG_QUARTZ_ORE);
                out.accept(AllBlocks.SHADESLATE);
                out.accept(AllBlocks.SHADESLATE_VOIDITE_ORE);
                out.accept(AllBlocks.LEAKING_SHADESLATE);
                out.accept(AllBlocks.SHADESLATE_COAL_ORE);
                out.accept(AllBlocks.SHADESLATE_COPPER_ORE);
                out.accept(AllBlocks.SHADESLATE_IRON_ORE);
                out.accept(AllBlocks.SHADESLATE_GOLD_ORE);
                out.accept(AllBlocks.SHADESLATE_DIAMOND_ORE);
                out.accept(AllBlocks.SHADESLATE_LAPIS_ORE);
                out.accept(AllBlocks.SHADESLATE_EMERALD_ORE);
                out.accept(AllBlocks.SHADESLATE_REDSTONE_ORE);
                out.accept(AllBlocks.SHADESLATE_QUARTZ_ORE);
            })
            .build());

    public static void register(IEventBus modEventBus) {
        CREATIVE_TABS.register(modEventBus);
    }
}
