// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import androidx.media3.exoplayer.h;
import ax.j2.s;
import ax.m2.a0;
import ax.p2.g;
import java.nio.ByteBuffer;

public final class b extends h {

    private final g B0;
    private final a0 C0;
    private a D0;
    private long E0;

    public b() {
        new h(6);
        new g(1);
        new h(6).B0 = new g(1);
        new a0();
        new h(6).C0 = new a0();
        return;
    }

    private float[] h0(ByteBuffer p0) {
        int var1 = p0.remaining();
        if (var1 == 16) {
            // jump to target [offset 4]
        }
        return 0;
        byte[] var6 = 0.array();
        int var7 = 0.limit();
        this.C0.Z(var6, var7);
        int var9 = 0.arrayOffset();
        this.C0.b0(var9);
        if (0 >= 3) {
            // jump to target [offset 17]
        }
        int var14 = this.C0.z();
        float var15 = Float.intBitsToFloat(var14);
        array[idx] = var15;
        return new float[3];
    }

    private void i0() {
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 5]
        }
        this.D0.d();
        return;
    }

    public void T() {
        this.i0();
        return;
    }

    public void W(long p0, boolean p1) {
        this.E0 = -9223372036854775808L;
        this.i0();
        return;
    }

    public int a(s p0) {
        boolean var1 = "application/x-camera-motion".equals(p0.o);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        int var5 = c.k(4, 0, 0, 0);
        return var5;
        int var7 = c.k(0, 0, 0, 0);
        return var7;
    }

    public boolean b() {
        boolean var1 = this.k();
        return var1;
    }

    public void f(long p0, long p1) {
        boolean var1 = this.k();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 103]
        }
        if (r2 >= 0) {
            // jump to target [offset 93]
        }
        this.B0.j();
        p var9 = this.L();
        int var10 = this.e0(var9, this.B0, 0);
        if (var10 != -4) {
            // jump to target [offset 74]
        }
        boolean var14 = this.B0.n();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        this.E0 = this.B0.o0;
        long var19 = this.N();
        if (r3 >= 0) {
            // jump to target [offset 3]
        }
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset -61]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 3]
        }
        this.B0.v();
        Object var30 = l0.i(this.B0.Z);
        float[] var31 = this.h0(var30);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 3]
        }
        Object var35 = l0.i(this.D0);
        long var36 = this.Q();
        var35.a(this.E0, var19, var31);
        return;
    }

    public String getName() {
        return "CameraMotionRenderer";
    }

    public boolean isReady() {
        return 1;
    }

    public void z(int p0, Object p1) {
        if (p0 != 8) {
            // jump to target [offset 7]
        }
        this.D0 = p1;
        return;
        super.z(p0, p1);
        return;
    }
}
