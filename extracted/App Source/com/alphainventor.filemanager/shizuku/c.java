// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.shizuku.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.ParcelFileDescriptor;
import androidx.fragment.app.Fragment;
import ax.s6.o;
import ax.x6.o0;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.s;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

public class c {

    private static c m;
    private a a;
    private Context b;
    private Boolean c;
    private boolean d;
    private int e;
    private boolean f;
    private l$a g;
    private final g$f h;
    private final g$d i;
    private final g$c j;
    private final g$e k;
    private final ServiceConnection l;

    private c(Context p0) {
        super();
        this.d = 0;
        this.e = 0;
        this.f = 0;
        String var5 = ShizukuUserService.class.getName();
        ComponentName var6 = new ComponentName("com.cxinventor.file.explorer", var5);
        g$f var7 = new g$f(var6);
        g$f var8 = var7.c(0);
        g$f var9 = var8.g("service");
        g$f var10 = var9.d(0);
        g$f var11 = var10.h(2831);
        this.h = var11;
        b var13 = new b(this);
        this.i = var13;
        Object var15 = new Object();
        this.j = var15;
        c$b var17 = new c$b(this);
        this.k = var17;
        c$c var19 = new c$c(this);
        this.l = var19;
        this.b = p0;
        b var22 = b.h();
        c$a var23 = new c$a(this);
        var22.e(var23);
        return;
    }

    private boolean D() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void E() {
        boolean var1 = g.D();
        if (this.e <= 0) {
            // jump to target [offset 11]
        }
        boolean var5 = this.D();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 5]
        }
        this.k();
        return;
    }

    private static void F() {
        return;
    }

    private void L(a p0) {
        this.a = p0;
        return;
    }

    private void M() {
        int var1 = g.C();
        if (var1 >= 10) {
            // jump to target [offset 3]
        }
        return;
        g.W(this.h, this.l, 1);
        return;
        this.h.printStackTrace();
        String var9 = this.h.toString();
        return;
    }

    public static void a(c p0) {
        p0.E();
        return;
    }

    public static void b() {
        c.F();
        return;
    }

    public static Boolean c(c p0, Boolean p1) {
        p0.c = p1;
        return p1;
    }

    public static void d(c p0) {
        p0.k();
        return;
    }

    public static l$a e(c p0) {
        return p0.g;
    }

    public static l$a f(c p0, l$a p1) {
        p0.g = p1;
        return p1;
    }

    public static boolean g(c p0, boolean p1) {
        p0.f = p1;
        return p1;
    }

    public static void h(c p0, a p1) {
        p0.L(p1);
        return;
    }

    public static void i(c p0) {
        p0.n();
        return;
    }

    private void k() {
        int var1 = g.y();
        int var2 = g.C();
        if (var2 >= 10) {
            // jump to target [offset 3]
        }
        return;
        g.x(this.h, this.l);
        return;
        this.h.printStackTrace();
        return;
    }

    private void n() {
        this.a = 0;
        return;
    }

    public static c t() {
        if (c.m != null && c.m != 0) {
            // jump to target [offset 12]
        }
        Exception var4 = new Exception("Shizuku not initialized");
        d.c(var4);
        return c.m;
    }

    public static void z(Context p0) {
        if (c.m != null && c.m != 0) {
            // jump to target [offset 9]
        }
        c var4 = new c(p0);
        c.m = var4;
        return;
    }

    public boolean A() {
        return this.f;
    }

    public boolean B() {
        int var1 = g.B();
        if (var1 == -1) {
            // jump to target [offset 3]
        }
        return 1;
    }

    public boolean C() {
        boolean var1 = t.I1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        if (this.c != null && this.c != 0) {
            // jump to target [offset 16]
        }
        boolean var9 = v.M(this.b, "moe.shizuku.privileged.api");
        Boolean var10 = Boolean.valueOf(var9);
        this.c = var10;
        boolean var12 = var10.booleanValue();
        return var12;
    }

    public List G(s p0, o0 p1, String p2) {
        List var1 = this.a.M0(p2);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        ArrayList var6 = new ArrayList();
        Iterator var7 = var1.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 19]
        }
        Object var12 = var7.next();
        t var13 = new t(p0, p1, var12);
        boolean var14 = var6.add(var13);
        return var6;
        p0.printStackTrace();
        return 0;
    }

    public void H(Fragment p0) {
        Context var1 = p0.a();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        Context var5 = p0.a();
        PackageManager var6 = var5.getPackageManager();
        Intent var7 = var6.getLaunchIntentForPackage("moe.shizuku.privileged.api");
        if (var7 == null || var7 == 0) {
            // jump to target [offset 21]
        }
        w.s0(p0, var7);
        return;
        p0.printStackTrace();
        p0.printStackTrace();
        return;
    }

    public void I() {
        this.e = this.e;
        if (this.e > 0) {
            // jump to target [offset 20]
        }
        boolean var5 = g.N(this.i);
        boolean var6 = g.M(this.j);
        boolean var7 = g.O(this.k);
        this.M();
        return;
    }

    public boolean J(String p0, String p1) {
        boolean var1 = this.a.I0(p0, p1);
        return var1;
        return 0;
    }

    public boolean K(String p0, long p1) {
        boolean var1 = this.a.c0(p0, p1, r4);
        return var1;
        return 0;
    }

    public void j() {
        if (this.e != null && this.e != 0) {
            // jump to target [offset 20]
        }
        g.r(this.i);
        g.o(this.j);
        g.t(this.k);
        this.k();
        this.e = this.e;
        return;
    }

    public boolean l() {
        boolean var1 = this.C();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = this.B();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var11 = this.D();
        return var11;
    }

    public boolean m(l$a p0) {
        this.f = 0;
        boolean var2 = this.B();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var7 = g.D();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var12 = g.y();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var17 = g.V();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        this.g = p0;
        g.P(65001);
        this.f = 1;
        return 0;
    }

    public boolean o(String p0) {
        boolean var1 = this.a.y1(p0);
        return var1;
        return 0;
    }

    public boolean p(String p0) {
        boolean var1 = this.a.g1(p0);
        return var1;
        return 0;
    }

    public boolean q(String p0) {
        boolean var1 = this.a.delete(p0);
        return var1;
        return 0;
    }

    public j r(s p0, o0 p1, String p2) {
        a var1 = this.a.A(p2);
        t var2 = new t(p0, p1, var1);
        return var2;
        return 0;
    }

    public InputStream s(String p0, long p1) {
        ParcelFileDescriptor var1 = this.a.t0(p0);
        ParcelFileDescriptor$AutoCloseInputStream var2 = new ParcelFileDescriptor$AutoCloseInputStream(var1);
        if (var1 <= 0) {
            // jump to target [offset 25]
        }
        long var6 = var2.skip(p1, r7);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        IOException var10 = new IOException("AutoCloseInputStream skip failed");
        throw var10;
        return var2;
        y5.p(var10);
        return 0;
        throw var10;
        b$c var16 = b.e(var10);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 20]
        }
        if (var16.a == b.d) {
            // jump to target [offset 6]
        }
        e.g(var16.b);
        return 0;
        FileNotFoundException var25 = new FileNotFoundException(var16.b);
        throw var25;
        y5.p(var25);
        return 0;
    }

    public int u(String p0, boolean p1) {
        int var1 = this.a.r1(p0, p1);
        return var1;
        return -2;
    }

    public OutputStream v(String p0, boolean p1) {
        ParcelFileDescriptor var1 = this.a.p1(p0, p1);
        ParcelFileDescriptor$AutoCloseOutputStream var2 = new ParcelFileDescriptor$AutoCloseOutputStream(var1);
        return var2;
        y5.p(var1);
        return 0;
        b$c var6 = b.e(var1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 8]
        }
        e.g(var6.b);
        return 0;
        y5.p(var6.b);
        return 0;
    }

    public ParcelFileDescriptor w(String p0) {
        ParcelFileDescriptor var1 = this.a.t0(p0);
        return var1;
        y5.p(var1);
        return 0;
        b$c var5 = b.e(var1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 20]
        }
        if (var5.a == b.d) {
            // jump to target [offset 6]
        }
        e.g(var5.b);
        return 0;
        FileNotFoundException var14 = new FileNotFoundException(var5.b);
        throw var14;
        y5.p(var14);
        return 0;
    }

    public ParcelFileDescriptor x(String p0) {
        ParcelFileDescriptor var1 = this.a.q0(p0);
        return var1;
        y5.p(var1);
        return 0;
        b$c var5 = b.e(var1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 8]
        }
        e.g(var5.b);
        return 0;
        y5.p(var5.b);
        return 0;
    }

    public o y(String p0) {
        a var1 = this.a.B0(p0);
        o var2 = new o();
        var2.e = var1.Y;
        var2.b = var1.Z;
        var2.a = var1.q0;
        var2.c = var1.r0;
        return var2;
        y5.p(var1);
        return 0;
    }
}
