// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.p$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.c0;
import java.io.File;
import java.io.FilenameFilter;

class p$a implements FilenameFilter {

    c0 q;

    public p$a(c0 p0) {
        super();
        this.q = p0;
        return;
    }

    public boolean accept(File p0, String p1) {
        boolean var1 = this.b(p1);
        return var1;
    }

    public boolean b(String p0) {
        boolean var1 = h1.B(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = h1.j(0);
        boolean var7 = d0.B(var6, this.q);
        return var7;
    }
}
