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
        super();
        this.a = p0;
        return;
    }

    private static b b(String p0) {
        Class var1 = Class.forName(p0);
        Object var2 = var1.newInstance();
        if ((var2 instanceof b)) {
            return var2;
        }
        a.i(var2, "Expected instanceof GlideModule, but found: ");
        return null;
        d.h("Expected instanceof GlideModule, but found: ", var2, var3);
        return null;
        d.h("Expected instanceof GlideModule, but found: ", var2, var4);
        return null;
        IllegalArgumentException var6 = new IllegalArgumentException("Unable to find GlideModule implementation", var5);
        throw var6;
    }

    public List a() {
        boolean var1 = Log.isLoggable("ManifestParser", 3);
        if (var1) {
            int var2 = Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList var3 = new ArrayList();
        PackageManager var4 = this.a.getPackageManager();
        String var5 = this.a.getPackageName();
        ApplicationInfo var6 = var4.getApplicationInfo(var5, 128);
        if (var6.metaData == null) {
            boolean var7 = Log.isLoggable("ManifestParser", 3);
            if (!var7) { break; }
            int var8 = Log.d("ManifestParser", "Got null app info metadata");
            return var3;
        } else {
            boolean var10 = Log.isLoggable("ManifestParser", 2);
            if (var10) {
                StringBuilder var11 = new StringBuilder("Got app info metadata: ");
                var11.append(var6.metaData);
                String var12 = var11.toString();
                int var13 = Log.v("ManifestParser", var12);
            }
            Set var14 = var6.metaData.keySet();
            Iterator var15 = var14.iterator();
            boolean var16 = var15.hasNext();
            if (var16) {
                Object var17 = var15.next();
                Object var18 = var6.metaData.get(var17);
                boolean var19 = "GlideModule".equals(var18);
                if (!var19) { continue; }
                b var20 = e.b(var17);
                boolean var21 = var3.add(var20);
                boolean var22 = Log.isLoggable("ManifestParser", 3);
                if (!var22) { continue; }
                StringBuilder var23 = new StringBuilder();
                var23.append("Loaded Glide module: ");
                var23.append(var17);
                String var24 = var23.toString();
                int var25 = Log.d("ManifestParser", var24);
                continue;
            }
            boolean var26 = Log.isLoggable("ManifestParser", 3);
            if (var26) {
                int var27 = Log.d("ManifestParser", "Finished loading Glide modules");
            }
            return var3;
        }
        b.s("Unable to find metadata to parse GlideModules", var9);
        return null;
    }
}
