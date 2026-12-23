// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.os.Parcel;
import ax.jc.a;

public final class e extends a {

    public static final Parcelable$Creator CREATOR;
    @Deprecated
    public final int X;
    public final long Y;
    public final String q;

    static {
        new Object();
        e.CREATOR = new Object();
        return;
    }

    public e(String p0, int p1, long p2) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        return;
    }

    public e(String p0, long p1) {
        new a();
        new a().q = p0;
        new a().Y = p1;
        new a().X = -1;
        return;
    }

    public final boolean equals(Object p0) {
        if ((p0 instanceof e) == null || (p0 instanceof e) == 0) {
            // jump to target [offset 34]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 8]
        }
        boolean var7 = this.q.equals(p0.q);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 6]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 18]
        }
        if (p0.q != null && p0.q != 0) {
            // jump to target [offset 16]
        }
        long var17 = this.k();
        long var18 = p0.k();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        long var1 = this.k();
        Long var2 = Long.valueOf(var1, r1);
        array[idx] = this.q;
        array[idx] = var2;
        int var5 = Arrays.hashCode(new Object[2]);
        return var5;
    }

    public final long k() {
        if (r4 != null && r4 != 0) {
            // jump to target [offset 6]
        }
        return this.X;
        return this.Y;
    }

    public final String toString() {
        new j$a(this);
        new j$a(this).a(this.q, "name");
        long var3 = this.k();
        Long var4 = Long.valueOf(var3, this.q);
        new j$a(this).a(var4, "version");
        String var6 = new j$a(this).toString();
        return var6;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.m(p0, 1, this.q);
        m0.t(p0, 2, 4);
        p0.writeInt(this.X);
        long var5 = this.k();
        m0.t(p0, 3, 8);
        p0.writeLong(var5, 2);
        m0.s(p0, var1);
        return;
    }
}
