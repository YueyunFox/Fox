package Fox;

import Fox.content.blocks.Ores;
import Fox.content.item.Items;
import arc.util.*;
import mindustry.Vars;
import mindustry.mod.*;


public class YueYunFox extends Mod{
    public static Mods.ModMeta meta;
    public void loadContent(){
        Mods.LoadedMod loaded = Vars.mods.getMod(YueYunFox.class);
        if(loaded == null){
            Log.warn("[Fox]找不到mod元数据");
            return;
        }
        meta = loaded.meta;
        Log.info("——["+meta.name+"]"+meta.displayName+"|"+meta.version+" 开始加载——");
        Items.load();
        Ores.load();
    }
}
