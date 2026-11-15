package net.renmod.quantalink.content;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.providers.loot.RegistrateBlockLootTables;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.neoforge.common.Tags;
import net.renmod.quantalink.Quantalink;

public class AllBlocks {
    private static final Registrate REGISTRATE = Quantalink.REGISTRATE;

    // Material Blocks

    public static final BlockEntry<Block> STEEL_BLOCK = REGISTRATE.block("steel_block", Block::new)
            .defaultLoot()
            .lang("Steel Block")
            .simpleItem()
            .initialProperties(() -> Blocks.IRON_BLOCK)
            .properties((p) -> p
                    .sound(SoundType.NETHERITE_BLOCK)
                    .requiresCorrectToolForDrops()
            )
            .register();

    public static final BlockEntry<Block> STAINLESS_STEEL_BLOCK = REGISTRATE.block("stainless_steel_block", Block::new)
            .defaultLoot()
            .lang("Stainless Steel Block")
            .simpleItem()
            .initialProperties(AllBlocks.STEEL_BLOCK::get)
            .register();

    public static final BlockEntry<Block> VOIDITE_BLOCK = REGISTRATE.block("voidite_block", Block::new)
            .defaultLoot()
            .lang("Voidite Block")
            .simpleItem()
            .initialProperties(() -> Blocks.COPPER_BLOCK)
            .properties((p) -> p
                    .strength(6.0F, 10.0F)
                    .requiresCorrectToolForDrops()
            )
            .register();

    public static final BlockEntry<Block> CUVOIDIUM_BLOCK = REGISTRATE.block("cuvoidium_block", Block::new)
            .defaultLoot()
            .lang("Cuvoidium Block")
            .simpleItem()
            .initialProperties(AllBlocks.VOIDITE_BLOCK::get)
            .register();

    public static final BlockEntry<Block> AUVOIDITE_BLOCK = REGISTRATE.block("auvoidite_block", Block::new)
            .defaultLoot()
            .lang("Auvoidite Block")
            .simpleItem()
            .initialProperties(AllBlocks.VOIDITE_BLOCK::get)
            .register();

    // Ores and Rocks

    public static final BlockEntry<Block> VOIDSLAG = REGISTRATE.block("voidslag", Block::new)
            .lang("Voidslag")
            .simpleItem()
            .initialProperties(() -> Blocks.STONE)
            .register();

    public static final BlockEntry<Block> LEAKING_VOIDSLAG = REGISTRATE.block("leaking_voidslag", Block::new)
            .lang("Leaking Voidslag")
            .simpleItem()
            .initialProperties(() -> Blocks.STONE)
            .register();

    public static final BlockEntry<Block> VOIDITE_ORE = REGISTRATE.block("voidite_ore", Block::new)
            .lang("Voidite Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_COAL_ORE = REGISTRATE.block("void_coal_ore", Block::new)
            .lang("Voidslag Coal Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_COPPER_ORE = REGISTRATE.block("void_copper_ore", Block::new)
            .lang("Voidslag Copper Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_IRON_ORE = REGISTRATE.block("void_iron_ore", Block::new)
            .lang("Voidslag Iron Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_GOLD_ORE = REGISTRATE.block("void_gold_ore", Block::new)
            .lang("Voidslag Gold Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_DIAMOND_ORE = REGISTRATE.block("void_diamond_ore", Block::new)
            .lang("Voidslag Diamond Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_LAPIS_ORE = REGISTRATE.block("void_lapis_ore", Block::new)
            .lang("Voidslag Lapis Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_REDSTONE_ORE = REGISTRATE.block("void_redstone_ore", Block::new)
            .lang("Voidslag Redstone Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_EMERALD_ORE = REGISTRATE.block("void_emerald_ore", Block::new)
            .lang("Voidslag Emerald Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> VOIDSLAG_QUARTZ_ORE = REGISTRATE.block("void_quartz_ore", Block::new)
            .lang("Voidslag Quartz Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE = REGISTRATE.block("shadeslate", Block::new)
            .lang("Shadeslate")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_VOIDITE_ORE = REGISTRATE.block("shadeslate_voidite_ore", Block::new)
            .lang("Shadeslate Voidite Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_COAL_ORE = REGISTRATE.block("shadeslate_coal_ore", Block::new)
            .lang("Shadeslate Coal Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_COPPER_ORE = REGISTRATE.block("shadeslate_copper_ore", Block::new)
            .lang("Shadeslate Copper Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_IRON_ORE = REGISTRATE.block("shadeslate_iron_ore", Block::new)
            .lang("Shadeslate Iron Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_GOLD_ORE = REGISTRATE.block("shadeslate_gold_ore", Block::new)
            .lang("Shadeslate Gold Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_DIAMOND_ORE = REGISTRATE.block("shadeslate_diamond_ore", Block::new)
            .lang("Shadeslate Diamond Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_LAPIS_ORE = REGISTRATE.block("shadeslate_lapis_ore", Block::new)
            .lang("Shadeslate Lapis Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_REDSTONE_ORE = REGISTRATE.block("shadeslate_redstone_ore", Block::new)
            .lang("Shadeslate Redstone Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_EMERALD_ORE = REGISTRATE.block("shadeslate_emerald_ore", Block::new)
            .lang("Shadeslate Emerald Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> SHADESLATE_QUARTZ_ORE = REGISTRATE.block("shadeslate_quartz_ore", Block::new)
            .lang("Shadeslate Quartz Ore")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    public static final BlockEntry<Block> LEAKING_SHADESLATE = REGISTRATE.block("leaking_shadeslate", Block::new)
            .lang("Leaking Shadeslate")
            .simpleItem()
            .initialProperties(() -> Blocks.DEEPSLATE)
            .register();

    // LSCP Blocks

    public static final BlockEntry<Block> PRLSCP = REGISTRATE.block("prlscp", Block::new)
            .defaultLoot()
            .lang("PrLSCP")
            .simpleItem()
            .initialProperties(AllBlocks.STAINLESS_STEEL_BLOCK::get)
            .register();

    // Quantonic Magnet Components

    public static final BlockEntry<Block> MAGNET_ASSEMBLER = REGISTRATE.block("magnet_assembler", Block::new)
            .defaultLoot()
            .lang("Magnet Assembler")
            .simpleItem()
            .initialProperties(() -> Blocks.IRON_BLOCK)
            .register();

    public static final BlockEntry<Block> COPPER_MAGNET = REGISTRATE.block("copper_magnet", Block::new)
            .defaultLoot()
            .lang("Copper Magnet")
            .simpleItem()
            .initialProperties(() -> Blocks.COPPER_BLOCK)
            .register();

    public static final BlockEntry<Block> AMETHYST_CORE = REGISTRATE.block("amethyst_core", Block::new)
            .defaultLoot()
            .lang("Amethyst Core")
            .simpleItem()
            .initialProperties(() -> Blocks.AMETHYST_BLOCK)
            .register();

    public static final BlockEntry<Block> QUARTZ_CORE = REGISTRATE.block("quartz_core", Block::new)
            .defaultLoot()
            .lang("Quartz Core")
            .simpleItem()
            .initialProperties(() -> Blocks.AMETHYST_BLOCK)
            .register();

    public static final BlockEntry<Block> CUVOIDIUM_MAGNET = REGISTRATE.block("cuvoidium_magnet", Block::new)
            .defaultLoot()
            .lang("Cuvoidium Magnet")
            .simpleItem()
            .initialProperties(AllBlocks.CUVOIDIUM_BLOCK::get)
            .register();

    public static final BlockEntry<Block> AUVOIDITE_MAGNET = REGISTRATE.block("auvoidite_magnet", Block::new)
            .defaultLoot()
            .lang("Auvoidite Magnet")
            .simpleItem()
            .initialProperties(AllBlocks.AUVOIDITE_BLOCK::get)
            .register();

    public static final BlockEntry<Block> HARMONIC_QUARTZ_CORE = REGISTRATE.block("haromonic_quartz_core", Block::new)
            .defaultLoot()
            .lang("Harmonic Quartz Core")
            .simpleItem()
            .properties(p -> p
                    .strength(10f, 10f)
                    .sound(SoundType.AMETHYST)
            )
            .register();

    public static void register() {}
}
