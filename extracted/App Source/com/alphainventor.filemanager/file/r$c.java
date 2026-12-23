// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.r$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.x6.o0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

class r$c {

    String a;
    Set b;
    o0 c;
    k d;
    File e;
    HashMap f;
    ArrayList g;
    boolean h;

    public r$c(o0 p0, String p1, File p2, boolean p3) {
        super();
        this.c = p0;
        k var3 = z.e(p0);
        this.d = var3;
        HashSet var5 = new HashSet();
        this.b = var5;
        this.a = p1;
        this.e = p2;
        this.h = p3;
        return;
    }

    public void a(j p0) {
        boolean var1 = this.g.add(p0);
        return;
    }

    public void b() {
        if (this.g == null || this.g == 0) {
            // jump to target [offset 8]
        }
        this.g.clear();
        this.g = 0;
        this.c();
        return;
    }

    public void c() {
        if (this.f == null || this.f == 0) {
            // jump to target [offset 8]
        }
        this.f.clear();
        this.f = 0;
        return;
    }

    public List d(String p0) {
        Object var1 = this.f.get(p0);
        return var1;
    }

    public void e() {
        HashMap var1 = new HashMap();
        this.f = var1;
        ArrayList var3 = new ArrayList();
        this.g = var3;
        return;
    }

    public boolean f() {
        if (this.f == null || this.f == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean g() {
        if (this.g == null || this.g == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void h(String p0, List p1) {
        Object var1 = this.f.put(p0, p1);
        return;
    }
}
