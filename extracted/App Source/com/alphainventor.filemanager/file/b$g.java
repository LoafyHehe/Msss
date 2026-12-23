// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.b$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

public enum b$g {

    public static b$g X;
    public static b$g Y;
    private static final b$g[] Z;
    public static b$g q;

    static {
        b$g var1 = new b$g("NORMAL", 0);
        b$g.q = var1;
        b$g var2 = new b$g("SPLIT", 1);
        b$g.X = var2;
        b$g var3 = new b$g("MULTI_VOLUME", 2);
        b$g.Y = var3;
        b$g[] var4 = b$g.c();
        b$g.Z = var4;
        return;
    }

    private b$g(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static b$g[] c() {
        new b$g[3][0] = b$g.q;
        new b$g[3][1] = b$g.X;
        new b$g[3][2] = b$g.Y;
        return new b$g[3];
    }

    public static b$g valueOf(String p0) {
        Enum var1 = Enum.valueOf(b$g.class, p0);
        return var1;
    }

    public static b$g[] values() {
        Object var1 = b$g.Z.clone();
        return var1;
    }
}
