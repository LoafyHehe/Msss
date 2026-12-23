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
        a0 var2 = new a0();
        this.a = var2;
        z var4 = new z();
        this.b = var4;
        return;
    }

    public y b(b p0, ByteBuffer p1) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 12]
        }
        long var4 = this.c.f();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 19]
        }
        g0 var8 = new g0(p0.o0, r2);
        this.c = var8;
        long var10 = var8.a(p0.o0, r2);
        byte[] var11 = p1.array();
        int var12 = p1.limit();
        this.a.Z(var11, var12);
        this.b.o(var11, var12);
        this.b.r(39);
        int var16 = this.b.h(1);
        int var17 = this.b.h(32);
        this.b.r(20);
        int var19 = this.b.h(12);
        int var20 = this.b.h(8);
        this.a.c0(14);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 49]
        }
        if (var20 == 255) {
            // jump to target [offset 38]
        }
        if (var20 == 4) {
            // jump to target [offset 28]
        }
        if (var20 == 5) {
            // jump to target [offset 16]
        }
        if (var20 == 6) {
            // jump to target [offset 4]
        }
        g var37 = g.d(this.a, this.b, p0.o0, this.c);
        d var38 = d.d(this.a, this.b, p0.o0, this.c);
        f var39 = f.d(this.a);
        a var40 = a.d(this.a, var39, this.b, p0.o0);
        e var41 = new e();
        if (var41 != null && var41 != 0) {
            // jump to target [offset 10]
        }
        y var45 = new y(new y$a[0]);
        return var45;
        new y$a[new y$a[0]][0] = var45;
        y var48 = new y(new y$a[new y$a[0]]);
        return var48;
    }
}
