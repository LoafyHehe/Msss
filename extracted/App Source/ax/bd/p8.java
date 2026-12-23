// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.p8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class p8 extends g8 {

    public static final boolean l(String p0) {
        Object var1 = a1.t.a(null);
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2) {
            return false;
        }
        String[] var3 = var1.split(",");
        if (0 < var3.length) {
            String var4 = var3[0].trim();
            boolean var5 = p0.equalsIgnoreCase(var4);
            if (var5) {
                return true;
            }
            continue;
        }
        return false;
    }

    public final o8 j(String p0) {
        b9.T(this.X.Y);
        d2 var1 = this.X.Y.m0(p0);
        if (var1 != null) {
            boolean var2 = var1.y();
            if (!var2) {
            } else {
                c6 var3 = g6.r();
                var3.g();
                var3.X.w(2);
                int var4 = var1.t();
                int var5 = c.d(var4);
                l.o(var5);
                var3.l(var5);
                String var6 = var1.E();
                b9.T(this.X.q);
                f4 var7 = this.X.q.u(p0);
                if (var7 == null) {
                } else {
                    b9.T(this.X.Y);
                    d2 var8 = this.X.Y.m0(p0);
                    if (var8 != null) {
                        boolean var9 = var7.E();
                        if (var9) {
                            o4 var10 = var7.F();
                            int var11 = var10.q();
                            if (var11 == 100) { break; }
                        }
                        d3.k(this.q.r0);
                        String var12 = var8.C();
                        boolean var13 = this.q.r0.K(p0, var12);
                        if (var13) {
                        } else {
                            boolean var14 = TextUtils.isEmpty(var6);
                            if (var14) { break; }
                            int var15 = var6.hashCode();
                            int var16 = Math.abs((var15 % 100));
                            o4 var17 = var7.F();
                            int var18 = var17.q();
                            if (var16 >= var18) {
                            } else {
                                String var19 = var1.D();
                                var3.g();
                                var3.X.w(2);
                                b9.T(this.X.q);
                                String var20 = var1.D();
                                f4 var21 = this.X.q.u(var20);
                                if (var21 == null) { break; }
                                boolean var22 = var21.E();
                                if (var22) { break; }
                                HashMap var23 = new HashMap();
                                String var24 = var1.C();
                                boolean var25 = TextUtils.isEmpty(var24);
                                if (var25) { break; }
                                String var26 = var1.C();
                                Object var27 = var23.put("x-gtm-server-preview", var26);
                                o4 var28 = var21.F();
                                String var29 = var28.r();
                                int var30 = var1.t();
                                int var31 = c.d(var30);
                                if (var31 == 0) { break; }
                                if (var31 == 2) { break; }
                                var3.l(var31);
                                String var32 = var1.D();
                                boolean var33 = p8.l(var32);
                                if (!var33) { break; }
                                var3.l(11);
                                boolean var34 = TextUtils.isEmpty(var29);
                                if (!var34) { break; }
                                var3.l(12);
                                o4 var35 = var21.F();
                                Class var36 = var35.getClass();
                                o4 var37 = var21.F();
                                Class var38 = var37.getClass();
                                Class var39 = this.q.getClass();
                                boolean var40 = TextUtils.isEmpty(var29);
                                if (var40) { break; }
                                d3.m(this.q.o0);
                                this.q.o0.w0.b(var19, "[sgtm] Eligible for local service direct upload. appId");
                                var3.g();
                                var3.X.w(5);
                                var3.g();
                                var3.X.x(2);
                                g9 var41 = var3.i();
                                o8 var42 = new o8(var29, var23, i6.Z, var41);
                                var3.g();
                                var3.X.x(6);
                                d3.m(this.q.o0);
                                String var43 = var1.D();
                                this.q.o0.w0.b(var43, "[sgtm] Local service, missing sgtm_server_url");
                                d3.m(this.q.o0);
                                this.q.o0.w0.b(var19, "[sgtm] Eligible for client side upload. appId");
                                var3.g();
                                var3.X.w(3);
                                var3.l(2);
                                g9 var44 = var3.i();
                                o8 var45 = new o8(var29, var23, i6.n0, var44);
                                d3.m(this.q.o0);
                                this.q.o0.w0.b(var19, "[sgtm] Missing sgtm_setting in remote config. appId");
                                var3.g();
                                var3.X.x(4);
                                if (0 == 0) { break; }
                                return null;
                                String var46 = this.k(p0);
                                g9 var47 = var3.i();
                                o8 var48 = new o8(var46, Collections.EMPTY_MAP, i6.X, var47);
                                return var48;
                            }
                        }
                    }
                }
                var3.g();
                var3.X.x(3);
                String var49 = this.k(p0);
                g9 var50 = var3.i();
                o8 var51 = new o8(var49, Collections.EMPTY_MAP, i6.X, var50);
                return var51;
            }
        }
        String var52 = this.k(p0);
        o8 var53 = new o8(var52, Collections.EMPTY_MAP, i6.X, null);
        return var53;
    }

    public final String k(String p0) {
        b9.T(this.X.q);
        String var1 = this.X.q.v(p0);
        boolean var2 = TextUtils.isEmpty(var1);
        if (!var2) {
            Object var3 = a1.r.a(null);
            Uri var4 = Uri.parse(var3);
            Uri$Builder var5 = var4.buildUpon();
            String var6 = var4.getAuthority();
            String var7 = String.valueOf(var1);
            int var8 = var7.length();
            String var9 = String.valueOf(var6);
            int var10 = var9.length();
            StringBuilder var11 = new StringBuilder(((var8 + var8) + var10));
            var11.append(var1);
            var11.append(".");
            var11.append(var6);
            String var12 = var11.toString();
            Uri$Builder var13 = var5.authority(var12);
            Uri var14 = var5.build();
            String var15 = var14.toString();
            return var15;
        }
        Object var16 = a1.r.a(null);
        return var16;
    }
}
