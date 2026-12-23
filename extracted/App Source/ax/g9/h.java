// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

import java.util.Collection;

public final class h {

    public static void a(boolean p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return;
        g.l(p1);
        return;
    }

    public static String b(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return p0;
        g.l("Must not be null or empty");
        return 0;
    }

    public static Collection c(Collection p0) {
        boolean var1 = p0.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return p0;
        g.l("Must not be empty.");
        return 0;
    }

    public static Object d(Object p0) {
        Object var1 = h.e(p0, "Argument must not be null");
        return var1;
    }

    public static Object e(Object p0, String p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        return p0;
        g.i(p1);
        return 0;
    }
}
