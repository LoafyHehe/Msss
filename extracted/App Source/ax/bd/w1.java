// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.w1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class w1 extends g4 {

    public char Y;
    public long Z;
    public String n0;
    public final u1 o0;
    public final u1 p0;
    public final u1 q0;
    public final u1 r0;
    public final u1 s0;
    public final u1 t0;
    public final u1 u0;
    public final u1 v0;
    public final u1 w0;

    public w1(d3 p0) {
        super(p0);
        this.Y = 0;
        this.Z = -1L;
        u1 var1 = new u1(this, 6, false, false);
        this.o0 = var1;
        u1 var2 = new u1(this, 6, true, false);
        this.p0 = var2;
        u1 var3 = new u1(this, 6, false, true);
        this.q0 = var3;
        u1 var4 = new u1(this, 5, false, false);
        this.r0 = var4;
        u1 var5 = new u1(this, 5, true, false);
        this.s0 = var5;
        u1 var6 = new u1(this, 5, false, true);
        this.t0 = var6;
        u1 var7 = new u1(this, 4, false, false);
        this.u0 = var7;
        u1 var8 = new u1(this, 3, false, false);
        this.v0 = var8;
        u1 var9 = new u1(this, 2, false, false);
        this.w0 = var9;
        return;
    }

    public static v1 m(String p0) {
        if (p0 == null) {
            return null;
        }
        v1 var1 = new v1(p0);
        return var1;
    }

    public static String p(boolean p0, String p1, Object p2, Object p3, Object p4) {
        String var1 = w1.q(p2, p0);
        String var2 = w1.q(p3, p0);
        String var3 = w1.q(p4, p0);
        StringBuilder var4 = new StringBuilder();
        if (p1 == null) {
        }
        boolean var5 = TextUtils.isEmpty("");
        if (!var5) {
            var4.append("");
        }
        boolean var6 = TextUtils.isEmpty(var1);
        if (!var6) {
            var4.append(": ");
            var4.append(var1);
        }
        boolean var7 = TextUtils.isEmpty(var2);
        if (!var7) {
            var4.append(", ");
            var4.append(var2);
        } else {
        }
        boolean var8 = TextUtils.isEmpty(var3);
        if (!var8) {
            var4.append(", ");
            var4.append(var3);
        }
        String var9 = var4.toString();
        return var9;
    }

    public static String q(Object p0, boolean p1) {
        if (p0 == null) {
            return "";
        }
        if ((p0 instanceof Integer)) {
            int var1 = p0.intValue();
            Long var2 = Long.valueOf((p0 instanceof Integer), r2);
        }
        if ((var2 instanceof Long)) {
            if (!p1) {
                String var3 = var2.toString();
                return var3;
            }
            long var4 = var2.longValue();
            long var5 = Math.abs(var4, r6);
            if ((var2 instanceof Long) < 0) {
                String var6 = var2.toString();
                return var6;
            }
            String var7 = var2.toString();
            char var8 = var7.charAt(0);
            long var9 = var2.longValue();
            long var10 = Math.abs(var9, var5);
            String var11 = String.valueOf(var10, var5);
            int var12 = var11.length();
            double var13 = Math.pow(4621819117588971520L, var5, (var12 + -1), -1);
            long var14 = Math.round(var13, -1);
            int var15 = var11.length();
            double var16 = Math.pow(4621819117588971520L, var5, r6, 100L);
            long var17 = Math.round((var16 + -4616189618054758400L), var5);
            String var18 = String.valueOf(var14, -1);
            int var19 = var18.length();
            if (var8 == 45) {
            }
            int var20 = "-".length();
            String var21 = String.valueOf(var17, var5);
            int var22 = var21.length();
            int var23 = "-".length();
            StringBuilder var24 = new StringBuilder(((var23 + ((var20 + var19) + (var20 + var19))) + var22));
            var24.append("-");
            var24.append(var14, -1);
            var24.append("...");
            var24.append("-");
            var24.append(var17, var5);
            String var25 = var24.toString();
            return var25;
        }
        if ((var2 instanceof Boolean)) {
            String var26 = var2.toString();
            return var26;
        }
        if ((var2 instanceof Throwable)) {
            if (p1) {
                Class var27 = var2.getClass();
                String var28 = var27.getName();
            } else {
                String var29 = var2.toString();
            }
            StringBuilder var30 = new StringBuilder(var29);
            String var31 = d3.class.getCanonicalName();
            boolean var32 = TextUtils.isEmpty(var31);
            if (var32) {
            } else {
                int var33 = var31.lastIndexOf(46);
                if (var33 == -1) {
                    continue;
                }
                String var34 = var31.substring(0, var33);
            }
            StackTraceElement[] var35 = var2.getStackTrace();
            if (0 < var35.length) {
                boolean var36 = var35[0].isNativeMethod();
                if (var36) {
                } else {
                    String var37 = var35[0].getClassName();
                    if (var37 != null) {
                        boolean var38 = TextUtils.isEmpty(var37);
                        if (var38) {
                        } else {
                            int var39 = var37.lastIndexOf(46);
                            if (var39 == -1) {
                                continue;
                            }
                            String var40 = var37.substring(0, var39);
                        }
                        boolean var41 = var40.equals(var34);
                        if (var41) {
                            var30.append(": ");
                            var30.append(var35[0]);
                        } else {
                            continue;
                        }
                    }
                }
            }
            String var42 = var30.toString();
            return var42;
        }
        if ((var2 instanceof v1)) {
            return var2.a;
        }
        if (p1) {
            return "-";
        }
        String var43 = var2.toString();
        return var43;
    }

    public final void n(int p0, boolean p1, boolean p2, String p3, Object p4, Object p5, Object p6) {
        if (!p1) {
            String var1 = this.o();
            boolean var2 = Log.isLoggable(var1, p0);
            if (var2) {
                String var3 = w1.p(false, p3, p4, p5, p6);
                String var4 = this.o();
                int var5 = Log.println(p0, var4, var3);
            }
        }
        if (!p2) {
            if (p0 >= 5) {
                k.g(p3);
                if (this.q.p0 == null) {
                    String var6 = this.o();
                    int var7 = Log.println(6, var6, "Scheduler not set. Not logging error/warn");
                    return;
                }
                if (!this.q.p0.X) {
                    String var8 = this.o();
                    int var9 = Log.println(6, var8, "Scheduler not initialized. Not logging error/warn");
                    return;
                }
                if (p0 >= 9) {
                } else {
                }
                t1 var10 = new t1(this, p0, p3, p4, p5, p6);
                this.q.p0.r(var10);
            }
        }
        return;
    }

    public final String o() {
        if (this.n0 == null) {
            Class var1 = this.q.Z.q.getClass();
            this.n0 = "FA";
        } else {
            return this.n0;
        }
        throw var2;
    }
}
