// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.AppOpsManager;
import android.content.Context;

public final class h {

    public static int a(AppOpsManager p0, String p1, int p2, String p3) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        int var5 = 1.checkOpNoThrow(p1, p2, p3);
        return var5;
    }

    public static String b(Context p0) {
        String var1 = p0.getOpPackageName();
        return var1;
    }

    public static AppOpsManager c(Context p0) {
        Object var1 = p0.getSystemService(AppOpsManager.class);
        return var1;
    }
}
