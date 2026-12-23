// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

enum MainActivity$l0 {

    public static MainActivity$l0 X;
    public static MainActivity$l0 Y;
    public static MainActivity$l0 Z;
    public static MainActivity$l0 n0;
    public static MainActivity$l0 o0;
    public static MainActivity$l0 p0;
    public static MainActivity$l0 q;
    private static final MainActivity$l0[] q0;

    static {
        MainActivity$l0 var1 = new MainActivity$l0("NONE", 0);
        MainActivity$l0.q = var1;
        MainActivity$l0 var2 = new MainActivity$l0("LOADING", 1);
        MainActivity$l0.X = var2;
        MainActivity$l0 var3 = new MainActivity$l0("LOADING_SHOW_ADS_AFTER_LOAD", 2);
        MainActivity$l0.Y = var3;
        MainActivity$l0 var4 = new MainActivity$l0("LOADED", 3);
        MainActivity$l0.Z = var4;
        MainActivity$l0 var5 = new MainActivity$l0("CLOSED", 4);
        MainActivity$l0.n0 = var5;
        MainActivity$l0 var6 = new MainActivity$l0("FAILED_TO_LOAD_NO_FILL", 5);
        MainActivity$l0.o0 = var6;
        MainActivity$l0 var7 = new MainActivity$l0("FAILED_TO_LOAD_NETWORK", 6);
        MainActivity$l0.p0 = var7;
        MainActivity$l0[] var8 = MainActivity$l0.c();
        MainActivity$l0.q0 = var8;
        return;
    }

    private MainActivity$l0(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static MainActivity$l0[] c() {
        new MainActivity$l0[7][0] = MainActivity$l0.q;
        new MainActivity$l0[7][1] = MainActivity$l0.X;
        new MainActivity$l0[7][2] = MainActivity$l0.Y;
        new MainActivity$l0[7][3] = MainActivity$l0.Z;
        new MainActivity$l0[7][4] = MainActivity$l0.n0;
        new MainActivity$l0[7][5] = MainActivity$l0.o0;
        new MainActivity$l0[7][6] = MainActivity$l0.p0;
        return new MainActivity$l0[7];
    }

    public static MainActivity$l0 valueOf(String p0) {
        Enum var1 = Enum.valueOf(MainActivity$l0.class, p0);
        return var1;
    }

    public static MainActivity$l0[] values() {
        Object var1 = MainActivity$l0.q0.clone();
        return var1;
    }
}
