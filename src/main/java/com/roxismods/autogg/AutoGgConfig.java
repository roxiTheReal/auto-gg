package com.roxismods.autogg;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import java.util.ArrayList;
import java.util.List;

@Config(name = "autogg")
public class AutoGgConfig implements ConfigData {
    public List<String> ggMessages = new ArrayList<>();
    public List<String> glMessages = new ArrayList<>();
    public List<String> sillyMessages = new ArrayList<>();

    public String suffix = " - auto gg/gl/:3";
    public boolean uppercase = false;
}
