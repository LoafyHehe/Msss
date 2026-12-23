// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        k var1 = z.e(p0);
        this.d = var1;
        HashSet var2 = new HashSet();
        this.b = var2;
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
        if (this.g != null) {
            this.g.clear();
            this.g = null;
        }
        this.c();
        return;
    }

    public void c() {
        if (this.f != null) {
            this.f.clear();
            this.f = null;
        }
        return;
    }

    public List d(String p0) {
        Object var1 = this.f.get(p0);
        return var1;
    }

    public void e() {
        HashMap var1 = new HashMap();
        this.f = var1;
        ArrayList var2 = new ArrayList();
        this.g = var2;
        return;
    }

    public boolean f() {
        if (this.f != null) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    public void h(String p0, List p1) {
        Object var1 = this.f.put(p0, p1);
        return;
    }
}
