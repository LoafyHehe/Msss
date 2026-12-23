// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.util.List;

public final class g {

    public static final List c;
    public final String a;
    public final String b;

    static {
        List var1 = Arrays.asList(tmp);
        List var2 = DesugarCollections.unmodifiableList(var1);
        g.c = var2;
        return;
    }

    public g(String p0, String p1) {
        new Object();
        Object var2 = Objects.requireNonNull(p0);
        new Object().a = p0;
        Object var4 = Objects.requireNonNull(p1);
        new Object().b = p1;
        return;
    }

    public static int a(String p0) {
        boolean var1 = g.d(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        return 2131231072;
        boolean var6 = g.c(2131231072);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        return 2131231154;
        return 0;
    }

    public static boolean c(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 18]
        }
        boolean var4 = g.d(p0);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 12]
        }
        boolean var8 = "temporary_playlist".equals(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean d(String p0) {
        boolean var1 = g.c.contains(p0);
        return var1;
    }

    public boolean b() {
        boolean var1 = g.c(this.a);
        return var1;
    }

    public boolean e() {
        boolean var1 = "temporary_playlist".equals(this.a);
        return var1;
    }
}
