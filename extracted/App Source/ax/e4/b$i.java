// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e4.b$i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e4;

import ax.j2.s;
import ax.m2.a0;

final class b$i implements b$f {

    private final int a;
    private final int b;
    private final a0 c;

    public b$i(d$c p0, s p1) {
        new Object();
        new Object().c = p0.b;
        p0.b.b0(12);
        int var4 = p0.b.Q();
        boolean var5 = "audio/raw".equals(p1.o);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 44]
        }
        int var9 = l0.m0(p1.I, p1.G);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 6]
        }
        if (p1.I == null || p1.I == 0) {
            // jump to target [offset 30]
        }
        new StringBuilder("Audio sample size mismatch. stsd sample size: ");
        StringBuilder var17 = new StringBuilder("Audio sample size mismatch. stsd sample size: ").append(var9);
        StringBuilder var18 = new StringBuilder("Audio sample size mismatch. stsd sample size: ").append(", stsz sample size: ");
        StringBuilder var19 = new StringBuilder("Audio sample size mismatch. stsd sample size: ").append(var4);
        String var20 = new StringBuilder("Audio sample size mismatch. stsd sample size: ").toString();
        s.h("BoxParsers", var20);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        new Object().a = -1;
        int var26 = p0.b.Q();
        new Object().b = var26;
        return;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        if (this.a != -1) {
            // jump to target [offset 8]
        }
        int var4 = this.c.Q();
        return var4;
    }
}
