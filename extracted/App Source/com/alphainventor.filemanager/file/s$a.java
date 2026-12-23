// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var2) {
            Object var3 = var1.next();
            String var4 = var3.v();
            boolean var5 = this.q.contains(var4);
            if (var5) {
                continue;
            }
            if (0 == 0) {
                ArrayList var6 = new ArrayList();
            }
            boolean var7 = var6.add(var3);
            continue;
        }
        if (0 != 0) {
            this.X.c0(null, p1);
        }
        return;
    }

    public void k() {
        return;
    }

    public void s() {
        return;
    }
}
