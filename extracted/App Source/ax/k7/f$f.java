// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.f$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.net.nsd.NsdServiceInfo;

class f$f implements NsdManager$ResolveListener {

    final NsdManager$DiscoveryListener a;
    final f$i b;
    final f c;

    public f$f(f p0, NsdManager$DiscoveryListener p1, f$i p2) {
        this.a = p1;
        this.b = p2;
        this.c = p0;
        new Object();
        return;
    }

    public void onResolveFailed(NsdServiceInfo p0, int p1) {
        Logger var1 = f.b();
        new StringBuilder("onService resolve failed :  ");
        String var3 = p0.getServiceName();
        StringBuilder var4 = new StringBuilder("onService resolve failed :  ").append(var3);
        StringBuilder var5 = new StringBuilder("onService resolve failed :  ").append(", error: ");
        StringBuilder var6 = new StringBuilder("onService resolve failed :  ").append(p1);
        String var7 = new StringBuilder("onService resolve failed :  ").toString();
        var1.fine(var7);
        return;
    }

    public void onServiceResolved(NsdServiceInfo p0) {
        f.h(this.c, p0, this.a, this.b);
        return;
    }
}
