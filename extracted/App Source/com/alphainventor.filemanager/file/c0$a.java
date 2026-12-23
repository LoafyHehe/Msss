// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        InputStream var2 = this.c.b();
        c0.o0(this.b);
        int var4 = var2.read(new byte[8192]);
        if (var4 >= 0) {
            // jump to target [offset 13]
        }
        var2.close();
        c0.o0(this.b);
        return;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        f var14 = this.b.write(new byte[8192], 0, var4);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 10]
        }
        var2.close();
        this.b.addSuppressed(var2);
        throw this.b;
        y5.p(this.b);
        return;
    }
}
