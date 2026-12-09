package Fox.Content.item;

import arc.graphics.Color;
import arc.util.Log;
import mindustry.type.Item;

public class Items {
    public static Item RawCopper,CopperIngot,RawIron,IronIngot,Quartz;
    public static void Load(){
        RawCopper = new Item("raw_copper", Color.valueOf("000000")){{
            //爆炸性
            explosiveness = 0;
            //可燃性
            flammability = 0;
            //放射性
            radioactivity = 0;
            //放电性
            charge = 0;
            //硬度
            hardness = 4;
        }};
        CopperIngot = new Item("copper_ingot", Color.valueOf("000000")){{
            explosiveness = 0;
            //可燃性
            flammability = 0;
            //放射性
            radioactivity = 0;
            //放电性
            charge = 0;
            //硬度
            hardness = 0;
        }};
        RawIron = new Item("raw_iron", Color.valueOf("000000")){{
            //爆炸性
            explosiveness = 0;
            //可燃性
            flammability = 0;
            //放射性
            radioactivity = 0;
            //放电性
            charge = 0;
            //硬度
            hardness = 5;
        }};
        IronIngot = new Item("iron_ingot", Color.valueOf("000000")){{
            //爆炸性
            explosiveness = 0;
            //可燃性
            flammability = 0;
            //放射性
            radioactivity = 0;
            //放电性
            charge = 0;
            //硬度
            hardness = 0;
        }};
        Quartz = new Item("quartz", Color.valueOf("000000")){{
            //爆炸性
            explosiveness = 0;
            //可燃性
            flammability = 0;
            //放射性
            radioactivity = 0;
            //放电性
            charge = 5;
            //硬度
            hardness = 5;
        }};
        Log.info("加载物品完成");
    }
}
