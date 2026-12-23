// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.a0.c;
import ax.jq.b;
import ax.pp.c;
import ax.xg.d;

public final class r0 implements l0, d {

    public static final r0 X;
    public static final r0 Y;
    public static final r0 Z;
    public static final r0 n0;
    public static final r0 o0;
    public static final r0 p0;
    public static c q0;
    public final byte q;

    static {
        r0 var1 = new r0(0);
        r0.X = var1;
        r0 var3 = new r0(1);
        r0.Y = var3;
        r0 var5 = new r0(2);
        r0.Z = var5;
        r0 var7 = new r0(3);
        r0.n0 = var7;
        r0 var9 = new r0(4);
        r0.o0 = var9;
        r0 var11 = new r0(5);
        r0.p0 = var11;
        return;
    }

    public r0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static final Object b(b p0, c p1) {
        if ((p1 instanceof v) == null || (p1 instanceof v) == 0) {
            // jump to target [offset 17]
        }
        if (r3 == null || r3 == 0) {
            // jump to target [offset 6]
        }
        p1.p0 = p1.p0;
        c var8 = new c(p1);
        if (var8.p0 == null || var8.p0 == 0) {
            // jump to target [offset 21]
        }
        if (var8.p0 != 1) {
            // jump to target [offset 12]
        }
        i.b(var8.o0);
        d.u("call to 'resume' before 'invoke' with coroutine");
        return 0;
        i.b(var8.o0);
        q var19 = new q();
        var19.q = m.a;
        u var21 = new u(var19);
        var8.Z.Z = var19;
        var8.Z.n0 = var21;
        var8.Z.p0 = 1;
        Object var25 = 0.e(var21, var8.Z);
        if (var25 != a.q) {
            // jump to target [offset 3]
        }
        return a.q;
        if (var25.q != var21) {
            // jump to target [offset 15]
        }
        if (var19.q == m.a) {
            // jump to target [offset 3]
        }
        return var19.q;
        NoSuchElementException var37 = new NoSuchElementException("Expected at least one element");
        throw var37;
        throw "Expected at least one element";
    }

    public Object a() {
        Object var1 = gc.X.q.get();
        boolean var2 = var1.d();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        rb var5 = qb.X.a();
        long var6 = var5.r();
        Integer var7 = Integer.valueOf(r1);
        return var7;
        rb var9 = qb.X.a();
        long var10 = var9.e();
        Integer var11 = Integer.valueOf(r1);
        return var11;
        rb var13 = qb.X.a();
        long var14 = var13.u0();
        Integer var15 = Integer.valueOf(r1);
        return var15;
        rb var17 = qb.X.a();
        long var18 = var17.v0();
        Long var19 = Long.valueOf(var18, r1);
        return var19;
        rb var21 = qb.X.a();
        long var22 = var21.q0();
        Integer var23 = Integer.valueOf(r1);
        return var23;
    }
}
