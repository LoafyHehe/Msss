// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.d$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.os.Parcel;

class d$a implements Parcelable$Creator {

    public d$a() {
        new Object();
        return;
    }

    public d a(Parcel p0) {
        new d(p0, 0);
        return new d(p0, 0);
    }

    public d[] b(int p0) {
        return new d[p0];
    }

    public Object createFromParcel(Parcel p0) {
        d var1 = this.a(p0);
        return var1;
    }

    public Object[] newArray(int p0) {
        d[] var1 = this.b(p0);
        return var1;
    }
}
