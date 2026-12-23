// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.v (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.os.Parcel;
import ax.ic.f0;
import ax.pc.a;
import ax.vc.d;

public abstract class v extends d implements f0 {

    public static final int f;
    public final int e;

    public v(byte[] p0) {
        new d("com.google.android.gms.common.internal.ICertData");
        if ("com.google.android.gms.common.internal.ICertData" != 25) {
            // jump to target [offset 4]
        }
        k.a(0);
        int var6 = Arrays.hashCode(p0);
        new d("com.google.android.gms.common.internal.ICertData").e = var6;
        return;
    }

    public static byte[] r(String p0) {
        byte[] var1 = p0.getBytes("ISO-8859-1");
        return var1;
        new AssertionError(var1);
        throw new AssertionError(var1);
    }

    public final int d() {
        return this.e;
    }

    public final a e() {
        byte[] var1 = this.w();
        new b(var1);
        return new b(var1);
    }

    public final boolean equals(Object p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 47]
        }
        if ((p0 instanceof f0) != null && (p0 instanceof f0) != 0) {
            // jump to target [offset 3]
        }
        int var7 = p0.d();
        if (var7 == this.e) {
            // jump to target [offset 3]
        }
        a var11 = p0.e();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 25]
        }
        Object var15 = b.w(var11);
        byte[] var16 = this.w();
        boolean var17 = Arrays.equals(var16, var15);
        return var17;
        int var19 = Log.e("GoogleCertificates", "Failed to get Google certificates from remote", var17);
        return 0;
    }

    public final int hashCode() {
        return this.e;
    }

    public final boolean n(int p0, Parcel p1, Parcel p2) {
        if (p0 == 1) {
            // jump to target [offset 16]
        }
        if (p0 == 2) {
            // jump to target [offset 4]
        }
        return 0;
        p2.writeNoException();
        p2.writeInt(this.e);
        return 1;
        a var11 = this.e();
        p2.writeNoException();
        e.c(p2, var11);
        return 1;
    }

    public abstract byte[] w();
}
