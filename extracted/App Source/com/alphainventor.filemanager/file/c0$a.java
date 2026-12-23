// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.c0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.nl.l;
import ax.pr.f;
import ax.q7.c;
import ax.x6.k0;

class c0$a extends l {

    final c b;
    final k0 c;
    final long d;
    final c0 e;

    public c0$a(c0 p0, c p1, k0 p2, long p3) {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p0;
        super();
        return;
    }

    public long a() {
        return this.d;
    }

    public void b(f p0) {
        c0.o0(this.b);
        InputStream var1 = this.c.b();
        c0.o0(this.b);
        int var2 = var1.read(new byte[8192]);
        if (var2 < 0) {
            var1.close();
            c0.o0(this.b);
            return;
        } else {
            if (var2 == 0) {
                continue;
            }
            f var4 = p0.write(new byte[8192], 0, var2);
            continue;
            if (var1 != null) {
                var1.close();
                var5.addSuppressed(var6);
            }
            throw var5;
        }
        y5.p(var3);
        return;
    }
}
