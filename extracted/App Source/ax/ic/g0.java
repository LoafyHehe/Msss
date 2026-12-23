// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.g0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.os.Parcel;
import ax.vc.d;

public abstract class g0 extends d {

    public final boolean n(int p0, Parcel p1, Parcel p2) {
        if (p0 == 1) {
            // jump to target [offset 146]
        }
        if (p0 == 2) {
            // jump to target [offset 116]
        }
        if (p0 == 3) {
            // jump to target [offset 4]
        }
        return 0;
        int var11 = p1.readInt();
        IBinder var12 = p1.readStrongBinder();
        Parcelable var13 = e.a(p1, u0.CREATOR);
        e.b(p1);
        k.h(this.e, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        k.g(var13);
        this.e.v = var13;
        boolean var18 = this.e.A();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 38]
        }
        l var22 = l.a();
        if (var13.Z != null && var13.Z != 0) {
            // jump to target [offset 4]
        }
        if (0.q != null && 0.q != 0) {
            // jump to target [offset 10]
        }
        var22.a = l.c;
        if (var22.a == null || var22.a == 0) {
            // jump to target [offset -8]
        }
        if (var22.a.q >= l.c.q) {
            // jump to target [offset -12]
        }
        throw var11;
        k.h(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
        Class var38 = this.e.getClass();
        new s0(this.e, var11, var12, var13.q);
        Message var40 = this.e.f.obtainMessage(1, this.f, -1, new s0(this.e, var11, var12, var13.q));
        boolean var41 = this.e.f.sendMessage(var40);
        this.e = 0;
        int var43 = this.readInt();
        Parcelable var44 = e.a(this, Bundle.CREATOR);
        e.b(this);
        new Exception();
        int var47 = Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        int var48 = "GmsClient".readInt();
        IBinder var49 = "GmsClient".readStrongBinder();
        Parcelable var50 = e.a("GmsClient", Bundle.CREATOR);
        e.b("GmsClient");
        k.h(this.e, "onPostInitComplete can be called only once per call to getRemoteService");
        Class var53 = this.e.getClass();
        new s0(this.e, var48, var49, var50);
        Message var55 = this.e.f.obtainMessage(1, this.f, "received deprecated onAccountValidationComplete callback, ignoring", new s0(this.e, var48, var49, var50));
        boolean var56 = this.e.f.sendMessage(var55);
        this.e = 0;
        p2.writeNoException();
        return 1;
    }
}
