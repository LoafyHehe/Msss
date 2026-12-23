// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j7 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import ax.fc.c;

public final class j7 implements ServiceConnection, b$a, b$b {

    public q1 X;
    public final k7 Y;
    public boolean q;

    public j7(k7 p0) {
        super();
        this.Y = p0;
        return;
    }

    public final void a() {
        this.Y.i();
        if (this.q) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.w0.a("Connection attempt already in progress");
            return;
        } else {
            if (this.X != null) {
                boolean var2 = this.X.f();
                if (!var2) {
                    boolean var3 = this.X.a();
                    if (!var3) { break; }
                }
                d3.m(this.Y.q.o0);
                this.Y.q.o0.w0.a("Already awaiting connection attempt");
                return;
            }
            Looper var4 = Looper.getMainLooper();
            b1 var5 = g.a(this.Y.q.q);
            b var6 = new b(this.Y.q.q, var4, var5, g.b, 93, this, this, null);
            this.X = var6;
            d3.m(this.Y.q.o0);
            this.Y.q.o0.w0.a("Connecting to remote service");
            this.q = true;
            k.g(this.X);
            this.X.q();
            return;
        }
        throw var1;
    }

    public final void n() {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        k.g(this.X);
        IInterface var1 = this.X.w();
        d3.m(this.Y.q.p0);
        d4 var2 = new d4(this, var1);
        this.Y.q.p0.r(var2);
        this.X = null;
        this.q = false;
        return;
        throw var3;
    }

    public final void onServiceConnected(ComponentName p0, IBinder p1) {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        if (p1 == null) {
            this.q = false;
            d3.m(this.Y.q.o0);
            this.Y.q.o0.o0.a("Service connected with null binder");
            return;
        } else {
            String var2 = p1.getInterfaceDescriptor();
            boolean var3 = "com.google.android.gms.measurement.internal.IMeasurementService".equals(var2);
            if (var3) {
                IInterface var4 = p1.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                if ((var4 instanceof e1)) {
                } else {
                    b1 var5 = new b1(p1);
                    continue;
                }
                d3.m(this.Y.q.o0);
                this.Y.q.o0.w0.a("Bound to IMeasurementService interface");
            } else {
                d3.m(this.Y.q.o0);
                this.Y.q.o0.o0.b(var2, "Got binder with a wrong descriptor");
                d3.m(this.Y.q.o0);
                this.Y.q.o0.o0.a("Service connect failed to get IMeasurementService");
            }
            if (var4 == null) {
                this.q = false;
                a var6 = a.a();
                var6.b(this.Y.q.q, this.Y.Y);
            } else {
                d3.m(this.Y.q.p0);
                x var7 = new x(this, var4, 3);
                this.Y.q.p0.r(var7);
            }
            return;
        }
        throw var1;
    }

    public final void onServiceDisconnected(ComponentName p0) {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.v0.a("Service disconnected");
        d3.m(this.Y.q.p0);
        l5 var1 = new l5(this, p0, 1);
        this.Y.q.p0.r(var1);
        return;
    }

    public final void r(c p0) {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        if (this.Y.q.o0 != null) {
            if (this.Y.q.o0.X) {
            } else {
            }
        }
        if (0 != 0) {
            0.w0.b(p0, "Service connection failed");
        }
        this.q = false;
        this.X = null;
        d3.m(this.Y.q.p0);
        i7 var1 = new i7(this, p0);
        this.Y.q.p0.r(var1);
        return;
        throw var2;
    }

    public final void w(int p0) {
        d3.m(this.Y.q.p0);
        this.Y.q.p0.n();
        d3.m(this.Y.q.o0);
        this.Y.q.o0.v0.a("Service connection suspended");
        d3.m(this.Y.q.p0);
        f7 var1 = new f7(this, 0);
        this.Y.q.p0.r(var1);
        return;
    }
}
