// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p1 != null) {
            boolean var1 = p1.startsWith(".");
            if (var1) {
                boolean var2 = t.c0(this.X, true);
            }
            if (this.q) {
                boolean var3 = d0.o2(p1);
                if (!var3) { break; }
                return false;
            }
            if (var1) {
                return false;
            }
        }
        return true;
    }
}
