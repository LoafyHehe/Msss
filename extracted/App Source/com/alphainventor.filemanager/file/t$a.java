// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.t$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.io.File;
import java.io.FilenameFilter;

class t$a implements FilenameFilter {

    final t X;
    final boolean q;

    public t$a(t p0, boolean p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public boolean accept(File p0, String p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 30]
        }
        boolean var4 = p1.startsWith(".");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        boolean var8 = t.c0(this.X, 1);
        if (this.q == null || this.q == 0) {
            // jump to target [offset 9]
        }
        boolean var12 = d0.o2(p1);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 6]
        }
        return 0;
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }
}
