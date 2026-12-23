// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h;

import android.os.Parcel;

class b$a implements Parcelable$Creator {

    public b$a() {
        new Object();
        return;
    }

    public b a(Parcel p0) {
        new b(p0);
        return new b(p0);
    }

    public b[] b(int p0) {
        return new b[p0];
    }

    public Object createFromParcel(Parcel p0) {
        b var1 = this.a(p0);
        return var1;
    }

    public Object[] newArray(int p0) {
        b[] var1 = this.b(p0);
        return var1;
    }
}
