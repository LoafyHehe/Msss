// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.net.ConnectivityManager;
import ax.b6.b;

public final class m {

    public static final String a;

    static {
        String var1 = g.g("NetworkStateTracker");
        m.a = var1;
        return;
    }

    public static final b a(ConnectivityManager p0) {
        Class var1 = p0.getClass();
        NetworkInfo var2 = p0.getActiveNetworkInfo();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 10]
        }
        boolean var6 = var2.isConnected();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        if (Build$VERSION.SDK_INT >= 23) {
            // jump to target [offset 4]
        }
        Network var13 = j.a(p0);
        NetworkCapabilities var14 = i.a(p0, var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset -10]
        }
        boolean var18 = i.b(var14, 16);
        g var19 = g.e();
        var19.d(m.a, "Unable to validate active network", var18);
        boolean var21 = p0.isActiveNetworkMetered();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        boolean var25 = var2.isRoaming();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 3]
        }
        new b(0, var18, var21, 0);
        return new b(0, var18, var21, 0);
    }
}
