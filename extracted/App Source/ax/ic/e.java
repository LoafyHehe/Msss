// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import ax.fc.e;
import ax.jc.a;
import com.google.android.gms.common.api.Scope;

public final class e extends a {

    public static final Parcelable$Creator CREATOR;
    public static final Scope[] x0;
    public static final e[] y0;
    public final int X;
    public final int Y;
    public String Z;
    public IBinder n0;
    public Scope[] o0;
    public Bundle p0;
    public final int q;
    public Account q0;
    public e[] r0;
    public e[] s0;
    public final boolean t0;
    public final int u0;
    public boolean v0;
    public final String w0;

    static {
        new Object();
        e.CREATOR = new Object();
        e.x0 = new Scope[0];
        e.y0 = new e[0];
        return;
    }

    public e(int p0, int p1, int p2, String p3, IBinder p4, Scope[] p5, Bundle p6, Account p7, e[] p8, e[] p9, boolean p10, int p11, boolean p12, String p13) {
        new a();
        if (p5 != null && p5 != 0) {
            // jump to target [offset 4]
        }
        if (p6 != null && p6 != 0) {
            // jump to target [offset 7]
        }
        new Bundle();
        if (p8 != null && p8 != 0) {
            // jump to target [offset 3]
        }
        if (p9 != null && p9 != 0) {
            // jump to target [offset 3]
        }
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        boolean var18 = "com.google.android.gms".equals(p3);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 5]
        }
        new a().Z = "com.google.android.gms";
        new a().Z = p3;
        if (p0 >= 2) {
            // jump to target [offset 56]
        }
        if (p4 == null || p4 == 0) {
            // jump to target [offset 50]
        }
        IInterface var30 = p4.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if ((var30 instanceof h) == null || (var30 instanceof h) == 0) {
            // jump to target [offset 5]
        }
        new a(p4, "com.google.android.gms.common.internal.IAccountAccessor");
        long var35 = Binder.clearCallingIdentity();
        Account var36 = new a(p4, "com.google.android.gms.common.internal.IAccountAccessor").b();
        Binder.restoreCallingIdentity(var35, p4);
        int var38 = Log.w("AccountAccessor", "Remote account accessor probably died");
        Binder.restoreCallingIdentity(var35, p4);
        throw var36;
        new a().q0 = var36;
        new a().n0 = p4;
        new a().q0 = p7;
        new a().o0 = e.x0;
        new a().p0 = new Bundle();
        new a().r0 = e.y0;
        new a().s0 = e.y0;
        new a().t0 = p10;
        new a().u0 = p11;
        new a().v0 = p12;
        new a().w0 = p13;
        return;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        x0.a(this, p0, p1);
        return;
    }
}
