// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.k$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Parcel;

class k$a implements Parcelable$Creator {

    public k$a() {
        new Object();
        return;
    }

    public k a(Parcel p0) {
        new k(p0);
        return new k(p0);
    }

    public k[] b(int p0) {
        return new k[p0];
    }

    public Object createFromParcel(Parcel p0) {
        k var1 = this.a(p0);
        return var1;
    }

    public Object[] newArray(int p0) {
        k[] var1 = this.b(p0);
        return var1;
    }
}
