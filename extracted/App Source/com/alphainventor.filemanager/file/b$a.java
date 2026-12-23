// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.l0;
import java.io.InputStream;

class b$a extends l0 {

    final b X;

    public b$a(b p0, InputStream p1) {
        this.X = p0;
        super(p1);
        return;
    }

    public void close() {
        Object var1 = b.o0(this.X);
        super.close();
        return;
        throw var2;
    }

    public int read() {
        Object var1 = b.o0(this.X);
        int var2 = super.read();
        return var2;
        throw var3;
    }

    public int read(byte[] p0) {
        Object var1 = b.o0(this.X);
        int var2 = super.read(p0);
        return var2;
        throw var3;
    }

    public int read(byte[] p0, int p1, int p2) {
        Object var1 = b.o0(this.X);
        int var2 = super.read(p0, p1, p2);
        return var2;
        throw var3;
    }

    public void reset() {
        Object var1 = b.o0(this.X);
        super.reset();
        return;
        throw var2;
        throw var3;
    }

    public long skip(long p0) {
        if (Long.compare(p0, 0L) <= 0) {
            return 0L;
        }
        long var1 = Math.min(2048L, p0);
        if (Long.compare(p0, 0L) > 0) {
            long var2 = Math.min(((long) ((int) var1)), p0);
            int var3 = this.read(new byte[((int) var1)], 0, ((int) var2));
            if (var3 >= 0) {
                if (var3 == 0) {
                    int var4 = this.read();
                    if (var4 >= 0) {
                        continue;
                        continue;
                    }
                }
            }
        }
        return (p0 - p0);
    }
}
