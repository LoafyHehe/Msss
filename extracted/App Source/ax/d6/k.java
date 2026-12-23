// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.net.Network;
import android.net.NetworkCapabilities;

public final class k extends ConnectivityManager$NetworkCallback {

    public final l a;

    public k(l p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onCapabilitiesChanged(Network p0, NetworkCapabilities p1) {
        Class var1 = p0.getClass();
        Class var2 = p1.getClass();
        g var3 = g.e();
        StringBuilder var4 = new StringBuilder("Network capabilities changed: ");
        var4.append(p1);
        String var5 = var4.toString();
        var3.a(m.a, var5);
        b var6 = m.a(this.a.f);
        this.a.c(var6);
        return;
    }

    public final void onLost(Network p0) {
        Class var1 = p0.getClass();
        g var2 = g.e();
        var2.a(m.a, "Network connection lost");
        b var3 = m.a(this.a.f);
        this.a.c(var3);
        return;
    }
}
