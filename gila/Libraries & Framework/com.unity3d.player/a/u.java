// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.net.Network;
import android.net.NetworkCapabilities;

public final class u extends ConnectivityManager$NetworkCallback {

    public final v a;

    public u(v p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onCapabilitiesChanged(Network p0, NetworkCapabilities p1) {
        super.onCapabilitiesChanged(p0, p1);
        boolean var1 = p1.hasTransport(0);
        if (var1) {
            this.a.b = 1;
            return;
        }
        this.a.b = 2;
        return;
    }

    public final void onLost(Network p0) {
        super.onLost(p0);
        this.a.b = 0;
        return;
    }

    public final void onUnavailable() {
        super.onUnavailable();
        this.a.b = 0;
        return;
    }
}
