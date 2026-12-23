// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class p8 extends g8 {

    public static final boolean l(String p0) {
        Object var1 = a1.t.a(0);
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String[] var7 = var1.split(",");
        if (0 >= ",") {
            // jump to target [offset 19]
        }
        String var11 = var7[idx].trim();
        boolean var12 = p0.equalsIgnoreCase(var11);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public final o8 j(String p0) {
        b9.T(this.X.Y);
        d2 var2 = this.X.Y.m0(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 444]
        }
        boolean var6 = var2.y();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        c6 var10 = g6.r();
        var10.g();
        var10.X.w(2);
        int var13 = var2.t();
        int var14 = c.d(var13);
        l.o(var14);
        var10.l(var14);
        String var17 = var2.E();
        b9.T(this.X.q);
        f4 var19 = this.X.q.u(p0);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 4]
        }
        b9.T(this.X.Y);
        d2 var24 = this.X.Y.m0(p0);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 352]
        }
        boolean var28 = var19.E();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 12]
        }
        o4 var32 = var19.F();
        int var33 = var32.q();
        if (var33 == 100) {
            // jump to target [offset 45]
        }
        d3.k(this.q.r0);
        String var38 = var24.C();
        boolean var39 = this.q.r0.K(p0, var38);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 3]
        }
        boolean var43 = TextUtils.isEmpty(var17);
        if (var43 != null && var43 != 0) {
            // jump to target [offset 312]
        }
        int var47 = var17.hashCode();
        int var48 = Math.abs(var47);
        o4 var49 = var19.F();
        int var50 = var49.q();
        if (var48 < var50) {
            // jump to target [offset 4]
        }
        String var54 = var2.D();
        var10.g();
        var10.X.w(2);
        b9.T(this.X.q);
        String var58 = var2.D();
        f4 var59 = this.X.q.u(var58);
        if (var59 == null || var59 == 0) {
            // jump to target [offset 220]
        }
        boolean var63 = var59.E();
        if (var63 != null && var63 != 0) {
            // jump to target [offset 4]
        }
        new HashMap();
        String var68 = var2.C();
        boolean var69 = TextUtils.isEmpty(var68);
        if (var69 != null && var69 != 0) {
            // jump to target [offset 11]
        }
        String var73 = var2.C();
        Object var74 = new HashMap().put("x-gtm-server-preview", var73);
        o4 var75 = var59.F();
        String var76 = var75.r();
        int var77 = var2.t();
        int var78 = c.d(var77);
        if (var78 == null || var78 == 0) {
            // jump to target [offset 8]
        }
        if (var78 == 2) {
            // jump to target [offset 6]
        }
        var10.l(var78);
        String var86 = var2.D();
        boolean var87 = p8.l(var86);
        if (var87 == null || var87 == 0) {
            // jump to target [offset 8]
        }
        var10.l(11);
        boolean var92 = TextUtils.isEmpty(var76);
        if (var92 == null || var92 == 0) {
            // jump to target [offset 103]
        }
        var10.l(12);
        o4 var97 = var59.F();
        Class var98 = var97.getClass();
        o4 var99 = var59.F();
        Class var100 = var99.getClass();
        Class var101 = this.q.getClass();
        boolean var102 = TextUtils.isEmpty(var76);
        if (var102 != null && var102 != 0) {
            // jump to target [offset 47]
        }
        d3.m(this.q.o0);
        this.q.o0.w0.b(var54, "[sgtm] Eligible for local service direct upload. appId");
        var10.g();
        var10.X.w(5);
        var10.g();
        var10.X.x(2);
        g9 var112 = var10.i();
        new o8(var76, new HashMap(), i6.Z, var112);
        var10.g();
        var10.X.x(6);
        d3.m(var112);
        String var117 = "[sgtm] Eligible for local service direct upload. appId".D();
        var112.w0.b(var117, "[sgtm] Local service, missing sgtm_server_url");
        d3.m(var112.w0.o0);
        var112.w0.o0.w0.b(var117, "[sgtm] Eligible for client side upload. appId");
        // ... (52 additional opcodes)
    }

    public final String k(String p0) {
        b9.T(this.X.q);
        String var2 = this.X.q.v(p0);
        boolean var3 = TextUtils.isEmpty(var2);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 73]
        }
        Object var7 = a1.r.a(0);
        Uri var8 = Uri.parse(var7);
        Uri$Builder var9 = var8.buildUpon();
        String var10 = var8.getAuthority();
        String var11 = String.valueOf(var2);
        int var12 = var11.length();
        String var13 = String.valueOf(var10);
        int var14 = var13.length();
        new StringBuilder(var12);
        StringBuilder var16 = new StringBuilder(var12).append(var2);
        StringBuilder var17 = new StringBuilder(var12).append(".");
        StringBuilder var18 = new StringBuilder(var12).append(var10);
        String var19 = new StringBuilder(var12).toString();
        Uri$Builder var20 = var9.authority(var19);
        Uri var21 = var9.build();
        String var22 = var21.toString();
        return var22;
        Object var24 = a1.r.a(var9);
        return var24;
    }
}
