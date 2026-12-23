// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k.j (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

public final class j implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    public final Intent X;
    public final int Y;
    public final int Z;
    public final IntentSender q;

    static {
        new Object();
        j.CREATOR = new Object();
        return;
    }

    public j(IntentSender p0, Intent p1, int p2, int p3) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = p3;
        return;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        Class var1 = p0.getClass();
        p0.writeParcelable(this.q, p1);
        p0.writeParcelable(this.X, p1);
        p0.writeInt(this.Y);
        p0.writeInt(this.Z);
        return;
    }
}
