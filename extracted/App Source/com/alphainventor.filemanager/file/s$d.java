// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.s$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.o;
import java.util.ArrayList;

class s$d extends o {

    private ArrayList h;
    private long i;
    private long j;
    final s k;

    public s$d(s p0, ArrayList p1, long p2) {
        this.k = p0;
        super(o$e.Z);
        long var1 = System.currentTimeMillis();
        this.i = var1;
        this.j = p2;
        this.h = p1;
        return;
    }

    public Object g(Object[] p0) {
        Long var1 = this.w(p0);
        return var1;
    }

    public Long w(Long[] p0) {
        if (p0 > 0) {
            long var1 = System.currentTimeMillis();
            if (p0 < 0) {
                Thread.sleep((this.j - (var1 - this.i)), r3);
            }
        }
        s.p0(this.k, this.h, 0, null);
        return null;
    }
}
