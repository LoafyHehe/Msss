// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.n0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import ax.nf.x;
import java.util.List;

public final class n0 {

    public static final n0 b;
    private static final String c;
    private final x a;

    static {
        x var1 = x.z();
        new n0(var1);
        n0.b = new n0(var1);
        String var4 = l0.G0(0);
        n0.c = var4;
        return;
    }

    public n0(List p0) {
        new Object();
        x var2 = x.t(p0);
        new Object().a = var2;
        return;
    }

    public x a() {
        return this.a;
    }

    public boolean b() {
        boolean var1 = this.a.isEmpty();
        return var1;
    }

    public boolean c(int p0) {
        int var1 = this.a.size();
        if (0 >= var1) {
            // jump to target [offset 27]
        }
        Object var5 = this.a.get(0);
        boolean var6 = var5.f();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 10]
        }
        int var10 = var5.d();
        if (var10 != p0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean d(int p0) {
        boolean var1 = this.e(p0, 0);
        return var1;
    }

    public boolean e(int p0, boolean p1) {
        int var1 = this.a.size();
        if (0 >= var1) {
            // jump to target [offset 35]
        }
        Object var5 = this.a.get(0);
        int var6 = var5.d();
        if (var6 != p0) {
            // jump to target [offset 18]
        }
        Object var10 = this.a.get(0);
        boolean var11 = var10.h(p1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 4]
        }
        return 1;
        if (1 == null || 1 == 0) {
            // jump to target [offset 22]
        }
        Class var8 = 1.getClass();
        if (n0.class == var8) {
            // jump to target [offset 3]
        }
        boolean var12 = this.a.equals(1.a);
        return var12;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        return var1;
    }
}
