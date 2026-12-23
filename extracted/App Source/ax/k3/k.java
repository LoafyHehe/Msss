// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k3.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k3;

import android.net.Uri;
import ax.nf.x;
import java.util.List;
import java.util.Map;

public final class k implements r {

    private static final int[] A0;
    private static final k$a B0;
    private static final k$a C0;
    private boolean X;
    private int Y;
    private int Z;
    private int n0;
    private int o0;
    private int p0;
    private boolean q;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private x u0;
    private int v0;
    private boolean w0;
    private q$a x0;
    private int y0;
    private int z0;

    static {
        k.A0 = new int[21];
        new Object();
        new k$a(new Object());
        k.B0 = new k$a(new Object());
        new c(1);
        new k$a(new c(1));
        k.C0 = new k$a(new c(1));
        return;
    }

    public k() {
        new Object();
        new Object().s0 = 1;
        new Object().v0 = 112800;
        new g();
        new Object().x0 = new g();
        new Object().w0 = 1;
        return;
    }

    public static Constructor c() {
        Constructor var1 = k.j();
        return var1;
    }

    public static Constructor d() {
        Constructor var1 = k.k();
        return var1;
    }

    private void e(int p0, List p1) {
        new a();
        boolean var2 = p1.add(new a());
        return;
        if (1 != null && 1 != 0) {
            // jump to target [offset 69]
        }
        if (this.p0 != null && this.p0 != 0) {
            // jump to target [offset 65]
        }
        new a();
        boolean var11 = p1.add(new a());
        return;
        new a();
        boolean var14 = p1.add(new a());
        return;
        new a();
        boolean var17 = p1.add(new a());
        return;
        new a();
        boolean var20 = p1.add(new a());
        return;
        new b(1, this.x0);
        boolean var23 = p1.add(new b(1, this.x0));
        return;
        n var25 = k.C0.a(new Object[0]);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 5]
        }
        boolean var29 = p1.add(var25);
        return;
        new a(this.z0);
        boolean var32 = p1.add(new a(this.z0));
        return;
        new a();
        boolean var35 = p1.add(new a());
        return;
        if (this.u0 != null && this.u0 != 0) {
            // jump to target [offset 8]
        }
        x var40 = x.z();
        this.u0 = var40;
        new g0(0L, r7);
        new g(this.t0, this.u0);
        new e0(this.s0, r3, this.x0, new g0(0L, r7), new g(this.t0, this.u0), this.v0);
        boolean var45 = p1.add(new e0(this.s0, r3, this.x0, new g0(0L, r7), new g(this.t0, this.u0), this.v0));
        return;
        new y();
        boolean var48 = p1.add(new y());
        return;
        new d();
        boolean var51 = p1.add(new d());
        return;
        int var53 = g.l(this.y0);
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 4]
        }
        new g(this.x0, this.q0);
        boolean var58 = p1.add(new g(this.x0, this.q0));
        int var59 = l.t(this.y0);
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 3]
        }
        new l(this.x0, this.p0);
        boolean var64 = p1.add(new l(this.x0, this.p0));
        return;
        if (this.X == null || this.X == 0) {
            // jump to target [offset 3]
        }
        new d(this.r0);
        boolean var70 = p1.add(new d(this.r0));
        return;
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 3]
        }
        new e(this.x0, 0);
        boolean var76 = p1.add(new e(this.x0, 0));
        return;
        new b();
        boolean var79 = p1.add(new b());
        return;
        Integer var81 = Integer.valueOf(this.n0);
        array[idx] = var81;
        n var83 = k.B0.a(new Object[this.x0]);
        if (var83 == null || var83 == 0) {
            // jump to target [offset 6]
        }
        boolean var87 = p1.add(var83);
        return;
        new b(this.n0);
        boolean var90 = p1.add(new b(this.n0));
        return;
        if (this.X == null || this.X == 0) {
            // jump to target [offset 3]
        }
        new a(this.Z);
        boolean var96 = p1.add(new a(this.Z));
        return;
        if (this.X == null || this.X == 0) {
            // jump to target [offset 3]
        }
        new e(this.Y);
        boolean var102 = p1.add(new e(this.Y));
        return;
        new c();
        boolean var105 = p1.add(new c());
        return;
        new a();
        boolean var108 = p1.add(new a());
        return;
    }

    private static Constructor j() {
        Class var1 = Class.forName("androidx.media3.decoder.flac.FlacLibrary");
        Method var2 = var1.getMethod("isAvailable", 0);
        Object var3 = var2.invoke(0, 0);
        boolean var4 = Boolean.TRUE.equals(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 27]
        }
        Class var8 = Class.forName("androidx.media3.decoder.flac.FlacExtractor");
        Class var9 = var8.asSubclass(n.class);
        array[idx] = Integer.TYPE;
        Constructor var11 = var9.getConstructor(new Class[1]);
        return var11;
        return 0;
    }

    private static Constructor k() {
        Class var1 = d.class.asSubclass(n.class);
        Constructor var2 = var1.getConstructor(0);
        return var2;
    }

    public r a(q$a p0) {
        k var1 = this.n(p0);
        return var1;
    }

    public r b(int p0) {
        k var1 = this.f(p0);
        return var1;
    }

    public k f(int p0) {
        this.y0 = p0;
        return this;
        throw p0;
    }

    @Deprecated
    public r g(boolean p0) {
        k var1 = this.i(p0);
        return var1;
    }

    public n[] h(Uri p0, Map p1) {
        new ArrayList(r2);
        int var2 = n.b(p1);
        if (var2 == -1) {
            // jump to target [offset 8]
        }
        this.e(var2, new ArrayList(r2));
        int var7 = n.c(p0);
        if (var7 == -1) {
            // jump to target [offset 7]
        }
        if (var7 == var2) {
            // jump to target [offset 5]
        }
        this.e(var7, new ArrayList(r2));
        if (0 >= -1) {
            // jump to target [offset 14]
        }
        if (k.A0[idx] == var2) {
            // jump to target [offset 7]
        }
        if (k.A0[idx] == var7) {
            // jump to target [offset 5]
        }
        this.e(k.A0[idx], new ArrayList(r2));
        Object[] var25 = new ArrayList(r2).toArray(new n[0]);
        return var25;
        throw var25;
    }

    @Deprecated
    public k i(boolean p0) {
        this.w0 = p0;
        return this;
        throw p0;
    }

    public k l(boolean p0) {
        this.X = p0;
        return this;
        throw p0;
    }

    public k m(int p0) {
        this.z0 = p0;
        return this;
        throw p0;
    }

    public k n(q$a p0) {
        this.x0 = p0;
        return this;
        throw p0;
    }
}
