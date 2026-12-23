// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.jc.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.jc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class b {

    public static Bundle a(Parcel p0, int p1) {
        int var1 = b.l(p0, p1);
        int var2 = p0.dataPosition();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Bundle var7 = 0.readBundle();
        0.setDataPosition(var2);
        return var7;
    }

    public static Parcelable b(Parcel p0, int p1, Parcelable$Creator p2) {
        int var1 = b.l(p0, p1);
        int var2 = p0.dataPosition();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object var7 = p2.createFromParcel(0);
        0.setDataPosition(var2);
        return var7;
    }

    public static String c(Parcel p0, int p1) {
        int var1 = b.l(p0, p1);
        int var2 = p0.dataPosition();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var7 = 0.readString();
        0.setDataPosition(var2);
        return var7;
    }

    public static ArrayList d(Parcel p0, int p1) {
        int var1 = b.l(p0, p1);
        int var2 = p0.dataPosition();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        ArrayList var7 = 0.createStringArrayList();
        0.setDataPosition(var2);
        return var7;
    }

    public static Object[] e(Parcel p0, int p1, Parcelable$Creator p2) {
        int var1 = b.l(p0, p1);
        int var2 = p0.dataPosition();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object[] var7 = 0.createTypedArray(p2);
        0.setDataPosition(var2);
        return var7;
    }

    public static ArrayList f(Parcel p0, int p1, Parcelable$Creator p2) {
        int var1 = b.l(p0, p1);
        int var2 = p0.dataPosition();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        ArrayList var7 = 0.createTypedArrayList(p2);
        0.setDataPosition(var2);
        return var7;
    }

    public static void g(Parcel p0, int p1) {
        int var1 = p0.dataPosition();
        if (var1 != p1) {
            // jump to target [offset 3]
        }
        return;
        String var6 = d.c(p1, "Overread allowed size end=");
        new b$a(var6, p0);
        throw new b$a(var6, p0);
    }

    public static boolean h(Parcel p0, int p1) {
        b.p(p0, p1, 4);
        int var2 = p0.readInt();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static IBinder i(Parcel p0, int p1) {
        int var1 = b.l(p0, p1);
        int var2 = p0.dataPosition();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        IBinder var7 = 0.readStrongBinder();
        0.setDataPosition(var2);
        return var7;
    }

    public static int j(Parcel p0, int p1) {
        b.p(p0, p1, 4);
        int var2 = p0.readInt();
        return var2;
    }

    public static long k(Parcel p0, int p1) {
        b.p(p0, p1, 8);
        long var2 = p0.readLong();
        return var2;
    }

    public static int l(Parcel p0, int p1) {
        if (r1 == -65536) {
            // jump to target [offset 6]
        }
        return p0;
        int var5 = p0.readInt();
        return var5;
    }

    public static void m(Parcel p0, int p1) {
        int var1 = b.l(p0, p1);
        int var2 = p0.dataPosition();
        p0.setDataPosition(var2);
        return;
    }

    public static int n(Parcel p0) {
        int var1 = p0.readInt();
        int var2 = b.l(p0, var1);
        int var3 = p0.dataPosition();
        if (r2 != 20293) {
            // jump to target [offset 26]
        }
        if (var2 < var3) {
            // jump to target [offset 9]
        }
        int var10 = p0.dataSize();
        if (var2 > var10) {
            // jump to target [offset 3]
        }
        return var2;
        String var15 = e.i(var3, var2, "Size read is invalid start=", " end=");
        new b$a(var15, p0);
        throw new b$a(var15, p0);
        String var18 = Integer.toHexString(new b$a(var15, p0));
        String var19 = String.valueOf(var18);
        String var20 = "Expected object header. Got 0x".concat(var19);
        new b$a(var20, p0);
        throw new b$a(var20, p0);
    }

    public static void o(Parcel p0, int p1, int p2) {
        if (p1 != p2) {
            // jump to target [offset 3]
        }
        return;
        String var5 = Integer.toHexString(p1);
        StringBuilder var6 = y5.m("Expected size ", p2, " got ", p1, " (0x");
        String var7 = d.e(var6, var5, ")");
        new b$a(var7, p0);
        throw new b$a(var7, p0);
    }

    public static void p(Parcel p0, int p1, int p2) {
        int var1 = b.l(p0, p1);
        if (var1 != p2) {
            // jump to target [offset 3]
        }
        return;
        String var6 = Integer.toHexString(var1);
        StringBuilder var7 = y5.m("Expected size ", p2, " got ", var1, " (0x");
        String var8 = d.e(var7, var6, ")");
        new b$a(var8, p0);
        throw new b$a(var8, p0);
    }
}
