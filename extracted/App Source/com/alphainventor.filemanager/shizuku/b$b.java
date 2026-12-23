// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p1 != null) {
            boolean var1 = p1.startsWith(".");
            if (this.q) {
                boolean var2 = d0.o2(p1);
                if (!var2) { break; }
                return false;
            }
            if (var1) {
                return false;
            }
        }
        return true;
    }
}
