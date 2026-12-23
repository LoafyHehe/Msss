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
        if (this.X == null) {
            Boolean var1 = this.u("app_measurement_lite");
            this.X = var1;
            if (var1 == null) {
                this.X = Boolean.FALSE;
            }
        }
        boolean var2 = Boolean.FALSE.booleanValue();
        if (!var2) {
            if (!this.q.X) {
            } else {
                return false;
            }
        }
        return true;
    }

    public final String m(String p0) {
        Class var1 = Class.forName("android.os.SystemProperties");
        new Class[2][0] = String.class;
        new Class[2][1] = String.class;
        Method var2 = var1.getMethod("get", new Class[2]);
        new Object[2][0] = p0;
        new Object[2][1] = "";
        Object var3 = var2.invoke(null, new Object[2]);
        k.g(var3);
        return var3;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var4, "SystemProperties.get() threw an exception");
        d3.m(this.q.o0);
        this.q.o0.o0.b(var5, "Could not access SystemProperties.get()");
        d3.m(this.q.o0);
        this.q.o0.o0.b(var6, "Could not find SystemProperties.get() method");
        d3.m(this.q.o0);
        this.q.o0.o0.b(var7, "Could not find SystemProperties class");
        return "";
    }

    public final void n() {
        Class var1 = this.q.getClass();
        return;
    }

    public final String o(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            Object var2 = p1.a(null);
            return var2;
        }
        String var3 = this.Z.e(p0, p1.a);
        Object var4 = p1.a(var3);
        return var4;
    }

    public final long p(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            Object var2 = p1.a(null);
            long var3 = var2.longValue();
            return var3;
        }
        String var4 = this.Z.e(p0, p1.a);
        boolean var5 = TextUtils.isEmpty(var4);
        if (var5) {
            Object var6 = p1.a(null);
            long var7 = var6.longValue();
            return var7;
        }
        long var8 = Long.parseLong(var4);
        Long var9 = Long.valueOf(var8, r3);
        Object var10 = p1.a(var9);
        long var11 = var10.longValue();
        return var11;
        Object var12 = p1.a(null);
        long var13 = var12.longValue();
        return var13;
    }

    public final int q(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            Object var2 = p1.a(null);
            int var3 = var2.intValue();
            return var3;
        }
        String var4 = this.Z.e(p0, p1.a);
        boolean var5 = TextUtils.isEmpty(var4);
        if (var5) {
            Object var6 = p1.a(null);
            int var7 = var6.intValue();
            return var7;
        }
        int var8 = Integer.parseInt(var4);
        Integer var9 = Integer.valueOf(var8);
        Object var10 = p1.a(var9);
        int var11 = var10.intValue();
        return var11;
        Object var12 = p1.a(null);
        int var13 = var12.intValue();
        return var13;
    }

    public final double r(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            Object var2 = p1.a(null);
            double var3 = var2.doubleValue();
            return var3;
        }
        String var4 = this.Z.e(p0, p1.a);
        boolean var5 = TextUtils.isEmpty(var4);
        if (var5) {
            Object var6 = p1.a(null);
            double var7 = var6.doubleValue();
            return var7;
        }
        double var8 = Double.parseDouble(var4);
        Double var9 = Double.valueOf(var8, r3);
        Object var10 = p1.a(var9);
        double var11 = var10.doubleValue();
        return var11;
        Object var12 = p1.a(null);
        double var13 = var12.doubleValue();
        return var13;
    }

    public final boolean s(String p0, z0 p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            Object var2 = p1.a(null);
            boolean var3 = var2.booleanValue();
            return var3;
        }
        String var4 = this.Z.e(p0, p1.a);
        boolean var5 = TextUtils.isEmpty(var4);
        if (var5) {
            Object var6 = p1.a(null);
            boolean var7 = var6.booleanValue();
            return var7;
        }
        boolean var8 = "1".equals(var4);
        Boolean var9 = Boolean.valueOf(var8);
        Object var10 = p1.a(var9);
        boolean var11 = var10.booleanValue();
        return var11;
    }

    public final Bundle t() {
        PackageManager var1 = this.q.q.getPackageManager();
        if (var1 == null) {
            d3.m(this.q.o0);
            this.q.o0.o0.a("Failed to load metadata: PackageManager is null");
            return null;
        } else {
            b var3 = c.a(this.q.q);
            String var4 = this.q.q.getPackageName();
            ApplicationInfo var5 = var3.a(128, var4);
            if (var5 == null) {
                d3.m(this.q.o0);
                this.q.o0.o0.a("Failed to load metadata: ApplicationInfo is null");
                return null;
            }
            return var5.metaData;
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(var2, "Failed to load metadata: Package name not found");
        return null;
    }

    public final Boolean u(String p0) {
        k.d(p0);
        Bundle var1 = this.t();
        if (var1 == null) {
            d3.m(this.q.o0);
            this.q.o0.o0.a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        boolean var2 = var1.containsKey(p0);
        if (!var2) {
            return null;
        }
        boolean var3 = var1.getBoolean(p0);
        Boolean var4 = Boolean.valueOf(var3);
        return var4;
    }

    public final boolean v() {
        Class var1 = this.q.getClass();
        Boolean var2 = this.u("firebase_analytics_collection_deactivated");
        if (var2 != null) {
            boolean var3 = var2.booleanValue();
            if (var3) {
                return true;
            }
        }
        return false;
    }

    public final boolean w() {
        Boolean var1 = this.u("google_analytics_automatic_screen_reporting_enabled");
        if (var1 != null) {
            boolean var2 = var1.booleanValue();
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public final i4 x(String p0, boolean p1) {
        k.d(p0);
        Bundle var1 = this.t();
        if (var1 == null) {
            d3.m(this.q.o0);
            this.q.o0.o0.a("Failed to load metadata: Metadata bundle is null");
        } else {
            Object var2 = var1.get(p0);
        }
        if (var2 == null) {
            return i4.X;
        }
        boolean var3 = Boolean.TRUE.equals(var2);
        if (var3) {
            return i4.n0;
        }
        boolean var4 = Boolean.FALSE.equals(var2);
        if (var4) {
            return i4.Z;
        }
        if (p1) {
            boolean var5 = "eu_consent_policy".equals(var2);
            if (var5) {
                return i4.Y;
            }
        }
        d3.m(this.q.o0);
        this.q.o0.r0.b(p0, "Invalid manifest metadata for");
        return i4.X;
    }
}
