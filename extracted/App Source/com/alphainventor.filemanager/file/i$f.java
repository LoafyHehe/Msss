// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.i$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

public enum i$f {

    public static i$f X;
    private static final i$f[] Y;
    public static i$f q;

    static {
        i$f var1 = new i$f("NONE", 0);
        i$f.q = var1;
        i$f var2 = new i$f("USE_MEDIA_STORE", 1);
        i$f.X = var2;
        i$f[] var3 = i$f.c();
        i$f.Y = var3;
        return;
    }

    private i$f(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static i$f[] c() {
        new i$f[2][0] = i$f.q;
        new i$f[2][1] = i$f.X;
        return new i$f[2];
    }

    public static i$f valueOf(String p0) {
        Enum var1 = Enum.valueOf(i$f.class, p0);
        return var1;
    }

    public static i$f[] values() {
        Object var1 = i$f.Y.clone();
        return var1;
    }
}
