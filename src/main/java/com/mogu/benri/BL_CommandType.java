package com.mogu.benri;

import com.mogu.benri.processors.*;

public class BL_CommandType {
    enum CommandType {
        CALC(new Calc()),
        CODE(new Code()),
        JAVA(new Java());

        private final Processer processerClass;

        CommandType(Processer initClass) {
            this.processerClass = initClass;
        }

        public Processer get() {
            return processerClass;
        }
    }
}
