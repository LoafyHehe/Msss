// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d.b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class b$b {

    public static void a(Parcel p0, Parcelable p1, int p2) {
        b$b.d(p0, p1, p2);
        return;
    }

    public static void b(Parcel p0, List p1, int p2) {
        b$b.c(p0, p1, p2);
        return;
    }

    private static void c(Parcel p0, List p1, int p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 7]
        }
        p0.writeInt(-1);
        return;
        int var6 = -1.size();
        p0.writeInt(var6);
        if (0 >= var6) {
            // jump to target [offset 14]
        }
        Object var11 = -1.get(0);
        b$b.d(p0, var11, p2);
        return;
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
