// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

public final class i {

    public static final NetworkCapabilities a(ConnectivityManager p0, Network p1) {
        Class var1 = p0.getClass();
        NetworkCapabilities var2 = p0.getNetworkCapabilities(p1);
        return var2;
    }

    public static final boolean b(NetworkCapabilities p0, int p1) {
        Class var1 = p0.getClass();
        boolean var2 = p0.hasCapability(p1);
        return var2;
    }

    public static final void c(ConnectivityManager p0, ConnectivityManager$NetworkCallback p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        p0.unregisterNetworkCallback(p1);
        return;
    }
}
