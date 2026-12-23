// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l7.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l7;

import android.os.Parcel;

class a$a implements Parcelable$Creator {

    public a$a() {
        new Object();
        return;
    }

    public a a(Parcel p0) {
        new a();
        new a().a(p0);
        return new a();
    }

    public a[] b(int p0) {
        return new a[p0];
    }

    public Object createFromParcel(Parcel p0) {
        a var1 = this.a(p0);
        return var1;
    }

    public Object[] newArray(int p0) {
        a[] var1 = this.b(p0);
        return var1;
    }
}
