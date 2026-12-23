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
        HashMap var1 = new HashMap();
        this.Z = var1;
        d3.k(this.q.n0);
        h2 var2 = new h2(this.q.n0, "last_delete_stale", 0L, r3);
        this.n0 = var2;
        d3.k(this.q.n0);
        h2 var3 = new h2(this.q.n0, "last_delete_stale_batch", 0L, r3);
        this.o0 = var3;
        d3.k(this.q.n0);
        h2 var4 = new h2(this.q.n0, "backoff", 0L, r3);
        this.p0 = var4;
        d3.k(this.q.n0);
        h2 var5 = new h2(this.q.n0, "last_upload", 0L, r3);
        this.q0 = var5;
        d3.k(this.q.n0);
        h2 var6 = new h2(this.q.n0, "last_upload_attempt", 0L, r3);
        this.r0 = var6;
        d3.k(this.q.n0);
        h2 var7 = new h2(this.q.n0, "midnight_offset", 0L, r3);
        this.s0 = var7;
        return;
    }

    public final void l() {
        return;
    }

    @Deprecated
    public final Pair m(String p0) {
        this.i();
        Class var1 = this.q.t0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        Object var3 = this.Z.get(p0);
        if (var3 != null) {
            if (r9 >= 0) {
            } else {
                Boolean var4 = Boolean.valueOf(var3.b);
                Pair var5 = new Pair(var3.a, var4);
                return var5;
            }
        }
        long var6 = this.q.Z.p(p0, a1.b);
        a$a var7 = a.a(this.q.q);
        if (var3 != null) {
            long var9 = var8.p(p0, a1.c);
            if (var8 < 0) {
                Boolean var10 = Boolean.valueOf(var3.b);
                Pair var11 = new Pair(var3.a, var10);
                return var11;
            }
        }
        if (0 == 0) {
            Pair var12 = new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            return var12;
        }
        if (0.a != null) {
            l7 var13 = new l7(0.a, (var6 + var2), r8, 0.b);
        } else {
            l7 var14 = new l7("", (var6 + var2), r8, 0.b);
            d3.m(this.q.o0);
            this.q.o0.v0.b(var8, "Unable to get advertising id");
            l7 var15 = new l7("", (var6 + var2), r8, 0);
        }
        Object var16 = this.Z.put(p0, var15);
        Boolean var17 = Boolean.valueOf(var15.b);
        Pair var18 = new Pair(var15.a, var17);
        return var18;
    }

    @Deprecated
    public final String n(String p0, boolean p1) {
        this.i();
        if (p1) {
            Pair var1 = this.m(p0);
        } else {
        }
        MessageDigest var2 = j9.z();
        if (var2 == null) {
            return null;
        }
        byte[] var3 = "00000000-0000-0000-0000-000000000000".getBytes();
        byte[] var4 = var2.digest(var3);
        BigInteger var5 = new BigInteger(1, var4);
        new Object[1][0] = var5;
        String var6 = String.format(Locale.US, "%032X", new Object[1]);
        return var6;
    }
}
