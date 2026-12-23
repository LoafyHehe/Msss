// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.s1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import ax.kc.d;
import java.util.concurrent.atomic.AtomicLong;

public final class s1 {

    public static s1 d;
    public final d3 a;
    public final d b;
    public final AtomicLong c;

    public s1(Context p0, d3 p1) {
        new Object();
        new AtomicLong(-1L, r2);
        new Object().c = new AtomicLong(-1L, r2);
        new o("measurement:api");
        new c(p0, d.k, new o("measurement:api"), c$a.c);
        new Object().b = new c(p0, d.k, new o("measurement:api"), c$a.c);
        new Object().a = p1;
        return;
    }

    public final void a(int p0, int p1, long p2, long p3) {
        Class var1 = this.a.t0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        long var3 = this.c.get();
        if (r8 != null && r8 != 0) {
            // jump to target [offset 3]
        }
        long var7 = this.c.get();
        if (this.c > 0) {
            // jump to target [offset 4]
        }
        return;
        new i(36301, p0, 0, p2, r10, p3, r12, 0, 0, 0, p1);
        array[idx] = new i(36301, p0, 0, p2, r10, p3, r12, 0, 0, 0, p1);
        List var14 = Arrays.asList(new i[1]);
        new n(0, var14);
        c0 var16 = this.b.c(new n(0, var14));
        new r1(this, var2, r3);
        Class var18 = var16.getClass();
        c0 var19 = var16.d(k.a, new r1(this, var2, r3));
        return;
        throw var16;
    }
}
