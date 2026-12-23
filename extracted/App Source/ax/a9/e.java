// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a9.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a9;

import android.content.Context;
import java.util.List;

public final class e {

    private final Context a;

    public e(Context p0) {
        new Object();
        new Object().a = p0;
        return;
    }

    private static b b(String p0) {
        Class var1 = Class.forName(p0);
        Object var2 = var1.newInstance();
        if ((var2 instanceof b) == null || (var2 instanceof b) == 0) {
            // jump to target [offset 5]
        }
        return var2;
        a.i(var2, "Expected instanceof GlideModule, but found: ");
        return 0;
        d.h("Expected instanceof GlideModule, but found: ", var2, r2);
        return 0;
        d.h("Expected instanceof GlideModule, but found: ", var2, r2);
        return 0;
        new IllegalArgumentException("Unable to find GlideModule implementation", var2);
        throw new IllegalArgumentException("Unable to find GlideModule implementation", var2);
    }

    public List a() {
        boolean var1 = Log.isLoggable("ManifestParser", 3);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        int var5 = Log.d("ManifestParser", "Loading Glide modules");
        new ArrayList();
        PackageManager var7 = this.a.getPackageManager();
        String var8 = this.a.getPackageName();
        ApplicationInfo var9 = var7.getApplicationInfo(var8, 128);
        if (var9.metaData != null && var9.metaData != 0) {
            // jump to target [offset 16]
        }
        boolean var13 = Log.isLoggable("ManifestParser", 3);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 115]
        }
        int var17 = Log.d("ManifestParser", "Got null app info metadata");
        return new ArrayList();
        boolean var19 = Log.isLoggable("ManifestParser", 2);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder("Got null app info metadata");
        StringBuilder var24 = new StringBuilder("Got null app info metadata").append(var9.metaData);
        String var25 = new StringBuilder("Got null app info metadata").toString();
        int var26 = Log.v("ManifestParser", var25);
        Set var27 = var9.metaData.keySet();
        Iterator var28 = var27.iterator();
        boolean var29 = var28.hasNext();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 56]
        }
        Object var33 = var28.next();
        Object var34 = var9.metaData.get(var33);
        boolean var35 = "GlideModule".equals(var34);
        if (var35 == null || var35 == 0) {
            // jump to target [offset -24]
        }
        b var39 = e.b(var33);
        boolean var40 = new ArrayList().add(var39);
        boolean var41 = Log.isLoggable("ManifestParser", 3);
        if (var41 == null || var41 == 0) {
            // jump to target [offset -37]
        }
        new StringBuilder();
        StringBuilder var46 = new StringBuilder().append("Loaded Glide module: ");
        StringBuilder var47 = new StringBuilder().append(var33);
        String var48 = new StringBuilder().toString();
        int var49 = Log.d("ManifestParser", var48);
        boolean var50 = Log.isLoggable("ManifestParser", 3);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 7]
        }
        int var54 = Log.d("ManifestParser", "Finished loading Glide modules");
        return new ArrayList();
        b.s("Unable to find metadata to parse GlideModules", "Finished loading Glide modules");
        return 0;
    }
}
