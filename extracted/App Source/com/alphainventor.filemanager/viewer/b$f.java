// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.b$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

enum b$f {

    public static b$f X;
    public static b$f Y;
    private static final b$f[] Z;
    public static b$f q;

    static {
        b$f var1 = new b$f("BUILT_IN", 0);
        b$f.q = var1;
        b$f var2 = new b$f("GENERAL", 1);
        b$f.X = var2;
        b$f var3 = new b$f("IN_IMAGE_VIEWER", 2);
        b$f.Y = var3;
        b$f[] var4 = b$f.c();
        b$f.Z = var4;
        return;
    }

    private b$f(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static b$f[] c() {
        new b$f[3][0] = b$f.q;
        new b$f[3][1] = b$f.X;
        new b$f[3][2] = b$f.Y;
        return new b$f[3];
    }

    public static b$f valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$f.class, p0);
        return var1;
    }

    public static b$f[] values() {
        Object var1 = b$f.Z.clone();
        return var1;
    }
}
