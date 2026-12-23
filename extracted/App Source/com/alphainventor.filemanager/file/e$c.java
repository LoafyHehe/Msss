// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.e$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

public enum e$c {

    public static e$c X;
    private static final e$c[] Y;
    public static e$c q;

    static {
        e$c var1 = new e$c("DELETE", 0);
        e$c.q = var1;
        e$c var2 = new e$c("PROPERTIES", 1);
        e$c.X = var2;
        e$c[] var3 = e$c.c();
        e$c.Y = var3;
        return;
    }

    private e$c(String p0, int p1) {
        super(p0, p1);
        return;
    }

    private static e$c[] c() {
        new e$c[2][0] = e$c.q;
        new e$c[2][1] = e$c.X;
        return new e$c[2];
    }

    public static e$c valueOf(String p0) {
        Enum var1 = Enum.valueOf(e$c.class, p0);
        return var1;
    }

    public static e$c[] values() {
        Object var1 = e$c.Y.clone();
        return var1;
    }
}
