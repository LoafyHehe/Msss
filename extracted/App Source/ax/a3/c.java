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
        new c(p0, p1, a.a);
        return;
    }

    public c(b p0, Looper p1, a p2) {
        new c(p0, p1, p2, 0);
        return;
    }

    public c(b p0, Looper p1, a p2, boolean p3) {
        new h(5);
        Object var2 = a.e(p0);
        new h(5).C0 = var2;
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        Handler var7 = l0.z(p1, new h(5));
        new h(5).D0 = var7;
        Object var9 = a.e(p2);
        new h(5).B0 = var9;
        new h(5).F0 = p3;
        new b();
        new h(5).E0 = new b();
        new h(5).L0 = -9223372036854775807L;
        return;
    }

    private void h0(y p0, List p1) {
        int var1 = p0.e();
        if (0 >= var1) {
            // jump to target [offset 91]
        }
        y$a var5 = p0.d(0);
        s var6 = var5.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 71]
        }
        boolean var10 = this.B0.a(var6);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 63]
        }
        a var14 = this.B0.b(var6);
        y$a var15 = p0.d(0);
        byte[] var16 = var15.c();
        Object var17 = a.e(var16);
        this.E0.j();
        this.E0.u(r4);
        Object var20 = l0.i(this.E0.Z);
        ByteBuffer var21 = var20.put(var17);
        this.E0.v();
        y var23 = var14.a(this.E0);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 13]
        }
        this.h0(var23, p1);
        y$a var28 = p0.d(0);
        boolean var29 = p1.add(var28);
        return;
    }

    private long i0(long p0) {
        if (r4 == null || r4 == 0) {
            // jump to target [offset 4]
        }
        a.g(0);
        if (r6 == null || r6 == 0) {
            // jump to target [offset 3]
        }
        a.g(1);
        return p0;
    }

    private void j0(y p0) {
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 11]
        }
        Message var4 = this.D0.obtainMessage(1, p0);
        var4.sendToTarget();
        return;
        this.k0(var4);
        return;
    }

    private void k0(y p0) {
        this.C0.r(p0);
        return;
    }

    private boolean l0(long p0) {
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 26]
        }
        if (this.F0 != null && this.F0 != 0) {
            // jump to target [offset 12]
        }
        long var7 = this.i0(p0, r6);
        if (this.K0 > 0) {
            // jump to target [offset 12]
        }
        this.j0(this.K0);
        this.K0 = 0;
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 8]
        }
        if (this.K0 != null && this.K0 != 0) {
            // jump to target [offset 4]
        }
        this.I0 = 1;
        return 0;
    }

    private void m0() {
        if (this.H0 != null && this.H0 != 0) {
            // jump to target [offset 123]
        }
        if (this.K0 != null && this.K0 != 0) {
            // jump to target [offset 119]
        }
        this.E0.j();
        p var8 = this.L();
        int var9 = this.e0(var8, this.E0, 0);
        if (var9 != -4) {
            // jump to target [offset 85]
        }
        boolean var13 = this.E0.n();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 6]
        }
        this.H0 = 1;
        return;
        long var19 = this.N();
        if (r4 < 0) {
            // jump to target [offset 76]
        }
        this.E0.s0 = this.J0;
        this.E0.v();
        Object var25 = l0.i(this.G0);
        y var26 = var25.a(this.E0);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 51]
        }
        int var30 = var26.e();
        new ArrayList(var30);
        this.h0(var26, new ArrayList(var30));
        boolean var33 = new ArrayList(var30).isEmpty();
        if (var33 != null && var33 != 0) {
            // jump to target [offset 33]
        }
        long var37 = this.i0(this.E0.o0, r3);
        new y(var37, r3, new ArrayList(var30));
        this.K0 = new y(var37, r3, new ArrayList(var30));
        return;
        if (new ArrayList(var30) != -5) {
            // jump to target [offset 14]
        }
        Object var44 = a.e(new y(var37, r3, new ArrayList(var30)).b);
        this.J0 = var44.t;
        return;
    }

    public void T() {
        this.K0 = 0;
        this.G0 = 0;
        this.L0 = -9223372036854775807L;
        return;
    }

    public void W(long p0, boolean p1) {
        this.K0 = 0;
        this.H0 = 0;
        this.I0 = 0;
        return;
    }

    public int a(s p0) {
        boolean var1 = this.B0.a(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        if (p0.P != null && p0.P != 0) {
            // jump to target [offset 4]
        }
        int var8 = c.k(2, 0, 0, 0);
        return var8;
        int var10 = c.k(0, 0, 0, 0);
        return var10;
    }

    public boolean b() {
        return this.I0;
    }

    public void c0(s[] p0, long p1, long p2, d0$b p3) {
        a var1 = this.B0.b(p0[idx]);
        this.G0 = var1;
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 14]
        }
        y var6 = this.K0.c(this.K0.b, 0);
        this.K0 = var6;
        this.L0 = p2;
        return;
    }

    public void f(long p0, long p1) {
        if (1 == null || 1 == 0) {
            // jump to target [offset 10]
        }
        this.m0();
        boolean var5 = this.l0(p0, r2);
        return;
    }

    public String getName() {
        return "MetadataRenderer";
    }

    public boolean handleMessage(Message p0) {
        if (p0.what != 1) {
            // jump to target [offset 10]
        }
        this.k0(p0.obj);
        return 1;
        u.k();
        return 0;
    }

    public boolean isReady() {
        return 1;
    }
}
