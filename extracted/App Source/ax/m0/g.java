// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.AppOpsManager;
import android.content.Context;

public final class g {

    public static Object a(Context p0, Class p1) {
        Object var1 = p0.getSystemService(p1);
        return var1;
    }

    public static int b(AppOpsManager p0, String p1, String p2) {
        int var1 = p0.noteProxyOp(p1, p2);
        return var1;
    }

    public static int c(AppOpsManager p0, String p1, String p2) {
        int var1 = p0.noteProxyOpNoThrow(p1, p2);
        return var1;
    }

    public static String d(String p0) {
        String var1 = AppOpsManager.permissionToOp(p0);
        return var1;
    }
}
