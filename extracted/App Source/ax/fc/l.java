// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.content.Context;
import android.content.pm.PackageInfo;

public final class l {

    public static l c;
    public final Context a;
    public String b;

    public l(Context p0) {
        new Object();
        Context var2 = p0.getApplicationContext();
        new Object().a = var2;
        return;
    }

    public static l a(Context p0) {
        k.g(p0);
        if (l.c != null && l.c != 0) {
            // jump to target [offset 15]
        }
        z.a(p0);
        new l(p0);
        l.c = new l(p0);
        return new l(p0);
        throw p0;
    }

    public static final v c(PackageInfo p0, v[] p1) {
        if (p0.signatures != null && p0.signatures != 0) {
            // jump to target [offset 3]
        }
        if (p0.signatures == 1) {
            // jump to target [offset 10]
        }
        int var7 = Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
        return 0;
        byte[] var9 = "GoogleSignatureVerifier".signatures[idx].toByteArray();
        new w(var9);
        if (0 >= var9) {
            // jump to target [offset 16]
        }
        boolean var14 = "Package has more than one signature."[idx].equals(new w(var9));
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        return "Package has more than one signature."[idx];
        return 0;
    }

    public static final boolean d(PackageInfo p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 37]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 37]
        }
        boolean var7 = "com.android.vending".equals(p0.packageName);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 12]
        }
        boolean var11 = "com.google.android.gms".equals(p0.packageName);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 15]
        }
        if (p0.applicationInfo != null && p0.applicationInfo != 0) {
            // jump to target [offset 4]
        }
        if (0.flags == null || 0.flags == 0) {
            // jump to target [offset -6]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 30]
        }
        if (0.signatures == null || 0.signatures == 0) {
            // jump to target [offset 26]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 9]
        }
        v var30 = l.c(0, y.a);
        array[idx] = y.a[idx];
        v var32 = l.c(0, new v[1]);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final boolean b(int p0) {
        PackageManager var1 = this.a.getPackageManager();
        String[] var2 = var1.getPackagesForUid(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 367]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 4]
        }
        if (0 >= r5) {
            // jump to target [offset 354]
        }
        if (var2[idx] != null && var2[idx] != 0) {
            // jump to target [offset 9]
        }
        new h0("null pkg", 0, 0);
        boolean var16 = var2[idx].equals(this.b);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 318]
        }
        StrictMode$ThreadPolicy var20 = StrictMode.allowThreadDiskReads();
        z.c();
        boolean var22 = z.c.i();
        int var23 = Log.e("GoogleCertificates", "Failed to get Google certificates from remote", var22);
        StrictMode.setThreadPolicy(var20);
        if (0 == null || 0 == 0) {
            // jump to target [offset 142]
        }
        boolean var28 = k.b(this.a);
        StrictMode$ThreadPolicy var29 = StrictMode.allowThreadDiskReads();
        k.g(z.e);
        z.c();
        new b(z.e);
        new a0(var2[idx], var28, 0, new b(z.e), 0, 1);
        c0 var34 = z.c.V0(new a0(var2[idx], var28, 0, new b(z.e), 0, 1));
        if (var34.q == null || var34.q == 0) {
            // jump to target [offset 13]
        }
        int var38 = k0.h(var34.Z);
        new h0(0, 0, 1);
        int var40 = j.b(new h0(0, 0, 1).Y);
        if (var40 != 4) {
            // jump to target [offset 10]
        }
        new PackageManager$NameNotFoundException();
        if (new h0(0, 0, 1).X != null && new h0(0, 0, 1).X != 0) {
            // jump to target [offset 3]
        }
        int var48 = k0.h(new h0(0, 0, 1).Z);
        int var49 = j.b(new h0(0, 0, 1).Y);
        new h0("error checking package certificate", 0, 0);
        int var51 = Log.e("GoogleCertificates", "Failed to get Google certificates from remote", "error checking package certificate");
        new h0("module call", "error checking package certificate", 0);
        int var53 = Log.e("GoogleCertificates", "Failed to get Google certificates from remote", "error checking package certificate");
        String var54 = "error checking package certificate".getMessage();
        String var55 = String.valueOf(var54);
        String var56 = "module init: ".concat(var55);
        new h0(var56, "error checking package certificate", 0);
        StrictMode.setThreadPolicy(var29);
        StrictMode.setThreadPolicy(var29);
        throw "error checking package certificate";
        PackageManager var61 = new h0(var56, "error checking package certificate", 0).getPackageManager();
        PackageInfo var62 = var61.getPackageInfo(var2[idx], 64);
        boolean var63 = k.b(this.a);
        if (var62 != null && var62 != 0) {
            // jump to target [offset 9]
        }
        new h0(var56, 0, 0);
        if (var62.signatures == null || var62.signatures == 0) {
            // jump to target [offset 81]
        }
        if (var62.signatures == new h0(var56, 0, 0)) {
            // jump to target [offset 3]
        }
        byte[] var74 = var62.signatures[idx].toByteArray();
        new w(var74);
        StrictMode$ThreadPolicy var76 = StrictMode.allowThreadDiskReads();
        h0 var77 = z.b(var62.packageName, new w(var74), var63, 0);
        StrictMode.setThreadPolicy(var76);
        if (var77.a == null || var77.a == 0) {
            // jump to target [offset 40]
        }
        if (var62.applicationInfo == null || var62.applicationInfo == 0) {
            // jump to target [offset 36]
        }
        if (var62.applicationInfo.flags == null || var62.applicationInfo.flags == 0) {
            // jump to target [offset 30]
        }
        StrictMode$ThreadPolicy var88 = StrictMode.allowThreadDiskReads();
        h0 var89 = z.b(var62.packageName, new w(var74), 0, new h0(var56, 0, 0));
        StrictMode.setThreadPolicy(var88);
        if (var89.a == null || var89.a == 0) {
            // jump to target [offset 15]
        }
        new h0("debuggable release cert app rejected", 0, 0);
        StrictMode.setThreadPolicy(var88);
        throw "debuggable release cert app rejected";
        StrictMode.setThreadPolicy(var77.a);
        throw "debuggable release cert app rejected";
        new h0("single cert required", 0, 0);
        if (new h0("single cert required", 0, 0).a == null || new h0("single cert required", 0, 0).a == 0) {
            // jump to target [offset 4]
        }
        this.b = var2[idx];
        String var104 = "no pkg ".concat(var2[idx]);
        new h0(var104, new h0("single cert required", 0, 0), 0);
        StrictMode.setThreadPolicy(var88);
        throw new h0(var104, new h0("single cert required", 0, 0), 0);
        if (h0.d.a == null || h0.d.a == 0) {
            // jump to target [offset 3]
        }
        k.g(h0.d);
        new h0("no pkgs", 0, 0);
        if (new h0("no pkgs", 0, 0).a != null && new h0("no pkgs", 0, 0).a != 0) {
            // jump to target [offset 28]
        }
        boolean var116 = Log.isLoggable("GoogleCertificatesRslt", 3);
        if (var116 == null || var116 == 0) {
            // jump to target [offset 19]
        }
        if (new h0("no pkgs", 0, 0).c == null || new h0("no pkgs", 0, 0).c == 0) {
            // jump to target [offset 10]
        }
        // ... (9 additional opcodes)
    }
}
