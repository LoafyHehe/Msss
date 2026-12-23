// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.q$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.io.File;
import java.io.FilenameFilter;

class q$a implements FilenameFilter {

    final q q;

    public q$a(q p0) {
        this.q = p0;
        super();
        return;
    }

    public boolean accept(File p0, String p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = p1.startsWith(".");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        p$a var9 = q.q1(this.q);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 51]
        }
        b var13 = l.d("LIBRARY LOAD NUM CHILDREN");
        StringBuilder var14 = new StringBuilder("location:");
        i var15 = this.q.G();
        StringBuilder var16 = var14.append(var15);
        StringBuilder var17 = var14.append(",path:");
        String var18 = this.q.v();
        StringBuilder var19 = var14.append(var18);
        String var20 = var14.toString();
        b var21 = var13.g(var20);
        var21.h();
        return 1;
        p$a var24 = q.q1(this.q);
        boolean var25 = var24.accept(1, var20);
        return var25;
    }
}
