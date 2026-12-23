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
        super();
        List var1 = DesugarCollections.unmodifiableList(p0);
        this.a = var1;
        return;
    }

    public static f d(a0 p0) {
        int var1 = p0.M();
        ArrayList var2 = new ArrayList(var1);
        if (0 < var1) {
            f$c var3 = f$c.a(p0);
            boolean var4 = var2.add(var3);
            continue;
        }
        f var5 = new f(var2);
        return var5;
    }
}
