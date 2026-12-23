// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d3.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d3;

import ax.j2.s;
import ax.o2.f;
import ax.o2.j;

public abstract class c extends b {

    private byte[] j;
    private boolean k;

    public c(f p0, j p1, int p2, s p3, int p4, Object p5, byte[] p6) {
        new b(p0, p1, p2, p3, p4, p5, -9223372036854775807L, r8, -9223372036854775807L, r10);
        if (p6 != null && p6 != 0) {
            // jump to target [offset 5]
        }
        this.j = p6;
        return;
    }

    private void i(int p0) {
        if (r1 >= p0) {
            // jump to target [offset 11]
        }
        byte[] var4 = Arrays.copyOf(this.j, p0);
        this.j = var4;
        return;
    }

    public final void b() {
        long var1 = this.i.b(this.b);
        if (0 == -1) {
            // jump to target [offset 25]
        }
        if (this.k != null && this.k != 0) {
            // jump to target [offset 21]
        }
        this.i(0);
        int var9 = this.i.read(this.j, 0, 16384);
        if (var9 == -1) {
            // jump to target [offset -20]
        }
        if (this.k != null && this.k != 0) {
            // jump to target [offset 7]
        }
        this.g(this.j, 0);
        i.a(this.i);
        return;
        i.a(this.i);
        throw this.i;
    }

    public final void c() {
        this.k = 1;
        return;
    }

    public abstract void g(byte[] p0, int p1);

    public byte[] h() {
        return this.j;
    }
}
