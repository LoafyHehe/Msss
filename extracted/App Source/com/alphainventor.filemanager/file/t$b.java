// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.t$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

public enum t$b {

    public static t$b X;
    public static t$b Y;
    public static t$b Z;
    public static t$b n0;
    public static t$b o0;
    public static t$b p0;
    public static t$b q;
    public static t$b q0;
    private static final t$b[] r0;

    static {
        t$b var1 = new t$b("VISIBLE", 0);
        t$b.q = var1;
        t$b var2 = new t$b("HIDDEN_OS", 1);
        t$b.X = var2;
        t$b var3 = new t$b("HIDDEN_DOTHIDDEN", 2);
        t$b.Y = var3;
        t$b var4 = new t$b("HIDDEN_LIBRARY", 3);
        t$b.Z = var4;
        t$b var5 = new t$b("HIDDEN_NOMEDIA", 4);
        t$b.n0 = var5;
        t$b var6 = new t$b("HIDDEN_DATA", 5);
        t$b.o0 = var6;
        t$b var7 = new t$b("HIDDEN_HIDELIST", 6);
        t$b.p0 = var7;
        t$b var8 = new t$b("HIDDEN_PARENT", 7);
        t$b.q0 = var8;
        t$b[] var9 = t$b.c();
        t$b.r0 = var9;
        return;
    }

    private t$b(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static t$b[] c() {
        new t$b[8][0] = t$b.q;
        new t$b[8][1] = t$b.X;
        new t$b[8][2] = t$b.Y;
        new t$b[8][3] = t$b.Z;
        new t$b[8][4] = t$b.n0;
        new t$b[8][5] = t$b.o0;
        new t$b[8][6] = t$b.p0;
        new t$b[8][7] = t$b.q0;
        return new t$b[8];
    }

    public static t$b valueOf(String p0) {
        Enum var1 = Enum.valueOf(t$b.class, p0);
        return var1;
    }

    public static t$b[] values() {
        Object var1 = t$b.r0.clone();
        return var1;
    }
}
