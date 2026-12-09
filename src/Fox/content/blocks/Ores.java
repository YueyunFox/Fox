package Fox.content.blocks;

import Fox.content.item.Items;
import arc.graphics.Color;
import arc.util.Log;
import mindustry.world.blocks.environment.OreBlock;

public class Ores {
    public static OreBlock oreRawCopper,oreRawIron,oreQuartz;

    public static void load() {
        //铜矿
        oreRawCopper = new OreBlock("ore_Raw_Copper", Items.RawCopper){{
            oreDefault = true;
            oreThreshold = 0.815f;
            oreScale = 23.5f;
        }};
        //铁矿
        oreRawIron = new OreBlock("ore_Raw_Iron", Items.RawIron){{
            oreDefault = true;
            oreThreshold = 0.825f;
            oreScale = 24.5f;
        }};
        //石英矿
        oreQuartz = new OreBlock("ore_Quartz", Items.Quartz){{
            oreDefault = true;
            oreThreshold = 0.905f;
            oreScale = 47f;
        }};
        Log.info("地板矿脉加载完成");
    }
}
