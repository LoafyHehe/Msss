// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.s$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.c7.h;
import java.util.List;

class s$a implements h {

    final h X;
    final s Y;
    final List q;

    public s$a(s p0, List p1, h p2) {
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        super();
        return;
    }

    public void c0(List p0, boolean p1) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 32]
        }
        Object var6 = var1.next();
        String var7 = var6.v();
        boolean var8 = this.q.contains(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        ArrayList var15 = new ArrayList();
        boolean var16 = var15.add(var6);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 7]
        }
        this.X.c0(var15, p1);
        return;
    }

    public void k() {
        return;
    }

    public void s() {
        return;
    }
}
