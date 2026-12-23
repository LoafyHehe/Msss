// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import java.util.HashSet;

public final class w {

    private static final HashSet a;
    private static String b;

    static {
        new HashSet();
        w.a = new HashSet();
        w.b = "media3.common";
        return;
    }

    private w() {
        new Object();
        return;
    }

    public static void a(String p0) {
        boolean var1 = w.a.add(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 29]
        }
        new StringBuilder();
        StringBuilder var6 = new StringBuilder().append(w.b);
        StringBuilder var7 = new StringBuilder().append(", ");
        StringBuilder var8 = new StringBuilder().append(p0);
        String var9 = new StringBuilder().toString();
        w.b = var9;
        return;
        throw var9;
    }

    public static String b() {
        return w.b;
        throw w.b;
    }
}
