// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

import ax.l9.i;
import ax.t9.d;
import java.util.List;

public class f {

    private final d a;

    public f(d p0) {
        super();
        this.a = p0;
        return;
    }

    public l2 A() {
        h2 var1 = new h2();
        l2 var2 = this.B(var1);
        return var2;
    }

    public l2 B(h2 p0) {
        k var1 = this.a.g();
        String var2 = var1.i();
        a$c var3 = this.a.p(var2, "2/files/upload_session/start", p0, 0, h2$a.b);
        String var4 = this.a.i();
        l2 var5 = new l2(var3, var4);
        return var5;
    }

    public y0 a(u0 p0) {
        k var1 = this.a.g();
        String var2 = var1.h();
        Object var3 = this.a.n(var2, "2/files/copy_v2", p0, 0, u0$a.b, y0$a.b, v0$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        w0 var8 = new w0("2/files/copy_v2", var5, var6, var7);
        throw var8;
    }

    public y0 b(String p0, String p1) {
        u0 var1 = new u0(p0, p1);
        y0 var2 = this.a(var1);
        return var2;
    }

    public e c(b p0) {
        k var1 = this.a.g();
        String var2 = var1.h();
        Object var3 = this.a.n(var2, "2/files/create_folder_v2", p0, 0, b$a.b, e$a.b, c$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        d var8 = new d("2/files/create_folder_v2", var5, var6, var7);
        throw var8;
    }

    public e d(String p0, boolean p1) {
        b var1 = new b(p0, p1);
        e var2 = this.c(var1);
        return var2;
    }

    public j e(g p0) {
        k var1 = this.a.g();
        String var2 = var1.h();
        Object var3 = this.a.n(var2, "2/files/delete_v2", p0, 0, g$a.b, j$a.b, h$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        i var8 = new i("2/files/delete_v2", var5, var6, var7);
        throw var8;
    }

    public j f(String p0) {
        g var1 = new g(p0);
        j var2 = this.e(var1);
        return var2;
    }

    public i g(m p0, List p1) {
        k var1 = this.a.g();
        String var2 = var1.i();
        i var3 = this.a.d(var2, "2/files/download", p0, 0, p1, m$a.b, t$a.b, o$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        p var8 = new p("2/files/download", var5, var6, var7);
        throw var8;
    }

    public n h(String p0) {
        n var1 = new n(this, p0);
        return var1;
    }

    public p0 i(z p0) {
        k var1 = this.a.g();
        String var2 = var1.h();
        Object var3 = this.a.n(var2, "2/files/get_metadata", p0, 0, z$a.b, p0$a.b, a0$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        b0 var8 = new b0("2/files/get_metadata", var5, var6, var7);
        throw var8;
    }

    public p0 j(String p0) {
        z var1 = new z(p0);
        p0 var2 = this.i(var1);
        return var2;
    }

    public i k(m1 p0, List p1) {
        k var1 = this.a.g();
        String var2 = var1.i();
        i var3 = this.a.d(var2, "2/files/get_thumbnail", p0, 0, p1, m1$b.b, t$a.b, n1$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        o1 var8 = new o1("2/files/get_thumbnail", var5, var6, var7);
        throw var8;
    }

    public c0 l(String p0) {
        m1$a var1 = m1.a(p0);
        c0 var2 = new c0(this, var1);
        return var2;
    }

    public l0 m(f0 p0) {
        k var1 = this.a.g();
        String var2 = var1.h();
        Object var3 = this.a.n(var2, "2/files/list_folder", p0, 0, f0$a.b, l0$a.b, j0$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        k0 var8 = new k0("2/files/list_folder", var5, var6, var7);
        throw var8;
    }

    public l0 n(String p0) {
        f0 var1 = new f0(p0);
        l0 var2 = this.m(var1);
        return var2;
    }

    public l0 o(g0 p0) {
        k var1 = this.a.g();
        String var2 = var1.h();
        Object var3 = this.a.n(var2, "2/files/list_folder/continue", p0, 0, g0$a.b, l0$a.b, h0$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        i0 var8 = new i0("2/files/list_folder/continue", var5, var6, var7);
        throw var8;
    }

    public l0 p(String p0) {
        g0 var1 = new g0(p0);
        l0 var2 = this.o(var1);
        return var2;
    }

    public y0 q(u0 p0) {
        k var1 = this.a.g();
        String var2 = var1.h();
        Object var3 = this.a.n(var2, "2/files/move_v2", p0, 0, u0$a.b, y0$a.b, v0$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        w0 var8 = new w0("2/files/move_v2", var5, var6, var7);
        throw var8;
    }

    public y0 r(String p0, String p1) {
        u0 var1 = new u0(p0, p1);
        y0 var2 = this.q(var1);
        return var2;
    }

    public i1 s(g1 p0) {
        k var1 = this.a.g();
        String var2 = var1.h();
        Object var3 = this.a.n(var2, "2/files/search_v2", p0, 0, g1$b.b, i1$a.b, z0$b.b);
        return var3;
        String var5 = this.a.e();
        s var6 = this.a.f();
        Object var7 = this.a.d();
        a1 var8 = new a1("2/files/search_v2", var5, var6, var7);
        throw var8;
    }

    public h1 t(String p0) {
        g1$a var1 = g1.a(p0);
        h1 var2 = new h1(this, var1);
        return var2;
    }

    public n2 u(s1 p0) {
        k var1 = this.a.g();
        String var2 = var1.i();
        a$c var3 = this.a.p(var2, "2/files/upload", p0, 0, s1$b.b);
        String var4 = this.a.i();
        n2 var5 = new n2(var3, var4);
        return var5;
    }

    public t1 v(String p0) {
        s1$a var1 = s1.c(p0);
        t1 var2 = new t1(this, var1);
        return var2;
    }

    public z1 w(w1 p0) {
        k var1 = this.a.g();
        String var2 = var1.i();
        a$c var3 = this.a.p(var2, "2/files/upload_session/append_v2", p0, 0, w1$a.b);
        String var4 = this.a.i();
        z1 var5 = new z1(var3, var4);
        return var5;
    }

    public z1 x(a2 p0) {
        w1 var1 = new w1(p0);
        z1 var2 = this.w(var1);
        return var2;
    }

    public e2 y(a2 p0, a p1) {
        b2 var1 = new b2(p0, p1);
        e2 var2 = this.z(var1);
        return var2;
    }

    public e2 z(b2 p0) {
        k var1 = this.a.g();
        String var2 = var1.i();
        a$c var3 = this.a.p(var2, "2/files/upload_session/finish", p0, 0, b2$a.b);
        String var4 = this.a.i();
        e2 var5 = new e2(var3, var4);
        return var5;
    }
}
