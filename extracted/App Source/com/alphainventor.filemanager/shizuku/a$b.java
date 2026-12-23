// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.shizuku.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class a$b {

    public static void a(Parcel p0, List p1, int p2) {
        a$b.e(p0, p1, p2);
        return;
    }

    public static void b(Parcel p0, Parcelable p1, int p2) {
        a$b.f(p0, p1, p2);
        return;
    }

    public static Object c(Parcel p0, Parcelable$Creator p1) {
        Object var1 = a$b.d(p0, p1);
        return var1;
    }

    private static Object d(Parcel p0, Parcelable$Creator p1) {
        int var1 = p0.readInt();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        Object var5 = p1.createFromParcel(p0);
        return var5;
        return 0;
    }

    private static void e(Parcel p0, List p1, int p2) {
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
        a$b.f(p0, var11, p2);
        return;
    }

    private static void f(Parcel p0, Parcelable p1, int p2) {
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
