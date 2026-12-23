// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i7;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

public class a {

    public static boolean a(Context p0, Intent p1) {
        PackageManager var1 = p0.getPackageManager();
        List var2 = var1.queryIntentActivities(p1, 65536);
        int var3 = var2.size();
        if (var3 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean b(Context p0) {
        new StringBuilder("market://details?id=");
        String var2 = p0.getPackageName();
        StringBuilder var3 = new StringBuilder("market://details?id=").append(var2);
        String var4 = new StringBuilder("market://details?id=").toString();
        Uri var5 = Uri.parse(var4);
        new Intent("android.intent.action.VIEW", var5);
        boolean var7 = a.a(p0, new Intent("android.intent.action.VIEW", var5));
        return var7;
    }

    public static boolean c(Activity p0) {
        SharedPreferences var1 = PreferenceManager.getDefaultSharedPreferences(p0);
        long var2 = System.currentTimeMillis();
        long var3 = var1.getLong("RATING_TIME", 0L, r5);
        if ("RATING_TIME" != null && "RATING_TIME" != 0) {
            // jump to target [offset 25]
        }
        new Random();
        int var8 = new Random().nextInt(15);
        long var9 = l.j();
        if (var8 >= 0) {
            // jump to target [offset 3]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 88]
        }
        if (r5 == null || r5 == 0) {
            // jump to target [offset 82]
        }
        if (2L <= 0) {
            // jump to target [offset 3]
        }
        boolean var22 = a.b(p0);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        new d$a(p0);
        d$a var27 = new d$a(p0).k(2131952548);
        d$a var28 = new d$a(p0).d(2131952545);
        new a$a(var1, p0);
        d$a var30 = new d$a(p0).setPositiveButton(2131952549, new a$a(var1, p0));
        new a$b(var1, p0);
        d$a var32 = new d$a(p0).setNegativeButton(2131952547, new a$b(var1, p0));
        new a$c(var1, p0);
        d$a var34 = new d$a(p0).g(2131952546, new a$c(var1, p0));
        new a$d(var1, p0);
        new d$a(p0).a.n = new a$d(var1, p0);
        d var37 = new d$a(p0).create();
        var37.show();
        return 1;
        return 0;
    }
}
