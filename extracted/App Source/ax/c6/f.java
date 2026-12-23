// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c6.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c6;

import ax.f6.z;

public final class f extends c {

    public static final String f;

    static {
        String var1 = g.g("NetworkNotRoamingCtrlr");
        f.f = var1;
        return;
    }

    public final boolean b(z p0) {
        Class var1 = p0.getClass();
        if (p0.j.a == h.Z) {
            return true;
        }
        return false;
    }

    public final boolean c(Object p0) {
        Class var1 = p0.getClass();
        if (Build$VERSION.SDK_INT < 24) {
            g var2 = g.e();
            var2.a(f.f, "Not-roaming network constraint is not supported before API 24, only checking for connected state.");
            if (p0.a) { break; }
        } else {
            if (p0.a) {
                if (!p0.d) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
