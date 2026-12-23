// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.jq.b;
import ax.xg.d;

public final class r0 implements l0, d {

    public static final r0 X;
    public static final r0 Y;
    public static final r0 Z;
    public static final r0 n0;
    public static final r0 o0;
    public static final r0 p0;
    public static ax.a0.c q0;
    public final byte q;

    static {
        r0 var1 = new r0(0);
        r0.X = var1;
        r0 var2 = new r0(1);
        r0.Y = var2;
        r0 var3 = new r0(2);
        r0.Z = var3;
        r0 var4 = new r0(3);
        r0.n0 = var4;
        r0 var5 = new r0(4);
        r0.o0 = var5;
        r0 var6 = new r0(5);
        r0.p0 = var6;
        return;
    }

    public r0(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static final Object b(b p0, ax.pp.c p1) {
        if ((p1 instanceof v)) {
            if ((p1.p0 & -2147483648) != 0) {
                p1.p0 = (p1.p0 - -2147483648);
            } else {
                ax.pp.c var1 = new ax.pp.c(p1);
            }
        }
        if (var1.p0 != 0) {
            if (var1.p0 == 1) {
                i.b(var1.o0);
            } else {
                d.u("call to 'resume' before 'invoke' with coroutine");
                return null;
                i.b(var1.o0);
                q var3 = new q();
                var3.q = m.a;
                u var4 = new u(var3);
                var1.Z = var3;
                var1.n0 = var4;
                var1.p0 = 1;
                Object var5 = p0.e(var4, var1);
                if (var5 == a.q) {
                    return a.q;
                }
            }
        }
        if (var2.q == var1.n0) {
            if (var1.Z.q != m.a) {
                return var1.Z.q;
            }
            NoSuchElementException var7 = new NoSuchElementException("Expected at least one element");
            throw var7;
        }
        throw var2;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        Object var1 = gc.X.q.get();
        boolean var2 = var1.d();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        rb var4 = qb.X.a();
        long var5 = var4.r();
        Integer var6 = Integer.valueOf(((int) var5));
        return var6;
        rb var7 = qb.X.a();
        long var8 = var7.e();
        Integer var9 = Integer.valueOf(((int) var8));
        return var9;
        rb var10 = qb.X.a();
        long var11 = var10.u0();
        Integer var12 = Integer.valueOf(((int) var11));
        return var12;
        rb var13 = qb.X.a();
        long var14 = var13.v0();
        Long var15 = Long.valueOf(var14);
        return var15;
        rb var16 = qb.X.a();
        long var17 = var16.q0();
        Integer var18 = Integer.valueOf(((int) var17));
        return var18;
    }
}
