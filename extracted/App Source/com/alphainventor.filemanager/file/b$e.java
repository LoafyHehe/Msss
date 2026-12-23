// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.b$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

public enum b$e {

    public static b$e X;
    public static b$e Y;
    private static final b$e[] Z;
    public static b$e q;

    static {
        b$e var1 = new b$e("SUCCESS", 0);
        b$e.q = var1;
        b$e var2 = new b$e("WRONG_PASSWORD", 1);
        b$e.X = var2;
        b$e var3 = new b$e("ERROR", 2);
        b$e.Y = var3;
        b$e[] var4 = b$e.c();
        b$e.Z = var4;
        return;
    }

    private b$e(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static b$e[] c() {
        new b$e[3][0] = b$e.q;
        new b$e[3][1] = b$e.X;
        new b$e[3][2] = b$e.Y;
        return new b$e[3];
    }

    public static b$e valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$e.class, p0);
        return var1;
    }

    public static b$e[] values() {
        Object var1 = b$e.Z.clone();
        return var1;
    }
}
