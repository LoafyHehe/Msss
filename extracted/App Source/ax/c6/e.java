// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c6.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c6;

import ax.f6.z;

public final class e extends c {

    public static final String f;

    static {
        String var1 = g.g("NetworkMeteredCtrlr");
        e.f = var1;
        return;
    }

    public final boolean b(z p0) {
        Class var1 = p0.getClass();
        if (p0.j.a == h.n0) {
            return true;
        }
        return false;
    }

    public final boolean c(Object p0) {
        Class var1 = p0.getClass();
        if (Build$VERSION.SDK_INT < 26) {
            g var2 = g.e();
            var2.a(e.f, "Metered network constraint is not supported before API 26, only checking for connected state.");
            if (p0.a) { break; }
        } else {
            if (p0.a) {
                if (!p0.c) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
