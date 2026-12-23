// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.shizuku.ShizukuUserService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import ax.l7.a;
import java.util.List;

public class ShizukuUserService extends a$a {

    public ShizukuUserService() {
        super();
        return;
    }

    public ShizukuUserService(Context p0) {
        super();
        return;
    }

    public a A(String p0) {
        a var1 = b.f(p0);
        return var1;
    }

    public a B0(String p0) {
        a var1 = b.h(p0);
        return var1;
    }

    public boolean I0(String p0, String p1) {
        boolean var1 = b.o(p0, p1);
        return var1;
    }

    public List M0(String p0) {
        List var1 = b.m(p0);
        return var1;
    }

    public boolean c0(String p0, long p1) {
        boolean var1 = b.p(p0, p1, r3);
        return var1;
    }

    public boolean delete(String p0) {
        boolean var1 = b.d(p0);
        return var1;
    }

    public void destroy() {
        int var1 = Log.i("ShizukuUserService", "destroy");
        System.exit(0);
        return;
    }

    public boolean g1(String p0) {
        boolean var1 = b.b(p0);
        return var1;
    }

    public ParcelFileDescriptor p1(String p0, boolean p1) {
        ParcelFileDescriptor var1 = b.k(p0, p1);
        return var1;
    }

    public ParcelFileDescriptor q0(String p0) {
        ParcelFileDescriptor var1 = b.l(p0);
        return var1;
    }

    public int r1(String p0, boolean p1) {
        int var1 = b.j(p0, p1);
        return var1;
    }

    public ParcelFileDescriptor t0(String p0) {
        ParcelFileDescriptor var1 = b.i(p0);
        return var1;
    }

    public List u0(String p0, long p1) {
        ArrayList var1 = p.h(p0, p1, r3);
        return var1;
        return null;
    }

    public boolean y1(String p0) {
        boolean var1 = b.n(p0);
        return var1;
    }
}
