// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k4.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k4;

import ax.h4.j;
import ax.h4.q;
import ax.l2.a;
import ax.m2.a0;
import ax.m2.j;
import java.util.zip.Inflater;

public final class a implements q {

    private final a0 a;
    private final a0 b;
    private final a$a c;
    private Inflater d;

    public a() {
        new Object();
        new a0();
        new Object().a = new a0();
        new a0();
        new Object().b = new a0();
        new a$a();
        new Object().c = new a$a();
        return;
    }

    private static a d(a0 p0, a$a p1) {
        int var1 = p0.j();
        int var2 = p0.M();
        int var3 = p0.U();
        int var4 = p0.g();
        if (var4 <= var1) {
            // jump to target [offset 6]
        }
        p0.b0(var1);
        return 0;
        if (var2 == 128) {
            // jump to target [offset 18]
        }
        a$a.c(p1, p0, var3);
        a$a.b(p1, p0, var3);
        a$a.a(p1, p0, var3);
        a var16 = p1.d();
        p1.h();
        p0.b0(var4);
        return var16;
    }

    public final j a(byte[] p0, int p1, int p2) {
        j var1 = p.a(this, p0, p1, p2);
        return var1;
    }

    public void b(byte[] p0, int p1, int p2, q$b p3, j p4) {
        this.a.Z(p0, p2);
        this.a.b0(p1);
        if (this.d != null && this.d != 0) {
            // jump to target [offset 9]
        }
        new Inflater();
        this.d = new Inflater();
        boolean var8 = l0.X0(this.a, this.b, new Inflater());
        if (var8 == null || var8 == 0) {
            // jump to target [offset 19]
        }
        byte[] var12 = this.b.f();
        int var13 = this.b.j();
        this.a.Z(var12, var13);
        this.c.h();
        new ArrayList();
        int var17 = this.a.a();
        if (var17 < 3) {
            // jump to target [offset 16]
        }
        a var21 = a.d(this.a, this.c);
        if (var21 == null || var21 == 0) {
            // jump to target [offset -17]
        }
        boolean var25 = new ArrayList().add(var21);
        new d(new ArrayList(), -9223372036854775807L, r3, -9223372036854775807L, r5);
        p4.accept(new d(new ArrayList(), -9223372036854775807L, r3, -9223372036854775807L, r5));
        return;
    }

    public int c() {
        return 2;
    }

    public final void reset() {
        return;
    }
}
