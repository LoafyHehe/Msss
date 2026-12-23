// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import ax.hc.f;
import ax.ic.u;
import com.google.android.gms.common.api.GoogleApiActivity;

@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {d.class, e.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
public final class f extends g {

    public static final Object c;
    public static final f d;

    static {
        new Object();
        f.c = new Object();
        new g();
        f.d = new g();
        return;
    }

    public static AlertDialog d(Activity p0, int p1, u p2, DialogInterface$OnCancelListener p3) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new TypedValue();
        Resources$Theme var6 = p0.getTheme();
        boolean var7 = var6.resolveAttribute(16843529, new TypedValue(), 1);
        Resources var8 = p0.getResources();
        String var9 = var8.getResourceEntryName(new TypedValue().resourceId);
        boolean var10 = "Theme.Dialog.Alert".equals(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 8]
        }
        new AlertDialog$Builder(p0, 5);
        if (new AlertDialog$Builder(p0, 5) != null && new AlertDialog$Builder(p0, 5) != 0) {
            // jump to target [offset 7]
        }
        new AlertDialog$Builder(p0);
        String var19 = r.b(p0, p1);
        AlertDialog$Builder var20 = new AlertDialog$Builder(p0).setMessage(var19);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        AlertDialog$Builder var24 = new AlertDialog$Builder(p0).setOnCancelListener(p3);
        Resources var25 = p0.getResources();
        if (p1 == 1) {
            // jump to target [offset 32]
        }
        if (p1 == 2) {
            // jump to target [offset 21]
        }
        if (p1 == 3) {
            // jump to target [offset 10]
        }
        String var35 = var25.getString(17039370);
        String var36 = var35.getString(2131951772);
        String var37 = var36.getString(2131951782);
        String var38 = var37.getString(2131951775);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 5]
        }
        AlertDialog$Builder var42 = new AlertDialog$Builder(p0).setPositiveButton(var38, p2);
        String var43 = r.c(p0, p1);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 5]
        }
        AlertDialog$Builder var47 = new AlertDialog$Builder(p0).setTitle(var43);
        String var48 = d.c(p1, "Creating dialog for Google Play services availability issue. ConnectionResult=");
        new IllegalArgumentException();
        int var50 = Log.w("GoogleApiAvailability", var48, new IllegalArgumentException());
        AlertDialog var51 = new AlertDialog$Builder(p0).create();
        return var51;
    }

    public static void e(Activity p0, AlertDialog p1, String p2, DialogInterface$OnCancelListener p3) {
        if ((p0 instanceof n) == null || (p0 instanceof n) == 0) {
            // jump to target [offset 33]
        }
        FragmentManager var4 = p0.getSupportFragmentManager();
        new m();
        k.h(p1, "Cannot display null dialog");
        p1.setOnCancelListener(0);
        p1.setOnDismissListener(0);
        new m().B1 = p1;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 4]
        }
        new m().C1 = p3;
        new m().f3(var4, p2);
        return;
        FragmentManager var16 = var4.getFragmentManager();
        new DialogFragment();
        k.h(p1, "Cannot display null dialog");
        p1.setOnCancelListener(0);
        p1.setOnDismissListener(0);
        new DialogFragment().q = p1;
        if (p3 == null || p3 == 0) {
            // jump to target [offset 4]
        }
        new DialogFragment().X = p3;
        new DialogFragment().show(var16, p2);
        return;
    }

    public final Intent a(Context p0, int p1, String p2) {
        Intent var1 = super.a(p0, p1, p2);
        return var1;
    }

    public final AlertDialog c(Activity p0, int p1, int p2, GoogleApiActivity p3) {
        Intent var1 = super.a(p0, p1, "d");
        new s(p0, var1, p2);
        AlertDialog var3 = f.d(p0, p1, new s(p0, var1, p2), p3);
        return var3;
    }

    public final void f(Context p0, int p1, PendingIntent p2) {
        String var1 = u.j("GMS core API Availability. ConnectionResult=", p1, ", tag=null");
        new IllegalArgumentException();
        int var3 = Log.w("GoogleApiAvailability", var1, new IllegalArgumentException());
        if (p1 != 18) {
            // jump to target [offset 14]
        }
        new n(this, p0);
        boolean var8 = new n(this, p0).sendEmptyMessageDelayed(1, 120000L, r3);
        return;
        if (p2 != null && p2 != 0) {
            // jump to target [offset 12]
        }
        if (new n(this, p0) != 6) {
            // jump to target [offset 9]
        }
        int var16 = Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        return;
        if ("Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead." != 6) {
            // jump to target [offset 9]
        }
        String var21 = r.e("GoogleApiAvailability", "common_google_play_services_resolution_required_title");
        String var22 = r.c("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 10]
        }
        Resources var26 = "GoogleApiAvailability".getResources();
        String var27 = var26.getString(2131951779);
        if ("Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead." == 6) {
            // jump to target [offset 12]
        }
        if ("Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead." != 19) {
            // jump to target [offset 3]
        }
        String var34 = r.b("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        String var35 = r.a("GoogleApiAvailability");
        String var36 = r.d("GoogleApiAvailability", "common_google_play_services_resolution_required_text", var35);
        Resources var37 = "GoogleApiAvailability".getResources();
        Object var38 = "GoogleApiAvailability".getSystemService("notification");
        k.g(var38);
        new o("GoogleApiAvailability", 0);
        new o("GoogleApiAvailability", 0).o = 1;
        new o("GoogleApiAvailability", 0).e(16, 1);
        CharSequence var43 = o.b(var27);
        new o("GoogleApiAvailability", 0).e = var43;
        new q();
        CharSequence var46 = o.b(var36);
        new q().e = var46;
        if (new o("GoogleApiAvailability", 0).l == new q()) {
            // jump to target [offset 7]
        }
        new o("GoogleApiAvailability", 0).l = new q();
        new q().g(new o("GoogleApiAvailability", 0));
        PackageManager var53 = "GoogleApiAvailability".getPackageManager();
        if (s0.s0 != null && s0.s0 != 0) {
            // jump to target [offset 14]
        }
        boolean var57 = var53.hasSystemFeature("android.hardware.type.watch");
        Boolean var58 = Boolean.valueOf(var57);
        s0.s0 = var58;
        boolean var60 = var58.booleanValue();
        if (var60 == null || var60 == 0) {
            // jump to target [offset 44]
        }
        ApplicationInfo var64 = "GoogleApiAvailability".getApplicationInfo();
        new o("GoogleApiAvailability", 0).u.icon = var64.icon;
        new o("GoogleApiAvailability", 0).i = 2;
        boolean var67 = s0.j("GoogleApiAvailability");
        if (var67 == null || var67 == 0) {
            // jump to target [offset 23]
        }
        String var71 = var37.getString(2131951787);
        new m(2131230929, var71, p2);
        boolean var73 = new o("GoogleApiAvailability", 0).b.add(new m(2131230929, var71, p2));
        new o("GoogleApiAvailability", 0).g = p2;
        new o("GoogleApiAvailability", 0).u.icon = 17301642;
        String var76 = 2131230929.getString(new m(2131230929, var71, p2));
        new o("GoogleApiAvailability", 0).g(var76);
        long var78 = System.currentTimeMillis();
        new o("GoogleApiAvailability", 0).u.when = var78;
        new o("GoogleApiAvailability", 0).g = p2;
        new o("GoogleApiAvailability", 0).c(var71);
        boolean var82 = e.a();
        if (var82 != null && var82 != 0) {
            // jump to target [offset 3]
        }
        boolean var86 = e.a();
        if (var86 == null || var86 == 0) {
            // jump to target [offset 85]
        }
        NotificationChannel var90 = var38.getNotificationChannel("com.google.android.gms.availability");
        Resources var91 = "GoogleApiAvailability".getResources();
        String var92 = var91.getString(2131951778);
        if (var90 != null && var90 != 0) {
            // jump to target [offset 14]
        }
        new NotificationChannel("com.google.android.gms.availability", var92, 4);
        var38.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", var92, 4));
        CharSequence var98 = "com.google.android.gms.availability".getName();
        boolean var99 = var92.contentEquals(var98);
        if (var99 != null && var99 != 0) {
            // jump to target [offset 8]
        }
        "com.google.android.gms.availability".setName(var92);
        var38.createNotificationChannel("com.google.android.gms.availability");
        new o("GoogleApiAvailability", 0).r = "com.google.android.gms.availability";
        Notification var106 = new o("GoogleApiAvailability", 0).a();
        if ("Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead." == 1) {
            // jump to target [offset 11]
        }
        if ("Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead." == 2) {
            // jump to target [offset 9]
        }
        if ("Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead." == 3) {
            // jump to target [offset 6]
        }
        k.a.set(0);
        var38.notify(10436, var106);
        return;
        throw var106;
        u.k();
        // ... (1 additional opcodes)
    }

    @ResultIgnorabilityUnspecified
    public final void g(Activity p0, f p1, int p2, DialogInterface$OnCancelListener p3) {
        Intent var1 = super.a(p0, p2, "d");
        new t(var1, p1);
        AlertDialog var3 = f.d(p0, p2, new t(var1, p1), p3);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 3]
        }
        return;
        f.e(p0, var3, "GooglePlayServicesErrorDialog", p3);
        return;
    }
}
