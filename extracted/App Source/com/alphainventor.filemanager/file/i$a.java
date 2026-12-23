// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.i$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.q7.c;

class i$a implements c {

    final String a;
    final c b;
    final i c;

    public i$a(i p0, String p1, c p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        super();
        return;
    }

    public boolean isCancelled() {
        Set var1 = i.e(this.c);
        boolean var2 = var1.contains(this.a);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        if (this.b == null || this.b == 0) {
            // jump to target [offset 9]
        }
        boolean var9 = this.b.isCancelled();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }
}
