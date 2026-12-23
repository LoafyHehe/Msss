// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.i;

class l$c implements i {

    final i a;
    final l b;

    public l$c(l p0, i p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public void a(long p0, long p1) {
        if (this.a != null) {
            if (r1 == 0) {
                this.a.a(p1, r9, p1, r9);
                return;
            }
            this.a.a(((p0 / 2L) + (p1 / 2L)), r7, p1, r9);
        }
        return;
    }
}
