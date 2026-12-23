// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e;

import android.os.Parcel;
import android.os.Parcelable;

public class a$b {

    public static void a(Parcel p0, Parcelable p1, int p2) {
        a$b.b(p0, p1, p2);
        return;
    }

    private static void b(Parcel p0, Parcelable p1, int p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 10]
        }
        p0.writeInt(1);
        p1.writeToParcel(p0, p2);
        return;
        p0.writeInt(0);
        return;
    }
}
