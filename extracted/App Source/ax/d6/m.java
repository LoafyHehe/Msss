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
        if (var2 != null) {
            boolean var3 = var2.isConnected();
            if (var3) {
            } else {
            }
        }
        if (Build$VERSION.SDK_INT < 23) {
        } else {
            Network var4 = j.a(p0);
            NetworkCapabilities var5 = i.a(p0, var4);
            if (var5 == null) { continue; }
            boolean var6 = i.b(var5, 16);
            g var8 = g.e();
            var8.d(m.a, "Unable to validate active network", var7);
            continue;
        }
        boolean var9 = p0.isActiveNetworkMetered();
        if (var2 != null) {
            boolean var10 = var2.isRoaming();
            if (!var10) {
            } else {
            }
        }
        b var11 = new b(false, false, var9, false);
        return var11;
    }
}
