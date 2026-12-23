// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import ax.m2.f0;

final class c {

    private final float[] a;
    private final float[] b;
    private final f0 c;
    private boolean d;

    public c() {
        new Object();
        new Object().a = new float[16];
        new Object().b = new float[16];
        new f0();
        new Object().c = new f0();
        return;
    }

    public static void a(float[] p0, float[] p1) {
        n.o(p0);
        double var2 = Math.sqrt(p1[idx], r4);
        array[idx] = r4;
        array[idx] = r4;
        array[idx] = p1[idx];
        array[idx] = p1[idx];
        return;
    }

    private static void b(float[] p0, float[] p1) {
        float var1 = Matrix.length(p1[idx], p1[idx], p1[idx]);
        if (0 == null || 0 == 0) {
            // jump to target [offset 20]
        }
        double var5 = Math.toDegrees(0, r4);
        Matrix.setRotateM(p0, 0, r7, r8, r9, r10);
        return;
        n.o(p0);
        return;
    }

    public boolean c(float[] p0, long p1) {
        Object var1 = this.c.j(p1, r10);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        c.b(this.b, var1);
        if (this.d != null && this.d != 0) {
            // jump to target [offset 11]
        }
        c.a(this.a, this.b);
        this.d = 1;
        Matrix.multiplyMM(0, 0, this.a, 0, this.b, 0);
        return 1;
    }

    public void d() {
        this.c.c();
        this.d = 0;
        return;
    }

    public void e(long p0, float[] p1) {
        this.c.a(p0, r3, p1);
        return;
    }
}
