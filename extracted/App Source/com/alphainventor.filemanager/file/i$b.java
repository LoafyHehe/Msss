// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.i$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.c;

class i$b implements c {

    final String a;
    final i b;

    public i$b(i p0, String p1) {
        this.a = p1;
        this.b = p0;
        super();
        return;
    }

    public boolean isCancelled() {
        Set var1 = i.e(this.b);
        boolean var2 = var1.contains(this.a);
        return (var2 ^ var2);
    }
}
