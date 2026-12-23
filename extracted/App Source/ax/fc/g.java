// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.content.Context;
import android.content.Intent;

public class g {

    public static final int a;
    public static final g b;

    static {
        g.a = 12451000;
        new g();
        g.b = new g();
        return;
    }

    public g() {
        new Object();
        return;
    }

    public Intent a(Context p0, int p1, String p2) {
        if (p1 == 1) {
            // jump to target [offset 29]
        }
        if (p1 == 2) {
            // jump to target [offset 26]
        }
        if (p1 == 3) {
            // jump to target [offset 3]
        }
        return 0;
        Uri var11 = Uri.fromParts("package", "com.google.android.gms", 0);
        new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        Intent var13 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(var11);
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 24]
        }
        boolean var18 = s0.j(var11);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
        Intent var23 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION").setPackage("com.google.android.wearable.app");
        return new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
        new StringBuilder("gcore_");
        StringBuilder var26 = new StringBuilder("gcore_").append(g.a);
        StringBuilder var27 = new StringBuilder("gcore_").append("-");
        boolean var28 = TextUtils.isEmpty("android.settings.APPLICATION_DETAILS_SETTINGS");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 5]
        }
        StringBuilder var32 = new StringBuilder("gcore_").append("android.settings.APPLICATION_DETAILS_SETTINGS");
        StringBuilder var33 = new StringBuilder("gcore_").append("-");
        if (new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION") == null || new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION") == 0) {
            // jump to target [offset 9]
        }
        String var37 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION").getPackageName();
        StringBuilder var38 = new StringBuilder("gcore_").append(var37);
        StringBuilder var39 = new StringBuilder("gcore_").append("-");
        if (new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION") == null || new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION") == 0) {
            // jump to target [offset 22]
        }
        b var43 = c.a(new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION"));
        String var44 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION").getPackageName();
        PackageInfo var45 = var43.b(0, var44);
        StringBuilder var46 = new StringBuilder("gcore_").append(var45.versionCode);
        String var47 = new StringBuilder("gcore_").toString();
        new Intent("android.intent.action.VIEW");
        Uri var49 = Uri.parse("market://details");
        Uri$Builder var50 = var49.buildUpon();
        Uri$Builder var51 = var50.appendQueryParameter("id", "com.google.android.gms");
        boolean var52 = TextUtils.isEmpty(var47);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 7]
        }
        Uri$Builder var56 = var51.appendQueryParameter("pcampaignid", var47);
        Uri var57 = var51.build();
        Intent var58 = new Intent("android.intent.action.VIEW").setData(var57);
        Intent var59 = new Intent("android.intent.action.VIEW").setPackage("com.android.vending");
        Intent var60 = new Intent("android.intent.action.VIEW").addFlags(524288);
        return new Intent("android.intent.action.VIEW");
    }

    public int b(Context p0, int p1) {
        Resources var1 = p0.getResources();
        String var2 = var1.getString(2131951780);
        int var3 = Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        String var4 = p0.getPackageName();
        boolean var5 = "com.google.android.gms".equals(var4);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 120]
        }
        boolean var9 = k.d.get();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        if (l0.b == null || l0.b == 0) {
            // jump to target [offset 6]
        }
        l0.b = 1;
        String var17 = p0.getPackageName();
        b var18 = c.a(p0);
        ApplicationInfo var19 = var18.a(128, var17);
        if (var19.metaData != null && var19.metaData != 0) {
            // jump to target [offset 4]
        }
        String var23 = var19.metaData.getString("com.google.app.id");
        int var24 = var19.metaData.getInt("com.google.android.gms.version");
        l0.c = var24;
        int var26 = Log.wtf("MetadataValueReader", "This should never happen.", var24);
        if (l0.c == null || l0.c == 0) {
            // jump to target [offset 43]
        }
        if (l0.c != 12451000) {
            // jump to target [offset 3]
        }
        new StringBuilder("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
        StringBuilder var34 = new StringBuilder("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ").append(g.a);
        StringBuilder var35 = new StringBuilder("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ").append(" but found ");
        StringBuilder var36 = new StringBuilder("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ").append(l0.c);
        StringBuilder var37 = new StringBuilder("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ").append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_ser");
        String var38 = new StringBuilder("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ").toString();
        new IllegalStateException(var38);
        throw new IllegalStateException(var38);
        new GooglePlayServicesMissingManifestValueException();
        throw new GooglePlayServicesMissingManifestValueException();
        throw new GooglePlayServicesMissingManifestValueException();
        boolean var44 = s0.j(new GooglePlayServicesMissingManifestValueException());
        if (var44 != null && var44 != 0) {
            // jump to target [offset 47]
        }
        if (s0.u0 != null && s0.u0 != 0) {
            // jump to target [offset 35]
        }
        PackageManager var51 = new GooglePlayServicesMissingManifestValueException().getPackageManager();
        boolean var52 = var51.hasSystemFeature("android.hardware.type.iot");
        if (var52 != null && var52 != 0) {
            // jump to target [offset 14]
        }
        PackageManager var56 = new GooglePlayServicesMissingManifestValueException().getPackageManager();
        boolean var57 = var56.hasSystemFeature("android.hardware.type.embedded");
        if (var57 == null || var57 == 0) {
            // jump to target [offset 4]
        }
        Boolean var61 = Boolean.valueOf(0);
        s0.u0 = var61;
        boolean var63 = var61.booleanValue();
        if (var63 != null && var63 != 0) {
            // jump to target [offset 4]
        }
        if (var38 < 0) {
            // jump to target [offset 4]
        }
        k.a(0);
        String var71 = new GooglePlayServicesMissingManifestValueException().getPackageName();
        PackageManager var72 = new GooglePlayServicesMissingManifestValueException().getPackageManager();
        if (0 == null || 0 == 0) {
            // jump to target [offset 28]
        }
        PackageInfo var76 = var72.getPackageInfo("com.android.vending", 8256);
        String var77 = String.valueOf(var71);
        String var78 = var77.concat(" requires the Google Play Store, but it is missing.");
        int var79 = Log.w("GooglePlayServicesUtil", var78);
        PackageInfo var80 = var72.getPackageInfo("com.google.android.gms", 64);
        l var81 = l.a(new GooglePlayServicesMissingManifestValueException());
        boolean var82 = l.d(var80, new StringBuilder("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected "));
        if (var82 != null && var82 != 0) {
            // jump to target [offset 19]
        }
        String var86 = String.valueOf("GooglePlayServicesUtil");
        String var87 = var86.concat(" requires Google Play services, but their signature is invalid.");
        int var88 = Log.w("GooglePlayServicesUtil", var87);
        if (" requires Google Play services, but their signature is invalid." == null || " requires Google Play services, but their signature is invalid." == 0) {
            // jump to target [offset 28]
        }
        k.g(0);
        boolean var93 = l.d(0, new StringBuilder("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected "));
        if (var93 != null && var93 != 0) {
            // jump to target [offset 19]
        }
        String var97 = String.valueOf("GooglePlayServicesUtil");
        String var98 = var97.concat(" requires Google Play Store, but its signature is invalid.");
        int var99 = Log.w("GooglePlayServicesUtil", var98);
        if (" requires Google Play Store, but its signature is invalid." == null || " requires Google Play Store, but its signature is invalid." == 0) {
            // jump to target [offset 35]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 33]
        }
        boolean var106 = 0.signatures[idx].equals(var80.signatures[idx]);
        if (var106 != null && var106 != 0) {
            // jump to target [offset 19]
        }
        String var110 = String.valueOf("GooglePlayServicesUtil");
        String var111 = var110.concat(" requires Google Play Store, but its signature doesn't match that of Google Play services.");
        int var112 = Log.w("GooglePlayServicesUtil", var111);
        if (var80.versionCode != -1) {
            // jump to target [offset 4]
        }
        if (var111 != -1) {
            // jump to target [offset 3]
        }
        if (-1 >= -1) {
            // jump to target [offset 39]
        }
        // ... (84 additional opcodes)
    }
}
