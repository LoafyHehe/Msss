// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.k$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Parcel;

class k$b$a implements Parcelable$Creator {

    public k$b$a() {
        new Object();
        return;
    }

    public k$b a(Parcel p0) {
        new k$b(p0);
        return new k$b(p0);
    }

    public k$b[] b(int p0) {
        return new k$b[p0];
    }

    public Object createFromParcel(Parcel p0) {
        k$b var1 = this.a(p0);
        return var1;
    }

    public Object[] newArray(int p0) {
        k$b[] var1 = this.b(p0);
        return var1;
    }
}
