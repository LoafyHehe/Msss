// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;

public final class l extends f4 {

    public Boolean X;
    public String Y;
    public k Z;
    public Boolean n0;

    public final boolean j(String p0) {
        String var1 = this.Z.e(p0, "gaia_collection_enabled");
        boolean var2 = "1".equals(var1);
        return var2;
    }

    public final boolean k(String p0) {
        String var1 = this.Z.e(p0, "measurement.event_sampling_enabled");
        boolean var2 = "1".equals(var1);
        return var2;
    }

    public final boolean l() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 16]
        }
        Boolean var4 = this.u("app_measurement_lite");
        this.X = var4;
        if (var4 != null && var4 != 0) {
            // jump to target [offset 6]
        }
        this.X = Boolean.FALSE;
        boolean var10 = Boolean.FALSE.booleanValue();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 13]
        }
        if (this.q.X != null && this.q.X != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final String m(String p0) {
        Class var1 = Class.forName("android.os.SystemProperties");
        new Class[2][0] = String.class;
        new Class[2][1] = String.class;
        Method var4 = var1.getMethod("get", new Class[2]);
        new Object[2][0] = p0;
        new Object[2][1] = "";
        Object var7 = var4.invoke(0, new Object[2]);
        k.g(var7);
        return var7;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var7, "SystemProperties.get() threw an exception");
        d3.m(this.q.o0.o0.o0);
        this.q.o0.o0.o0.o0.b(var7, "Could not access SystemProperties.get()");
        d3.m(this.q.o0.o0.o0.o0.o0);
        this.q.o0.o0.o0.o0.o0.o0.b(var7, "Could not find SystemProperties.get() method");
        d3.m(this.q.o0.o0.o0.o0.o0.o0.o0);
        this.q.o0.o0.o0.o0.o0.o0.o0.o0.b(var7, "Could not find SystemProperties class");
        return "";
    }

    public final void n() {
        Class var1 = this.q.getClass();
        return;
    }

    public final String o(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        Object var5 = p1.a(0);
        return var5;
        String var7 = this.Z.e(var5, p1.a);
        Object var8 = p1.a(var7);
        return var8;
    }

    public final long p(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        Object var5 = p1.a(0);
        long var6 = var5.longValue();
        return var6;
        String var8 = this.Z.e(var6, p1.a);
        boolean var9 = TextUtils.isEmpty(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        Object var13 = p1.a(0);
        long var14 = var13.longValue();
        return var14;
        long var16 = Long.parseLong(var14);
        Long var17 = Long.valueOf(var16, r3);
        Object var18 = p1.a(var17);
        long var19 = var18.longValue();
        return var19;
        Object var21 = p1.a(0);
        long var22 = var21.longValue();
        return var22;
    }

    public final int q(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        Object var5 = p1.a(0);
        int var6 = var5.intValue();
        return var6;
        String var8 = this.Z.e(var6, p1.a);
        boolean var9 = TextUtils.isEmpty(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        Object var13 = p1.a(0);
        int var14 = var13.intValue();
        return var14;
        int var16 = Integer.parseInt(var14);
        Integer var17 = Integer.valueOf(var16);
        Object var18 = p1.a(var17);
        int var19 = var18.intValue();
        return var19;
        Object var21 = p1.a(0);
        int var22 = var21.intValue();
        return var22;
    }

    public final double r(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        Object var5 = p1.a(0);
        double var6 = var5.doubleValue();
        return var6;
        String var8 = this.Z.e(var6, p1.a);
        boolean var9 = TextUtils.isEmpty(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        Object var13 = p1.a(0);
        double var14 = var13.doubleValue();
        return var14;
        double var16 = Double.parseDouble(var14);
        Double var17 = Double.valueOf(var16, r3);
        Object var18 = p1.a(var17);
        double var19 = var18.doubleValue();
        return var19;
        Object var21 = p1.a(0);
        double var22 = var21.doubleValue();
        return var22;
    }

    public final boolean s(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        Object var5 = p1.a(0);
        boolean var6 = var5.booleanValue();
        return var6;
        String var8 = this.Z.e(var6, p1.a);
        boolean var9 = TextUtils.isEmpty(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        Object var13 = p1.a(0);
        boolean var14 = var13.booleanValue();
        return var14;
        boolean var16 = "1".equals(var14);
        Boolean var17 = Boolean.valueOf(var16);
        Object var18 = p1.a(var17);
        boolean var19 = var18.booleanValue();
        return var19;
    }

    public final Bundle t() {
        PackageManager var1 = this.q.q.getPackageManager();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Failed to load metadata: PackageManager is null");
        return 0;
        b var8 = c.a("Failed to load metadata: PackageManager is null");
        String var9 = "Failed to load metadata: PackageManager is null".getPackageName();
        ApplicationInfo var10 = var8.a(128, var9);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 13]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Failed to load metadata: ApplicationInfo is null");
        return 0;
        return this.q.o0.o0.metaData;
        d3.m(this.q.o0.o0.metaData.o0);
        this.q.o0.o0.metaData.o0.o0.b(this.q.o0.o0, "Failed to load metadata: Package name not found");
        return 0;
    }

    public final Boolean u(String p0) {
        k.d(p0);
        Bundle var2 = this.t();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Failed to load metadata: Metadata bundle is null");
        return 0;
        boolean var9 = "Failed to load metadata: Metadata bundle is null".containsKey(this.q.o0.o0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var14 = "Failed to load metadata: Metadata bundle is null".getBoolean(this.q.o0.o0);
        Boolean var15 = Boolean.valueOf(var14);
        return var15;
    }

    public final boolean v() {
        Class var1 = this.q.getClass();
        Boolean var2 = this.u("firebase_analytics_collection_deactivated");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 10]
        }
        boolean var6 = var2.booleanValue();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final boolean w() {
        Boolean var1 = this.u("google_analytics_automatic_screen_reporting_enabled");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        boolean var5 = var1.booleanValue();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final i4 x(String p0, boolean p1) {
        k.d(p0);
        Bundle var2 = this.t();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 16]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Failed to load metadata: Metadata bundle is null");
        Object var8 = 0.get(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return i4.X;
        boolean var13 = Boolean.TRUE.equals(var8);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        return i4.n0;
        boolean var18 = Boolean.FALSE.equals(var8);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 5]
        }
        return i4.Z;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 13]
        }
        boolean var26 = "eu_consent_policy".equals(var8);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 5]
        }
        return i4.Y;
        d3.m(this.q.o0);
        this.q.o0.r0.b(i4.Y, "Invalid manifest metadata for");
        return i4.X;
    }
}
