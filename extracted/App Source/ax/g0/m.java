// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g0.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g0;

import java.util.ArrayList;

public final class m {

    public p a;
    public ArrayList b;

    public static long a(f p0, long p1) {
        if ((p0.d instanceof k) == null || (p0.d instanceof k) == 0) {
            // jump to target [offset 3]
        }
        return p1;
        int var5 = p0.k.size();
        if (0 >= var5) {
            // jump to target [offset 34]
        }
        Object var9 = p0.k.get(0);
        if ((var9 instanceof f) == null || (var9 instanceof f) == 0) {
            // jump to target [offset 21]
        }
        if (var9.d != p0.d) {
            // jump to target [offset 3]
        }
        long var16 = m.a(var9, var9.f, r8);
        long var17 = Math.min(p1, r5, var16, var9.f);
        if (p0 != p0.d.i) {
            // jump to target [offset 24]
        }
        long var21 = p0.d.j();
        long var22 = m.a(p0.d.h, p1, r11);
        long var23 = Math.min(var17, r5, var22, p0.d.i);
        long var24 = Math.min(var23, p0.d.i, p1, r11);
        return var24;
        return var17;
    }

    public static long b(f p0, long p1) {
        if ((p0.d instanceof k) == null || (p0.d instanceof k) == 0) {
            // jump to target [offset 3]
        }
        return p1;
        int var5 = p0.k.size();
        if (0 >= var5) {
            // jump to target [offset 34]
        }
        Object var9 = p0.k.get(0);
        if ((var9 instanceof f) == null || (var9 instanceof f) == 0) {
            // jump to target [offset 21]
        }
        if (var9.d != p0.d) {
            // jump to target [offset 3]
        }
        long var16 = m.b(var9, var9.f, r8);
        long var17 = Math.max(p1, r5, var16, var9.f);
        if (p0 != p0.d.h) {
            // jump to target [offset 24]
        }
        long var21 = p0.d.j();
        long var22 = m.b(p0.d.i, var21, p0.d.h);
        long var23 = Math.max(var17, r5, var22, p1);
        long var24 = Math.max(var23, p1, var21, p0.d.h);
        return var24;
        return var17;
    }
}
