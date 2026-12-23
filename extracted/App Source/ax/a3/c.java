// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a3.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.h;
import ax.j2.s;
import ax.j2.y;
import ax.t3.a;
import ax.t3.b;
import java.util.List;

public final class c extends h implements Handler$Callback {

    private final a B0;
    private final b C0;
    private final Handler D0;
    private final b E0;
    private final boolean F0;
    private a G0;
    private boolean H0;
    private boolean I0;
    private long J0;
    private y K0;
    private long L0;

    public c(b p0, Looper p1) {
        this(p0, p1, a.a);
        return;
    }

    public c(b p0, Looper p1, a p2) {
        this(p0, p1, p2, false);
        return;
    }

    public c(b p0, Looper p1, a p2, boolean p3) {
        super(5);
        Object var1 = a.e(p0);
        this.C0 = var1;
        if (p1 != null) {
            Handler var2 = l0.z(p1, this);
        }
        this.D0 = var2;
        Object var3 = a.e(p2);
        this.B0 = var3;
        this.F0 = p3;
        b var4 = new b();
        this.E0 = var4;
        this.L0 = -9223372036854775807L;
        return;
    }

    private void h0(y p0, List p1) {
        int var1 = p0.e();
        if (0 < var1) {
            y$a var2 = p0.d(0);
            s var3 = var2.a();
            if (var3 != null) {
                boolean var4 = this.B0.a(var3);
                if (var4) {
                    a var5 = this.B0.b(var3);
                    y$a var6 = p0.d(0);
                    byte[] var7 = var6.c();
                    Object var8 = a.e(var7);
                    this.E0.j();
                    this.E0.u(var8.length);
                    Object var9 = l0.i(this.E0.Z);
                    ByteBuffer var10 = var9.put(var8);
                    this.E0.v();
                    y var11 = var5.a(this.E0);
                    if (var11 == null) { break; }
                    this.h0(var11, p1);
                } else {
                    y$a var12 = p0.d(0);
                    boolean var13 = p1.add(var12);
                }
            }
            continue;
        }
        return;
    }

    private long i0(long p0) {
        if (Long.compare(p0, -9223372036854775807L) == 0) {
        }
        a.g(false);
        if (Long.compare(this.L0, -9223372036854775807L) != 0) {
        }
        a.g(true);
        return (p0 - this.L0);
    }

    private void j0(y p0) {
        if (this.D0 != null) {
            Message var1 = this.D0.obtainMessage(1, p0);
            var1.sendToTarget();
            return;
        }
        this.k0(p0);
        return;
    }

    private void k0(y p0) {
        this.C0.r(p0);
        return;
    }

    private boolean l0(long p0) {
        if (this.K0 != null) {
            if (!this.F0) {
                long var1 = this.i0(p0);
                if (Long.compare(this.K0.b, var1) > 0) { break; }
            }
            this.j0(this.K0);
            this.K0 = null;
        }
        if (this.H0) {
            if (this.K0 == null) {
                this.I0 = true;
            }
        }
        return false;
    }

    private void m0() {
        if (!this.H0) {
            if (this.K0 == null) {
                this.E0.j();
                p var1 = this.L();
                int var2 = this.e0(var1, this.E0, 0);
                if (var2 == -4) {
                    boolean var3 = this.E0.n();
                    if (var3) {
                        this.H0 = true;
                        return;
                    }
                    long var4 = this.N();
                    if (Long.compare(this.E0.o0, var4) < 0) { break; }
                    this.E0.s0 = this.J0;
                    this.E0.v();
                    Object var5 = l0.i(this.G0);
                    y var6 = var5.a(this.E0);
                    if (var6 == null) { break; }
                    int var7 = var6.e();
                    ArrayList var8 = new ArrayList(var7);
                    this.h0(var6, var8);
                    boolean var9 = var8.isEmpty();
                    if (var9) { break; }
                    long var10 = this.i0(this.E0.o0);
                    y var11 = new y(var10, var8);
                    this.K0 = var11;
                    return;
                }
                if (var2 == -5) {
                    Object var12 = a.e(var1.b);
                    this.J0 = var12.t;
                }
            }
        }
        return;
    }

    public void T() {
        this.K0 = null;
        this.G0 = null;
        this.L0 = -9223372036854775807L;
        return;
    }

    public void W(long p0, boolean p1) {
        this.K0 = null;
        this.H0 = false;
        this.I0 = false;
        return;
    }

    public int a(s p0) {
        boolean var1 = this.B0.a(p0);
        if (var1) {
            if (p0.P != 0) {
            }
            int var2 = c.k(2, 0, 0, 0);
            return var2;
        }
        int var3 = c.k(0, 0, 0, 0);
        return var3;
    }

    public boolean b() {
        return this.I0;
    }

    public void c0(s[] p0, long p1, long p2, d0$b p3) {
        a var1 = this.B0.b(p0[0]);
        this.G0 = var1;
        if (this.K0 != null) {
            y var2 = this.K0.c(((this.K0.b + this.L0) - p2));
            this.K0 = var2;
        }
        this.L0 = p2;
        return;
    }

    public void f(long p0, long p1) {
        if (true) {
            this.m0();
            boolean var1 = this.l0(p0);
            continue;
        }
        return;
    }

    public String getName() {
        return "MetadataRenderer";
    }

    public boolean handleMessage(Message p0) {
        if (p0.what == 1) {
            this.k0(p0.obj);
            return true;
        }
        u.k();
        return false;
    }

    public boolean isReady() {
        return true;
    }
}
