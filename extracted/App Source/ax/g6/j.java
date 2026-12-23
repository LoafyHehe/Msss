// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g6.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g6;

import android.net.ConnectivityManager;
import android.net.Network;

public final class j {

    public static final Network a(ConnectivityManager p0) {
        Class var1 = p0.getClass();
        Network var2 = p0.getActiveNetwork();
        return var2;
    }
}
