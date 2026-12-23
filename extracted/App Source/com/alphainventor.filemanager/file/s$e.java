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
        this.X = (p1 - p2);
        return;
    }

    public int read() {
        int var1 = super.read();
        if (var1 != -1) {
            this.X = (this.X - 1L);
        }
        return var1;
    }

    public int read(byte[] p0) {
        int var1 = this.read(p0, 0, p0.length);
        return var1;
    }

    public int read(byte[] p0, int p1, int p2) {
        int var1 = super.read(p0, p1, p2);
        String var3 = var2.getMessage();
        if (var3 != null) {
            boolean var4 = var3.contains("ENOENT");
            if (var4) {
                int var5 = this.available();
                if (var5 > 0) {
                    int var6 = this.available();
                    int var7 = super.read(var1, p1, var6);
                    if (var1 != -1) {
                        this.X = (this.X - ((long) var1));
                    }
                    return var1;
                }
                if (var5 == 0) {
                    if (Long.compare(this.X, 0L) == 0) {
                        return -1;
                    }
                    throw var2;
                }
                String var8 = "io utils error :".concat(var3);
                b.e(var8);
                throw var2;
            }
        }
        StringBuilder var9 = new StringBuilder("io utils error :");
        var9.append(var3);
        String var10 = var9.toString();
        b.e(var10);
        throw var2;
    }
}
