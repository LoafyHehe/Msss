// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import android.net.ConnectivityManager;

public final class k {

    public static final void a(ConnectivityManager p0, ConnectivityManager$NetworkCallback p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        p0.registerDefaultNetworkCallback(p1);
        return;
    }
}
