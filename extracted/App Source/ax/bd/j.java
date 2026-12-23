// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import ax.ag.b0;
import ax.ag.f;

public final class j implements k, l0, f {

    public static final j X;
    public static final j Y;
    public static final j Z;
    public static final j n0;
    public static final j o0;
    public static final j p0;
    public static final j q0;
    public static final j r0;
    public static final j s0;
    public final byte q;

    static {
        j var1 = new j(0);
        j.X = var1;
        j var2 = new j(1);
        j.Y = var2;
        j var3 = new j(2);
        j.Z = var3;
        j var4 = new j(3);
        j.n0 = var4;
        j var5 = new j(4);
        j.o0 = var5;
        j var6 = new j(5);
        j.p0 = var6;
        j var7 = new j(6);
        j.q0 = var7;
        j var8 = new j(7);
        j.r0 = var8;
        j var9 = new j(10);
        j.s0 = var9;
        return;
    }

    public j(byte p0) {
        this.q = p0;
        super();
        return;
    }

    public static int b(int p0) {
        if (0 < 6) {
            if (new int[6][0] != 0) {
                if ((new int[6][0] + -1) == p0) {
                    return new int[6][0];
                }
                continue;
            }
            throw 0;
        }
        return 1;
    }

    public Object a() {
        switch (this.q) { /* cases omitted */ }
        Object var1 = nb.X.q.get();
        boolean var2 = var1.a();
        Boolean var3 = Boolean.valueOf(var2);
        return var3;
        Object var4 = ae.X.q.get();
        boolean var5 = var4.b();
        Boolean var6 = Boolean.valueOf(var5);
        return var6;
        rb var7 = qb.X.a();
        String var8 = var7.R();
        return var8;
        dd var9 = cd.X.a();
        long var10 = var9.e();
        Integer var11 = Integer.valueOf(((int) var10));
        return var11;
        rb var12 = qb.X.a();
        long var13 = var12.q();
        Long var14 = Long.valueOf(var13);
        return var14;
        rb var15 = qb.X.a();
        long var16 = var15.E();
        Long var17 = Long.valueOf(var16);
        return var17;
        Object var18 = ld.X.q.get();
        boolean var19 = var18.a();
        Boolean var20 = Boolean.valueOf(var19);
        return var20;
    }

    public Object d(b0 p0) {
        a var1 = AnalyticsConnectorRegistrar.zza(p0);
        return var1;
    }

    public String e(String p0, String p1) {
        return null;
    }
}
