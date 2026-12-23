// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

public class d implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    private static int w0;
    public String X;
    public boolean Y;
    public boolean Z;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q;
    public boolean q0;
    public String r0;
    public int s0;
    public long t0;
    public boolean u0;
    public boolean v0;

    static {
        String var1 = d.class.getName();
        int var2 = var1.length();
        d.w0 = var2;
        new d$a();
        d.CREATOR = new d$a();
        return;
    }

    private d(Parcel p0) {
        new Object();
        String var2 = p0.readString();
        new Object().X = var2;
        int var4 = p0.readInt();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        new Object().q = 0;
        int var9 = p0.readInt();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 4]
        }
        new Object().Y = 0;
        int var14 = p0.readInt();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 4]
        }
        new Object().Z = 0;
        String var19 = p0.readString();
        new Object().r0 = var19;
        int var21 = p0.readInt();
        new Object().s0 = var21;
        long var23 = p0.readLong();
        new Object().t0 = var23;
        int var25 = p0.readInt();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 4]
        }
        new Object().u0 = 0;
        int var30 = p0.readInt();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 4]
        }
        new Object().n0 = 0;
        int var35 = p0.readInt();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 4]
        }
        new Object().o0 = 0;
        int var40 = p0.readInt();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 4]
        }
        new Object().p0 = 0;
        int var45 = p0.readInt();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 3]
        }
        new Object().q0 = 1;
        return;
    }

    public d(Parcel p0, d$a p1) {
        new d(p0);
        return;
    }

    public d(String p0, String p1, int p2, long p3, boolean p4, boolean p5, boolean p6, boolean p7, boolean p8, boolean p9) {
        new Object();
        new Object().X = p0;
        new Object().q = p4;
        new Object().Y = p5;
        new Object().Z = p6;
        new Object().r0 = p1;
        new Object().s0 = p2;
        new Object().t0 = p3;
        new Object().n0 = p7;
        new Object().o0 = p8;
        new Object().q0 = p9;
        return;
    }

    public int a() {
        int var1 = this.X.length();
        int var2 = this.r0.length();
        return var2;
    }

    public boolean b(Context p0) {
        boolean var1 = m.u(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = t.s();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 6]
        }
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 6]
        }
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel p0, int p1) {
        p0.writeString(this.X);
        p0.writeInt(this.q);
        p0.writeInt(this.Y);
        p0.writeInt(this.Z);
        p0.writeString(this.r0);
        p0.writeInt(this.s0);
        p0.writeLong(this.t0, r1);
        p0.writeInt(this.u0);
        p0.writeInt(this.n0);
        p0.writeInt(this.o0);
        p0.writeInt(this.p0);
        p0.writeInt(this.q0);
        return;
    }
}
