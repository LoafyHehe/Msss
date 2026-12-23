// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ed.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ed;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import ax.dd.f;
import ax.hc.h0;
import ax.ic.c;
import ax.ic.f;

public final class a extends f implements f {

    public final boolean B;
    public final c C;
    public final Bundle D;
    public final Integer E;

    public a(Context p0, Looper p1, c p2, Bundle p3, d$a p4, d$b p5) {
        new f(p0, p1, 44, p2, p4, p5);
        this.B = 1;
        this.C = p2;
        this.D = p3;
        this.E = p2.h;
        return;
    }

    public final int i() {
        return 12451000;
    }

    public final void n(h0 p0) {
        if (this.C.a == null || this.C.a == 0) {
            // jump to target [offset 3]
        }
        new Account("<<default account>>", "com.google");
        boolean var5 = "<<default account>>".equals(new Account("<<default account>>", "com.google").name);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 15]
        }
        b var9 = b.a(this.c);
        GoogleSignInAccount var10 = var9.b();
        k.g(this.E);
        int var12 = this.E.intValue();
        new a0(2, new Account("<<default account>>", "com.google"), var12, 0);
        IInterface var14 = this.w();
        new i(1, new a0(2, new Account("<<default account>>", "com.google"), var12, 0));
        Parcel var16 = Parcel.obtain();
        var16.writeInterfaceToken(var14.f);
        var16.writeInt(1);
        new i(1, new a0(2, new Account("<<default account>>", "com.google"), var12, 0)).writeToParcel(var16, 0);
        var16.writeStrongBinder(p0);
        Parcel var21 = Parcel.obtain();
        boolean var22 = var14.e.transact(12, var16, var21, 0);
        var21.readException();
        var16.recycle();
        var21.recycle();
        return;
        var16.recycle();
        var21.recycle();
        throw var14.e;
        int var30 = Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
        new c(8, 0);
        new k(1, new c(8, 0), 0);
        new o3(p0, new k(1, new c(8, 0), 0), 3);
        boolean var34 = p0.f.post(new o3(p0, new k(1, new c(8, 0), 0), 3));
        return;
        int var36 = Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", var14.e);
        return;
    }

    public final boolean o() {
        return this.B;
    }

    public final void p() {
        new b$d(this);
        this.e(new b$d(this));
        return;
    }

    public final IInterface r(IBinder p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        IInterface var5 = 0.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if ((var5 instanceof f) == null || (var5 instanceof f) == 0) {
            // jump to target [offset 5]
        }
        return var5;
        new a(0, "com.google.android.gms.signin.internal.ISignInService");
        return new a(0, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final Bundle u() {
        String var1 = this.c.getPackageName();
        boolean var2 = var1.equals(this.C.e);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 9]
        }
        this.D.putString("com.google.android.gms.signin.internal.realClientPackageName", this.C.e);
        return this.D;
    }

    public final String x() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public final String y() {
        return "com.google.android.gms.signin.service.START";
    }
}
