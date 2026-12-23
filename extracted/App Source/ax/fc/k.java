// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.k (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

public class k {

    @Deprecated
    public static final AtomicBoolean a = null;
    public static boolean b = false;
    public static boolean c = false;
    public static final AtomicBoolean d;

    static {
        new AtomicBoolean();
        k.a = new AtomicBoolean();
        new AtomicBoolean();
        k.d = new AtomicBoolean();
        return;
    }

    @Deprecated
    public static void a(Context p0, int p1) {
        int var1 = g.b.b(p0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 41]
        }
        Intent var5 = g.b.a(p0, var1, "e");
        new StringBuilder("GooglePlayServices not available due to error ");
        StringBuilder var7 = new StringBuilder("GooglePlayServices not available due to error ").append(var1);
        String var8 = new StringBuilder("GooglePlayServices not available due to error ").toString();
        int var9 = Log.e("GooglePlayServicesUtil", var8);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 8]
        }
        new Exception();
        throw new Exception();
        new i(var1, new Exception());
        throw new i(var1, new Exception());
        return;
    }

    public static boolean b(Context p0) {
        if (k.c != null && k.c != 0) {
            // jump to target [offset 56]
        }
        b var4 = c.a(p0);
        PackageInfo var5 = var4.b(64, "com.google.android.gms");
        l var6 = l.a(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 21]
        }
        boolean var10 = l.d(var5, 0);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 15]
        }
        boolean var14 = l.d(var5, 1);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 9]
        }
        k.b = 1;
        k.b = 0;
        k.c = 1;
        int var21 = Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", var14);
        k.c = 1;
        k.c = 1;
        throw var14;
        if (k.b != null && k.b != 0) {
            // jump to target [offset 14]
        }
        boolean var28 = "user".equals(Build.TYPE);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }
}
