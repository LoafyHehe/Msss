// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.g0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Parcel;
import android.os.Parcelable;

public final class g0 implements Comparable, Parcelable {

    public static final Parcelable$Creator CREATOR;
    private static final String Z;
    private static final String n0;
    private static final String o0;
    public final int X;
    public final int Y;
    public final int q;

    static {
        new g0$a();
        g0.CREATOR = new g0$a();
        String var3 = l0.G0(0);
        g0.Z = var3;
        String var5 = l0.G0(1);
        g0.n0 = var5;
        String var7 = l0.G0(2);
        g0.o0 = var7;
        return;
    }

    public g0(Parcel p0) {
        new Object();
        int var2 = p0.readInt();
        new Object().q = var2;
        int var4 = p0.readInt();
        new Object().X = var4;
        int var6 = p0.readInt();
        new Object().Y = var6;
        return;
    }

    public int c(g0 p0) {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 14]
        }
        if (this.X != null && this.X != 0) {
            // jump to target [offset 7]
        }
        return this.Y;
    }

    public int compareTo(Object p0) {
        int var1 = this.c(p0);
        return var1;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 32]
        }
        Class var8 = p0.getClass();
        if (g0.class == var8) {
            // jump to target [offset 3]
        }
        if (this.q != p0.q) {
            // jump to target [offset 15]
        }
        if (this.X != p0.X) {
            // jump to target [offset 9]
        }
        if (this.Y != p0.Y) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        return this.q;
    }

    public String toString() {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(this.q);
        StringBuilder var3 = new StringBuilder().append(".");
        StringBuilder var4 = new StringBuilder().append(this.X);
        StringBuilder var5 = new StringBuilder().append(".");
        StringBuilder var6 = new StringBuilder().append(this.Y);
        String var7 = new StringBuilder().toString();
        return var7;
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.writeInt(this.q);
        p0.writeInt(this.X);
        p0.writeInt(this.Y);
        return;
    }
}
