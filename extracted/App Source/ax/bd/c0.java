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
        boolean var6 = TextUtils.isEmpty(p1);
        if (1 != var6) {
            // jump to target [offset 3]
        }
        this.c = 0;
        this.d = p4;
        this.e = p5;
        if (0 == null || 0 == 0) {
            // jump to target [offset 22]
        }
        if (0 <= 0) {
            // jump to target [offset 18]
        }
        d3.m(p0.o0);
        v1 var20 = w1.m(p2);
        p0.o0.r0.b(var20, "Event created with reverse previous/current timestamps. appId");
        if (p6 == null || p6 == 0) {
            // jump to target [offset 103]
        }
        boolean var25 = p6.isEmpty();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 97]
        }
        Bundle var29 = new Bundle(p6);
        Set var30 = var29.keySet();
        Iterator var31 = var30.iterator();
        boolean var32 = var31.hasNext();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 72]
        }
        Object var36 = var31.next();
        if (var36 != null && var36 != 0) {
            // jump to target [offset 18]
        }
        d3.m(p0.o0);
        p0.o0.o0.a("Param name can't be null");
        var31.remove();
        d3.k(p0.r0);
        Object var44 = var29.get(p0.o0.o0);
        Object var45 = p0.r0.p(var44, p0.o0.o0);
        if (var45 != null && var45 != 0) {
            // jump to target [offset 24]
        }
        d3.m(p0.o0);
        String var50 = p0.s0.b(p0.o0.o0);
        p0.o0.r0.b(var50, "Param value can't be null");
        var31.remove();
        d3.k(p0.r0);
        p0.r0.x(var29, var50, p0.o0.r0);
        f0 var55 = new f0(var29);
        Bundle var56 = new Bundle();
        f0 var57 = new f0(var56);
        this.f = var57;
        return;
    }

    public c0(d3 p0, String p1, String p2, String p3, long p4, long p5, f0 p6) {
        super();
        k.d(p2);
        k.d(p3);
        this.a = p2;
        this.b = p3;
        boolean var6 = TextUtils.isEmpty(p1);
        if (1 != var6) {
            // jump to target [offset 3]
        }
        this.c = 0;
        this.d = p4;
        this.e = p5;
        if (0 == null || 0 == 0) {
            // jump to target [offset 26]
        }
        if (0 <= 0) {
            // jump to target [offset 22]
        }
        d3.m(p0.o0);
        v1 var20 = w1.m(p2);
        v1 var21 = w1.m(p3);
        p0.o0.r0.c("Event created with reverse previous/current timestamps. appId, name", var20, var21);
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
        StringBuilder var7 = new StringBuilder(var3);
        a0.m(var7, "Event{appId='", this.a, "', name='", this.b);
        String var9 = a0.c(var7, "', params=", var1, "}");
        return var9;
    }
}
