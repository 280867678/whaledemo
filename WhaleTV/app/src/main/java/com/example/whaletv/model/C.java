package com.example.whaletv.model;

import java.util.regex.Pattern;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;

public class C {
    public static final ScriptEngine RRR2 = new ScriptEngineManager().getEngineByName("rhino");
    public static final Pattern RRR1 = Pattern.compile("\\{\\{([\\w\\W]*?)\\}\\}");
    public static final Pattern RRR = Pattern.compile("(<js>[\\w\\W]*?</js>|@js:[\\w\\W]*$)", 2);
}
