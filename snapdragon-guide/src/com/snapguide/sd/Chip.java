package com.snapguide.sd;

public class Chip {
    public final String name;
    public final int tier;
    public final int year;
    public final String process;
    public final String cpu;
    public final String gpu;
    public final String[] phones;

    public Chip(String name, int tier, int year, String process, String cpu, String gpu, String[] phones) {
        this.name = name;
        this.tier = tier;
        this.year = year;
        this.process = process;
        this.cpu = cpu;
        this.gpu = gpu;
        this.phones = phones;
    }

    public static String tierLabel(int tier) {
        if (tier == 8) return "Flagship";
        if (tier == 7) return "Upper mid-range";
        return "Mid-range";
    }
}
