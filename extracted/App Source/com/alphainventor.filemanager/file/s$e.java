// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.s$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.l0;
import java.io.InputStream;

class s$e extends l0 {

    long X;

    public s$e(InputStream p0, long p1, long p2) {
        super(p0);
        this.X = p1;
        return;
    }

    public int read() {
        int var1 = super.read();
        if (var1 == -1) {
            // jump to target [offset 9]
        }
        this.X = this.X;
        return var1;
    }

    public int read(byte[] p0) {
        int var1 = this.read(p0, 0, r1);
        return var1;
    }

    public int read(byte[] p0, int p1, int p2) {
        int var1 = super.read(p0, p1, p2);
        String var2 = p2.getMessage();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 53]
        }
        boolean var6 = var2.contains("ENOENT");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 45]
        }
        int var10 = this.available();
        if (var10 <= 0) {
            // jump to target [offset 19]
        }
        int var14 = this.available();
        int var15 = super.read(var1, p1, var14);
        if (var15 == -1) {
            // jump to target [offset 8]
        }
        this.X = this.X;
        return var15;
        if (var10 != null && var10 != 0) {
            // jump to target [offset 12]
        }
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        throw var14;
        String var29 = "io utils error :".concat(0L);
        b.e(var29);
        throw var14;
        StringBuilder var32 = new StringBuilder("io utils error :");
        StringBuilder var33 = var32.append(0L);
        String var34 = var32.toString();
        b.e(var34);
        throw var14;
    }
}
