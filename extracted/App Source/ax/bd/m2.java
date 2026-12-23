// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.m2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

public final class m2 implements ServiceConnection {

    public final n2 X;
    public final String q;

    public m2(n2 p0, String p1) {
        super();
        Object var1 = Objects.requireNonNull(p0);
        this.X = p0;
        this.q = p1;
        return;
    }

    public final void onServiceConnected(ComponentName p0, IBinder p1) {
        if (p1 != null) {
            IInterface var1 = p1.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if ((var1 instanceof p0)) {
            } else {
                k0 var2 = new k0(p1, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            }
            d3.m(this.X.a.o0);
            this.X.a.o0.w0.a("Install Referrer Service connected");
            d3.m(this.X.a.p0);
            l2 var3 = new l2(this, var2, this);
            this.X.a.p0.r(var3);
            return;
            d3.m(this.X.a.o0);
            this.X.a.o0.r0.b(var4, "Exception occurred while calling Install Referrer API");
            return;
        }
        d3.m(this.X.a.o0);
        this.X.a.o0.r0.a("Install Referrer connection returned with null binder");
        return;
    }

    public final void onServiceDisconnected(ComponentName p0) {
        d3.m(this.X.a.o0);
        this.X.a.o0.w0.a("Install Referrer Service disconnected");
        return;
    }
}
