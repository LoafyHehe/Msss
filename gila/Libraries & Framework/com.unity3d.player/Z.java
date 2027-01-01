// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.Z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

public enum Z {

    public static Z a;
    public static Z b;
    public static Z c;
    public static Z d;
    public static Z e;
    public static Z f;
    public static Z g;
    public static Z h;
    public static Z i;

    static {
        Z var1 = new Z(0, "PAUSE");
        Z.a = var1;
        Z var2 = new Z(1, "RESUME");
        Z.b = var2;
        Z var3 = new Z(2, "QUIT");
        Z.c = var3;
        Z var4 = new Z(3, "SURFACE_LOST");
        Z.d = var4;
        Z var5 = new Z(4, "SURFACE_ACQUIRED");
        Z.e = var5;
        Z var6 = new Z(5, "FOCUS_LOST");
        Z.f = var6;
        Z var7 = new Z(6, "FOCUS_GAINED");
        Z.g = var7;
        Z var8 = new Z(7, "NEXT_FRAME");
        Z.h = var8;
        Z var9 = new Z(8, "ORIENTATION_ANGLE_CHANGE");
        Z.i = var9;
        return;
    }

    public Z(int p0, String p1) {
        super(p1, p0);
        return;
    }
}
