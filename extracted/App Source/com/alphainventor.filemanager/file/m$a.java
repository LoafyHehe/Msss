// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.m$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.af.b;
import ax.af.c;
import ax.c7.i;
import ax.q7.c;
import java.io.InputStream;

class m$a implements c {

    final c a;
    final InputStream b;
    final i c;
    final long d;
    final m e;

    public m$a(m p0, c p1, InputStream p2, i p3, long p4) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p0;
        super();
        return;
    }

    public void a(b p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        if (this.a == null || this.a == 0) {
            // jump to target [offset 13]
        }
        boolean var7 = this.a.isCancelled();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        this.b.close();
        b$b var12 = p0.i();
        int var13 = var12.ordinal();
        if (m$b.a[var13] == 1) {
            // jump to target [offset 20]
        }
        if (m$b.a[var13] == 2) {
            // jump to target [offset 3]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 25]
        }
        long var23 = p0.h();
        this.c.a(var23, r2, this.d, r4);
        return;
        if (this.c == null || this.c == 0) {
            // jump to target [offset 11]
        }
        long var29 = p0.h();
        this.c.a(var29, r2, this.d, r4);
        return;
    }
}
