// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.e9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import android.os.Parcelable;
import ax.xc.b;
import ax.xc.c9;
import ax.xc.e3;
import ax.xc.h3;
import ax.xc.h6;
import ax.xc.j3;
import ax.xc.j5;
import ax.xc.k5;
import ax.xc.l9;
import ax.xc.m5;
import ax.xc.m9;
import ax.xc.n5;
import ax.xc.s5;
import ax.xc.t5;
import ax.xc.z5;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class e9 extends n8 {

    public static final void A(StringBuilder p0, int p1, String p2, Object p3) {
        if (p3 == null) {
            return;
        }
        e9.u(p0, (p1 + p1));
        p0.append(p2);
        p0.append(": ");
        p0.append(p3);
        p0.append(10);
        return;
    }

    public static final void B(StringBuilder p0, int p1, String p2, h3 p3) {
        if (p3 == null) {
            return;
        }
        e9.u(p0, p1);
        p0.append(p2);
        p0.append(" {\n");
        boolean var1 = p3.q();
        if (var1) {
            int var2 = p3.A();
            if (var2 != 1) {
                if (var2 != 2) {
                    if (var2 != 3) {
                        if (var2 != 4) {
                        } else {
                        }
                    }
                }
            }
            e9.A(p0, p1, "comparison_type", "UNKNOWN_COMPARISON_TYPE");
        }
        boolean var3 = p3.r();
        if (var3) {
            boolean var4 = p3.s();
            Boolean var5 = Boolean.valueOf(var4);
            e9.A(p0, p1, "match_as_float", var5);
        }
        boolean var6 = p3.t();
        if (var6) {
            String var7 = p3.u();
            e9.A(p0, p1, "comparison_value", var7);
        }
        boolean var8 = p3.v();
        if (var8) {
            String var9 = p3.w();
            e9.A(p0, p1, "min_comparison_value", var9);
        }
        boolean var10 = p3.x();
        if (var10) {
            String var11 = p3.y();
            e9.A(p0, p1, "max_comparison_value", var11);
        }
        e9.u(p0, p1);
        p0.append("}\n");
        return;
    }

    public static boolean J(String p0) {
        if (p0 != null) {
            boolean var1 = p0.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)");
            if (var1) {
                int var2 = p0.length();
                if (var2 <= 310) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean K(l9 p0, int p1) {
        if (p1 < (p0.Y * p0.Y)) {
            Object var1 = p0.get(((p0.Y * p0.Y) / p1));
            long var2 = var1.longValue();
            if (1L != 0) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList L(BitSet p0) {
        int var1 = p0.length();
        ArrayList var2 = new ArrayList(((var1 + var1) / 64));
        if (0 < ((var1 + var1) / 64)) {
            if (0 < 64) {
                int var3 = p0.length();
                if (((r8 * 0) + 0) >= var3) {
                } else {
                    boolean var4 = p0.get(((r8 * 0) + 0));
                    if (var4) {
                    }
                    continue;
                }
            }
            Long var5 = Long.valueOf(0L, r6);
            boolean var6 = var2.add(var5);
            continue;
        }
        return var2;
    }

    public static c9 Q(c9 p0, byte[] p1) {
        if (r8.b != null) {
        } else {
            if (r8.b != null) {
            } else {
                r8 var2 = z8.b();
                r8.b = var2;
                continue;
                if (r8.b != null) {
                    Class var3 = p0.getClass();
                    p0.k(p1, p1.length, r8.b);
                    return p0;
                }
                Class var4 = p0.getClass();
                p0.k(p1, p1.length, r8.c);
                return p0;
            }
        }
        throw var1;
    }

    public static int R(t5 p0, String p1) {
        int var1 = p0.X.W1();
        if (0 < var1) {
            i6 var2 = p0.X.X1(0);
            String var3 = var2.s();
            boolean var4 = p1.equals(var3);
            if (var4) {
                return 0;
            }
            continue;
        }
        return -1;
    }

    public static Bundle[] S(m9 p0) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            if (var4 == null) { continue; }
            Bundle var5 = new Bundle();
            List var6 = var4.A();
            Iterator var7 = var6.iterator();
            boolean var8 = var7.hasNext();
            if (var8) {
                Object var9 = var7.next();
                boolean var10 = var9.s();
                if (var10) {
                    String var11 = var9.r();
                    String var12 = var9.t();
                    var5.putString(var11, var12);
                    continue;
                }
                boolean var13 = var9.u();
                if (var13) {
                    String var14 = var9.r();
                    long var15 = var9.v();
                    var5.putLong(var14, var15, r6);
                    continue;
                }
                boolean var16 = var9.y();
                if (!var16) { continue; }
                String var17 = var9.r();
                double var18 = var9.z();
                var5.putDouble(var17, var18, r6);
                continue;
            }
            boolean var19 = var5.isEmpty();
            if (var19) { continue; }
            boolean var20 = var1.add(var5);
            continue;
        }
        int var21 = var1.size();
        Object[] var22 = var1.toArray(new Bundle[var21]);
        return var22;
    }

    public static HashMap T(boolean p0, Bundle p1) {
        HashMap var1 = new HashMap();
        Set var2 = p1.keySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            Object var6 = p1.get(var5);
            if (!(var6 instanceof Parcelable[])) {
                if (!(var6 instanceof ArrayList)) {
                    if ((var6 instanceof Bundle)) {
                    } else {
                        if (var6 == null) { continue; }
                        Object var7 = var1.put(var5, var6);
                        continue;
                    }
                }
            }
            if (!p0) { continue; }
            ArrayList var8 = new ArrayList();
            if ((var6 instanceof Parcelable[])) {
                if (0 >= var6.length) { break; }
                if ((var6[0] instanceof Bundle)) {
                    HashMap var9 = e9.T(false, var6[0]);
                    boolean var10 = var8.add(var9);
                }
                continue;
            }
            if ((var6 instanceof ArrayList)) {
                int var11 = var6.size();
                if (0 >= var11) { break; }
                Object var12 = var6.get(0);
                if ((var12 instanceof Bundle)) {
                    HashMap var13 = e9.T(false, var12);
                    boolean var14 = var8.add(var13);
                }
                continue;
            }
            if ((var6 instanceof Bundle)) {
                HashMap var15 = e9.T(false, var6);
                boolean var16 = var8.add(var15);
            }
            Object var17 = var1.put(var5, var8);
            continue;
        }
        return var1;
    }

    public static h0 m(b p0) {
        Bundle var1 = e9.n(p0.c, true);
        boolean var2 = var1.containsKey("_o");
        if (var2) {
            Object var3 = var1.get("_o");
            if (var3 != null) {
                String var4 = var3.toString();
            } else {
                continue;
            }
        }
        String var5 = k0.l(p0.a, m4.X, m4.Z);
        if (var5 == null) {
        }
        f0 var6 = new f0(var1);
        h0 var7 = new h0(p0.a, var6, var4, p0.b, r7);
        return var7;
    }

    public static Bundle n(Map p0, boolean p1) {
        Bundle var1 = new Bundle();
        Set var2 = p0.keySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            Object var6 = p0.get(var5);
            if (var6 == null) {
                var1.putString(var5, null);
                continue;
            }
            if ((var6 instanceof Long)) {
                long var7 = var6.longValue();
                var1.putLong(var5, var7, (var6 instanceof Long));
                continue;
            }
            if ((var6 instanceof Double)) {
                double var8 = var6.doubleValue();
                var1.putDouble(var5, var8, (var6 instanceof Double));
                continue;
            }
            if ((var6 instanceof ArrayList)) {
                if (!p1) { continue; }
                ArrayList var9 = new ArrayList();
                int var10 = var6.size();
                if (0 < var10) {
                    Object var11 = var6.get(0);
                    Bundle var12 = e9.n(var11, false);
                    boolean var13 = var9.add(var12);
                    continue;
                }
                Object[] var14 = var9.toArray(new Parcelable[0]);
                var1.putParcelableArray(var5, var14);
                continue;
            }
            String var15 = var6.toString();
            var1.putString(var5, var15);
            continue;
        }
        return var1;
    }

    public static final void o(j5 p0, String p1, Long p2) {
        List var1 = p0.l();
        int var2 = var1.size();
        if (0 < var2) {
            Object var3 = var1.get(0);
            String var4 = var3.r();
            boolean var5 = p1.equals(var4);
            if (var5) {
            } else {
                continue;
            }
        }
        m5 var6 = n5.C();
        var6.l(p1);
        long var7 = p2.longValue();
        var6.n(var7, p2);
        if (-1 >= 0) {
            p0.g();
            g9 var8 = var6.i();
            p0.X.B(-1, var8);
            return;
        }
        p0.o(var6);
        return;
    }

    public static final Bundle p(List p0) {
        Bundle var1 = new Bundle();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            String var5 = var4.r();
            boolean var6 = var4.y();
            if (var6) {
                double var7 = var4.z();
                var1.putDouble(var5, var7, r4);
                continue;
            }
            boolean var8 = var4.w();
            if (var8) {
                float var9 = var4.x();
                var1.putFloat(var5, var9);
                continue;
            }
            boolean var10 = var4.s();
            if (var10) {
                String var11 = var4.t();
                var1.putString(var5, var11);
                continue;
            }
            boolean var12 = var4.u();
            if (!var12) { continue; }
            long var13 = var4.v();
            var1.putLong(var5, var13, r4);
            continue;
        }
        return var1;
    }

    public static final n5 q(k5 p0, String p1) {
        List var1 = p0.q();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            String var5 = var4.r();
            boolean var6 = var5.equals(p1);
            if (!var6) { continue; }
            return var4;
        }
        return null;
    }

    public static final Serializable r(k5 p0, String p1) {
        n5 var1 = e9.q(p0, p1);
        if (var1 == null) {
            return null;
        }
        Serializable var2 = e9.x(var1);
        return var2;
    }

    public static final void u(StringBuilder p0, int p1) {
        if (0 < p1) {
            p0.append("  ");
            continue;
        }
        return;
    }

    public static final void v(Uri$Builder p0, String p1, String p2, Set p3) {
        boolean var1 = p3.contains(p1);
        if (!var1) {
            boolean var2 = TextUtils.isEmpty(p2);
            if (var2) {
            } else {
                Uri$Builder var3 = p0.appendQueryParameter(p1, p2);
            }
        }
        return;
    }

    public static final String w(boolean p0, boolean p1, boolean p2) {
        StringBuilder var1 = new StringBuilder();
        if (p0) {
            var1.append("Dynamic ");
        }
        if (p1) {
            var1.append("Sequence ");
        }
        if (p2) {
            var1.append("Session-Scoped ");
        }
        String var2 = var1.toString();
        return var2;
    }

    public static final Serializable x(n5 p0) {
        boolean var1 = p0.s();
        if (var1) {
            String var2 = p0.t();
            return var2;
        }
        boolean var3 = p0.u();
        if (var3) {
            long var4 = p0.v();
            Long var5 = Long.valueOf(var4, r1);
            return var5;
        }
        boolean var6 = p0.y();
        if (var6) {
            double var7 = p0.z();
            Double var8 = Double.valueOf(var7, r1);
            return var8;
        }
        int var9 = p0.B();
        if (var9 > 0) {
            List var10 = p0.A();
            Bundle[] var11 = e9.S(var10);
            return var11;
        }
        return null;
    }

    public static final void y(Uri$Builder p0, String[] p1, Bundle p2, Set p3) {
        if (0 < p1.length) {
            String[] var1 = p1[0].split(",");
            String var2 = p2.getString(var1[0]);
            if (var2 != null) {
                e9.v(p0, var1[(var1.length + var1.length)], var2, p3);
            }
            continue;
        }
        return;
    }

    public static final void z(StringBuilder p0, String p1, z5 p2) {
        if (p2 == null) {
            return;
        }
        e9.u(p0, 3);
        p0.append(p1);
        p0.append(" {\n");
        int var1 = p2.t();
        if (var1 != 0) {
            e9.u(p0, 4);
            p0.append("results: ");
            List var2 = p2.s();
            Iterator var3 = var2.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                if (0 != 0) {
                    p0.append(", ");
                }
                p0.append(var5);
                continue;
            }
            p0.append(10);
        }
        int var6 = p2.r();
        if (var6 != 0) {
            e9.u(p0, 4);
            p0.append("status: ");
            List var7 = p2.q();
            Iterator var8 = var7.iterator();
            boolean var9 = var8.hasNext();
            if (var9) {
                Object var10 = var8.next();
                if (0 != 0) {
                    p0.append(", ");
                }
                p0.append(var10);
                continue;
            }
            p0.append(10);
        }
        int var11 = p2.v();
        if (var11 != 0) {
            e9.u(p0, 4);
            p0.append("dynamic_filter_timestamps: {");
            m9 var12 = p2.u();
            Iterator var13 = var12.iterator();
            boolean var14 = var13.hasNext();
            if (var14) {
                Object var15 = var13.next();
                if (0 != 0) {
                    p0.append(", ");
                }
                boolean var16 = var15.q();
                if (var16) {
                    int var17 = var15.r();
                    Integer var18 = Integer.valueOf(var17);
                } else {
                }
                p0.append(null);
                p0.append(":");
                boolean var19 = var15.s();
                if (var19) {
                    long var20 = var15.t();
                    Long var21 = Long.valueOf(var20, var15);
                } else {
                }
                p0.append(null);
                continue;
            }
            p0.append("}\n");
        }
        int var22 = p2.x();
        if (var22 != 0) {
            e9.u(p0, 4);
            p0.append("sequence_filter_timestamps: {");
            List var23 = p2.w();
            Iterator var24 = var23.iterator();
            boolean var25 = var24.hasNext();
            if (var25) {
                Object var26 = var24.next();
                if (0 != 0) {
                    p0.append(", ");
                }
                boolean var27 = var26.q();
                if (var27) {
                    int var28 = var26.r();
                    Integer var29 = Integer.valueOf(var28);
                } else {
                }
                p0.append(null);
                p0.append(": [");
                List var30 = var26.s();
                Iterator var31 = var30.iterator();
                boolean var32 = var31.hasNext();
                if (var32) {
                    Object var33 = var31.next();
                    long var34 = var33.longValue();
                    if (0 != 0) {
                        p0.append(", ");
                    }
                    p0.append(var34, r8);
                    continue;
                }
                p0.append("]");
                continue;
            }
            p0.append("}\n");
        }
        e9.u(p0, 3);
        p0.append("}\n");
        return;
    }

    public final void C(h6 p0, Object p1) {
        p0.g();
        p0.X.F();
        p0.g();
        p0.X.H();
        p0.g();
        p0.X.J();
        if ((p1 instanceof String)) {
            p0.g();
            p0.X.E(p1);
            return;
        }
        if ((p1 instanceof Long)) {
            long var1 = p1.longValue();
            p0.g();
            p0.X.G(var1, r1);
            return;
        }
        if ((p1 instanceof Double)) {
            double var2 = p1.doubleValue();
            p0.g();
            p0.X.I(var2, r1);
            return;
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(p1, "Ignoring invalid (type) user attribute value");
        return;
    }

    public final void D(m5 p0, Object p1) {
        p0.g();
        p0.X.F();
        p0.g();
        p0.X.H();
        p0.g();
        p0.X.J();
        p0.g();
        p0.X.M();
        if ((p1 instanceof String)) {
            p0.m(p1);
            return;
        }
        if ((p1 instanceof Long)) {
            long var1 = p1.longValue();
            p0.n(var1, r1);
            return;
        }
        if ((p1 instanceof Double)) {
            double var2 = p1.doubleValue();
            p0.g();
            p0.X.I(var2, r1);
            return;
        }
        if ((p1 instanceof Bundle[])) {
            ArrayList var3 = new ArrayList();
            if (0 < p1.length) {
                if (p1[0] == 0) {
                } else {
                    m5 var4 = n5.C();
                    Set var5 = p1[0].keySet();
                    Iterator var6 = var5.iterator();
                    boolean var7 = var6.hasNext();
                    if (var7) {
                        Object var8 = var6.next();
                        m5 var9 = n5.C();
                        var9.l(var8);
                        Object var10 = p1[0].get(var8);
                        if ((var10 instanceof Long)) {
                            long var11 = var10.longValue();
                            var9.n(var11, r9);
                        } else {
                            if ((var10 instanceof String)) {
                                var9.m(var10);
                            } else {
                                if (!(var10 instanceof Double)) { continue; }
                                double var12 = var10.doubleValue();
                                var9.g();
                                var9.X.I(var12, r9);
                            }
                        }
                        var4.g();
                        g9 var13 = var9.i();
                        var4.X.K(var13);
                        continue;
                    }
                    int var14 = var4.X.B();
                    if (var14 > 0) {
                        g9 var15 = var4.i();
                        boolean var16 = var3.add(var15);
                    }
                }
                continue;
            }
            p0.g();
            p0.X.L(var3);
            return;
        }
        d3.m(this.q.o0);
        this.q.o0.o0.b(p1, "Ignoring invalid (type) event param value");
        return;
    }

    public final c8 E(String p0, t5 p1, j5 p2, String p3) {
        fd.a();
        boolean var1 = this.q.Z.s(p0, a1.Q0);
        if (var1) {
            Class var2 = this.q.t0.getClass();
            long var3 = System.currentTimeMillis();
            String var4 = this.q.Z.o(p0, a1.v0);
            String[] var5 = var4.split(",");
            HashSet var6 = new HashSet(var5.length);
            if (0 < var5.length) {
                Object var7 = Objects.requireNonNull(var5[0]);
                boolean var8 = var6.add(var5[0]);
                if (var8) {
                    continue;
                }
                u.o(var5[0], "duplicate element: ");
                return null;
            }
            Set var9 = DesugarCollections.unmodifiableSet(var6);
            b9.T(this.X.s0.X.q);
            String var10 = this.X.s0.X.q.v(p0);
            Uri$Builder var11 = new Uri$Builder();
            String var12 = this.X.s0.q.Z.o(p0, a1.o0);
            Uri$Builder var13 = var11.scheme(var12);
            boolean var14 = TextUtils.isEmpty(var10);
            if (!var14) {
                String var15 = this.X.s0.q.Z.o(p0, a1.p0);
                String var16 = String.valueOf(var10);
                int var17 = var16.length();
                String var18 = String.valueOf(var15);
                int var19 = var18.length();
                StringBuilder var20 = new StringBuilder(((var17 + 1) + var19));
                var20.append(var10);
                var20.append(".");
                var20.append(var15);
                String var21 = var20.toString();
                Uri$Builder var22 = var11.authority(var21);
            } else {
                String var23 = this.X.s0.q.Z.o(p0, a1.p0);
                Uri$Builder var24 = var11.authority(var23);
            }
            String var25 = this.X.s0.q.Z.o(p0, a1.q0);
            Uri$Builder var26 = var11.path(var25);
            String var27 = p1.X.F();
            e9.v(var11, "gmp_app_id", var27, var9);
            this.q.Z.n();
            String var28 = String.valueOf(130000L, r10);
            e9.v(var11, "gmp_version", var28, var9);
            String var29 = p1.X.z();
            boolean var30 = this.q.Z.s(p0, a1.T0);
            if (var30) {
                b9.T(this.X.q);
                boolean var31 = this.X.q.B(p0);
                if (var31) {
                }
            }
            e9.v(var11, "app_instance_id", "", var9);
            String var32 = p1.X.w();
            e9.v(var11, "rdid", var32, var9);
            String var33 = p1.s();
            e9.v(var11, "bundle_id", var33, var9);
            String var34 = p2.p();
            String var35 = k0.l(var34, m4.Z, m4.X);
            boolean var36 = TextUtils.isEmpty(var35);
            if (1 != var36) {
            }
            e9.v(var11, "app_event_name", var35, var9);
            int var37 = p1.X.L();
            String var38 = String.valueOf(var37);
            e9.v(var11, "app_version", var38, var9);
            String var39 = p1.X.j2();
            boolean var40 = this.q.Z.s(p0, a1.T0);
            if (var40) {
                b9.T(this.X.q);
                boolean var41 = this.X.q.A(p0);
                if (var41) {
                    boolean var42 = TextUtils.isEmpty(var39);
                    if (!var42) {
                        int var43 = var39.indexOf(".");
                        if (var43 != -1) {
                            String var44 = var39.substring(0, var43);
                        }
                    }
                }
            }
            e9.v(var11, "os_version", var44, var9);
            long var45 = p2.q();
            String var46 = String.valueOf(var45, var44);
            e9.v(var11, "timestamp", var46, var9);
            boolean var47 = p1.X.y();
            if (var47) {
                e9.v(var11, "lat", "1", var9);
            }
            int var48 = p1.X.H0();
            String var49 = String.valueOf(var48);
            e9.v(var11, "privacy_sandbox_version", var49, var9);
            e9.v(var11, "trigger_uri_source", "1", var9);
            String var50 = String.valueOf(var3, r8);
            e9.v(var11, "trigger_uri_timestamp", var50, var9);
            e9.v(var11, "request_uuid", p3, var9);
            List var51 = p2.l();
            Bundle var52 = new Bundle();
            Iterator var53 = var51.iterator();
            boolean var54 = var53.hasNext();
            if (var54) {
                Object var55 = var53.next();
                String var56 = var55.r();
                boolean var57 = var55.y();
                if (var57) {
                    double var58 = var55.z();
                    String var59 = String.valueOf(var58, r16);
                    var52.putString(var56, var59);
                    continue;
                }
                boolean var60 = var55.w();
                if (var60) {
                    float var61 = var55.x();
                    String var62 = String.valueOf(var61);
                    var52.putString(var56, var62);
                    continue;
                }
                boolean var63 = var55.s();
                if (var63) {
                    String var64 = var55.t();
                    var52.putString(var56, var64);
                    continue;
                }
                boolean var65 = var55.u();
                if (!var65) { continue; }
                long var66 = var55.v();
                String var67 = String.valueOf(var66, r16);
                var52.putString(var56, var67);
                continue;
            }
            String var68 = this.q.Z.o(p0, a1.u0);
            String[] var69 = var68.split("\\|");
            e9.y(var11, var69, var52, var9);
            m9 var70 = p1.X.V1();
            List var71 = DesugarCollections.unmodifiableList(var70);
            Bundle var72 = new Bundle();
            Iterator var73 = var71.iterator();
            boolean var74 = var73.hasNext();
            if (var74) {
                Object var75 = var73.next();
                String var76 = var75.s();
                boolean var77 = var75.z();
                if (var77) {
                    double var78 = var75.A();
                    String var79 = String.valueOf(var78, r16);
                    var72.putString(var76, var79);
                    continue;
                }
                boolean var80 = var75.x();
                if (var80) {
                    float var81 = var75.y();
                    String var82 = String.valueOf(var81);
                    var72.putString(var76, var82);
                    continue;
                }
                boolean var83 = var75.t();
                if (var83) {
                    String var84 = var75.u();
                    var72.putString(var76, var84);
                    continue;
                }
                boolean var85 = var75.v();
                if (!var85) { continue; }
                long var86 = var75.w();
                String var87 = String.valueOf(var86, r16);
                var72.putString(var76, var87);
                continue;
            }
            String var88 = this.q.Z.o(p0, a1.t0);
            String[] var89 = var88.split("\\|");
            e9.y(var11, var89, var72, var9);
            boolean var90 = p1.X.E0();
            if (1 != var90) {
            }
            e9.v(var11, "dma", "0", var9);
            String var91 = p1.X.G0();
            boolean var92 = var91.isEmpty();
            if (!var92) {
                String var93 = p1.X.G0();
                e9.v(var11, "dma_cps", var93, var9);
            }
            boolean var94 = p1.X.M0();
            if (var94) {
                u4 var95 = p1.X.N0();
                String var96 = var95.A();
                boolean var97 = var96.isEmpty();
                if (!var97) {
                    String var98 = var95.A();
                    e9.v(var11, "dl_gclid", var98, var9);
                }
                String var99 = var95.C();
                boolean var100 = var99.isEmpty();
                if (!var100) {
                    String var101 = var95.C();
                    e9.v(var11, "dl_gbraid", var101, var9);
                }
                String var102 = var95.E();
                boolean var103 = var102.isEmpty();
                if (!var103) {
                    String var104 = var95.E();
                    e9.v(var11, "dl_gs", var104, var9);
                }
                long var105 = var95.G();
                if (var104 > 0) {
                    long var106 = var95.G();
                    String var107 = String.valueOf(var106, a1.t0);
                    e9.v(var11, "dl_ss_ts", var107, var9);
                }
                String var108 = var95.I();
                boolean var109 = var108.isEmpty();
                if (!var109) {
                    String var110 = var95.I();
                    e9.v(var11, "mr_gclid", var110, var9);
                }
                String var111 = var95.K();
                boolean var112 = var111.isEmpty();
                if (!var112) {
                }
            }
        }
        // ... (31 additional opcodes)
    }

    public final k5 F(c0 p0) {
        j5 var1 = k5.A();
        var1.g();
        var1.X.I(p0.e, r2);
        Set var2 = p0.f.q.keySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            m5 var6 = n5.C();
            var6.l(var5);
            Object var7 = p0.f.q.get(var5);
            k.g(var7);
            this.D(var6, var7);
            var1.o(var6);
            continue;
        }
        boolean var8 = TextUtils.isEmpty(p0.c);
        if (!var8) {
            Object var9 = p0.f.q.get("_o");
            if (var9 == null) {
                m5 var10 = n5.C();
                var10.l("_o");
                var10.m(p0.c);
                g9 var11 = var10.i();
                var1.n(var11);
            }
        }
        g9 var12 = var1.i();
        return var12;
    }

    public final String G(s5 p0) {
        StringBuilder var1 = g.c("\nbatch {\n");
        boolean var2 = p0.v();
        if (var2) {
            String var3 = p0.w();
            e9.A(var1, 0, "upload_subdomain", var3);
        }
        boolean var4 = p0.t();
        if (var4) {
            String var5 = p0.u();
            e9.A(var1, 0, "sgtm_join_id", var5);
        }
        List var6 = p0.q();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            if (var9 == null) { continue; }
            e9.u(var1, 1);
            var1.append("bundle {\n");
            boolean var10 = var9.Q();
            if (var10) {
                int var11 = var9.Q0();
                Integer var12 = Integer.valueOf(var11);
                e9.A(var1, 1, "protocol_version", var12);
            }
            Object var13 = od.X.q.get();
            Class var14 = var13.getClass();
            String var15 = var9.q();
            boolean var16 = this.q.Z.s(var15, a1.N0);
            if (var16) {
                boolean var17 = var9.w0();
                if (var17) {
                    String var18 = var9.x0();
                    e9.A(var1, 1, "session_stitching_token", var18);
                }
            }
            String var19 = var9.i2();
            e9.A(var1, 1, "platform", var19);
            boolean var20 = var9.s();
            if (var20) {
                long var21 = var9.t();
                Long var22 = Long.valueOf(var21, a1.N0);
                e9.A(var1, 1, "gmp_version", var22);
            }
            boolean var23 = var9.u();
            if (var23) {
                long var24 = var9.v();
                Long var25 = Long.valueOf(var24, a1.N0);
                e9.A(var1, 1, "uploading_gmp_version", var25);
            }
            boolean var26 = var9.s0();
            if (var26) {
                long var27 = var9.t0();
                Long var28 = Long.valueOf(var27, a1.N0);
                e9.A(var1, 1, "dynamite_version", var28);
            }
            boolean var29 = var9.M();
            if (var29) {
                long var30 = var9.N();
                Long var31 = Long.valueOf(var30, a1.N0);
                e9.A(var1, 1, "config_version", var31);
            }
            String var32 = var9.F();
            e9.A(var1, 1, "gmp_app_id", var32);
            String var33 = var9.q();
            e9.A(var1, 1, "app_id", var33);
            String var34 = var9.r();
            e9.A(var1, 1, "app_version", var34);
            boolean var35 = var9.K();
            if (var35) {
                int var36 = var9.L();
                Integer var37 = Integer.valueOf(var36);
                e9.A(var1, 1, "app_version_major", var37);
            }
            String var38 = var9.J();
            e9.A(var1, 1, "firebase_instance_id", var38);
            boolean var39 = var9.A();
            if (var39) {
                long var40 = var9.B();
                Long var41 = Long.valueOf(var40, a1.N0);
                e9.A(var1, 1, "dev_cert_hash", var41);
            }
            String var42 = var9.o2();
            e9.A(var1, 1, "app_store", var42);
            boolean var43 = var9.Y1();
            if (var43) {
                long var44 = var9.Z1();
                Long var45 = Long.valueOf(var44, a1.N0);
                e9.A(var1, 1, "upload_timestamp_millis", var45);
            }
            boolean var46 = var9.a2();
            if (var46) {
                long var47 = var9.b2();
                Long var48 = Long.valueOf(var47, a1.N0);
                e9.A(var1, 1, "start_timestamp_millis", var48);
            }
            boolean var49 = var9.c2();
            if (var49) {
                long var50 = var9.d2();
                Long var51 = Long.valueOf(var50, a1.N0);
                e9.A(var1, 1, "end_timestamp_millis", var51);
            }
            boolean var52 = var9.e2();
            if (var52) {
                long var53 = var9.f2();
                Long var54 = Long.valueOf(var53, a1.N0);
                e9.A(var1, 1, "previous_bundle_start_timestamp_millis", var54);
            }
            boolean var55 = var9.g2();
            if (var55) {
                long var56 = var9.h2();
                Long var57 = Long.valueOf(var56, a1.N0);
                e9.A(var1, 1, "previous_bundle_end_timestamp_millis", var57);
            }
            String var58 = var9.z();
            e9.A(var1, 1, "app_instance_id", var58);
            String var59 = var9.w();
            e9.A(var1, 1, "resettable_device_id", var59);
            String var60 = var9.P();
            e9.A(var1, 1, "ds_id", var60);
            boolean var61 = var9.x();
            if (var61) {
                boolean var62 = var9.y();
                Boolean var63 = Boolean.valueOf(var62);
                e9.A(var1, 1, "limited_ad_tracking", var63);
            }
            String var64 = var9.j2();
            e9.A(var1, 1, "os_version", var64);
            String var65 = var9.k2();
            e9.A(var1, 1, "device_model", var65);
            String var66 = var9.l2();
            e9.A(var1, 1, "user_default_language", var66);
            boolean var67 = var9.m2();
            if (var67) {
                int var68 = var9.n2();
                Integer var69 = Integer.valueOf(var68);
                e9.A(var1, 1, "time_zone_offset_minutes", var69);
            }
            boolean var70 = var9.C();
            if (var70) {
                int var71 = var9.D();
                Integer var72 = Integer.valueOf(var71);
                e9.A(var1, 1, "bundle_sequential_index", var72);
            }
            boolean var73 = var9.K0();
            if (var73) {
                int var74 = var9.L0();
                Integer var75 = Integer.valueOf(var74);
                e9.A(var1, 1, "delivery_index", var75);
            }
            boolean var76 = var9.G();
            if (var76) {
                boolean var77 = var9.H();
                Boolean var78 = Boolean.valueOf(var77);
                e9.A(var1, 1, "service_upload", var78);
            }
            String var79 = var9.E();
            e9.A(var1, 1, "health_monitor", var79);
            boolean var80 = var9.q0();
            if (var80) {
                int var81 = var9.r0();
                Integer var82 = Integer.valueOf(var81);
                e9.A(var1, 1, "retry_counter", var82);
            }
            boolean var83 = var9.u0();
            if (var83) {
                String var84 = var9.v0();
                e9.A(var1, 1, "consent_signals", var84);
            }
            boolean var85 = var9.D0();
            if (var85) {
                boolean var86 = var9.E0();
                Boolean var87 = Boolean.valueOf(var86);
                e9.A(var1, 1, "is_dma_region", var87);
            }
            boolean var88 = var9.F0();
            if (var88) {
                String var89 = var9.G0();
                e9.A(var1, 1, "core_platform_services", var89);
            }
            boolean var90 = var9.B0();
            if (var90) {
                String var91 = var9.C0();
                e9.A(var1, 1, "consent_diagnostics", var91);
            }
            boolean var92 = var9.y0();
            if (var92) {
                long var93 = var9.z0();
                Long var94 = Long.valueOf(var93, a1.N0);
                e9.A(var1, 1, "target_os_version", var94);
            }
            fd.a();
            String var95 = var9.q();
            boolean var96 = this.q.Z.s(var95, a1.Q0);
            if (var96) {
                int var97 = var9.H0();
                Integer var98 = Integer.valueOf(var97);
                e9.A(var1, 1, "ad_services_version", var98);
                boolean var99 = var9.I0();
                if (var99) {
                    y4 var100 = var9.J0();
                    if (var100 != null) {
                        e9.u(var1, 2);
                        var1.append("attribution_eligibility_status {\n");
                        boolean var101 = var100.q();
                        Boolean var102 = Boolean.valueOf(var101);
                        e9.A(var1, 2, "eligible", var102);
                        boolean var103 = var100.r();
                        Boolean var104 = Boolean.valueOf(var103);
                        e9.A(var1, 2, "no_access_adservices_attribution_permission", var104);
                        boolean var105 = var100.s();
                        Boolean var106 = Boolean.valueOf(var105);
                        e9.A(var1, 2, "pre_r", var106);
                        boolean var107 = var100.t();
                        Boolean var108 = Boolean.valueOf(var107);
                        e9.A(var1, 2, "r_extensions_too_old", var108);
                        boolean var109 = var100.u();
                        Boolean var110 = Boolean.valueOf(var109);
                        e9.A(var1, 2, "adservices_extension_too_old", var110);
                        boolean var111 = var100.v();
                    }
                }
            }
        }
        // ... (377 additional opcodes)
    }

    public final String H(j3 p0) {
        StringBuilder var1 = g.c("\nproperty_filter {\n");
        boolean var2 = p0.q();
        if (var2) {
            int var3 = p0.r();
            Integer var4 = Integer.valueOf(var3);
            e9.A(var1, 0, "filter_id", var4);
        }
        String var5 = p0.s();
        String var6 = this.q.s0.c(var5);
        e9.A(var1, 0, "property_name", var6);
        boolean var7 = p0.u();
        boolean var8 = p0.v();
        boolean var9 = p0.x();
        String var10 = e9.w(var7, var8, var9);
        boolean var11 = var10.isEmpty();
        if (!var11) {
            e9.A(var1, 0, "filter_type", var10);
        }
        e3 var12 = p0.t();
        this.t(var1, 1, var12);
        var1.append("}\n");
        String var13 = var1.toString();
        return var13;
    }

    public final Parcelable I(byte[] p0, Parcelable$Creator p1) {
        if (p0 == null) {
            return null;
        }
        Parcel var1 = Parcel.obtain();
        var1.unmarshall(p0, 0, p0.length);
        var1.setDataPosition(0);
        Object var2 = p1.createFromParcel(var1);
        d3.m(this.q.o0);
        this.q.o0.o0.a("Failed to load parcelable from buffer");
        var1.recycle();
        return var2;
        var1.recycle();
        throw var3;
    }

    public final List M(l9 p0, List p1) {
        ArrayList var1 = new ArrayList(p0);
        Iterator var2 = p1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            int var5 = var4.intValue();
            if (var5 < 0) {
                d3.m(this.q.o0);
                this.q.o0.r0.b(var4, "Ignoring negative bit index to be cleared");
                continue;
            }
            int var6 = var4.intValue();
            int var7 = var1.size();
            if ((var6 / var6) >= var7) {
                d3.m(this.q.o0);
                int var8 = var1.size();
                Integer var9 = Integer.valueOf(var8);
                this.q.o0.r0.c("Ignoring bit index greater than bitSet size", var4, var9);
                continue;
            }
            Object var10 = var1.get((var6 / var6));
            long var11 = var10.longValue();
            int var12 = var4.intValue();
            Long var13 = Long.valueOf((var11 & (~(1L << (var12 % var12)))), r4);
            Object var14 = var1.set((var6 / var6), var13);
            continue;
        }
        int var15 = var1.size();
        int var16 = var1.size();
        if ((var16 + var16) >= 0) {
            Object var17 = var1.get((var16 + var16));
            long var18 = var17.longValue();
            if (var17 != null) {
            } else {
                continue;
            }
        }
        List var19 = var1.subList(0, var15);
        return var19;
    }

    public final boolean N(long p0, long p1) {
        if (r2 != 0) {
            if (r2 > 0) {
                Class var1 = this.q.t0.getClass();
                long var2 = System.currentTimeMillis();
                long var3 = Math.abs((var2 - p0), r1);
                if ((var2 - p0) > 0) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public final long O(byte[] p0) {
        k.g(p0);
        d3.k(this.q.r0);
        this.q.r0.i();
        MessageDigest var1 = j9.z();
        if (var1 == null) {
            d3.m(this.q.o0);
            this.q.o0.o0.a("Failed to get MD5");
            return 0L;
        }
        byte[] var2 = var1.digest(p0);
        long var3 = j9.A(var2);
        return var3;
    }

    public final byte[] P(byte[] p0) {
        ByteArrayOutputStream var1 = new ByteArrayOutputStream();
        GZIPOutputStream var2 = new GZIPOutputStream(var1);
        var2.write(p0);
        var2.close();
        var1.close();
        byte[] var3 = var1.toByteArray();
        return var3;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var4, "Failed to gzip content");
        throw var4;
    }

    public final void l() {
        return;
    }

    public final void s(StringBuilder p0, int p1, m9 p2) {
        if (p2 == null) {
        } else {
            Iterator var1 = p2.iterator();
            boolean var2 = var1.hasNext();
            if (var2) {
                Object var3 = var1.next();
                if (var3 == null) { continue; }
                e9.u(p0, (p1 + p1));
                p0.append("param {\n");
                boolean var4 = var3.q();
                if (var4) {
                    String var5 = var3.r();
                    String var6 = this.q.s0.b(var5);
                } else {
                }
                e9.A(p0, (p1 + p1), "name", null);
                boolean var7 = var3.s();
                if (var7) {
                    String var8 = var3.t();
                } else {
                }
                e9.A(p0, (p1 + p1), "string_value", null);
                boolean var9 = var3.u();
                if (var9) {
                    long var10 = var3.v();
                    Long var11 = Long.valueOf(var10, r4);
                } else {
                }
                e9.A(p0, (p1 + p1), "int_value", null);
                boolean var12 = var3.y();
                if (var12) {
                    double var13 = var3.z();
                    Double var14 = Double.valueOf(var13, 0);
                }
                e9.A(p0, (p1 + p1), "double_value", var14);
                int var15 = var3.B();
                if (var15 > 0) {
                    List var16 = var3.A();
                    this.s(p0, (p1 + p1), var16);
                }
                e9.u(p0, (p1 + p1));
                p0.append("}\n");
                continue;
            }
        }
        return;
    }

    public final void t(StringBuilder p0, int p1, e3 p2) {
        if (p2 == null) {
            return;
        }
        e9.u(p0, p1);
        p0.append("filter {\n");
        boolean var1 = p2.u();
        if (var1) {
            boolean var2 = p2.v();
            Boolean var3 = Boolean.valueOf(var2);
            e9.A(p0, p1, "complement", var3);
        }
        boolean var4 = p2.w();
        if (var4) {
            String var5 = p2.x();
            String var6 = this.q.s0.b(var5);
            e9.A(p0, p1, "param_name", var6);
        }
        boolean var7 = p2.q();
        if (var7) {
            m3 var8 = p2.r();
            if (var8 == null) {
            } else {
                e9.u(p0, (var7 + p1));
                p0.append("string_filter {\n");
                boolean var9 = var8.q();
                if (var9) {
                    int var10 = var8.y();
                    switch (var10) { /* cases omitted */ }
                    e9.A(p0, (var7 + p1), "match_type", "IN_LIST");
                }
                boolean var11 = var8.r();
                if (var11) {
                    String var12 = var8.s();
                    e9.A(p0, (var7 + p1), "expression", var12);
                }
                boolean var13 = var8.t();
                if (var13) {
                    boolean var14 = var8.u();
                    Boolean var15 = Boolean.valueOf(var14);
                    e9.A(p0, (var7 + p1), "case_sensitive", var15);
                }
                int var16 = var8.w();
                if (var16 > 0) {
                    e9.u(p0, (var16 + p1));
                    p0.append("expression_list {\n");
                    m9 var17 = var8.v();
                    Iterator var18 = var17.iterator();
                    boolean var19 = var18.hasNext();
                    if (var19) {
                        Object var20 = var18.next();
                        e9.u(p0, ("case_sensitive" + p1));
                        p0.append(var20);
                        p0.append("\n");
                        continue;
                    }
                    p0.append("}\n");
                }
                e9.u(p0, (var7 + p1));
                p0.append("}\n");
            }
        }
        boolean var21 = p2.s();
        if (var21) {
            h3 var22 = p2.t();
            e9.B(p0, (var21 + p1), "number_filter", var22);
        }
        e9.u(p0, p1);
        p0.append("}\n");
        return;
    }
}
