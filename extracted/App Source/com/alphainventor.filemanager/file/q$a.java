// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (p1 != null) {
            boolean var1 = p1.startsWith(".");
            if (var1) {
                return false;
            }
        }
        p$a var2 = q.q1(this.q);
        if (var2 == null) {
            b var3 = l.d("LIBRARY LOAD NUM CHILDREN");
            StringBuilder var4 = new StringBuilder("location:");
            i var5 = this.q.G();
            var4.append(var5);
            var4.append(",path:");
            String var6 = this.q.v();
            var4.append(var6);
            String var7 = var4.toString();
            b var8 = var3.g(var7);
            var8.h();
            return true;
        }
        p$a var9 = q.q1(this.q);
        boolean var10 = var9.accept(p0, p1);
        return var10;
    }
}
