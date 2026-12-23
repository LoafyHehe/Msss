// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public final class k implements Comparator, Parcelable {

    public static final Parcelable$Creator CREATOR;
    private int X;
    public final String Y;
    public final int Z;
    private final k$b[] q;

    static {
        new k$a();
        k.CREATOR = new k$a();
        return;
    }

    public k(Parcel p0) {
        new Object();
        String var2 = p0.readString();
        new Object().Y = var2;
        Object[] var4 = p0.createTypedArray(k$b.CREATOR);
        Object var5 = l0.i(var4);
        new Object().q = var5;
        new Object().Z = var5;
        return;
    }

    public k(String p0, List p1) {
        Object[] var1 = p1.toArray(new k$b[0]);
        new k(p0, 0, var1);
        return;
    }

    private k(String p0, boolean p1, k$b[] p2) {
        new Object();
        new Object().Y = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 9]
        }
        Object var6 = p2.clone();
        new Object().q = var6;
        new Object().Z = var6;
        Arrays.sort(var6, new Object());
        return;
    }

    public k(String p0, k$b[] p1) {
        new k(p0, 1, p1);
        return;
    }

    public k(List p0) {
        Object[] var1 = p0.toArray(new k$b[0]);
        new k(0, 0, var1);
        return;
    }

    public k(k$b[] p0) {
        new k(0, p0);
        return;
    }

    private static boolean b(ArrayList p0, int p1, UUID p2) {
        if (0 >= p1) {
            // jump to target [offset 21]
        }
        Object var4 = p0.get(0);
        boolean var5 = var4.X.equals(p2);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static k d(k p0, k p1) {
        new ArrayList();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 24]
        }
        if (0 >= r4) {
            // jump to target [offset 17]
        }
        boolean var8 = p0.q[idx].b();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        boolean var12 = new ArrayList().add(p0.q[idx]);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 38]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 5]
        }
        int var19 = new ArrayList().size();
        if (0 >= r4) {
            // jump to target [offset 24]
        }
        boolean var23 = p1.q[idx].b();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 13]
        }
        boolean var27 = k.b(new ArrayList(), var19, p1.q[idx].X);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 5]
        }
        boolean var31 = new ArrayList().add(p1.q[idx]);
        boolean var32 = new ArrayList().isEmpty();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        new k(p1.Y, new ArrayList());
        return new k(p1.Y, new ArrayList());
    }

    public int a(k$b p0, k$b p1) {
        boolean var1 = f.a.equals(p0.X);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        boolean var5 = f.a.equals(p1.X);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 1;
        int var11 = 1.X.compareTo(p1.X);
        return var11;
    }

    public k c(String p0) {
        boolean var1 = Objects.equals(this.Y, p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return this;
        new k(p0, 0, this.q);
        return new k(p0, 0, this.q);
    }

    public int compare(Object p0, Object p1) {
        int var1 = this.a(p0, p1);
        return var1;
    }

    public int describeContents() {
        return 0;
    }

    public k$b e(int p0) {
        return this.q[idx];
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 34]
        }
        Class var8 = p0.getClass();
        if (k.class == var8) {
            // jump to target [offset 3]
        }
        boolean var12 = Objects.equals(this.Y, p0.Y);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        boolean var16 = Arrays.equals(this.q, p0.q);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public k f(k p0) {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 15]
        }
        if (p0.Y == null || p0.Y == 0) {
            // jump to target [offset 11]
        }
        boolean var7 = TextUtils.equals(this.Y, p0.Y);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        a.g(1);
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 3]
        }
        Object[] var15 = l0.h1(this.q, p0.q);
        new k(p0.Y, var15);
        return new k(p0.Y, var15);
    }

    public int hashCode() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 23]
        }
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 4]
        }
        int var7 = 0.hashCode();
        int var8 = Arrays.hashCode(this.q);
        this.X = var7;
        return var7;
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.writeString(this.Y);
        p0.writeTypedArray(this.q, 0);
        return;
    }
}
