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
        super();
        AtomicLong var1 = new AtomicLong(-1L);
        this.c = var1;
        o var2 = new o("measurement:api");
        c var3 = new c(p0, d.k, var2, c$a.c);
        this.b = var3;
        this.a = p1;
        return;
    }

    public final void a(int p0, int p1, long p2, long p3) {
        Class var1 = this.a.t0.getClass();
        long var2 = SystemClock.elapsedRealtime();
        long var3 = this.c.get();
        if (Long.compare(var3, -1L) != 0) {
            long var4 = this.c.get();
            if (Long.compare((var2 - var4), 1800000L) <= 0) {
                return;
            }
        }
        i var5 = new i(36301, p0, 0, p2, p3, null, null, 0, p1);
        new i[1][0] = var5;
        List var6 = Arrays.asList(new i[1]);
        n var7 = new n(0, var6);
        c0 var8 = this.b.c(var7);
        r1 var9 = new r1(this, var2);
        Class var10 = var8.getClass();
        c0 var11 = var8.d(k.a, var9);
        return;
        throw var12;
    }
}
