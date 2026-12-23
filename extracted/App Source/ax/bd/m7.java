// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.util.Pair;
import java.util.HashMap;

public final class m7 extends n8 {

    public final HashMap Z;
    public final h2 n0;
    public final h2 o0;
    public final h2 p0;
    public final h2 q0;
    public final h2 r0;
    public final h2 s0;

    public m7(b9 p0) {
        super(p0);
        HashMap var2 = new HashMap();
        this.Z = var2;
        d3.k(this.q.n0);
        h2 var5 = new h2(this.q.n0, "last_delete_stale", 0L, r3);
        this.n0 = var5;
        d3.k(this.q.n0);
        h2 var8 = new h2(this.q.n0, "last_delete_stale_batch", 0L, r3);
        this.o0 = var8;
        d3.k(this.q.n0);
        h2 var11 = new h2(this.q.n0, "backoff", 0L, r3);
        this.p0 = var11;
        d3.k(this.q.n0);
        h2 var14 = new h2(this.q.n0, "last_upload", 0L, r3);
        this.q0 = var14;
        d3.k(this.q.n0);
        h2 var17 = new h2(this.q.n0, "last_upload_attempt", 0L, r3);
        this.r0 = var17;
        d3.k(this.q.n0);
        h2 var20 = new h2(this.q.n0, "midnight_offset", 0L, r3);
        this.s0 = var20;
        return;
    }

    public final void l() {
        return;
    }

    @Deprecated
    public final Pair m(String p0) {
        this.i();
        Class var2 = this.q.t0.getClass();
        long var3 = SystemClock.elapsedRealtime();
        Object var4 = this.Z.get(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 23]
        }
        if (r9 < 0) {
            // jump to target [offset 3]
        }
        Boolean var11 = Boolean.valueOf(var4.b);
        Pair var12 = new Pair(var4.a, var11);
        return var12;
        long var14 = this.q.Z.p(var4.a, a1.b);
        a$a var15 = a.a(var12.q);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 29]
        }
        long var19 = var15.p(var4.a, a1.c);
        if (var15 >= 0) {
            // jump to target [offset 16]
        }
        Boolean var23 = Boolean.valueOf(var4.b);
        Pair var24 = new Pair(var4.a, var23);
        return var24;
        if (0 != null && 0 != 0) {
            // jump to target [offset 12]
        }
        Pair var29 = new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        return var29;
        if (var29.a == null || var29.a == 0) {
            // jump to target [offset 10]
        }
        l7 var34 = new l7(var29.a, var14, r8, var29.b);
        l7 var35 = new l7(var11, var14, r8, var29.b.b);
        d3.m(var12.o0);
        var12.o0.v0.b(var29.b.b, "Unable to get advertising id");
        l7 var38 = new l7(var11, var14, r8, 0);
        Object var39 = this.Z.put(var4.a, var38);
        Boolean var40 = Boolean.valueOf(var38.b);
        Pair var41 = new Pair(var38.a, var40);
        return var41;
    }

    @Deprecated
    public final String n(String p0, boolean p1) {
        this.i();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 11]
        }
        Pair var5 = this.m(p0);
        MessageDigest var6 = j9.z();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        byte[] var11 = 0.getBytes();
        byte[] var12 = var6.digest(var11);
        BigInteger var13 = new BigInteger(1, var12);
        new Object[1][0] = var13;
        String var15 = String.format(Locale.US, "%032X", new Object[1]);
        return var15;
    }
}
