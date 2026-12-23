// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.r$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.util.Comparator;

class r$a implements Comparator {

    final r q;

    public r$a(r p0) {
        this.q = p0;
        super();
        return;
    }

    public int a(j p0, j p1) {
        String var1 = p1.v();
        String var2 = p0.v();
        int var3 = var1.compareTo(var2);
        return var3;
    }

    public int compare(Object p0, Object p1) {
        int var1 = this.a(p0, p1);
        return var1;
    }
}
