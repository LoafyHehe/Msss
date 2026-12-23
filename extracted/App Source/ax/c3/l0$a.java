// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.l0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.os.Handler;
import ax.j2.s;
import ax.m2.j;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

public class l0$a {

    public final int a;
    public final d0$b b;
    private final CopyOnWriteArrayList c;

    public l0$a() {
        new CopyOnWriteArrayList();
        new l0$a(new CopyOnWriteArrayList(), 0, 0);
        return;
    }

    private l0$a(CopyOnWriteArrayList p0, int p1, d0$b p2) {
        new Object();
        new Object().c = p0;
        new Object().a = p1;
        new Object().b = p2;
        return;
    }

    public static void a(j p0, l0 p1) {
        l0$a.l(p0, p1);
        return;
    }

    public static void b(l0$a p0, y p1, b0 p2, IOException p3, boolean p4, l0 p5) {
        p0.p(p1, p2, p3, p4, p5);
        return;
    }

    public static void c(l0$a p0, y p1, b0 p2, int p3, l0 p4) {
        p0.q(p1, p2, p3, p4);
        return;
    }

    public static void d(l0$a p0, d0$b p1, b0 p2, l0 p3) {
        p0.r(p1, p2, p3);
        return;
    }

    public static void e(l0$a p0, b0 p1, l0 p2) {
        p0.m(p1, p2);
        return;
    }

    public static void f(l0$a p0, y p1, b0 p2, l0 p3) {
        p0.o(p1, p2, p3);
        return;
    }

    public static void g(l0$a p0, y p1, b0 p2, l0 p3) {
        p0.n(p1, p2, p3);
        return;
    }

    private static void l(j p0, l0 p1) {
        p0.accept(p1);
        return;
    }

    private void m(b0 p0, l0 p1) {
        p1.b0(this.a, this.b, p0);
        return;
    }

    private void n(y p0, b0 p1, l0 p2) {
        p2.K(this.a, this.b, p0, p1);
        return;
    }

    private void o(y p0, b0 p1, l0 p2) {
        p2.M(this.a, this.b, p0, p1);
        return;
    }

    private void p(y p0, b0 p1, IOException p2, boolean p3, l0 p4) {
        p4.Z(this.a, this.b, p0, p1, p2, p3);
        return;
    }

    private void q(y p0, b0 p1, int p2, l0 p3) {
        p3.H(this.a, this.b, p0, p1, p2);
        return;
    }

    private void r(d0$b p0, b0 p1, l0 p2) {
        p2.t0(this.a, p0, p1);
        return;
    }

    public void A(y p0, b0 p1, IOException p2, boolean p3) {
        new g0(this, p0, p1, p2, p3);
        this.i(new g0(this, p0, p1, p2, p3));
        return;
    }

    public void B(y p0, int p1, int p2) {
        this.C(p0, p1, -1, 0, 0, 0, -9223372036854775807L, r8, -9223372036854775807L, r10, p2);
        return;
    }

    public void C(y p0, int p1, int p2, s p3, int p4, Object p5, long p6, long p7, int p8) {
        long var1 = l0.G1(p6, r18);
        long var2 = l0.G1(p7, r20);
        new b0(p1, p2, p3, p4, p5, var1, r7, var2, r9);
        this.D(p0, new b0(p1, p2, p3, p4, p5, var1, r7, var2, r9), p8);
        return;
    }

    public void D(y p0, b0 p1, int p2) {
        new e0(this, p0, p1, p2);
        this.i(new e0(this, p0, p1, p2));
        return;
    }

    public void E(l0 p0) {
        Iterator var1 = this.c.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        Object var6 = var1.next();
        if (var6.b != p0) {
            // jump to target [offset -14]
        }
        boolean var10 = this.c.remove(var6);
        return;
    }

    public void F(int p0, long p1, long p2) {
        long var1 = l0.G1(p1, r13);
        long var2 = l0.G1(p2, r15);
        new b0(1, p0, 0, 3, 0, var1, r7, var2, r9);
        this.G(new b0(1, p0, 0, 3, 0, var1, r7, var2, r9));
        return;
    }

    public void G(b0 p0) {
        Object var1 = a.e(this.b);
        new j0(this, var1, p0);
        this.i(new j0(this, var1, p0));
        return;
    }

    public l0$a H(int p0, d0$b p1) {
        new l0$a(this.c, p0, p1);
        return new l0$a(this.c, p0, p1);
    }

    public void h(Handler p0, l0 p1) {
        Object var1 = a.e(p0);
        Object var2 = a.e(p1);
        new l0$a$a(p0, p1);
        boolean var4 = this.c.add(new l0$a$a(p0, p1));
        return;
    }

    public void i(j p0) {
        Iterator var1 = this.c.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 21]
        }
        Object var6 = var1.next();
        new k0(p0, var6.b);
        boolean var8 = l0.l1(var6.a, new k0(p0, var6.b));
        return;
    }

    public void j(int p0, s p1, int p2, Object p3, long p4) {
        long var1 = l0.G1(p4, r16);
        new b0(1, p0, p1, p2, p3, var1, r7, -9223372036854775807L, r9);
        this.k(new b0(1, p0, p1, p2, p3, var1, r7, -9223372036854775807L, r9));
        return;
    }

    public void k(b0 p0) {
        new i0(this, p0);
        this.i(new i0(this, p0));
        return;
    }

    public void s(y p0, int p1) {
        this.t(p0, p1, -1, 0, 0, 0, -9223372036854775807L, r8, -9223372036854775807L, r10);
        return;
    }

    public void t(y p0, int p1, int p2, s p3, int p4, Object p5, long p6, long p7) {
        long var1 = l0.G1(p6, r18);
        long var2 = l0.G1(p7, r20);
        new b0(p1, p2, p3, p4, p5, var1, r7, var2, r9);
        this.u(p0, new b0(p1, p2, p3, p4, p5, var1, r7, var2, r9));
        return;
    }

    public void u(y p0, b0 p1) {
        new h0(this, p0, p1);
        this.i(new h0(this, p0, p1));
        return;
    }

    public void v(y p0, int p1) {
        this.w(p0, p1, -1, 0, 0, 0, -9223372036854775807L, r8, -9223372036854775807L, r10);
        return;
    }

    public void w(y p0, int p1, int p2, s p3, int p4, Object p5, long p6, long p7) {
        long var1 = l0.G1(p6, r18);
        long var2 = l0.G1(p7, r20);
        new b0(p1, p2, p3, p4, p5, var1, r7, var2, r9);
        this.x(p0, new b0(p1, p2, p3, p4, p5, var1, r7, var2, r9));
        return;
    }

    public void x(y p0, b0 p1) {
        new f0(this, p0, p1);
        this.i(new f0(this, p0, p1));
        return;
    }

    public void y(y p0, int p1, int p2, s p3, int p4, Object p5, long p6, long p7, IOException p8, boolean p9) {
        long var1 = l0.G1(p6, r18);
        long var2 = l0.G1(p7, r20);
        new b0(p1, p2, p3, p4, p5, var1, r7, var2, r9);
        this.A(p0, new b0(p1, p2, p3, p4, p5, var1, r7, var2, r9), p8, p9);
        return;
    }

    public void z(y p0, int p1, IOException p2, boolean p3) {
        this.y(p0, p1, -1, 0, 0, 0, -9223372036854775807L, r8, -9223372036854775807L, r10, p2, p3);
        return;
    }
}
