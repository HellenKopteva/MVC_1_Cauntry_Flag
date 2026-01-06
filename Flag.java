package com.example.demo.model;

import java.awt.*;
import java.util.List;

public class Flag {
    private int stringNumber;
    private FlagString[] strings;

    public Flag(int stringNumber) {
        this.stringNumber = stringNumber;
        this.strings = new FlagString[stringNumber];
    }

    public FlagString[] getStrings() {
        return strings;
    }

    public void setStrings(FlagString[] strings) {
        this.strings = strings;
    }

    public int getStringNumber() {
        return stringNumber;
    }

    public void setStringNumber(int stringNumber) {
        this.stringNumber = stringNumber;
    }

}
