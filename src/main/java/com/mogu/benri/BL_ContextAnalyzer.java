package com.mogu.benri;

import com.mogu.benri.exceptions.NoExistCommandType;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BL_ContextAnalyzer {
    public static void Analyze(String input) {

        String commandType;
        List<String> BL_Args = new ArrayList<>();
        List<String> appArgs = new ArrayList<>();
        Enum<BL_CommandType.CommandType> commandTypeClass;

        Pattern PATTERN1 = Pattern.compile("-[A-Za-z0-9()]+");//-Aa1()
        Pattern PATTERN2 = Pattern.compile("-\\[[^\\]]*\\]");//-[]

        commandType = input.trim().split("\\h")[0];//先頭

        String processedInput = input.trim().replaceAll(String.valueOf(PATTERN2), "");//aa -a -b -[-a1 -b2] -[-c3 -d4] -> aa -a -b
        Matcher matcher1 = PATTERN1.matcher(processedInput);
        while (matcher1.find()) {
            BL_Args.add(matcher1.group());//aa -a -b -> -a -b
        }

        Matcher matcher2 = PATTERN2.matcher(input.trim());
        while (matcher2.find()) {
            Matcher matcher3 = PATTERN1.matcher(matcher2.group());//aa -a -b -[-a1 -b2] -[-c3 -d4] -> -[-a1 -b2] -[-c3 -d4]
            while (matcher3.find()) {
                appArgs.add(matcher3.group());//-[-a1 -b2] -> -a1, -b2  &&  -[-c3 -d4] -> -c3, -c4
            }
        }

        try {
            commandTypeClass = Enum.valueOf(BL_CommandType.CommandType.class, commandType.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new NoExistCommandType();
        }

        BL_CommandType.CommandType.values()[commandTypeClass.ordinal()].get().process(BL_Args, appArgs);

    }
}
