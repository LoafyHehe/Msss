// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.m0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.i;
import ax.q7.c;
import ax.um.d;

class m0$b implements d {

    final i a;
    final c b;
    final m0 c;

    public m0$b(m0 p0, i p1, c p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public boolean a() {
        if (this.b != null) {
            boolean var1 = this.b.isCancelled();
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public void b(long p0, long p1) {
        if (this.a != null) {
            this.a.a(p0, r3, p1, r5);
        }
        return;
    }
}
