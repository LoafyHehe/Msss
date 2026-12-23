// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.m0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.um.k;
import ax.x6.k0;
import java.io.InputStream;

class m0$a implements k {

    final k0 a;
    final long b;
    final m0 c;

    public m0$a(m0 p0, k0 p1, long p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public InputStream a(long p0) {
        InputStream var1 = this.a.c(p0, r3);
        return var1;
        y5.p(var2);
        return null;
    }

    public long length() {
        return this.b;
    }
}
