// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a4.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a4;

import ax.j2.y;
import ax.m2.a0;
import ax.m2.g0;
import ax.m2.z;
import ax.t3.b;
import ax.t3.c;
import java.nio.ByteBuffer;

public final class c extends c {

    private final a0 a;
    private final z b;
    private g0 c;

    public c() {
        super();
        a0 var1 = new a0();
        this.a = var1;
        z var2 = new z();
        this.b = var2;
        return;
    }

    public y b(b p0, ByteBuffer p1) {
        if (this.c != null) {
            long var1 = this.c.f();
            if (this.c == null) { break; }
        }
        g0 var2 = new g0(p0.o0, r2);
        this.c = var2;
        long var3 = var2.a((p0.o0 - p0.s0), r2);
        byte[] var4 = p1.array();
        int var5 = p1.limit();
        this.a.Z(var4, var5);
        this.b.o(var4, var5);
        this.b.r(39);
        int var6 = this.b.h(1);
        int var7 = this.b.h(32);
        this.b.r(20);
        int var8 = this.b.h(12);
        int var9 = this.b.h(8);
        this.a.c0(14);
        if (var9 != 0) {
            if (var9 != 255) {
                if (var9 != 4) {
                    if (var9 != 5) {
                        if (var9 != 6) {
                        } else {
                            g var10 = g.d(this.a, ((this.b << 32) | this.b), (p0.o0 - p0.s0), this.c);
                            d var11 = d.d(this.a, ((this.b << 32) | this.b), (p0.o0 - p0.s0), this.c);
                            f var12 = f.d(this.a);
                            a var13 = a.d(this.a, var8, ((this.b << 32) | this.b), (p0.o0 - p0.s0));
                            e var14 = new e();
                        }
                    }
                }
            }
        }
        if (var14 == null) {
            y var15 = new y(new y$a[0]);
            return var15;
        }
        new y$a[1][0] = var14;
        y var16 = new y(new y$a[1]);
        return var16;
    }
}
