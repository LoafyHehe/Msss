// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

public final class a implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    public final Intent X;
    public final int q;

    static {
        new Object();
        a.CREATOR = new Object();
        return;
    }

    public a(int p0, Intent p1) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        return;
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        new StringBuilder("ActivityResult{resultCode=");
        if (this.q == -1) {
            // jump to target [offset 12]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 7]
        }
        String var8 = String.valueOf(this.q);
        StringBuilder var9 = new StringBuilder("ActivityResult{resultCode=").append("RESULT_OK");
        StringBuilder var10 = new StringBuilder("ActivityResult{resultCode=").append(", data=");
        StringBuilder var11 = new StringBuilder("ActivityResult{resultCode=").append(this.X);
        StringBuilder var12 = new StringBuilder("ActivityResult{resultCode=").append(125);
        String var13 = new StringBuilder("ActivityResult{resultCode=").toString();
        return var13;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        Class var1 = p0.getClass();
        p0.writeInt(this.q);
        if (this.X != null && this.X != 0) {
            // jump to target [offset 4]
        }
        p0.writeInt(1);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        this.X.writeToParcel(p0, p1);
        return;
    }
}
