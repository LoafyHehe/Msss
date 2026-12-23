// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k0.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k0;

import ax.a0.s;
import ax.x0.e;
import java.util.ArrayList;
import java.util.HashSet;

public final class a {

    public final e a;
    public final s b;
    public final ArrayList c;
    public final HashSet d;

    public a() {
        new Object();
        new e(10);
        new Object().a = new e(10);
        new s();
        new Object().b = new s();
        new ArrayList();
        new Object().c = new ArrayList();
        new HashSet();
        new Object().d = new HashSet();
        return;
    }

    public final void a(Object p0, ArrayList p1, HashSet p2) {
        boolean var1 = p1.contains(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var6 = p2.contains(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 39]
        }
        boolean var10 = p2.add(p0);
        Object var11 = this.b.get(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 19]
        }
        int var15 = var11.size();
        if (0 >= var15) {
            // jump to target [offset 12]
        }
        Object var19 = var11.get(0);
        this.a(var19, p1, p2);
        boolean var21 = p2.remove(p0);
        boolean var22 = p1.add(p0);
        return;
        u.p("This graph contains cyclic dependencies");
        return;
    }
}
