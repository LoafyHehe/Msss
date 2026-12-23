// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e3.g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e3;

import ax.h4.g;
import ax.h4.k;
import ax.j2.s;

class g$a implements g {

    private final g b;

    public g$a() {
        new Object();
        new g();
        new Object().b = new g();
        return;
    }

    public boolean a(s p0) {
        boolean var1 = this.b.a(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 29]
        }
        boolean var5 = Objects.equals(p0.o, "application/cea-608");
        if (var5 != null && var5 != 0) {
            // jump to target [offset 21]
        }
        boolean var9 = Objects.equals(p0.o, "application/x-mp4-cea-608");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 13]
        }
        boolean var13 = Objects.equals(p0.o, "application/cea-708");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public k b(s p0) {
        if (p0.o == null || p0.o == 0) {
            // jump to target [offset 67]
        }
        int var4 = p0.o.hashCode();
        boolean var5 = p0.o.equals("application/cea-708");
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        boolean var9 = p0.o.equals("application/cea-608");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        boolean var13 = p0.o.equals("application/x-mp4-cea-608");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        new c(p0.L, p0.r);
        return new c(p0.L, p0.r);
        new a(new c(p0.L, p0.r), p0.r.L, 16000L, r3);
        return new a(new c(p0.L, p0.r), p0.r.L, 16000L, r3);
        boolean var21 = this.b.a(p0.r.L);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 28]
        }
        q var25 = this.b.c(p0.r.L);
        Class var26 = var25.getClass();
        String var27 = var26.getSimpleName();
        String var28 = var27.concat("Decoder");
        new b(var28, var25);
        return new b(var28, var25);
        String var31 = e.a("Attempted to create decoder for unsupported MIME type: ", new b(var28, var25));
        g.l(var31);
        return 0;
    }
}
