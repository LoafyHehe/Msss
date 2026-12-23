// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a4.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a4;

import ax.m2.a0;
import java.util.List;

public final class f extends b {

    public final List a;

    private f(List p0) {
        new b();
        List var2 = DesugarCollections.unmodifiableList(p0);
        new b().a = var2;
        return;
    }

    public static f d(a0 p0) {
        int var1 = p0.M();
        new ArrayList(var1);
        if (0 >= var1) {
            // jump to target [offset 12]
        }
        f$c var6 = f$c.a(p0);
        boolean var7 = new ArrayList(var1).add(var6);
        new f(new ArrayList(var1));
        return new f(new ArrayList(var1));
    }
}
