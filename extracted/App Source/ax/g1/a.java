// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g1.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g1;

import android.os.Parcel;
import android.os.Parcelable;

public abstract class a implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    public static final a$a X;
    public final Parcelable q;

    static {
        new a();
        a.X = new a();
        new Object();
        a.CREATOR = new Object();
        return;
    }

    public a() {
        new Object();
        new Object().q = 0;
        return;
    }

    public a(Parcel p0, ClassLoader p1) {
        new Object();
        Parcelable var2 = p0.readParcelable(p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        new Object().q = a.X;
        return;
    }

    public a(Parcelable p0) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 11]
        }
        if (p0 == a.X) {
            // jump to target [offset 3]
        }
        new Object().q = 0;
        return;
        g.l("superState must not be null");
        throw 0;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.writeParcelable(this.q, p1);
        return;
    }
}
