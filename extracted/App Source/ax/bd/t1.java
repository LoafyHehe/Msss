// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.t1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

public final class t1 implements Runnable {

    public final String X;
    public final Object Y;
    public final Object Z;
    public final Object n0;
    public final w1 o0;
    public final int q;

    public t1(w1 p0, int p1, String p2, Object p3, Object p4, Object p5) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p5;
        this.o0 = p0;
        return;
    }

    public final void run() {
        d3.k(this.o0.q.n0);
        if (this.o0.q.n0.X) {
            if (this.o0.Y == 0) {
                if (this.o0.q.Z.n0 == null) {
                    if (this.o0.q.Z.n0 == null) {
                        ApplicationInfo var1 = this.o0.q.Z.q.q.getApplicationInfo();
                        String var2 = f.a();
                        if (var1 != null) {
                            if (var1.processName != null) {
                                boolean var3 = var1.processName.equals(var2);
                                if (!var3) { break; }
                            }
                            Boolean var5 = Boolean.valueOf(true);
                            this.o0.q.Z.n0 = var5;
                        }
                        if (this.o0.q.Z.n0 == null) {
                            this.o0.q.Z.n0 = Boolean.TRUE;
                            d3.m(this.o0.q.Z.q.o0);
                            this.o0.q.Z.q.o0.o0.a("My process not in the list of running processes");
                        }
                    }
                    throw var4;
                }
                boolean var6 = this.o0.q.Z.n0.booleanValue();
                if (var6) {
                    this.o0.Y = 67;
                } else {
                    this.o0.Y = 99;
                }
            }
            if (Long.compare(this.o0.Z, 0L) < 0) {
                this.o0.q.Z.n();
                this.o0.Z = 130000L;
            }
            char var7 = "01VDIWEA?".charAt(this.q);
            String var8 = w1.p(true, this.X, this.Y, this.Z, this.n0);
            String var9 = String.valueOf(var7);
            int var10 = var9.length();
            String var11 = String.valueOf(this.o0.Y);
            int var12 = var11.length();
            String var13 = String.valueOf(130000L);
            int var14 = var13.length();
            int var15 = var8.length();
            StringBuilder var16 = new StringBuilder((((((var10 + 1) + var12) + var14) + 1) + var15));
            var16.append("2");
            var16.append(var7);
            var16.append(this.o0.Y);
            var16.append(130000L);
            var16.append(":");
            var16.append(var8);
            String var17 = var16.toString();
            int var18 = var17.length();
            if (var18 > 1024) {
                String var19 = this.X.substring(0, 1024);
            }
            if (this.o0.q.n0.n0 != null) {
                this.o0.q.n0.n0.b.i();
                SharedPreferences var20 = this.o0.q.n0.n0.b.m();
                long var21 = var20.getLong("health_monitor:start", 0L);
                if (Long.compare(var21, 0L) == 0) {
                    this.o0.q.n0.n0.a();
                }
                SharedPreferences var22 = this.o0.q.n0.n0.b.m();
                long var23 = var22.getLong("health_monitor:count", 0L);
                if (Long.compare(var23, 0L) <= 0) {
                    SharedPreferences var24 = this.o0.q.n0.n0.b.m();
                    SharedPreferences$Editor var25 = var24.edit();
                    SharedPreferences$Editor var26 = var25.putString("health_monitor:value", var19);
                    SharedPreferences$Editor var27 = var25.putLong("health_monitor:count", 1L);
                    var25.apply();
                    return;
                }
                d3.k(this.o0.q.n0.n0.b.q.r0);
                SecureRandom var28 = this.o0.q.n0.n0.b.q.r0.h0();
                long var29 = var28.nextLong();
                SharedPreferences var30 = this.o0.q.n0.n0.b.m();
                SharedPreferences$Editor var31 = var30.edit();
                if (Long.compare((var29 & 9223372036854775807L), (9223372036854775807L / (var23 + 1L))) < 0) {
                    SharedPreferences$Editor var32 = var31.putString("health_monitor:value", var19);
                }
                SharedPreferences$Editor var33 = var31.putLong("health_monitor:count", (var23 + 1L));
                var31.apply();
            }
            return;
        }
        String var34 = this.o0.o();
        int var35 = Log.println(6, var34, "Persisted config not initialized. Not logging error/warn");
        return;
    }
}
