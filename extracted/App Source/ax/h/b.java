// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

public class b implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    final Handler X;
    a Y;
    final boolean q;

    static {
        new b$a();
        b.CREATOR = new b$a();
        return;
    }

    public b(Parcel p0) {
        new Object();
        new Object().q = 0;
        new Object().X = 0;
        IBinder var4 = p0.readStrongBinder();
        a var5 = a$a.n(var4);
        new Object().Y = var5;
        return;
    }

    public void a(int p0, Bundle p1) {
        return;
    }

    public void b(int p0, Bundle p1) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 19]
        }
        if (this.X == null || this.X == 0) {
            // jump to target [offset 11]
        }
        new b$c(this, p0, p1);
        boolean var8 = this.X.post(new b$c(this, p0, p1));
        return;
        this.a(p0, p1);
        return;
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 5]
        }
        this.Y.z1(p0, p1);
        return;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel p0, int p1) {
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 12]
        }
        new b$b(this);
        this.Y = new b$b(this);
        IBinder var6 = new b$b(this).asBinder();
        p0.writeStrongBinder(var6);
        return;
        throw p0;
    }
}
