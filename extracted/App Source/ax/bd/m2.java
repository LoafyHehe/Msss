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
        new Object();
        Object var2 = Objects.requireNonNull(p0);
        new Object().X = p0;
        new Object().q = p1;
        return;
    }

    public final void onServiceConnected(ComponentName p0, IBinder p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 66]
        }
        IInterface var4 = p1.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        if ((var4 instanceof p0) == null || (var4 instanceof p0) == 0) {
            // jump to target [offset 5]
        }
        new k0(p1, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        d3.m(this.X.a.o0);
        this.X.a.o0.w0.a("Install Referrer Service connected");
        d3.m(this.X.a.p0);
        new l2(this, new k0(p1, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"), this);
        this.X.a.p0.r(new l2(this, new k0(p1, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"), this));
        return;
        d3.m(this.X.a.o0);
        this.X.a.o0.r0.b(this.X.a.p0, "Exception occurred while calling Install Referrer API");
        return;
        d3.m(this.X.a.o0.r0.a.o0);
        this.X.a.o0.r0.a.o0.r0.a("Install Referrer connection returned with null binder");
        return;
    }

    public final void onServiceDisconnected(ComponentName p0) {
        d3.m(this.X.a.o0);
        this.X.a.o0.w0.a("Install Referrer Service disconnected");
        return;
    }
}
