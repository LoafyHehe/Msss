// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.EnumMap;

public final class z {

    public static final z f;
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;

    static {
        z var1 = new z(0, 100, 0, 0);
        z.f = var1;
        return;
    }

    public z(Boolean p0, int p1, Boolean p2, String p3) {
        super();
        EnumMap var2 = new EnumMap(k4.class);
        this.e = var2;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 5]
        }
        boolean var7 = i4.X.booleanValue();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 5]
        }
        Object var11 = var2.put(k4.Z, i4.Z);
        this.a = p1;
        String var13 = this.d();
        this.b = var13;
        this.c = p2;
        this.d = p3;
        return;
    }

    public z(EnumMap p0, int p1, Boolean p2, String p3) {
        super();
        EnumMap var2 = new EnumMap(k4.class);
        this.e = var2;
        var2.putAll(p0);
        this.a = p1;
        String var6 = this.d();
        this.b = var6;
        this.c = p2;
        this.d = p3;
        return;
    }

    public static z b(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 66]
        }
        int var4 = p0.length();
        if (var4 > 0) {
            // jump to target [offset 3]
        }
        String[] var8 = p0.split(":");
        int var9 = Integer.parseInt(var8[0]);
        EnumMap var10 = new EnumMap(k4.class);
        if (0 >= r4) {
            // jump to target [offset 23]
        }
        char var14 = var8[1].charAt(0);
        i4 var15 = l4.e(var14);
        Object var16 = var10.put(j4.Y.q[0], var15);
        z var17 = new z(var10, var9, 0, 0);
        return var17;
        return z.f;
    }

    public static z c(int p0, Bundle p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 8]
        }
        z var4 = new z(0, p0, 0, 0);
        return var4;
        EnumMap var6 = new EnumMap(k4.class);
        if (0 >= r3) {
            // jump to target [offset 20]
        }
        String var10 = var4.getString(j4.Y.q[0].q);
        i4 var11 = l4.d(var10);
        Object var12 = var6.put(j4.Y.q[0], var11);
        boolean var13 = var4.containsKey("is_dma_region");
        if (var13 == null || var13 == 0) {
            // jump to target [offset 10]
        }
        String var17 = var4.getString("is_dma_region");
        Boolean var18 = Boolean.valueOf(var17);
        String var19 = var4.getString("cps_display_str");
        z var20 = new z(var6, p0, var18, var19);
        return var20;
    }

    public final i4 a() {
        Object var1 = this.e.get(k4.Z);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return i4.X;
    }

    public final String d() {
        StringBuilder var1 = new StringBuilder();
        StringBuilder var2 = var1.append(this.a);
        if (0 >= r2) {
            // jump to target [offset 27]
        }
        StringBuilder var6 = var1.append(":");
        Object var7 = this.e.get(j4.Y.q[0]);
        char var8 = l4.h(var7);
        StringBuilder var9 = var1.append(var8);
        String var10 = var1.toString();
        return var10;
    }

    public final boolean equals(Object p0) {
        if ((p0 instanceof z) != null && (p0 instanceof z) != 0) {
            // jump to target [offset 3]
        }
        boolean var4 = this.b.equalsIgnoreCase(p0.b);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 21]
        }
        boolean var8 = Objects.equals(this.c, p0.c);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 11]
        }
        boolean var12 = Objects.equals(this.d, p0.d);
        return var12;
        return 0;
    }

    public final int hashCode() {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 4]
        }
        boolean var4 = 3.booleanValue();
        if (1 == var4) {
            // jump to target [offset 5]
        }
        if (this.d != null && this.d != 0) {
            // jump to target [offset 5]
        }
        int var11 = 17.hashCode();
        int var12 = this.b.hashCode();
        return var11;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder("source=");
        String var2 = l4.a(this.a);
        StringBuilder var3 = var1.append(var2);
        if (0 >= r2) {
            // jump to target [offset 75]
        }
        StringBuilder var7 = var1.append(",");
        StringBuilder var8 = var1.append(j4.Y.q[0].q);
        StringBuilder var9 = var1.append("=");
        Object var10 = this.e.get(j4.Y.q[0]);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 6]
        }
        StringBuilder var14 = var1.append("uninitialized");
        int var15 = var10.ordinal();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 30]
        }
        if (var15 == 1) {
            // jump to target [offset 21]
        }
        if (var15 == 2) {
            // jump to target [offset 12]
        }
        if (var15 == 3) {
            // jump to target [offset 3]
        }
        StringBuilder var28 = var1.append("granted");
        StringBuilder var29 = var1.append("denied");
        StringBuilder var30 = var1.append("eu_consent_policy");
        StringBuilder var31 = var1.append(3);
        if (this.c == null || this.c == 0) {
            // jump to target [offset 10]
        }
        StringBuilder var35 = var1.append(",isDmaRegion=");
        StringBuilder var36 = var1.append(this.c);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 10]
        }
        StringBuilder var40 = var1.append(",cpsDisplayStr=");
        StringBuilder var41 = var1.append(this.d);
        String var42 = var1.toString();
        return var42;
    }
}
