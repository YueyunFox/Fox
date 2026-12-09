package Fox.content.item;

import arc.graphics.Color;
import arc.util.Log;
import mindustry.type.Item;

public class Items {
    public static Item RawCopper,CopperIngot,RawIron,IronIngot,Quartz;
    public static void load(){
        //粗铜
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
        //铜锭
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
        //粗铁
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
        //铁锭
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
        //石英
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
        Log.info("物品加载完成");
    }
}
