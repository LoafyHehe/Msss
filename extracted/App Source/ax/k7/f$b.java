// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.f$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.net.nsd.NsdServiceInfo;

class f$b implements NsdManager$RegistrationListener {

    final String a;
    final f b;

    public f$b(f p0, String p1) {
        this.a = p1;
        this.b = p0;
        new Object();
        return;
    }

    public void onRegistrationFailed(NsdServiceInfo p0, int p1) {
        Logger var1 = f.b();
        new StringBuilder("NSD Registraction failed :");
        StringBuilder var3 = new StringBuilder("NSD Registraction failed :").append(p1);
        String var4 = new StringBuilder("NSD Registraction failed :").toString();
        var1.fine(var4);
        NsdManager$RegistrationListener var6 = f.k(this.b, 0);
        return;
    }

    public void onServiceRegistered(NsdServiceInfo p0) {
        Logger var1 = f.b();
        new StringBuilder("service registered: ");
        StringBuilder var3 = new StringBuilder("service registered: ").append(this.a);
        String var4 = new StringBuilder("service registered: ").toString();
        var1.fine(var4);
        String var6 = p0.getServiceName();
        String var7 = f.j(this.b, var6);
        return;
    }

    public void onServiceUnregistered(NsdServiceInfo p0) {
        Logger var1 = f.b();
        new StringBuilder("service unregistered: ");
        StringBuilder var3 = new StringBuilder("service unregistered: ").append(this.a);
        String var4 = new StringBuilder("service unregistered: ").toString();
        var1.fine(var4);
        NsdManager$RegistrationListener var6 = f.k(this.b, 0);
        String var7 = f.j(this.b, 0);
        return;
    }

    public void onUnregistrationFailed(NsdServiceInfo p0, int p1) {
        Logger var1 = f.b();
        new StringBuilder("NSD Unregistraction failed :");
        StringBuilder var3 = new StringBuilder("NSD Unregistraction failed :").append(p1);
        String var4 = new StringBuilder("NSD Unregistraction failed :").toString();
        var1.fine(var4);
        return;
    }
}
