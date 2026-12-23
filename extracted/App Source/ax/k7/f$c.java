// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.f$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.net.nsd.NsdServiceInfo;

class f$c implements NsdManager$DiscoveryListener {

    final f$i a;
    final f b;

    public f$c(f p0, f$i p1) {
        this.a = p1;
        this.b = p0;
        new Object();
        return;
    }

    public void onDiscoveryStarted(String p0) {
        Logger var1 = f.b();
        var1.fine("on discovery started");
        NsdManager$DiscoveryListener var3 = f.m(this.b);
        if (var3 == this) {
            // jump to target [offset 3]
        }
        f$h var7 = f.n(this.b);
        if (var7 != f$h.Z) {
            // jump to target [offset 6]
        }
        f.p(this.b, this);
        return;
        f$h var13 = f.n(this.b);
        if (var13 != f$h.X) {
            // jump to target [offset 9]
        }
        f$h var17 = f.o(this.b, f$h.Y);
        return;
    }

    public void onDiscoveryStopped(String p0) {
        Logger var1 = f.b();
        var1.fine("on discovery stopped");
        f.l(this.b, this);
        return;
    }

    public void onServiceFound(NsdServiceInfo p0) {
        boolean var1 = f.r(this.b, this);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var6 = f.i(this.b);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 28]
        }
        String var10 = f.i(this.b);
        String var11 = p0.getServiceName();
        boolean var12 = var10.equals(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 12]
        }
        Logger var16 = f.b();
        var16.fine("Ignore this device (same name)");
        return;
        Logger var19 = f.b();
        new StringBuilder("onService Found :  ");
        String var21 = var16.getServiceName();
        StringBuilder var22 = new StringBuilder("onService Found :  ").append(var21);
        String var23 = new StringBuilder("onService Found :  ").toString();
        var19.fine(var23);
        boolean var25 = t.s1();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 8]
        }
        f.c(this.b, var16, this, this.a);
        return;
        f.d(this.b, var16, this, this.a);
        return;
    }

    public void onServiceLost(NsdServiceInfo p0) {
        boolean var1 = f.r(this.b, this);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        String var6 = f.i(this.b);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 28]
        }
        String var10 = f.i(this.b);
        String var11 = p0.getServiceName();
        boolean var12 = var10.equals(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 12]
        }
        Logger var16 = f.b();
        var16.fine("Ignore this device on lost (same name)");
        return;
        Logger var19 = f.b();
        new StringBuilder("onService Lost :  ");
        String var21 = var16.getServiceName();
        StringBuilder var22 = new StringBuilder("onService Lost :  ").append(var21);
        StringBuilder var23 = new StringBuilder("onService Lost :  ").append(",");
        InetAddress var24 = f.e(this.b, var16);
        StringBuilder var25 = new StringBuilder("onService Lost :  ").append(var24);
        StringBuilder var26 = new StringBuilder("onService Lost :  ").append(",");
        int var27 = var16.getPort();
        StringBuilder var28 = new StringBuilder("onService Lost :  ").append(var27);
        String var29 = new StringBuilder("onService Lost :  ").toString();
        var19.fine(var29);
        String var31 = var16.getServiceName();
        NsdManager$DiscoveryListener var32 = f.m(this.b);
        f.f(this.b, var31);
        Handler var34 = f.a(this.b);
        new f$c$a(this, var32, this.a, var31);
        v.a0(var34, new f$c$a(this, var32, this.a, var31));
        return;
    }

    public void onStartDiscoveryFailed(String p0, int p1) {
        Logger var1 = f.b();
        new StringBuilder("onStartDiscovery failed : ");
        StringBuilder var3 = new StringBuilder("onStartDiscovery failed : ").append(p1);
        String var4 = new StringBuilder("onStartDiscovery failed : ").toString();
        var1.fine(var4);
        f.l(this.b, this);
        return;
    }

    public void onStopDiscoveryFailed(String p0, int p1) {
        Logger var1 = f.b();
        new StringBuilder("onStopDiscovery failed : ");
        StringBuilder var3 = new StringBuilder("onStopDiscovery failed : ").append(p1);
        String var4 = new StringBuilder("onStopDiscovery failed : ").toString();
        var1.fine(var4);
        NsdManager$DiscoveryListener var6 = f.m(this.b);
        if (var6 != this) {
            // jump to target [offset 25]
        }
        f$h var10 = f.n(this.b);
        if (var10 != f$h.Z) {
            // jump to target [offset 15]
        }
        f$h var14 = f.o(this.b, f$h.Y);
        f$j var15 = f.q(this.b, 0);
        return;
    }
}
