// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.i0$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

public enum i0$c {

    public static i0$c X;
    public static i0$c Y;
    private static final i0$c[] Z;
    public static i0$c q;

    static {
        i0$c var1 = new i0$c("SMB1", 0);
        i0$c.q = var1;
        i0$c var2 = new i0$c("SMB1AND2", 1);
        i0$c.X = var2;
        i0$c var3 = new i0$c("SMB2AND3", 2);
        i0$c.Y = var3;
        i0$c[] var4 = i0$c.c();
        i0$c.Z = var4;
        return;
    }

    private i0$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static i0$c[] c() {
        new i0$c[3][0] = i0$c.q;
        new i0$c[3][1] = i0$c.X;
        new i0$c[3][2] = i0$c.Y;
        return new i0$c[3];
    }

    public static i0$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(i0$c.class, p0);
        return var1;
    }

    public static i0$c[] values() {
        Object var1 = i0$c.Z.clone();
        return var1;
    }
}
