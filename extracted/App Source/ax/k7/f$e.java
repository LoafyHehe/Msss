// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.f$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.net.nsd.NsdServiceInfo;

class f$e implements NsdManager$ServiceInfoCallback {

    final String a;
    final NsdManager$DiscoveryListener b;
    final NsdServiceInfo c;
    final f$i d;
    final f e;

    public f$e(f p0, String p1, NsdManager$DiscoveryListener p2, NsdServiceInfo p3, f$i p4) {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p0;
        new Object();
        return;
    }

    public void onServiceInfoCallbackRegistrationFailed(int p0) {
        Logger var1 = f.b();
        new StringBuilder("onService info callback registration failed :  ");
        StringBuilder var3 = new StringBuilder("onService info callback registration failed :  ").append(this.a);
        StringBuilder var4 = new StringBuilder("onService info callback registration failed :  ").append(", error: ");
        StringBuilder var5 = new StringBuilder("onService info callback registration failed :  ").append(p0);
        String var6 = new StringBuilder("onService info callback registration failed :  ").toString();
        var1.fine(var6);
        f.g(this.e, this.a, this);
        boolean var9 = f.r(this.e, this.b);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        f.d(this.e, this.c, this.b, this.d);
        return;
    }

    public void onServiceInfoCallbackUnregistered() {
        f.g(this.e, this.a, this);
        return;
    }

    public void onServiceLost() {
        f.g(this.e, this.a, this);
        boolean var2 = f.r(this.e, this.b);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        this.d.b(this.a);
        return;
    }

    public void onServiceUpdated(NsdServiceInfo p0) {
        f.h(this.e, p0, this.b, this.d);
        return;
    }
}
