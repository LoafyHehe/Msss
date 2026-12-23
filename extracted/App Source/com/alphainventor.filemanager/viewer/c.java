// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import com.alphainventor.filemanager.file.j;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;

public class c {

    static c c;
    HashMap a;
    HashMap b;

    public c() {
        super();
        HashMap var2 = new HashMap();
        this.a = var2;
        HashMap var4 = new HashMap();
        this.b = var4;
        return;
    }

    public static c b() {
        if (c.c != null && c.c != 0) {
            // jump to target [offset 9]
        }
        c var4 = new c();
        c.c = var4;
        return var4;
    }

    public c$a a(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object var5 = this.a.remove(0);
        return var5;
    }

    public LinkedHashSet c(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object var5 = this.b.remove(0);
        return var5;
    }

    public void d(String p0, j p1, List p2, int p3) {
        c$a var1 = new c$a(p1, p2, p3);
        Object var2 = this.a.put(p0, var1);
        return;
    }

    public void e(String p0, LinkedHashSet p1) {
        Object var1 = this.b.put(p0, p1);
        return;
    }
}
