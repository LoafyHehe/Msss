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
        new Object();
        new Object().q = p0;
        new s$b();
        s$b var4 = new s$b().y0(p1);
        s var5 = var4.P();
        new Object().X = p2;
        array[idx] = var5;
        new k0(new s[1]);
        array[idx] = new k0(new s[1]);
        new n1(new k0[1]);
        new Object().Y = new n1(new k0[1]);
        String var12 = p0.toString();
        byte[] var13 = var12.getBytes(StandardCharsets.UTF_8);
        new Object().Z = var13;
        new AtomicBoolean();
        new Object().n0 = new AtomicBoolean();
        new AtomicReference();
        new Object().o0 = new AtomicReference();
        new ArrayList();
        new Object().p0 = new ArrayList();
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
        new t$a(this.q);
        e var3 = this.X.a(new t$a(this.q));
        this.q0 = var3;
        new u$a(this);
        Executor var6 = f.a();
        c.a(var3, new u$a(this), var6);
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
        if (p2[idx] == null || p2[idx] == 0) {
            // jump to target [offset 18]
        }
        if (p0[idx] == null || p0[idx] == 0) {
            // jump to target [offset 6]
        }
        if (p1[idx] != null && p1[idx] != 0) {
            // jump to target [offset 10]
        }
        boolean var13 = this.p0.remove(p2[idx]);
        array[idx] = 0;
        if (p2[idx] != null && p2[idx] != 0) {
            // jump to target [offset 21]
        }
        if (p0[idx] == null || p0[idx] == 0) {
            // jump to target [offset 17]
        }
        new u$b(this);
        boolean var22 = this.p0.add(new u$b(this));
        array[idx] = new u$b(this);
        array[idx] = 1;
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
