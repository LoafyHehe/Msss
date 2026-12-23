// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ed.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ed;

import android.os.Parcel;
import ax.uc.b;

public abstract class e extends b {

    public final boolean B1(int p0, Parcel p1, Parcel p2) {
        return 0;
        Parcelable var2 = c.a(p1, g.CREATOR);
        c.b(p1);
        Parcelable var4 = c.a(p1, k.CREATOR);
        c.b(p1);
        new o3(this, var4, 3);
        boolean var7 = this.f.post(new o3(this, var4, 3));
        Parcelable var8 = c.a(this, Status.CREATOR);
        Parcelable var9 = c.a(this, GoogleSignInAccount.CREATOR);
        c.b(this);
        Parcelable var11 = c.a(this, Status.CREATOR);
        c.b(this);
        Parcelable var13 = c.a(this, Status.CREATOR);
        c.b(this);
        Parcelable var15 = c.a(this, c.CREATOR);
        Parcelable var16 = c.a(this, b.CREATOR);
        c.b(this);
        p2.writeNoException();
        return 1;
    }
}
