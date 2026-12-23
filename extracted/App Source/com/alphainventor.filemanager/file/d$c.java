// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.d$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.b8.b;
import ax.c7.i;
import ax.q7.c;
import java.io.InputStream;

class d$c implements b {

    final i a;
    final long b;
    final c c;
    final InputStream d;
    final d e;

    public d$c(d p0, i p1, long p2, c p3, InputStream p4) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p0;
        super();
        return;
    }

    public void a(long p0, long p1) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 7]
        }
        this.a.a(p0, r4, this.b, r1);
        if (this.c == null || this.c == 0) {
            // jump to target [offset 13]
        }
        boolean var8 = this.c.isCancelled();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 7]
        }
        this.d.close();
        return;
    }
}
