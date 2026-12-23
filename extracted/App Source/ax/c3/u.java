// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c3.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c3;

import android.net.Uri;
import androidx.media3.exoplayer.d1;
import ax.f3.p;
import ax.rf.e;
import ax.s2.w;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

final class u implements c0 {

    private final t X;
    private final n1 Y;
    private final byte[] Z;
    private final AtomicBoolean n0;
    private final AtomicReference o0;
    private final ArrayList p0;
    private final Uri q;
    private e q0;

    public u(Uri p0, String p1, t p2) {
        super();
        this.q = p0;
        s$b var3 = new s$b();
        s$b var4 = var3.y0(p1);
        s var5 = var4.P();
        this.X = p2;
        new s[1][0] = var5;
        k0 var8 = new k0(new s[1]);
        new k0[1][0] = var8;
        n1 var10 = new n1(new k0[1]);
        this.Y = var10;
        String var12 = p0.toString();
        byte[] var13 = var12.getBytes(StandardCharsets.UTF_8);
        this.Z = var13;
        AtomicBoolean var15 = new AtomicBoolean();
        this.n0 = var15;
        AtomicReference var17 = new AtomicReference();
        this.o0 = var17;
        ArrayList var19 = new ArrayList();
        this.p0 = var19;
        return;
    }

    public static AtomicBoolean f(u p0) {
        return p0.n0;
    }

    public static AtomicReference g(u p0) {
        return p0.o0;
    }

    public static n1 h(u p0) {
        return p0.Y;
    }

    public static byte[] j(u p0) {
        return p0.Z;
    }

    public boolean a(d1 p0) {
        boolean var1 = this.n0.get();
        return var1;
    }

    public long b() {
        boolean var1 = this.n0.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return -9223372036854775808L;
        return 0L;
    }

    public boolean c() {
        boolean var1 = this.n0.get();
        return var1;
    }

    public long d() {
        boolean var1 = this.n0.get();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return -9223372036854775808L;
        return 0L;
    }

    public void e(long p0) {
        return;
    }

    public void i(c0$a p0, long p1) {
        p0.h(this);
        t$a var2 = new t$a(this.q);
        e var3 = this.X.a(var2);
        this.q0 = var3;
        u$a var5 = new u$a(this);
        Executor var6 = f.a();
        c.a(var3, var5, var6);
        return;
    }

    public void k() {
        return;
    }

    public long l(long p0) {
        int var1 = this.p0.size();
        if (0 >= var1) {
            // jump to target [offset 16]
        }
        Object var5 = this.p0.get(0);
        var5.d();
        return p0;
    }

    public long m(long p0, w p1) {
        return p0;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (0 >= r1) {
            // jump to target [offset 48]
        }
        if (p2[0] == null || p2[0] == 0) {
            // jump to target [offset 18]
        }
        if (p0[0] == null || p0[0] == 0) {
            // jump to target [offset 6]
        }
        if (p1[0] != null && p1[0] != 0) {
            // jump to target [offset 10]
        }
        boolean var13 = this.p0.remove(p2[0]);
        p2[0] = 0;
        if (p2[0] != null && p2[0] != 0) {
            // jump to target [offset 21]
        }
        if (p0[0] == null || p0[0] == 0) {
            // jump to target [offset 17]
        }
        u$b var21 = new u$b(this);
        boolean var22 = this.p0.add(var21);
        p2[0] = var21;
        p3[0] = 1;
        return p4;
    }

    public void o() {
        if (this.q0 == null || this.q0 == 0) {
            // jump to target [offset 6]
        }
        boolean var4 = this.q0.cancel(0);
        return;
    }

    public long q() {
        return -9223372036854775807L;
    }

    public n1 r() {
        return this.Y;
    }

    public void v(long p0, boolean p1) {
        return;
    }
}
