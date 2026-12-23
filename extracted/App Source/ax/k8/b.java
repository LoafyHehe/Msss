// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k8.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k8;

import android.net.Uri;

public final class b {

    public static boolean a(Uri p0) {
        boolean var1 = b.b(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        boolean var5 = b.e(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean b(Uri p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 28]
        }
        String var4 = p0.getScheme();
        boolean var5 = "content".equals(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 16]
        }
        String var9 = p0.getAuthority();
        boolean var10 = "media".equals(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean c(Uri p0) {
        boolean var1 = b.b(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        boolean var5 = b.e(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean d(int p0, int p1) {
        if (p0 > 512) {
            // jump to target [offset 8]
        }
        if (p1 > 384) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static boolean e(Uri p0) {
        List var1 = p0.getPathSegments();
        boolean var2 = var1.contains("video");
        return var2;
    }
}
