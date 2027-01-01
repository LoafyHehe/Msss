// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.Context;
import android.net.ConnectivityManager;

public final class v {

    public final ConnectivityManager a;
    public int b;
    public final u c;

    public v(Context p0) {
        super();
        this.b = 0;
        u var1 = new u(this);
        this.c = var1;
        Object var2 = p0.getSystemService("connectivity");
        this.a = var2;
        if (var2 == null) {
            t.Log(6, "NetworkConnectivity: ConnectivityManager not found");
            return;
        }
        Network var3 = var2.getActiveNetwork();
        if (var3 != null) {
            NetworkCapabilities var4 = var2.getNetworkCapabilities(var3);
            if (var4 != null) {
                boolean var5 = var4.hasTransport(0);
                if (!(var5)) {
                }
            }
        }
        this.b = 2;
        var2.registerDefaultNetworkCallback(var1);
        return;
    }

    public final void a() {
        if (this.a == null) {
            return;
        }
        this.a.unregisterNetworkCallback(this.c);
        return;
    }
}
