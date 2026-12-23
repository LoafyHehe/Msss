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
        z var1 = new z(null, 100, null, null);
        z.f = var1;
        return;
    }

    public z(Boolean p0, int p1, Boolean p2, String p3) {
        super();
        EnumMap var1 = new EnumMap(k4.class);
        this.e = var1;
        if (p0 == null) {
        } else {
            boolean var2 = p0.booleanValue();
            if (var2) {
            } else {
            }
        }
        Object var3 = var1.put(k4.Z, i4.Z);
        this.a = p1;
        String var4 = this.d();
        this.b = var4;
        this.c = p2;
        this.d = p3;
        return;
    }

    public z(EnumMap p0, int p1, Boolean p2, String p3) {
        super();
        EnumMap var1 = new EnumMap(k4.class);
        this.e = var1;
        var1.putAll(p0);
        this.a = p1;
        String var2 = this.d();
        this.b = var2;
        this.c = p2;
        this.d = p3;
        return;
    }

    public static z b(String p0) {
        if (p0 != null) {
            int var1 = p0.length();
            if (var1 <= 0) {
            } else {
                String[] var2 = p0.split(":");
                int var3 = Integer.parseInt(var2[0]);
                EnumMap var4 = new EnumMap(k4.class);
                if (0 < j4.Y.q.length) {
                    char var5 = var2[1].charAt(0);
                    i4 var6 = l4.e(var5);
                    Object var7 = var4.put(j4.Y.q[0], var6);
                    continue;
                }
                z var8 = new z(var4, var3, null, null);
                return var8;
            }
        }
        return z.f;
    }

    public static z c(int p0, Bundle p1) {
        if (p1 == null) {
            z var1 = new z(null, p0, null, null);
            return var1;
        }
        EnumMap var2 = new EnumMap(k4.class);
        if (0 < j4.Y.q.length) {
            String var3 = p1.getString(j4.Y.q[0].q);
            i4 var4 = l4.d(var3);
            Object var5 = var2.put(j4.Y.q[0], var4);
            continue;
        }
        boolean var6 = p1.containsKey("is_dma_region");
        if (var6) {
            String var7 = p1.getString("is_dma_region");
            Boolean var8 = Boolean.valueOf(var7);
        }
        String var9 = p1.getString("cps_display_str");
        z var10 = new z(var2, p0, var8, var9);
        return var10;
    }

    public final i4 a() {
        Object var1 = this.e.get(k4.Z);
        if (var1 == null) {
        }
        return i4.X;
    }

    public final String d() {
        StringBuilder var1 = new StringBuilder();
        var1.append(this.a);
        if (0 < j4.Y.q.length) {
            var1.append(":");
            Object var2 = this.e.get(j4.Y.q[0]);
            char var3 = l4.h(var2);
            var1.append(var3);
            continue;
        }
        String var4 = var1.toString();
        return var4;
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof z)) {
        } else {
            boolean var1 = this.b.equalsIgnoreCase(p0.b);
            if (var1) {
                boolean var2 = Objects.equals(this.c, p0.c);
                if (var2) {
                    boolean var3 = Objects.equals(this.d, p0.d);
                    return var3;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.c == null) {
        } else {
            boolean var1 = this.c.booleanValue();
            if (1 != var1) {
            } else {
            }
        }
        if (this.d == null) {
        } else {
            int var2 = this.d.hashCode();
        }
        int var3 = this.b.hashCode();
        return ((var2 * var2) + (var3 + (7 * 7)));
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder("source=");
        String var2 = l4.a(this.a);
        var1.append(var2);
        if (0 < j4.Y.q.length) {
            var1.append(",");
            var1.append(j4.Y.q[0].q);
            var1.append("=");
            Object var3 = this.e.get(j4.Y.q[0]);
            if (var3 == null) {
                var1.append("uninitialized");
            } else {
                int var4 = var3.ordinal();
                if (var4 != 0) {
                    if (var4 != 1) {
                        if (var4 != 2) {
                            if (var4 != 3) {
                            } else {
                                var1.append("granted");
                                var1.append("denied");
                                var1.append("eu_consent_policy");
                                var1.append("uninitialized");
                            }
                        }
                    }
                }
            }
            continue;
        }
        if (this.c != null) {
            var1.append(",isDmaRegion=");
            var1.append(this.c);
        }
        if (this.d != null) {
            var1.append(",cpsDisplayStr=");
            var1.append(this.d);
        }
        String var5 = var1.toString();
        return var5;
    }
}
