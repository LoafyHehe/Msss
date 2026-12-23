// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.m$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.af.b;
import ax.c7.i;
import java.io.InputStream;

class m$a implements ax.af.c {

    final ax.q7.c a;
    final InputStream b;
    final i c;
    final long d;
    final m e;

    public m$a(m p0, ax.q7.c p1, InputStream p2, i p3, long p4) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p0;
        super();
        return;
    }

    public void a(b p0) {
        if (p0 == null) {
        } else {
            if (this.a != null) {
                boolean var1 = this.a.isCancelled();
                if (var1) {
                    this.b.close();
                }
            }
            b$b var2 = p0.i();
            int var3 = var2.ordinal();
            if (m$b.a[var3] != 1) {
                if (m$b.a[var3] != 2) {
                } else {
                    if (this.c != null) {
                        long var4 = p0.h();
                        this.c.a(var4, r2, this.d, r4);
                        return;
                        if (this.c != null) {
                            long var5 = p0.h();
                            this.c.a(var5, r2, this.d, r4);
                        }
                    }
                }
            }
        }
        return;
    }
}
