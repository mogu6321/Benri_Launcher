package com.mogu.benri.processors;

import java.util.List;

public interface Processer {
    void process(List<String> BL_Args, List<String> appArgs);
}
