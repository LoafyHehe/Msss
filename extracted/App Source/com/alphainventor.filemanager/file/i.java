// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import ax.c7.h;
import ax.c7.i;
import ax.h7.a;
import ax.l6.i;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.o0;
import ax.x6.s1;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

public abstract class i implements c {

    private static boolean g = false;
    private Context a;
    private o0 b;
    private Set c;
    private Set d;
    private final Object e;
    private ReentrantLock f;

    public i() {
        super();
        HashSet var2 = new HashSet();
        Set var3 = DesugarCollections.synchronizedSet(var2);
        this.c = var3;
        HashSet var5 = new HashSet();
        Set var6 = DesugarCollections.synchronizedSet(var5);
        this.d = var6;
        Object var8 = new Object();
        this.e = var8;
        ReentrantLock var10 = new ReentrantLock();
        this.f = var10;
        return;
    }

    private InputStream S(String p0) {
        j var1 = this.A(p0);
        File var2 = var1.Q();
        boolean var3 = e0.L(var2, var1);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 12]
        }
        t var7 = t.b();
        var7.e(var2);
        boolean var9 = this.d.add(var7);
        InputStream var10 = this.H(var1, 0L, r3);
        long var11 = var1.i();
        i$b var12 = new i$b(this, var7);
        j0.f(var10, var2, var11, r4, var12);
        t var14 = t.b();
        var14.c(var2);
        t var16 = t.b();
        var16.a();
        boolean var18 = this.d.remove(var7);
        FileInputStream var19 = new FileInputStream(var2);
        return var19;
        boolean var21 = this.d.remove(var19);
        throw this.d;
        var19.printStackTrace();
        return 0;
    }

    public static String T(j p0) {
        String var1 = e0.d0(p0);
        return var1;
    }

    private Bitmap U(MediaDataSource p0) {
        Bitmap var1 = v.h(p0, 512);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
    }

    public static void a0(Context p0) {
        if (i.g == null || i.g == 0) {
            // jump to target [offset 3]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 11]
        }
        boolean var7 = v.h0(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        i.g = 1;
        return;
    }

    public static Set e(i p0) {
        return p0.d;
    }

    public static boolean k(Collection p0, j p1) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 24]
        }
        Object var6 = var1.next();
        String var7 = p1.v();
        String var8 = var6.v();
        boolean var9 = var7.equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset -24]
        }
        return 1;
        return 0;
    }

    public Bitmap V(MediaMetadataRetriever p0) {
        Bitmap var1 = v.i(p0, 512);
        return var1;
    }

    public Bitmap W(j p0, c p1) {
        String var1 = p0.v();
        boolean var2 = this.d.add(var1);
        i$a var3 = new i$a(this, var1, p1);
        MediaDataSource var4 = this.w(p0, var3);
        Bitmap var5 = this.U(var4);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 17]
        }
        boolean var9 = var3.isCancelled();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        a var13 = new a();
        throw var13;
        boolean var15 = this.d.remove(var1);
        return var13;
        boolean var17 = this.d.remove(var1);
        throw var13;
        boolean var19 = this.d.remove(var1);
        return 0;
    }

    public Bitmap X(String p0) {
        j var1 = this.A(p0);
        Bitmap var2 = this.W(var1, 0);
        return var2;
        return 0;
    }

    public boolean Y() {
        return 0;
    }

    public void Z(Context p0, o0 p1) {
        this.a = p0;
        this.b = p1;
        return;
    }

    public boolean b0() {
        return 0;
    }

    public boolean c0(j p0) {
        c0 var1 = p0.x();
        if (c0.n0 != var1) {
            // jump to target [offset 38]
        }
        String var5 = p0.r();
        boolean var6 = d0.V(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 27]
        }
        boolean var10 = "dng".equals(var5);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        String var15 = e0.d0(p0);
        Context var16 = this.p();
        File var17 = d.p(var16, var15);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        return 1;
        if (c0.Z != var16) {
            // jump to target [offset 9]
        }
        boolean var27 = t.q0();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public boolean d0(j p0) {
        return 1;
    }

    public List e0(j p0) {
        List var1 = this.D(p0, i$f.q);
        return var1;
    }

    public void f(String p0) {
        boolean var1 = this.d.remove(p0);
        return;
    }

    public boolean f0() {
        return 0;
    }

    public void g() {
        this.c.clear();
        return;
    }

    public void g0(c$a p0, boolean p1, Object p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return;
        i$c var5 = new i$c(this, p0, p1, p2);
        this.i0(var5);
        return;
    }

    public void h(c$a p0) {
        this.I(0, 0, p0);
        return;
    }

    public a h0(String p0, int p1) {
        b.g("Proxy file is not supported");
        t var2 = new t("Proxy file is not supported");
        throw var2;
    }

    public void i() {
        this.f.lock();
        return;
    }

    public void i0(Runnable p0) {
        v.b0(p0);
        return;
    }

    public void j() {
        this.f.unlock();
        return;
    }

    public boolean j0() {
        return 0;
    }

    public boolean k0() {
        return 0;
    }

    public boolean l(j p0) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        k0 var6 = j0.e(new byte[0]);
        String var7 = p0.m();
        this.K(p0, var6, var7, 0L, r7, 0, 0, 1, 0, 0);
        return 1;
        new byte[0].printStackTrace();
        return 0;
    }

    public boolean l0() {
        return 1;
    }

    public abstract void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5);

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        b.f();
        j var2 = new j("Not supported");
        throw var2;
    }

    public void n(j p0) {
        b var1 = l.d("FILL FILE SIZE");
        StringBuilder var2 = new StringBuilder("Loation:");
        i var3 = p0.G();
        String var4 = var3.A();
        StringBuilder var5 = var2.append(var4);
        String var6 = var2.toString();
        b var7 = var1.g(var6);
        var7.h();
        j var9 = new j("Not supported");
        throw var9;
    }

    public void o(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        Stack var1 = new Stack();
        Object var2 = var1.push(p0);
        boolean var3 = var1.isEmpty();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 140]
        }
        Object var7 = var1.pop();
        if (p5 == null || p5 == 0) {
            // jump to target [offset 10]
        }
        boolean var11 = p5.isCancelled();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        i var15 = var7.G();
        boolean var16 = i.z0(var15, var7);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 26]
        }
        b var20 = b.k();
        List var21 = var20.g(var7);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 20]
        }
        List var25 = this.e0(var7);
        b var26 = b.k();
        var26.m(var7, var25);
        List var28 = this.e0(var7);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        u var32 = u.c("Search");
        List var33 = u.g(var28, var32);
        boolean var34 = e0.U(var7);
        List var35 = e0.k(var33, p1, p2, var34);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 39]
        }
        List var39 = e0.k(var33, 0, p2, var34);
        Iterator var40 = var39.iterator();
        boolean var41 = var40.hasNext();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 24]
        }
        Object var45 = var40.next();
        boolean var46 = var45.isDirectory();
        if (var46 == null || var46 == 0) {
            // jump to target [offset -16]
        }
        boolean var50 = d0.n2(var7);
        if (var50 != null && var50 != 0) {
            // jump to target [offset -22]
        }
        Object var54 = var1.push(var45);
        boolean var55 = var1.isEmpty();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 8]
        }
        boolean var59 = var35.isEmpty();
        if (var59 == null || var59 == 0) {
            // jump to target [offset 4]
        }
        if (var55 == null || var55 == 0) {
            // jump to target [offset -132]
        }
        p4.c0(var35, var55);
        var55.printStackTrace();
        return;
    }

    public Context p() {
        return this.a;
    }

    public long q() {
        boolean var1 = this.b0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 23]
        }
        s1 var5 = this.z();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 17]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 9]
        }
        if (r2 < 0) {
            // jump to target [offset 3]
        }
        return var5.d;
        return -1L;
    }

    public String r() {
        String var1 = this.b.e();
        return var1;
    }

    public k0 s(j p0) {
        i$e var1 = new i$e(this, p0);
        return var1;
    }

    public int t() {
        int var1 = this.b.b();
        return var1;
    }

    public i u() {
        i var1 = this.b.d();
        return var1;
    }

    public o0 v() {
        return this.b;
    }

    public MediaDataSource w(j p0, c p1) {
        boolean var1 = t.w1();
        j1 var2 = new j1(this, p0, p1);
        return var2;
    }

    public InputStream x(String p0, String p1) {
        boolean var1 = this.a();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = this.c.contains(p1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var11 = h1.h(p1);
        c0 var12 = d0.i(var11);
        String var13 = h1.k(p1);
        if (var12 != c0.n0) {
            // jump to target [offset 41]
        }
        boolean var17 = d0.Z(var13);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 30]
        }
        Context var21 = this.p();
        float var22 = v.s(var21);
        InputStream var23 = this.S(p1);
        InputStream var24 = c.e(var23, var22);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 77]
        }
        InputStream var28 = b.n();
        InputStream var29 = this.S(p1);
        if (var29 != c0.Z) {
            // jump to target [offset 40]
        }
        boolean var33 = t.q0();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 32]
        }
        Bitmap var37 = this.X(p1);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 26]
        }
        ByteArrayOutputStream var41 = new ByteArrayOutputStream(32768);
        boolean var42 = var37.compress(Bitmap$CompressFormat.PNG, 0, var41);
        byte[] var43 = var41.toByteArray();
        ByteArrayInputStream var44 = new ByteArrayInputStream(var43);
        String var45 = x.g(var43, "");
        boolean var46 = d0.M(var45);
        if (var46 != null && var46 != 0) {
            // jump to target [offset -12]
        }
        boolean var50 = d0.b0(var45);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 3]
        }
        b.f();
        if (var50 != null && var50 != 0) {
            // jump to target [offset 7]
        }
        boolean var58 = this.c.add(p1);
        return var50;
        return 0;
    }

    public String y() {
        String var1 = this.b.e();
        return var1;
    }

    public s1 z() {
        return 0;
    }
}
