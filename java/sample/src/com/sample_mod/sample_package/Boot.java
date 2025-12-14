package com.sample_mod.sample_package;

import org.innercore.icstd.event.Events;
import org.innercore.icstd.region.BlockSource;
import org.innercore.icstd.region.BlockState;

import java.util.HashMap;

public class Boot {
    public static void boot(HashMap<String, String> sources) {
        Events.onScriptEvent("tick", (eventController, objects) -> {
            BlockSource.getDefaultForDimension(0).setBlock(0, 64, 0, new BlockState(1, 0));
        });
    }
}
