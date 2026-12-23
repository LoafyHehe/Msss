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
        s$b var1 = new s$b();
        s$b var2 = var1.y0(p1);
        s var3 = var2.P();
        this.X = p2;
        new s[1][0] = var3;
        k0 var4 = new k0(new s[1]);
        new k0[1][0] = var4;
        n1 var5 = new n1(new k0[1]);
        this.Y = var5;
        String var6 = p0.toString();
        byte[] var7 = var6.getBytes(StandardCharsets.UTF_8);
        this.Z = var7;
        AtomicBoolean var8 = new AtomicBoolean();
        this.n0 = var8;
        AtomicReference var9 = new AtomicReference();
        this.o0 = var9;
        ArrayList var10 = new ArrayList();
        this.p0 = var10;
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
        return (var1 ^ var1);
    }

    public long b() {
        boolean var1 = this.n0.get();
        if (var1) {
            return -9223372036854775808L;
        }
        return 0L;
    }

    public boolean c() {
        boolean var1 = this.n0.get();
        return (var1 ^ var1);
    }

    public long d() {
        boolean var1 = this.n0.get();
        if (var1) {
            return -9223372036854775808L;
        }
        return 0L;
    }

    public void e(long p0) {
        return;
    }

    public void i(c0$a p0, long p1) {
        p0.h(this);
        t$a var1 = new t$a(this.q);
        e var2 = this.X.a(var1);
        this.q0 = var2;
        u$a var3 = new u$a(this);
        Executor var4 = f.a();
        c.a(var2, var3, var4);
        return;
    }

    public void k() {
        return;
    }

    public long l(long p0) {
        int var1 = this.p0.size();
        if (0 < var1) {
            Object var2 = this.p0.get(0);
            var2.d();
            continue;
        }
        return p0;
    }

    public long m(long p0, w p1) {
        return p0;
    }

    public long n(p[] p0, boolean[] p1, b1[] p2, boolean[] p3, long p4) {
        if (0 < p0.length) {
            if (p2[0] != null) {
                if (p0[0] != null) {
                    if (p1[0]) { break; }
                }
                boolean var1 = this.p0.remove(p2[0]);
                p2[0] = 0;
            }
            if (p2[0] == null) {
                if (p0[0] != null) {
                    u$b var2 = new u$b(this);
                    boolean var3 = this.p0.add(var2);
                    p2[0] = var2;
                    p3[0] = 1;
                }
            }
            continue;
        }
        return p4;
    }

    public void o() {
        if (this.q0 != null) {
            boolean var1 = this.q0.cancel(false);
        }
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
