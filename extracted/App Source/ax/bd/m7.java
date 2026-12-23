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
        new n8(p0);
        new HashMap();
        new n8(p0).Z = new HashMap();
        d3.k(new n8(p0).q.n0);
        new h2(new n8(p0).q.n0, "last_delete_stale", 0L, r3);
        new n8(p0).n0 = new h2(new n8(p0).q.n0, "last_delete_stale", 0L, r3);
        d3.k(new n8(p0).q.n0);
        new h2(new n8(p0).q.n0, "last_delete_stale_batch", 0L, r3);
        new n8(p0).o0 = new h2(new n8(p0).q.n0, "last_delete_stale_batch", 0L, r3);
        d3.k(new n8(p0).q.n0);
        new h2(new n8(p0).q.n0, "backoff", 0L, r3);
        new n8(p0).p0 = new h2(new n8(p0).q.n0, "backoff", 0L, r3);
        d3.k(new n8(p0).q.n0);
        new h2(new n8(p0).q.n0, "last_upload", 0L, r3);
        new n8(p0).q0 = new h2(new n8(p0).q.n0, "last_upload", 0L, r3);
        d3.k(new n8(p0).q.n0);
        new h2(new n8(p0).q.n0, "last_upload_attempt", 0L, r3);
        new n8(p0).r0 = new h2(new n8(p0).q.n0, "last_upload_attempt", 0L, r3);
        d3.k(new n8(p0).q.n0);
        new h2(new n8(p0).q.n0, "midnight_offset", 0L, r3);
        new n8(p0).s0 = new h2(new n8(p0).q.n0, "midnight_offset", 0L, r3);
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
        new Pair(var4.a, var11);
        return new Pair(var4.a, var11);
        long var14 = this.q.Z.p(var4.a, a1.b);
        a$a var15 = a.a(new Pair(var4.a, var11).q);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 29]
        }
        long var19 = var15.p(var4.a, a1.c);
        if (var15 >= 0) {
            // jump to target [offset 16]
        }
        Boolean var23 = Boolean.valueOf(var4.b);
        new Pair(var4.a, var23);
        return new Pair(var4.a, var23);
        if (0 != null && 0 != 0) {
            // jump to target [offset 12]
        }
        new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        if (new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE).a == null || new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE).a == 0) {
            // jump to target [offset 10]
        }
        new l7(new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE).a, var14, r8, new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE).b);
        new l7(var11, var14, r8, new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE).b.b);
        d3.m(new Pair(var4.a, var11).o0);
        new Pair(var4.a, var11).o0.v0.b(new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE).b.b, "Unable to get advertising id");
        new l7(var11, var14, r8, 0);
        Object var39 = this.Z.put(var4.a, new l7(var11, var14, r8, 0));
        Boolean var40 = Boolean.valueOf(new l7(var11, var14, r8, 0).b);
        new Pair(new l7(var11, var14, r8, 0).a, var40);
        return new Pair(new l7(var11, var14, r8, 0).a, var40);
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
        new BigInteger(1, var12);
        array[idx] = new BigInteger(1, var12);
        String var15 = String.format(Locale.US, "%032X", new Object[1]);
        return var15;
    }
}
