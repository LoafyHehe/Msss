// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.app.PendingIntent;
import android.os.Parcel;
import ax.jc.a;

public final class c extends a {

    public static final Parcelable$Creator CREATOR;
    public static final c n0;
    public final int X;
    public final PendingIntent Y;
    public final String Z;
    public final int q;

    static {
        new c(0);
        c.n0 = new c(0);
        new Object();
        c.CREATOR = new Object();
        return;
    }

    public c(int p0) {
        new c(1, p0, 0, 0);
        return;
    }

    public c(int p0, int p1, PendingIntent p2, String p3) {
        new a();
        new a().q = p0;
        new a().X = p1;
        new a().Y = p2;
        new a().Z = p3;
        return;
    }

    public c(int p0, PendingIntent p1) {
        new c(1, p0, p1, 0);
        return;
    }

    public static String l(int p0) {
        if (p0 == 99) {
            // jump to target [offset 102]
        }
        if (p0 == 1500) {
            // jump to target [offset 95]
        }
        String var7 = u.j("UNKNOWN_ERROR_CODE(", p0, ")");
        return var7;
        return "API_INSTALL_REQUIRED";
        return "API_DISABLED_FOR_CONNECTION";
        return "API_DISABLED";
        return "RESOLUTION_ACTIVITY_NOT_FOUND";
        return "API_VERSION_UPDATE_REQUIRED";
        return "RESTRICTED_PROFILE";
        return "SERVICE_MISSING_PERMISSION";
        return "SERVICE_UPDATING";
        return "SIGN_IN_FAILED";
        return "API_UNAVAILABLE";
        return "INTERRUPTED";
        return "TIMEOUT";
        return "CANCELED";
        return "LICENSE_CHECK_FAILED";
        return "DEVELOPER_ERROR";
        return "SERVICE_INVALID";
        return "INTERNAL_ERROR";
        return "NETWORK_ERROR";
        return "RESOLUTION_REQUIRED";
        return "INVALID_ACCOUNT";
        return "SIGN_IN_REQUIRED";
        return "SERVICE_DISABLED";
        return "SERVICE_VERSION_UPDATE_REQUIRED";
        return "SERVICE_MISSING";
        return "SUCCESS";
        return "UNKNOWN";
        return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        return "UNFINISHED";
    }

    public final boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof c) != null && (p0 instanceof c) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.X != p0.X) {
            // jump to target [offset 23]
        }
        boolean var12 = j.a(this.Y, p0.Y);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 13]
        }
        boolean var16 = j.a(this.Z, p0.Z);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        Integer var1 = Integer.valueOf(this.X);
        array[idx] = var1;
        array[idx] = this.Y;
        array[idx] = this.Z;
        int var5 = Arrays.hashCode(new Object[3]);
        return var5;
    }

    public final boolean k() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final String toString() {
        new j$a(this);
        String var2 = c.l(this.X);
        new j$a(this).a(var2, "statusCode");
        new j$a(this).a(this.Y, "resolution");
        new j$a(this).a(this.Z, "message");
        String var6 = new j$a(this).toString();
        return var6;
    }

    public final void writeToParcel(Parcel p0, int p1) {
        int var1 = m0.q(p0, 20293);
        m0.t(p0, 1, 4);
        p0.writeInt(this.q);
        m0.t(p0, 2, 4);
        p0.writeInt(this.X);
        m0.l(p0, 3, this.Y, p1);
        m0.m(p0, 4, this.Z);
        m0.s(p0, var1);
        return;
    }
}
