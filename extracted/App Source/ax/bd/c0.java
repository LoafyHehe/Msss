// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.c0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class c0 {

    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final f0 f;

    public c0(d3 p0, String p1, String p2, String p3, long p4, long p5, Bundle p6) {
        super();
        k.d(p2);
        k.d(p3);
        this.a = p2;
        this.b = p3;
        boolean var1 = TextUtils.isEmpty(p1);
        if (1 == var1) {
        }
        this.c = null;
        this.d = p4;
        this.e = p5;
        if (0 != 0) {
            if (0 > 0) {
                d3.m(p0.o0);
                v1 var2 = w1.m(p2);
                p0.o0.r0.b(var2, "Event created with reverse previous/current timestamps. appId");
            }
        }
        if (p6 != null) {
            boolean var3 = p6.isEmpty();
            if (!var3) {
                Bundle var4 = new Bundle(p6);
                Set var5 = var4.keySet();
                Iterator var6 = var5.iterator();
                boolean var7 = var6.hasNext();
                if (var7) {
                    Object var8 = var6.next();
                    if (var8 == null) {
                        d3.m(p0.o0);
                        p0.o0.o0.a("Param name can't be null");
                        var6.remove();
                        continue;
                    }
                    d3.k(p0.r0);
                    Object var9 = var4.get(var8);
                    Object var10 = p0.r0.p(var9, var8);
                    if (var10 == null) {
                        d3.m(p0.o0);
                        String var11 = p0.s0.b(var8);
                        p0.o0.r0.b(var11, "Param value can't be null");
                        var6.remove();
                        continue;
                    }
                    d3.k(p0.r0);
                    p0.r0.x(var4, var8, var10);
                    continue;
                }
                f0 var12 = new f0(var4);
            } else {
                Bundle var13 = new Bundle();
                f0 var14 = new f0(var13);
            }
        }
        this.f = var14;
        return;
    }

    public c0(d3 p0, String p1, String p2, String p3, long p4, long p5, f0 p6) {
        super();
        k.d(p2);
        k.d(p3);
        this.a = p2;
        this.b = p3;
        boolean var1 = TextUtils.isEmpty(p1);
        if (1 == var1) {
        }
        this.c = null;
        this.d = p4;
        this.e = p5;
        if (0 != 0) {
            if (0 > 0) {
                d3.m(p0.o0);
                v1 var2 = w1.m(p2);
                v1 var3 = w1.m(p3);
                p0.o0.r0.c("Event created with reverse previous/current timestamps. appId, name", var2, var3);
            }
        }
        this.f = p6;
        return;
    }

    public final c0 a(d3 p0, long p1) {
        c0 var1 = new c0(p0, this.c, this.a, this.b, this.d, r6, p1, r8, this.f);
        return var1;
    }

    public final String toString() {
        String var1 = this.f.q.toString();
        String var2 = String.valueOf(this.a);
        int var3 = var2.length();
        String var4 = String.valueOf(this.b);
        int var5 = var4.length();
        int var6 = var1.length();
        StringBuilder var7 = new StringBuilder((((((var3 + var3) + var5) + ((var3 + var3) + var5)) + var6) + ((((var3 + var3) + var5) + ((var3 + var3) + var5)) + var6)));
        a0.m(var7, "Event{appId='", this.a, "', name='", this.b);
        String var8 = a0.c(var7, "', params=", var1, "}");
        return var8;
    }
}
