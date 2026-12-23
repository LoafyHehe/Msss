// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h;

import android.os.Parcel;
import android.os.Parcelable;

public class a$b {

    public static Object a(Parcel p0, Parcelable$Creator p1) {
        Object var1 = a$b.c(p0, p1);
        return var1;
    }

    public static void b(Parcel p0, Parcelable p1, int p2) {
        a$b.d(p0, p1, p2);
        return;
    }

    private static Object c(Parcel p0, Parcelable$Creator p1) {
        int var1 = p0.readInt();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        Object var5 = p1.createFromParcel(p0);
        return var5;
        return 0;
    }

    private static void d(Parcel p0, Parcelable p1, int p2) {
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
