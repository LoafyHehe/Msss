// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f4.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f4;

import android.content.Context;
import android.graphics.Insets;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.util.JsonReader;
import ax.jm.b;
import ax.k3.n;
import ax.k3.r;
import ax.ls.j;
import ax.p5.j;
import ax.xc.l;
import ax.xc.p;
import ax.xc.t;
import ax.xc.u3;
import java.util.ArrayList;
import java.util.Map;

public final class c implements r, k$a$a, a$a, j, j$e, e$a, g$a, k$b {

    public final byte q;

    public c(byte p0) {
        this.q = p0;
        new Object();
        return;
    }

    public static int d(int p0) {
        return 0;
        return 12;
        return 11;
        return 10;
        return 9;
        return 8;
        return 7;
        return 6;
        return 5;
        return 4;
        return 3;
        return 2;
        return 1;
    }

    public static int k(int p0, int p1, int p2, int p3) {
        return p0;
    }

    public static byte l(int p0) {
        throw 0;
        return 22;
        return 21;
        return 20;
        return 8;
        return 7;
        return 6;
        return 5;
        return 4;
        return 3;
        return 2;
        return 1;
        return 0;
    }

    public static boolean m(int p0, boolean p1) {
        if (p0 == 4) {
            // jump to target [offset 10]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        if (p0 != 3) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static int n(Insets p0) {
        return p0.left;
    }

    public static SharedPreferences$Editor o(String p0, int p1, SharedPreferences$Editor p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        String var3 = new StringBuilder(p0).toString();
        SharedPreferences$Editor var4 = p2.remove(var3);
        return var4;
    }

    public static AudioDeviceInfo p(Object p0) {
        return p0;
    }

    public static b q(String p0) {
        b var1 = c.h();
        b var2 = var1.f();
        b var3 = var2.d(p0);
        return var3;
    }

    public static void r(Object p0, String p1) {
        new StringBuilder(p1);
        StringBuilder var2 = new StringBuilder(p1).append(p0);
        String var3 = new StringBuilder(p1).toString();
        String var4 = var3.toString();
        new IllegalArgumentException(var4);
        throw new IllegalArgumentException(var4);
    }

    public static void s(String p0, Object p1, Object p2) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        String var4 = new StringBuilder(p0).toString();
        String var5 = var4.toString();
        new IllegalStateException(var5);
        throw new IllegalStateException(var5);
    }

    public static void t(String p0, Object p1, Object p2, Object p3, Object p4) {
        new StringBuilder(p0);
        StringBuilder var2 = new StringBuilder(p0).append(p1);
        StringBuilder var3 = new StringBuilder(p0).append(p2);
        StringBuilder var4 = new StringBuilder(p0).append(p3);
        StringBuilder var5 = new StringBuilder(p0).append(p4);
        String var6 = new StringBuilder(p0).toString();
        new IllegalArgumentException(var6);
        throw new IllegalArgumentException(var6);
    }

    public static String u(int p0) {
        throw 0;
        return "MISSING_SGTM_SERVER_URL";
        return "PINNED_TO_SERVICE_UPLOAD";
        return "SERVICE_FLAG_OFF";
        return "CLIENT_FLAG_OFF";
        return "NOT_ENABLED_IN_MANIFEST";
        return "MISSING_JOB_SCHEDULER";
        return "SDK_TOO_OLD";
        return "NON_PLAY_MODE";
        return "ANDROID_TOO_OLD";
        return "MEASUREMENT_SERVICE_NOT_ENABLED";
        return "CLIENT_UPLOAD_ELIGIBLE";
        return "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN";
    }

    public static p v(l p0, t p1, u3 p2, ArrayList p3) {
        boolean var1 = p0.l(p1.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 27]
        }
        p var5 = p0.i(p1.q);
        if ((var5 instanceof j) == null || (var5 instanceof j) == 0) {
            // jump to target [offset 9]
        }
        p var9 = var5.a(p2, p3);
        return var9;
        String var11 = l.l(p1.q, " is not a function");
        g.l(var11);
        return 0;
        boolean var14 = "hasOwnProperty".equals(p1.q);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 35]
        }
        t4.a("hasOwnProperty", 1, p3);
        Object var19 = p3.get(0);
        p var20 = p2.b.e(p2, var19);
        String var21 = var20.d();
        boolean var22 = var11.l(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 5]
        }
        return p.j0;
        return p.k0;
        String var28 = e.a("Object has no function ", var21);
        g.l(var28);
        return 0;
    }

    public r a(q$a p0) {
        return this;
    }

    public r b(int p0) {
        return this;
    }

    public Constructor c() {
        Constructor var1 = k.d();
        return var1;
    }

    public Object e(JsonReader p0) {
        p0.beginObject();
        boolean var2 = p0.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 111]
        }
        String var6 = p0.nextName();
        Class var7 = var6.getClass();
        int var8 = var6.hashCode();
        boolean var9 = var6.equals("baseAddress");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 35]
        }
        boolean var13 = var9.equals("uuid");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        boolean var17 = var13.equals("size");
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        boolean var21 = var17.equals("name");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        p0.skipValue();
        long var26 = p0.nextLong();
        String var27 = p0.nextString();
        byte[] var28 = Base64.decode(var27, 2);
        new String(var28, f0.a);
        long var30 = p0.nextLong();
        String var31 = p0.nextString();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        g.i("Null name");
        return 0;
        "Null name".endObject();
        if (0 != f0.a) {
            // jump to target [offset 11]
        }
        if (var31 != null && var31 != 0) {
            // jump to target [offset 3]
        }
        new o(var31, new String(var28, f0.a), var26, r8, var30, r10);
        return new o(var31, new String(var28, f0.a), var26, r8, var30, r10);
        new StringBuilder();
        if (var28 != null && var28 != 0) {
            // jump to target [offset 7]
        }
        StringBuilder var50 = new StringBuilder().append(" baseAddress");
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        StringBuilder var54 = new StringBuilder().append(" size");
        if (var31 != null && var31 != 0) {
            // jump to target [offset 7]
        }
        StringBuilder var58 = new StringBuilder().append(" name");
        String var59 = a.e(new StringBuilder(), "Missing required properties:");
        d.u(var59);
        return 0;
    }

    public String f(Context p0) {
        PackageManager var1 = p0.getPackageManager();
        String var2 = p0.getPackageName();
        String var3 = var1.getInstallerPackageName(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        String var7 = FirebaseCommonRegistrar.b(var3);
        return var7;
        return "";
    }

    public r g(boolean p0) {
        return this;
    }

    public n[] h(Uri p0, Map p1) {
        n[] var1 = y.e();
        return var1;
        n[] var3 = d.e();
        return var3;
    }

    public boolean i(int p0, int p1, int p2, int p3, int p4) {
        boolean var1 = g.c(p0, p1, p2, p3, p4);
        return var1;
    }

    public void j(j$d p0, j p1) {
        p0.f(p1);
        return;
    }
}
