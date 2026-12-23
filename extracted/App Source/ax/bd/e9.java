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
        if (p3 != null && p3 != 0) {
            // jump to target [offset 3]
        }
        return;
        e9.u(p0, p1);
        StringBuilder var6 = p0.append(p2);
        StringBuilder var7 = p0.append(": ");
        StringBuilder var8 = p0.append(p3);
        StringBuilder var9 = p0.append(10);
        return;
    }

    public static final void B(StringBuilder p0, int p1, String p2, h3 p3) {
        if (p3 != null && p3 != 0) {
            // jump to target [offset 3]
        }
        return;
        e9.u(p0, p1);
        StringBuilder var6 = p0.append(p2);
        StringBuilder var7 = p0.append(" {\n");
        boolean var8 = p3.q();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 37]
        }
        int var12 = p3.A();
        if (var12 == 1) {
            // jump to target [offset 23]
        }
        if (var12 == 2) {
            // jump to target [offset 17]
        }
        if (var12 == 3) {
            // jump to target [offset 11]
        }
        if (var12 == 4) {
            // jump to target [offset 5]
        }
        e9.A(p0, p1, "comparison_type", "UNKNOWN_COMPARISON_TYPE");
        boolean var26 = p3.r();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 15]
        }
        boolean var30 = p3.s();
        Boolean var31 = Boolean.valueOf(var30);
        e9.A(p0, p1, "match_as_float", var31);
        boolean var33 = p3.t();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 11]
        }
        String var37 = p3.u();
        e9.A(p0, p1, "comparison_value", var37);
        boolean var39 = p3.v();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 11]
        }
        String var43 = p3.w();
        e9.A(p0, p1, "min_comparison_value", var43);
        boolean var45 = p3.x();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 11]
        }
        String var49 = p3.y();
        e9.A(p0, p1, "max_comparison_value", var49);
        e9.u(p0, p1);
        StringBuilder var52 = p0.append("}\n");
        return;
    }

    public static boolean J(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 20]
        }
        boolean var4 = p0.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        int var8 = p0.length();
        if (var8 > 310) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean K(l9 p0, int p1) {
        if (p1 >= p0.Y) {
            // jump to target [offset 31]
        }
        Object var4 = p0.get(p0.Y);
        long var5 = var4.longValue();
        if (1L == null || 1L == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static ArrayList L(BitSet p0) {
        int var1 = p0.length();
        new ArrayList(var1);
        if (0 >= var1) {
            // jump to target [offset 40]
        }
        if (0 >= 64) {
            // jump to target [offset 25]
        }
        int var9 = p0.length();
        if (r8 < var9) {
            // jump to target [offset 3]
        }
        boolean var13 = p0.get(r8);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 6]
        }
        Long var17 = Long.valueOf(0L, r6);
        boolean var18 = new ArrayList(var1).add(var17);
        return new ArrayList(var1);
    }

    public static c9 Q(c9 p0, byte[] p1) {
        if (r8.b == null || r8.b == 0) {
            // jump to target [offset 3]
        }
        if (r8.b == null || r8.b == 0) {
            // jump to target [offset 7]
        }
        r8 var7 = z8.b();
        r8.b = var7;
        if (r8.b == null || r8.b == 0) {
            // jump to target [offset 10]
        }
        Class var12 = p0.getClass();
        p0.k(p1, var7, r8.b);
        return p0;
        Class var15 = p0.getClass();
        p0.k(p1, r8.b, r8.c);
        return p0;
        throw p0;
    }

    public static int R(t5 p0, String p1) {
        int var1 = p0.X.W1();
        if (0 >= var1) {
            // jump to target [offset 24]
        }
        i6 var5 = p0.X.X1(0);
        String var6 = var5.s();
        boolean var7 = p1.equals(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    public static Bundle[] S(m9 p0) {
        new ArrayList();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 99]
        }
        Object var7 = var2.next();
        if (var7 == null || var7 == 0) {
            // jump to target [offset -12]
        }
        new Bundle();
        List var12 = var7.A();
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 62]
        }
        Object var18 = var13.next();
        boolean var19 = var18.s();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 14]
        }
        String var23 = var18.r();
        String var24 = var18.t();
        new Bundle().putString(var23, var24);
        boolean var26 = var24.u();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 14]
        }
        String var30 = var24.r();
        long var31 = var24.v();
        new Bundle().putLong(var30, var31, r6);
        boolean var33 = var24.y();
        if (var33 == null || var33 == 0) {
            // jump to target [offset -52]
        }
        String var37 = var24.r();
        double var38 = var24.z();
        new Bundle().putDouble(var37, var38, r6);
        boolean var40 = new Bundle().isEmpty();
        if (var40 != null && var40 != 0) {
            // jump to target [offset -97]
        }
        boolean var44 = new ArrayList().add(new Bundle());
        int var45 = new ArrayList().size();
        Object[] var46 = new ArrayList().toArray(new Bundle[var45]);
        return var46;
    }

    public static HashMap T(boolean p0, Bundle p1) {
        new HashMap();
        Set var2 = p1.keySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 115]
        }
        Object var8 = var3.next();
        Object var9 = p1.get(var8);
        if ((var9 instanceof Parcelable[]) != null && (var9 instanceof Parcelable[]) != 0) {
            // jump to target [offset 17]
        }
        if ((var9 instanceof ArrayList) != null && (var9 instanceof ArrayList) != 0) {
            // jump to target [offset 13]
        }
        if ((var9 instanceof Bundle) == null || (var9 instanceof Bundle) == 0) {
            // jump to target [offset 3]
        }
        if (var9 == null || var9 == 0) {
            // jump to target [offset -29]
        }
        Object var22 = new HashMap().put(var8, var9);
        if (p0 == null || p0 == 0) {
            // jump to target [offset -35]
        }
        new ArrayList();
        if ((var9 instanceof Parcelable[]) == null || (var9 instanceof Parcelable[]) == 0) {
            // jump to target [offset 26]
        }
        if (0 >= (var9 instanceof Parcelable[])) {
            // jump to target [offset 66]
        }
        if ((var9[idx] instanceof Bundle) == null || (var9[idx] instanceof Bundle) == 0) {
            // jump to target [offset 11]
        }
        HashMap var36 = e9.T(0, var9[idx]);
        boolean var37 = new ArrayList().add(var36);
        if ((var9 instanceof ArrayList) == null || (var9 instanceof ArrayList) == 0) {
            // jump to target [offset 31]
        }
        int var41 = var9.size();
        if (0 >= var41) {
            // jump to target [offset 35]
        }
        Object var45 = var9.get(0);
        if ((var45 instanceof Bundle) == null || (var45 instanceof Bundle) == 0) {
            // jump to target [offset 11]
        }
        HashMap var49 = e9.T(0, var45);
        boolean var50 = new ArrayList().add(var49);
        if ((var9 instanceof Bundle) == null || (var9 instanceof Bundle) == 0) {
            // jump to target [offset 11]
        }
        HashMap var54 = e9.T(0, var9);
        boolean var55 = new ArrayList().add(var54);
        Object var56 = new HashMap().put(var8, new ArrayList());
        return new HashMap();
    }

    public static h0 m(b p0) {
        Bundle var1 = e9.n(p0.c, 1);
        boolean var2 = var1.containsKey("_o");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        Object var6 = var1.get("_o");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 8]
        }
        String var10 = var6.toString();
        String var11 = k0.l(p0.a, m4.X, m4.Z);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        new f0(var1);
        new h0(p0.a, new f0(var1), var10, p0.b, r7);
        return new h0(p0.a, new f0(var1), var10, p0.b, r7);
    }

    public static Bundle n(Map p0, boolean p1) {
        new Bundle();
        Set var2 = p0.keySet();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 104]
        }
        Object var8 = var3.next();
        Object var9 = p0.get(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString(var8, 0);
        if ((0 instanceof Long) == null || (0 instanceof Long) == 0) {
            // jump to target [offset 12]
        }
        long var17 = 0.longValue();
        new Bundle().putLong(var8, var17, (0 instanceof Long));
        if ((var17 instanceof Double) == null || (var17 instanceof Double) == 0) {
            // jump to target [offset 12]
        }
        double var22 = var17.doubleValue();
        new Bundle().putDouble(var8, var22, (var17 instanceof Double));
        if ((var22 instanceof ArrayList) == null || (var22 instanceof ArrayList) == 0) {
            // jump to target [offset 47]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset -55]
        }
        new ArrayList();
        int var31 = var22.size();
        if (0 >= var31) {
            // jump to target [offset 18]
        }
        Object var35 = var22.get(0);
        Bundle var36 = e9.n(var35, 0);
        boolean var37 = new ArrayList().add(var36);
        Object[] var38 = new ArrayList().toArray(new Parcelable[0]);
        new Bundle().putParcelableArray(var8, var38);
        String var40 = var38.toString();
        new Bundle().putString(var8, var40);
        return new Bundle();
    }

    public static final void o(j5 p0, String p1, Long p2) {
        List var1 = p0.l();
        int var2 = var1.size();
        if (0 >= var2) {
            // jump to target [offset 22]
        }
        Object var6 = var1.get(0);
        String var7 = var6.r();
        boolean var8 = p1.equals(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        m5 var12 = n5.C();
        var12.l(p1);
        long var14 = p2.longValue();
        var12.n(var14, p2);
        if (-1 < 0) {
            // jump to target [offset 19]
        }
        p0.g();
        g9 var20 = var12.i();
        p0.X.B(-1, var20);
        return;
        p0.X.o(var12);
        return;
    }

    public static final Bundle p(List p0) {
        new Bundle();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 68]
        }
        Object var7 = var2.next();
        String var8 = var7.r();
        boolean var9 = var7.y();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 10]
        }
        double var13 = var7.z();
        new Bundle().putDouble(var8, var13, r4);
        boolean var15 = var7.w();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 10]
        }
        float var19 = var7.x();
        new Bundle().putFloat(var8, var19);
        boolean var21 = var19.s();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 10]
        }
        String var25 = var19.t();
        new Bundle().putString(var8, var25);
        boolean var27 = var25.u();
        if (var27 == null || var27 == 0) {
            // jump to target [offset -62]
        }
        long var31 = var25.v();
        new Bundle().putLong(var8, var31, r4);
        return new Bundle();
    }

    public static final n5 q(k5 p0, String p1) {
        List var1 = p0.q();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 19]
        }
        Object var7 = var2.next();
        String var8 = var7.r();
        boolean var9 = var8.equals(p1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset -20]
        }
        return var7;
        return 0;
    }

    public static final Serializable r(k5 p0, String p1) {
        n5 var1 = e9.q(p0, p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Serializable var6 = e9.x(0);
        return var6;
    }

    public static final void u(StringBuilder p0, int p1) {
        if (0 >= p1) {
            // jump to target [offset 10]
        }
        StringBuilder var4 = p0.append("  ");
        return;
    }

    public static final void v(Uri$Builder p0, String p1, String p2, Set p3) {
        boolean var1 = p3.contains(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        boolean var5 = TextUtils.isEmpty(p2);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        Uri$Builder var9 = p0.appendQueryParameter(p1, p2);
        return;
    }

    public static final String w(boolean p0, boolean p1, boolean p2) {
        new StringBuilder();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        StringBuilder var5 = new StringBuilder().append("Dynamic ");
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        StringBuilder var9 = new StringBuilder().append("Sequence ");
        if (p2 == null || p2 == 0) {
            // jump to target [offset 7]
        }
        StringBuilder var13 = new StringBuilder().append("Session-Scoped ");
        String var14 = new StringBuilder().toString();
        return var14;
    }

    public static final Serializable x(n5 p0) {
        boolean var1 = p0.s();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        String var5 = p0.t();
        return var5;
        boolean var7 = var5.u();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 11]
        }
        long var11 = var5.v();
        Long var12 = Long.valueOf(var11, r1);
        return var12;
        boolean var14 = var12.y();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 11]
        }
        double var18 = var12.z();
        Double var19 = Double.valueOf(var18, r1);
        return var19;
        int var21 = var19.B();
        if (var21 <= 0) {
            // jump to target [offset 13]
        }
        List var25 = var19.A();
        Bundle[] var26 = e9.S(var25);
        return var26;
        return 0;
    }

    public static final void y(Uri$Builder p0, String[] p1, Bundle p2, Set p3) {
        if (0 >= r2) {
            // jump to target [offset 29]
        }
        String[] var4 = p1[idx].split(",");
        String var5 = p2.getString(var4[idx]);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        e9.v(p0, var4[idx], var5, p3);
        return;
    }

    public static final void z(StringBuilder p0, String p1, z5 p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return;
        e9.u(p0, 3);
        StringBuilder var6 = p0.append(p1);
        StringBuilder var7 = p0.append(" {\n");
        int var8 = p2.t();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 46]
        }
        e9.u(p0, 4);
        StringBuilder var13 = p0.append("results: ");
        List var14 = p2.s();
        Iterator var15 = var14.iterator();
        boolean var16 = var15.hasNext();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 20]
        }
        Object var20 = var15.next();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var24 = p0.append(", ");
        StringBuilder var25 = p0.append(var20);
        StringBuilder var26 = p0.append(10);
        int var27 = p2.r();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 46]
        }
        e9.u(p0, 4);
        StringBuilder var32 = p0.append("status: ");
        List var33 = p2.q();
        Iterator var34 = var33.iterator();
        boolean var35 = var34.hasNext();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 20]
        }
        Object var39 = var34.next();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var43 = p0.append(", ");
        StringBuilder var44 = p0.append(var39);
        StringBuilder var45 = p0.append(10);
        int var46 = p2.v();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 86]
        }
        e9.u(p0, 4);
        StringBuilder var51 = p0.append("dynamic_filter_timestamps: {");
        m9 var52 = p2.u();
        Iterator var53 = var52.iterator();
        boolean var54 = var53.hasNext();
        if (var54 == null || var54 == 0) {
            // jump to target [offset 60]
        }
        Object var58 = var53.next();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var62 = p0.append(", ");
        boolean var63 = var58.q();
        if (var63 == null || var63 == 0) {
            // jump to target [offset 11]
        }
        int var67 = var58.r();
        Integer var68 = Integer.valueOf(var67);
        StringBuilder var69 = p0.append(0);
        StringBuilder var70 = p0.append(":");
        boolean var71 = var58.s();
        if (var71 == null || var71 == 0) {
            // jump to target [offset 11]
        }
        long var75 = var58.t();
        Long var76 = Long.valueOf(var75, var58);
        StringBuilder var77 = p0.append(0);
        StringBuilder var78 = p0.append("}\n");
        int var79 = p2.x();
        if (var79 == null || var79 == 0) {
            // jump to target [offset 109]
        }
        e9.u(p0, 4);
        StringBuilder var84 = p0.append("sequence_filter_timestamps: {");
        List var85 = p2.w();
        Iterator var86 = var85.iterator();
        boolean var87 = var86.hasNext();
        if (var87 == null || var87 == 0) {
            // jump to target [offset 83]
        }
        Object var91 = var86.next();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var95 = p0.append(", ");
        boolean var96 = var91.q();
        if (var96 == null || var96 == 0) {
            // jump to target [offset 11]
        }
        int var100 = var91.r();
        Integer var101 = Integer.valueOf(var100);
        StringBuilder var102 = p0.append(0);
        StringBuilder var103 = p0.append(": [");
        List var104 = var91.s();
        Iterator var105 = var104.iterator();
        boolean var106 = var105.hasNext();
        if (var106 == null || var106 == 0) {
            // jump to target [offset 24]
        }
        Object var110 = var105.next();
        long var111 = var110.longValue();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        StringBuilder var115 = p0.append(", ");
        StringBuilder var116 = p0.append(var111, r8);
        StringBuilder var117 = p0.append("]");
        StringBuilder var118 = p0.append("}\n");
        e9.u(p0, 3);
        StringBuilder var120 = p0.append("}\n");
        // ... (1 additional opcodes)
    }

    public final void C(h6 p0, Object p1) {
        p0.g();
        p0.X.F();
        p0.g();
        p0.X.H();
        p0.g();
        p0.X.J();
        if ((p1 instanceof String) == null || (p1 instanceof String) == 0) {
            // jump to target [offset 15]
        }
        p0.g();
        p0.X.E(p1);
        return;
        if ((p1 instanceof Long) == null || (p1 instanceof Long) == 0) {
            // jump to target [offset 19]
        }
        long var16 = p1.longValue();
        p0.X.g();
        p0.X.X.G(var16, r1);
        return;
        if ((p1 instanceof Double) == null || (p1 instanceof Double) == 0) {
            // jump to target [offset 19]
        }
        double var23 = p1.doubleValue();
        p0.X.X.g();
        p0.X.X.X.I(var23, r1);
        return;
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
        if ((p1 instanceof String) == null || (p1 instanceof String) == 0) {
            // jump to target [offset 8]
        }
        p0.m(p1);
        return;
        if ((p1 instanceof Long) == null || (p1 instanceof Long) == 0) {
            // jump to target [offset 12]
        }
        long var17 = p1.longValue();
        p0.n(var17, r1);
        return;
        if ((p1 instanceof Double) == null || (p1 instanceof Double) == 0) {
            // jump to target [offset 19]
        }
        double var23 = p1.doubleValue();
        p0.g();
        p0.X.I(var23, r1);
        return;
        if ((p1 instanceof Bundle[]) == null || (p1 instanceof Bundle[]) == 0) {
            // jump to target [offset 148]
        }
        new ArrayList();
        if (0 >= r1) {
            // jump to target [offset 126]
        }
        if (p1[idx] != null && p1[idx] != 0) {
            // jump to target [offset 4]
        }
        m5 var37 = n5.C();
        Set var38 = p1[idx].keySet();
        Iterator var39 = var38.iterator();
        boolean var40 = var39.hasNext();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 80]
        }
        Object var44 = var39.next();
        m5 var45 = n5.C();
        var45.l(var44);
        Object var47 = p1[idx].get(var44);
        if ((var47 instanceof Long) == null || (var47 instanceof Long) == 0) {
            // jump to target [offset 12]
        }
        long var51 = var47.longValue();
        var45.n(var51, r9);
        if ((var47 instanceof String) == null || (var47 instanceof String) == 0) {
            // jump to target [offset 8]
        }
        var45.m(var47);
        if ((var47 instanceof Double) == null || (var47 instanceof Double) == 0) {
            // jump to target [offset -49]
        }
        double var60 = var47.doubleValue();
        var45.g();
        var45.X.I(var60, r9);
        var37.g();
        g9 var64 = var45.i();
        var37.X.K(var64);
        int var66 = var37.X.B();
        if (var66 <= 0) {
            // jump to target [offset 11]
        }
        g9 var70 = var37.i();
        boolean var71 = new ArrayList().add(var70);
        p0.X.g();
        p0.X.X.L(new ArrayList());
        return;
        d3.m(this.q.o0);
        this.q.o0.o0.b(p1, "Ignoring invalid (type) event param value");
        return;
    }

    public final c8 E(String p0, t5 p1, j5 p2, String p3) {
        fd.a();
        boolean var2 = this.q.Z.s(p0, a1.Q0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 869]
        }
        Class var6 = this.q.t0.getClass();
        long var7 = System.currentTimeMillis();
        String var8 = this.q.Z.o(p0, a1.v0);
        String[] var9 = var8.split(",");
        new HashSet(r9);
        if (0 >= r9) {
            // jump to target [offset 22]
        }
        Object var14 = Objects.requireNonNull(var9[idx]);
        boolean var15 = new HashSet(r9).add(var9[idx]);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        u.o(var9[idx], "duplicate element: ");
        return 0;
        Set var21 = DesugarCollections.unmodifiableSet(new HashSet(r9));
        b9.T(this.X.s0.X.q);
        String var23 = this.X.s0.X.q.v("duplicate element: ");
        new Uri$Builder();
        String var25 = this.X.s0.q.Z.o("duplicate element: ", a1.o0);
        Uri$Builder var26 = new Uri$Builder().scheme(var25);
        boolean var27 = TextUtils.isEmpty(var23);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 49]
        }
        String var31 = this.X.s0.q.Z.o("duplicate element: ", a1.p0);
        String var32 = String.valueOf(var23);
        int var33 = var32.length();
        String var34 = String.valueOf(var31);
        int var35 = var34.length();
        new StringBuilder(var33);
        StringBuilder var37 = new StringBuilder(var33).append(var23);
        StringBuilder var38 = new StringBuilder(var33).append(".");
        StringBuilder var39 = new StringBuilder(var33).append(var31);
        String var40 = new StringBuilder(var33).toString();
        Uri$Builder var41 = new Uri$Builder().authority(var40);
        String var42 = this.X.s0.q.Z.o("duplicate element: ", a1.p0);
        Uri$Builder var43 = new Uri$Builder().authority(var42);
        String var44 = this.X.s0.q.Z.o("duplicate element: ", a1.q0);
        Uri$Builder var45 = new Uri$Builder().path(var44);
        String var46 = p1.X.F();
        e9.v(new Uri$Builder(), "gmp_app_id", var46, var21);
        this.q.Z.n();
        String var49 = String.valueOf(130000L, new StringBuilder(var33));
        e9.v(new Uri$Builder(), "gmp_version", var49, var21);
        String var51 = p1.X.z();
        boolean var52 = this.q.Z.s("duplicate element: ", a1.T0);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 13]
        }
        b9.T(this.X.q);
        boolean var57 = this.X.q.B("duplicate element: ");
        if (var57 == null || var57 == 0) {
            // jump to target [offset 4]
        }
        e9.v(new Uri$Builder(), "app_instance_id", "", var21);
        String var62 = p1.X.w();
        e9.v(new Uri$Builder(), "rdid", var62, var21);
        String var64 = p1.s();
        e9.v(new Uri$Builder(), "bundle_id", var64, var21);
        String var66 = p2.p();
        String var67 = k0.l(var66, m4.Z, m4.X);
        boolean var68 = TextUtils.isEmpty(var67);
        if (1 == var68) {
            // jump to target [offset 3]
        }
        e9.v(new Uri$Builder(), "app_event_name", var67, var21);
        int var73 = p1.X.L();
        String var74 = String.valueOf(var73);
        e9.v(new Uri$Builder(), "app_version", var74, var21);
        String var76 = p1.X.j2();
        boolean var77 = this.q.Z.s("duplicate element: ", a1.T0);
        if (var77 == null || var77 == 0) {
            // jump to target [offset 29]
        }
        b9.T(this.X.q);
        boolean var82 = this.X.q.A("duplicate element: ");
        if (var82 == null || var82 == 0) {
            // jump to target [offset 20]
        }
        boolean var86 = TextUtils.isEmpty(var76);
        if (var86 != null && var86 != 0) {
            // jump to target [offset 14]
        }
        int var90 = var76.indexOf(".");
        if (var90 == -1) {
            // jump to target [offset 7]
        }
        String var94 = var76.substring(0, var90);
        e9.v(new Uri$Builder(), "os_version", var94, var21);
        long var96 = p2.q();
        String var97 = String.valueOf(var96, var94);
        e9.v(new Uri$Builder(), "timestamp", var97, var21);
        boolean var99 = p1.X.y();
        if (var99 == null || var99 == 0) {
            // jump to target [offset 7]
        }
        e9.v(new Uri$Builder(), "lat", "1", var21);
        int var104 = p1.X.H0();
        String var105 = String.valueOf(var104);
        e9.v(new Uri$Builder(), "privacy_sandbox_version", var105, var21);
        e9.v(new Uri$Builder(), "trigger_uri_source", "1", var21);
        String var108 = String.valueOf(var7, r8);
        e9.v(new Uri$Builder(), "trigger_uri_timestamp", var108, var21);
        e9.v(new Uri$Builder(), "request_uuid", p3, var21);
        List var111 = p2.l();
        new Bundle();
        Iterator var113 = var111.iterator();
        boolean var114 = var113.hasNext();
        if (var114 == null || var114 == 0) {
            // jump to target [offset 80]
        }
        Object var118 = var113.next();
        String var119 = var118.r();
        boolean var120 = var118.y();
        // ... (211 additional opcodes)
    }

    public final k5 F(c0 p0) {
        j5 var1 = k5.A();
        var1.g();
        var1.X.I(p0.e, r2);
        Set var4 = p0.f.q.keySet();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 29]
        }
        Object var10 = var5.next();
        m5 var11 = n5.C();
        var11.l(var10);
        Object var13 = p0.f.q.get(var10);
        k.g(var13);
        this.D(var11, var13);
        var1.o(var11);
        boolean var17 = TextUtils.isEmpty(p0.c);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 29]
        }
        Object var21 = p0.f.q.get("_o");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 21]
        }
        m5 var25 = n5.C();
        var25.l("_o");
        var25.m(p0.c);
        g9 var28 = var25.i();
        var1.n(var28);
        g9 var30 = var1.i();
        return var30;
    }

    public final String G(s5 p0) {
        StringBuilder var1 = g.c("\nbatch {\n");
        boolean var2 = p0.v();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        String var6 = p0.w();
        e9.A(var1, 0, "upload_subdomain", var6);
        boolean var8 = p0.t();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 11]
        }
        String var12 = p0.u();
        e9.A(var1, 0, "sgtm_join_id", var12);
        List var14 = p0.q();
        Iterator var15 = var14.iterator();
        boolean var16 = var15.hasNext();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 1506]
        }
        Object var20 = var15.next();
        if (var20 == null || var20 == 0) {
            // jump to target [offset -12]
        }
        e9.u(var1, 1);
        StringBuilder var25 = var1.append("bundle {\n");
        boolean var26 = var20.Q();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 15]
        }
        int var30 = var20.Q0();
        Integer var31 = Integer.valueOf(var30);
        e9.A(var1, 1, "protocol_version", var31);
        Object var33 = od.X.q.get();
        Class var34 = var33.getClass();
        String var35 = var20.q();
        boolean var36 = this.q.Z.s(var35, a1.N0);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 17]
        }
        boolean var40 = var20.w0();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 11]
        }
        String var44 = var20.x0();
        e9.A(var1, 1, "session_stitching_token", var44);
        String var46 = var20.i2();
        e9.A(var1, 1, "platform", var46);
        boolean var48 = var20.s();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 15]
        }
        long var52 = var20.t();
        Long var53 = Long.valueOf(var52, a1.N0);
        e9.A(var1, 1, "gmp_version", var53);
        boolean var55 = var20.u();
        if (var55 == null || var55 == 0) {
            // jump to target [offset 15]
        }
        long var59 = var20.v();
        Long var60 = Long.valueOf(var59, a1.N0);
        e9.A(var1, 1, "uploading_gmp_version", var60);
        boolean var62 = var20.s0();
        if (var62 == null || var62 == 0) {
            // jump to target [offset 15]
        }
        long var66 = var20.t0();
        Long var67 = Long.valueOf(var66, a1.N0);
        e9.A(var1, 1, "dynamite_version", var67);
        boolean var69 = var20.M();
        if (var69 == null || var69 == 0) {
            // jump to target [offset 15]
        }
        long var73 = var20.N();
        Long var74 = Long.valueOf(var73, a1.N0);
        e9.A(var1, 1, "config_version", var74);
        String var76 = var20.F();
        e9.A(var1, 1, "gmp_app_id", var76);
        String var78 = var20.q();
        e9.A(var1, 1, "app_id", var78);
        String var80 = var20.r();
        e9.A(var1, 1, "app_version", var80);
        boolean var82 = var20.K();
        if (var82 == null || var82 == 0) {
            // jump to target [offset 15]
        }
        int var86 = var20.L();
        Integer var87 = Integer.valueOf(var86);
        e9.A(var1, 1, "app_version_major", var87);
        String var89 = var20.J();
        e9.A(var1, 1, "firebase_instance_id", var89);
        boolean var91 = var20.A();
        if (var91 == null || var91 == 0) {
            // jump to target [offset 15]
        }
        long var95 = var20.B();
        Long var96 = Long.valueOf(var95, a1.N0);
        e9.A(var1, 1, "dev_cert_hash", var96);
        String var98 = var20.o2();
        e9.A(var1, 1, "app_store", var98);
        boolean var100 = var20.Y1();
        if (var100 == null || var100 == 0) {
            // jump to target [offset 15]
        }
        long var104 = var20.Z1();
        Long var105 = Long.valueOf(var104, a1.N0);
        e9.A(var1, 1, "upload_timestamp_millis", var105);
        boolean var107 = var20.a2();
        if (var107 == null || var107 == 0) {
            // jump to target [offset 15]
        }
        long var111 = var20.b2();
        Long var112 = Long.valueOf(var111, a1.N0);
        e9.A(var1, 1, "start_timestamp_millis", var112);
        boolean var114 = var20.c2();
        if (var114 == null || var114 == 0) {
            // jump to target [offset 15]
        }
        long var118 = var20.d2();
        Long var119 = Long.valueOf(var118, a1.N0);
        e9.A(var1, 1, "end_timestamp_millis", var119);
        // ... (572 additional opcodes)
    }

    public final String H(j3 p0) {
        StringBuilder var1 = g.c("\nproperty_filter {\n");
        boolean var2 = p0.q();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        int var6 = p0.r();
        Integer var7 = Integer.valueOf(var6);
        e9.A(var1, 0, "filter_id", var7);
        String var9 = p0.s();
        String var10 = this.q.s0.c(var9);
        e9.A(var1, 0, "property_name", var10);
        boolean var12 = p0.u();
        boolean var13 = p0.v();
        boolean var14 = p0.x();
        String var15 = e9.w(var12, var13, var14);
        boolean var16 = var15.isEmpty();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 7]
        }
        e9.A(var1, 0, "filter_type", var15);
        e3 var21 = p0.t();
        this.t(var1, 1, var21);
        StringBuilder var23 = var1.append("}\n");
        String var24 = var1.toString();
        return var24;
    }

    public final Parcelable I(byte[] p0, Parcelable$Creator p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Parcel var5 = Parcel.obtain();
        var5.unmarshall(p0, 0, r2);
        var5.setDataPosition(0);
        Object var8 = p1.createFromParcel(var5);
        d3.m(this.q.o0);
        this.q.o0.o0.a("Failed to load parcelable from buffer");
        var5.recycle();
        return var8;
        var5.recycle();
        throw this.q.o0.o0;
    }

    public final List M(l9 p0, List p1) {
        new ArrayList(p0);
        Iterator var2 = p1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 89]
        }
        Object var7 = var2.next();
        int var8 = var7.intValue();
        if (var8 >= 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.r0.b(var7, "Ignoring negative bit index to be cleared");
        int var14 = var7.intValue();
        int var15 = new ArrayList(p0).size();
        if (var14 < var15) {
            // jump to target [offset 23]
        }
        d3.m(this.q.o0);
        int var20 = new ArrayList(p0).size();
        Integer var21 = Integer.valueOf(var20);
        this.q.o0.r0.c("Ignoring bit index greater than bitSet size", var7, var21);
        Object var23 = new ArrayList(p0).get(this.q.o0.r0);
        long var24 = var23.longValue();
        int var25 = var7.intValue();
        Long var26 = Long.valueOf(var24, "Ignoring bit index greater than bitSet size");
        Object var27 = new ArrayList(p0).set(this.q.o0.r0, var26);
        int var28 = new ArrayList(p0).size();
        int var29 = new ArrayList(p0).size();
        if (var29 < 0) {
            // jump to target [offset 22]
        }
        Object var33 = new ArrayList(p0).get(var29);
        long var34 = var33.longValue();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 3]
        }
        List var38 = new ArrayList(p0).subList(0, var28);
        return var38;
    }

    public final boolean N(long p0, long p1) {
        if (r2 == null || r2 == 0) {
            // jump to target [offset 31]
        }
        if (r2 <= 0) {
            // jump to target [offset 27]
        }
        Class var7 = this.q.t0.getClass();
        long var8 = System.currentTimeMillis();
        long var9 = Math.abs(var8, r1);
        if (var8 <= 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final long O(byte[] p0) {
        k.g(p0);
        d3.k(this.q.r0);
        this.q.r0.i();
        MessageDigest var4 = j9.z();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 17]
        }
        d3.m(this.q.o0);
        this.q.o0.o0.a("Failed to get MD5");
        return 0L;
        byte[] var11 = var4.digest(this.q.o0.o0);
        long var12 = j9.A(var11);
        return var12;
    }

    public final byte[] P(byte[] p0) {
        new ByteArrayOutputStream();
        new GZIPOutputStream(new ByteArrayOutputStream());
        new GZIPOutputStream(new ByteArrayOutputStream()).write(p0);
        new GZIPOutputStream(new ByteArrayOutputStream()).close();
        new ByteArrayOutputStream().close();
        byte[] var6 = new ByteArrayOutputStream().toByteArray();
        return var6;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var6, "Failed to gzip content");
        throw var6;
    }

    public final void l() {
        return;
    }

    public final void s(StringBuilder p0, int p1, m9 p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 4]
        }
        Iterator var4 = p2.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 128]
        }
        Object var9 = var4.next();
        if (var9 == null || var9 == 0) {
            // jump to target [offset -12]
        }
        e9.u(p0, p1);
        StringBuilder var14 = p0.append("param {\n");
        boolean var15 = var9.q();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 17]
        }
        String var19 = var9.r();
        String var20 = this.q.s0.b(var19);
        e9.A(p0, p1, "name", 0);
        boolean var22 = var9.s();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 7]
        }
        String var26 = var9.t();
        e9.A(p0, p1, "string_value", 0);
        boolean var28 = var9.u();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 11]
        }
        long var32 = var9.v();
        Long var33 = Long.valueOf(var32, r4);
        e9.A(p0, p1, "int_value", 0);
        boolean var35 = var9.y();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 10]
        }
        double var39 = var9.z();
        Double var40 = Double.valueOf(var39, 0);
        e9.A(p0, p1, "double_value", var40);
        int var42 = var9.B();
        if (var42 <= 0) {
            // jump to target [offset 11]
        }
        List var46 = var9.A();
        this.s(p0, p1, var46);
        e9.u(p0, p1);
        StringBuilder var49 = p0.append("}\n");
        return;
    }

    public final void t(StringBuilder p0, int p1, e3 p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return;
        e9.u(p0, p1);
        StringBuilder var6 = p0.append("filter {\n");
        boolean var7 = p2.u();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 15]
        }
        boolean var11 = p2.v();
        Boolean var12 = Boolean.valueOf(var11);
        e9.A(p0, p1, "complement", var12);
        boolean var14 = p2.w();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 21]
        }
        String var18 = p2.x();
        String var19 = this.q.s0.b(var18);
        e9.A(p0, p1, "param_name", var19);
        boolean var21 = p2.q();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 151]
        }
        m3 var25 = p2.r();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 4]
        }
        e9.u(p0, var21);
        StringBuilder var30 = p0.append("string_filter {\n");
        boolean var31 = var25.q();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 34]
        }
        int var35 = var25.y();
        e9.A(p0, var21, "match_type", "UNKNOWN_MATCH_TYPE");
        boolean var37 = var25.r();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 11]
        }
        String var41 = var25.s();
        e9.A(p0, var21, "expression", var41);
        boolean var43 = var25.t();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 15]
        }
        boolean var47 = var25.u();
        Boolean var48 = Boolean.valueOf(var47);
        e9.A(p0, var21, "case_sensitive", var48);
        int var50 = var25.w();
        if (var50 <= 0) {
            // jump to target [offset 49]
        }
        e9.u(p0, var50);
        StringBuilder var55 = p0.append("expression_list {\n");
        m9 var56 = var25.v();
        Iterator var57 = var56.iterator();
        boolean var58 = var57.hasNext();
        if (var58 == null || var58 == 0) {
            // jump to target [offset 22]
        }
        Object var62 = var57.next();
        e9.u(p0, "case_sensitive");
        StringBuilder var64 = p0.append(var62);
        StringBuilder var65 = p0.append("\n");
        StringBuilder var66 = p0.append("}\n");
        e9.u(p0, var21);
        StringBuilder var68 = p0.append("}\n");
        boolean var69 = p2.s();
        if (var69 == null || var69 == 0) {
            // jump to target [offset 13]
        }
        h3 var73 = p2.t();
        e9.B(p0, var69, "number_filter", var73);
        e9.u(p0, p1);
        StringBuilder var76 = p0.append("}\n");
        return;
    }
}
