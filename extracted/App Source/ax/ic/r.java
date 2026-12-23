// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.content.Context;
import ax.a0.s;
import java.util.Locale;

public final class r {

    public static final s a;
    public static Locale b;

    static {
        new s();
        r.a = new s();
        return;
    }

    public static String a(Context p0) {
        String var1 = p0.getPackageName();
        b var2 = c.a(p0);
        PackageManager var3 = var2.a.getPackageManager();
        PackageManager var4 = var2.a.getPackageManager();
        ApplicationInfo var5 = var4.getApplicationInfo(var1, 0);
        CharSequence var6 = var3.getApplicationLabel(var5);
        String var7 = var6.toString();
        return var7;
        ApplicationInfo var9 = var7.getApplicationInfo();
        boolean var10 = TextUtils.isEmpty(var9.name);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        return var9.name;
    }

    public static String b(Context p0, int p1) {
        Resources var1 = p0.getResources();
        String var2 = r.a(p0);
        if (p1 == 1) {
            // jump to target [offset 134]
        }
        if (p1 == 2) {
            // jump to target [offset 105]
        }
        if (p1 == 3) {
            // jump to target [offset 90]
        }
        if (p1 == 5) {
            // jump to target [offset 80]
        }
        if (p1 == 7) {
            // jump to target [offset 70]
        }
        if (p1 == 9) {
            // jump to target [offset 54]
        }
        if (p1 == 20) {
            // jump to target [offset 43]
        }
        array[idx] = var2;
        String var25 = var1.getString(2131951780, new Object[1]);
        return var25;
        array[idx] = var2;
        String var28 = var1.getString(2131951785, new Object[1]);
        return var28;
        String var30 = r.d(var28, "common_google_play_services_sign_in_failed_text", var2);
        return var30;
        String var32 = r.d(var30, "common_google_play_services_api_unavailable_text", var2);
        return var32;
        String var34 = r.d(var32, "common_google_play_services_restricted_profile_text", var2);
        return var34;
        array[idx] = var2;
        String var37 = var1.getString(2131951781, new Object[1]);
        return var37;
        String var39 = r.d(var37, "common_google_play_services_network_error_text", var2);
        return var39;
        String var41 = r.d(var39, "common_google_play_services_invalid_account_text", var2);
        return var41;
        array[idx] = var2;
        String var44 = var1.getString(2131951773, new Object[1]);
        return var44;
        boolean var46 = s0.j(var44);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 10]
        }
        String var50 = var1.getString(2131951786);
        return var50;
        array[idx] = var2;
        String var53 = var1.getString(2131951783, new Object[1]);
        return var53;
        array[idx] = var2;
        String var56 = var1.getString(2131951776, new Object[1]);
        return var56;
    }

    public static String c(Context p0, int p1) {
        Resources var1 = p0.getResources();
        new StringBuilder("Unexpected error code ");
        StringBuilder var3 = new StringBuilder("Unexpected error code ").append(p1);
        String var4 = new StringBuilder("Unexpected error code ").toString();
        int var5 = Log.e("GoogleApiAvailability", var4);
        return 0;
        int var7 = Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
        String var8 = r.e(var4, "common_google_play_services_restricted_profile_title");
        return var8;
        int var10 = Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
        String var11 = r.e(var8, "common_google_play_services_sign_in_failed_title");
        return var11;
        int var13 = Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
        return 0;
        int var15 = Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
        return 0;
        int var17 = Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
        return 0;
        int var19 = Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
        return 0;
        int var21 = Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
        return 0;
        int var23 = Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
        String var24 = r.e("Internal error occurred. Please see logs for detailed information", "common_google_play_services_network_error_title");
        return var24;
        int var26 = Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
        String var27 = r.e(var24, "common_google_play_services_invalid_account_title");
        return var27;
        return 0;
        String var30 = "Unexpected error code ".getString(2131951774);
        return var30;
        String var32 = "Unexpected error code ".getString(2131951784);
        return var32;
        String var34 = "Unexpected error code ".getString(2131951777);
        return var34;
    }

    public static String d(Context p0, String p1, String p2) {
        Resources var1 = p0.getResources();
        String var2 = r.e(p0, p1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 9]
        }
        String var6 = var1.getString(2131951780);
        Configuration var7 = var1.getConfiguration();
        array[idx] = p2;
        String var9 = String.format(var7.locale, var6, new Object[1]);
        return var9;
    }

    public static String e(Context p0, String p1) {
        Resources var1 = p0.getResources();
        Configuration var2 = var1.getConfiguration();
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 17]
        }
        LocaleList var6 = d.a(var2);
        new j(var6);
        new g(new j(var6));
        array[idx] = var6.locale;
        g var10 = g.a(new Locale[1]);
        Locale var11 = var10.a.get(0);
        boolean var12 = var11.equals(r.b);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 10]
        }
        r.a.clear();
        r.b = var11;
        Object var18 = r.a.get(p1);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        return var18;
        PackageManager var23 = p0.getPackageManager();
        Resources var24 = var23.getResourcesForApplication("com.google.android.gms");
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        int var28 = 0.getIdentifier(p1, "string", "com.google.android.gms");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 13]
        }
        String var32 = "Missing resource: ".concat(p1);
        int var33 = Log.w("GoogleApiAvailability", var32);
        String var34 = "GoogleApiAvailability".getString(var28);
        boolean var35 = TextUtils.isEmpty(var34);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 13]
        }
        String var39 = "Got empty resource: ".concat(var32);
        int var40 = Log.w("GoogleApiAvailability", var39);
        return 0;
        Object var42 = r.a.put(var39, "GoogleApiAvailability");
        return "GoogleApiAvailability";
        throw "GoogleApiAvailability";
    }
}
