// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l7;

import android.os.Parcel;
import android.os.Parcelable;

public class a implements Parcelable {

    public static final Parcelable$Creator CREATOR;
    public String X;
    public boolean Y;
    public boolean Z;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q;
    public long q0;
    public long r0;

    static {
        new a$a();
        a.CREATOR = new a$a();
        return;
    }

    public a() {
        new Object();
        new Object().Y = 0;
        new Object().Z = 0;
        new Object().n0 = 0;
        new Object().o0 = 0;
        new Object().p0 = 0;
        new Object().q0 = 0L;
        new Object().r0 = 0L;
        return;
    }

    public final void a(Parcel p0) {
        int var1 = p0.dataPosition();
        int var2 = p0.readInt();
        if (var2 < 4) {
            // jump to target [offset 255]
        }
        int var6 = p0.dataPosition();
        if (var6 < var2) {
            // jump to target [offset 16]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 7]
        }
        p0.setDataPosition(var1);
        return;
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        String var17 = new BadParcelableException("Overflow in the size of parcelable").readString();
        this.q = var17;
        int var19 = new BadParcelableException("Overflow in the size of parcelable").dataPosition();
        if (var19 < var2) {
            // jump to target [offset 12]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 3]
        }
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        String var28 = new BadParcelableException("Overflow in the size of parcelable").readString();
        this.X = var28;
        int var30 = new BadParcelableException("Overflow in the size of parcelable").dataPosition();
        if (var30 < var2) {
            // jump to target [offset 12]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 3]
        }
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        int var39 = new BadParcelableException("Overflow in the size of parcelable").readInt();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 4]
        }
        this.Y = 0;
        int var44 = new BadParcelableException("Overflow in the size of parcelable").dataPosition();
        if (var44 < var2) {
            // jump to target [offset 12]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 3]
        }
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        int var53 = new BadParcelableException("Overflow in the size of parcelable").readInt();
        if (var53 == null || var53 == 0) {
            // jump to target [offset 4]
        }
        this.Z = 0;
        int var58 = new BadParcelableException("Overflow in the size of parcelable").dataPosition();
        if (var58 < var2) {
            // jump to target [offset 12]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 3]
        }
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        int var67 = new BadParcelableException("Overflow in the size of parcelable").readInt();
        if (var67 == null || var67 == 0) {
            // jump to target [offset 4]
        }
        this.n0 = 0;
        int var72 = new BadParcelableException("Overflow in the size of parcelable").dataPosition();
        if (var72 < var2) {
            // jump to target [offset 13]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 4]
        }
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        int var81 = new BadParcelableException("Overflow in the size of parcelable").readInt();
        if (var81 == null || var81 == 0) {
            // jump to target [offset 4]
        }
        this.o0 = 0;
        int var86 = new BadParcelableException("Overflow in the size of parcelable").dataPosition();
        if (var86 < var2) {
            // jump to target [offset 13]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 4]
        }
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        int var95 = new BadParcelableException("Overflow in the size of parcelable").readInt();
        if (var95 == null || var95 == 0) {
            // jump to target [offset 3]
        }
        this.p0 = 1;
        int var100 = new BadParcelableException("Overflow in the size of parcelable").dataPosition();
        if (var100 < var2) {
            // jump to target [offset 13]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 4]
        }
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        long var109 = new BadParcelableException("Overflow in the size of parcelable").readLong();
        this.q0 = var109;
        int var111 = new BadParcelableException("Overflow in the size of parcelable").dataPosition();
        if (var111 < var2) {
            // jump to target [offset 13]
        }
        if (var1 > 2147483647) {
            // jump to target [offset 4]
        }
        new BadParcelableException("Overflow in the size of parcelable");
        throw new BadParcelableException("Overflow in the size of parcelable");
        long var120 = new BadParcelableException("Overflow in the size of parcelable").readLong();
        // ... (22 additional opcodes)
    }

    public int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = p0.dataPosition();
        p0.writeInt(0);
        p0.writeString(this.q);
        p0.writeString(this.X);
        p0.writeInt(this.Y);
        p0.writeInt(this.Z);
        p0.writeInt(this.n0);
        p0.writeInt(this.o0);
        p0.writeInt(this.p0);
        p0.writeLong(this.q0, r1);
        p0.writeLong(this.r0, r1);
        int var12 = p0.dataPosition();
        p0.setDataPosition(var1);
        p0.writeInt(var1);
        p0.setDataPosition(var12);
        return;
    }
}
