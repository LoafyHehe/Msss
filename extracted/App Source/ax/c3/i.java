// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import androidx.media3.exoplayer.d1;
import ax.nf.x;
import java.util.List;

public final class i implements c1 {

    private long X;
    private final x q;

    public i(List p0, List p1) {
        super();
        x$a var1 = x.p();
        int var2 = p0.size();
        int var3 = p1.size();
        if (var2 == var3) {
        } else {
        }
        a.a(false);
        int var4 = p0.size();
        if (0 < var4) {
            Object var5 = p0.get(0);
            Object var6 = p1.get(0);
            i$a var7 = new i$a(var5, var6);
            x$a var8 = var1.h(var7);
            continue;
        }
        x var9 = var1.k();
        this.q = var9;
        this.X = -9223372036854775807L;
        return;
    }

    public boolean a(d1 p0) {
        long var1 = this.b();
        if (r6 == 0) {
            return false;
        }
        int var2 = this.q.size();
        if (0 < var2) {
            Object var3 = this.q.get(0);
            long var4 = var3.b();
            if (r10 != 0) {
                if (r12 <= 0) {
                } else {
                }
            }
            if (r11 != 0) {
                if (0 == 0) { break; }
            }
            Object var5 = this.q.get(0);
            boolean var6 = var5.a(p0);
            continue;
        }
        if (0 != 0) { continue; }
        return (0 | 0);
    }

    public long b() {
        int var1 = this.q.size();
        if (0 < var1) {
            Object var2 = this.q.get(0);
            long var3 = var2.b();
            if (var2 != null) {
                long var4 = Math.min(9223372036854775807L, r4, var3, r9);
            }
            continue;
        }
        if (0 == 0) {
            return -9223372036854775808L;
        }
        return 9223372036854775807L;
    }

    public boolean c() {
        int var1 = this.q.size();
        if (0 < var1) {
            Object var2 = this.q.get(0);
            boolean var3 = var2.c();
            if (var3) {
                return true;
            }
            continue;
        }
        return false;
    }

    public long d() {
        int var1 = this.q.size();
        if (0 < var1) {
            Object var2 = this.q.get(0);
            long var3 = var2.d();
            x var4 = var2.f();
            Integer var5 = Integer.valueOf(1);
            boolean var6 = var4.contains(var5);
            if (!var6) {
                x var7 = var2.f();
                Integer var8 = Integer.valueOf(2);
                boolean var9 = var7.contains(var8);
                if (!var9) {
                    x var10 = var2.f();
                    Integer var11 = Integer.valueOf(4);
                    boolean var12 = var10.contains(var11);
                    if (!var12) { break; }
                }
            }
            if (var12) {
                long var13 = Math.min(9223372036854775807L, r4, var3, r11);
            }
            if (var12) {
                long var14 = Math.min(9223372036854775807L, r6, var3, r11);
            }
            continue;
        }
        if (0 != 0) {
            this.X = 9223372036854775807L;
            return 9223372036854775807L;
        }
        if (0 != 0) {
            if (r4 != 0) {
                return this.X;
            }
            return 9223372036854775807L;
        }
        return -9223372036854775808L;
    }

    public void e(long p0) {
        int var1 = this.q.size();
        if (0 < var1) {
            Object var2 = this.q.get(0);
            var2.e(p0, r4);
            continue;
        }
        return;
    }
}
