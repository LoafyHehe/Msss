// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.l$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.ts.i;
import ax.ts.l;

class l$a implements l {

    final l X;
    final String q;

    public l$a(l p0, String p1) {
        this.q = p1;
        this.X = p0;
        super();
        return;
    }

    public boolean b(i p0) {
        if (p0 == null) {
            return false;
        }
        String var1 = p0.b();
        String var2 = var1.trim();
        boolean var3 = var2.equals(this.q);
        return var3;
    }
}
