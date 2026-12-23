// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.g0$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Parcel;

class g0$a implements Parcelable$Creator {

    public g0$a() {
        new Object();
        return;
    }

    public g0 a(Parcel p0) {
        new g0(p0);
        return new g0(p0);
    }

    public g0[] b(int p0) {
        return new g0[p0];
    }

    public Object createFromParcel(Parcel p0) {
        g0 var1 = this.a(p0);
        return var1;
    }

    public Object[] newArray(int p0) {
        g0[] var1 = this.b(p0);
        return var1;
    }
}
