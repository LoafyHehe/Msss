// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.Activity;

public final class b$b {

    public static void a(Object p0) {
        p0.onSharedElementsReady();
        return;
    }

    public static void b(Activity p0, String[] p1, int p2) {
        p0.requestPermissions(p1, p2);
        return;
    }

    public static boolean c(Activity p0, String p1) {
        boolean var1 = p0.shouldShowRequestPermissionRationale(p1);
        return var1;
    }
}
