// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.k$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.UUID;

public final class k$b implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    public final UUID X;
    public final String Y;
    public final String Z;
    public final byte[] n0;
    private int q;

    static {
        new k$b$a();
        k$b.CREATOR = new k$b$a();
        return;
    }

    public k$b(Parcel p0) {
        new Object();
        long var2 = p0.readLong();
        long var3 = p0.readLong();
        new UUID(var2, r2, var3, r4);
        new Object().X = new UUID(var2, r2, var3, r4);
        String var6 = p0.readString();
        new Object().Y = var6;
        String var8 = p0.readString();
        Object var9 = l0.i(var8);
        new Object().Z = var9;
        byte[] var11 = p0.createByteArray();
        new Object().n0 = var11;
        return;
    }

    public k$b(UUID p0, String p1, String p2, byte[] p3) {
        new Object();
        Object var2 = a.e(p0);
        new Object().X = var2;
        new Object().Y = p1;
        Object var5 = a.e(p2);
        String var6 = z.t(var5);
        new Object().Z = var6;
        new Object().n0 = p3;
        return;
    }

    public k$b(UUID p0, String p1, byte[] p2) {
        new k$b(p0, 0, p1, p2);
        return;
    }

    public k$b a(byte[] p0) {
        new k$b(this.X, this.Y, this.Z, p0);
        return new k$b(this.X, this.Y, this.Z, p0);
    }

    public boolean b() {
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean c(UUID p0) {
        boolean var1 = f.a.equals(this.X);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 13]
        }
        boolean var5 = p0.equals(this.X);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object p0) {
        if ((p0 instanceof k$b) != null && (p0 instanceof k$b) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var9 = Objects.equals(this.Y, p0.Y);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 33]
        }
        boolean var13 = Objects.equals(this.Z, p0.Z);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 23]
        }
        boolean var17 = Objects.equals(this.X, p0.X);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 13]
        }
        boolean var21 = Arrays.equals(this.n0, p0.n0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        if (this.q != null && this.q != 0) {
            // jump to target [offset 41]
        }
        int var4 = this.X.hashCode();
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 4]
        }
        int var8 = 0.hashCode();
        int var9 = l.b(var4, 31, this.Z);
        int var10 = Arrays.hashCode(this.n0);
        this.q = var10;
        return var10;
        return var9;
    }

    public void writeToParcel(Parcel p0, int p1) {
        long var1 = this.X.getMostSignificantBits();
        p0.writeLong(var1, r1);
        long var3 = this.X.getLeastSignificantBits();
        p0.writeLong(var3, r1);
        p0.writeString(this.Y);
        p0.writeString(this.Z);
        p0.writeByteArray(this.n0);
        return;
    }
}
