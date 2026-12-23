// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.shizuku.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import java.io.File;
import java.io.FilenameFilter;

class b$b implements FilenameFilter {

    final boolean q;

    public b$b(boolean p0) {
        this.q = p0;
        super();
        return;
    }

    public boolean accept(File p0, String p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 23]
        }
        boolean var4 = p1.startsWith(".");
        if (this.q == null || this.q == 0) {
            // jump to target [offset 9]
        }
        boolean var8 = d0.o2(p1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 6]
        }
        return 0;
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }
}
