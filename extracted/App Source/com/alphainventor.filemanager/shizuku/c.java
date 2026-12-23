// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        this.d = false;
        this.e = 0;
        this.f = false;
        String var1 = ShizukuUserService.class.getName();
        ComponentName var2 = new ComponentName("com.cxinventor.file.explorer", var1);
        g$f var3 = new g$f(var2);
        g$f var4 = var3.c(false);
        g$f var5 = var4.g("service");
        g$f var6 = var5.d(false);
        g$f var7 = var6.h(2831);
        this.h = var7;
        b var8 = new b(this);
        this.i = var8;
        Object var9 = new Object();
        this.j = var9;
        c$b var10 = new c$b(this);
        this.k = var10;
        c$c var11 = new c$c(this);
        this.l = var11;
        this.b = p0;
        b var12 = b.h();
        c$a var13 = new c$a(this);
        var12.e(var13);
        return;
    }

    private boolean D() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    private void E() {
        boolean var1 = g.D();
        if (this.e > 0) {
            boolean var2 = this.D();
            if (!var2) {
                this.k();
            }
        }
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
        if (var1 < 10) {
            return;
        }
        g.W(this.h, this.l, true);
        return;
        var2.printStackTrace();
        String var3 = var2.toString();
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
        if (var2 < 10) {
            return;
        }
        g.x(this.h, this.l);
        return;
        var3.printStackTrace();
        return;
    }

    private void n() {
        this.a = null;
        return;
    }

    public static c t() {
        if (c.m == null) {
            Exception var1 = new Exception("Shizuku not initialized");
            d.c(var1);
        }
        return c.m;
    }

    public static void z(Context p0) {
        if (c.m == null) {
            c var1 = new c(p0);
            c.m = var1;
        }
        return;
    }

    public boolean A() {
        return this.f;
    }

    public boolean B() {
        int var1 = g.B();
        if (var1 != -1) {
        }
        return true;
    }

    public boolean C() {
        boolean var1 = t.I1();
        if (!var1) {
            return false;
        }
        if (this.c == null) {
            boolean var2 = v.M(this.b, "moe.shizuku.privileged.api");
            Boolean var3 = Boolean.valueOf(var2);
            this.c = var3;
        }
        boolean var4 = var3.booleanValue();
        return var4;
    }

    public List G(s p0, o0 p1, String p2) {
        List var1 = this.a.M0(p2);
        if (var1 == null) {
            return null;
        }
        ArrayList var2 = new ArrayList();
        Iterator var3 = var1.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            t var6 = new t(p0, p1, var5);
            boolean var7 = var2.add(var6);
            continue;
        } else {
            return var2;
        }
        var8.printStackTrace();
        return null;
    }

    public void H(Fragment p0) {
        Context var1 = p0.a();
        if (var1 == null) {
        } else {
            Context var2 = p0.a();
            PackageManager var3 = var2.getPackageManager();
            Intent var4 = var3.getLaunchIntentForPackage("moe.shizuku.privileged.api");
            if (var4 != null) {
                w.s0(p0, var4);
                return;
                var5.printStackTrace();
                var8.printStackTrace();
            }
        }
        return;
    }

    public void I() {
        this.e = (this.e + this.e);
        if ((this.e + this.e) <= 0) {
            boolean var1 = g.N(this.i);
            boolean var2 = g.M(this.j);
            boolean var3 = g.O(this.k);
            this.M();
        }
        return;
    }

    public boolean J(String p0, String p1) {
        boolean var1 = this.a.I0(p0, p1);
        return var1;
        return false;
    }

    public boolean K(String p0, long p1) {
        boolean var1 = this.a.c0(p0, p1, r4);
        return var1;
        return false;
    }

    public void j() {
        if (this.e == 0) {
            g.r(this.i);
            g.o(this.j);
            g.t(this.k);
            this.k();
        }
        this.e = (this.e + this.e);
        return;
    }

    public boolean l() {
        boolean var1 = this.C();
        if (!var1) {
            return false;
        }
        boolean var2 = this.B();
        if (!var2) {
            return false;
        }
        boolean var3 = this.D();
        return var3;
    }

    public boolean m(l$a p0) {
        this.f = false;
        boolean var1 = this.B();
        if (!var1) {
            return false;
        }
        boolean var2 = g.D();
        if (var2) {
            return false;
        }
        int var3 = g.y();
        if (var3 == 0) {
            return true;
        }
        boolean var4 = g.V();
        if (var4) {
            return false;
        }
        this.g = p0;
        g.P(65001);
        this.f = true;
        return false;
    }

    public boolean o(String p0) {
        boolean var1 = this.a.y1(p0);
        return var1;
        return false;
    }

    public boolean p(String p0) {
        boolean var1 = this.a.g1(p0);
        return var1;
        return false;
    }

    public boolean q(String p0) {
        boolean var1 = this.a.delete(p0);
        return var1;
        return false;
    }

    public j r(s p0, o0 p1, String p2) {
        a var1 = this.a.A(p2);
        t var2 = new t(p0, p1, var1);
        return var2;
        return null;
    }

    public InputStream s(String p0, long p1) {
        ParcelFileDescriptor var1 = this.a.t0(p0);
        ParcelFileDescriptor$AutoCloseInputStream var2 = new ParcelFileDescriptor$AutoCloseInputStream(var1);
        if (var1 > 0) {
            long var3 = var2.skip(p1, r7);
            if (var1 == null) {
            } else {
                IOException var4 = new IOException("AutoCloseInputStream skip failed");
                throw var4;
            }
        }
        return var2;
        y5.p(var5);
        return null;
        throw var6;
        b$c var8 = b.e(var7);
        if (var8 != null) {
            if (var8.a != b.d) {
                e.g(var8.b);
                return null;
            }
            FileNotFoundException var9 = new FileNotFoundException(var8.b);
            throw var9;
        }
        y5.p(var7);
        return null;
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
        y5.p(var3);
        return null;
        b$c var5 = b.e(var4);
        if (var5 != null) {
            e.g(var5.b);
            return null;
        }
        y5.p(var4);
        return null;
    }

    public ParcelFileDescriptor w(String p0) {
        ParcelFileDescriptor var1 = this.a.t0(p0);
        return var1;
        y5.p(var2);
        return null;
        b$c var4 = b.e(var3);
        if (var4 != null) {
            if (var4.a != b.d) {
                e.g(var4.b);
                return null;
            }
            FileNotFoundException var5 = new FileNotFoundException(var4.b);
            throw var5;
        }
        y5.p(var3);
        return null;
    }

    public ParcelFileDescriptor x(String p0) {
        ParcelFileDescriptor var1 = this.a.q0(p0);
        return var1;
        y5.p(var2);
        return null;
        b$c var4 = b.e(var3);
        if (var4 != null) {
            e.g(var4.b);
            return null;
        }
        y5.p(var3);
        return null;
    }

    public o y(String p0) {
        a var1 = this.a.B0(p0);
        o var2 = new o();
        var2.e = var1.Y;
        var2.b = var1.Z;
        var2.a = var1.q0;
        var2.c = var1.r0;
        return var2;
        y5.p(var3);
        return null;
    }
}
