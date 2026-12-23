// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.j0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.u6.s;
import java.util.Comparator;

class j0$a implements Comparator {

    public j0$a() {
        super();
        return;
    }

    public int a(s p0, s p1) {
        long var1 = p0.h();
        long var2 = p1.h();
        int var3 = v.c(var1, r1, var2, p1);
        return var3;
    }

    public int compare(Object p0, Object p1) {
        int var1 = this.a(p0, p1);
        return var1;
    }
}
