// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.b9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import ax.xc.j5;
import ax.xc.k5;
import ax.xc.m5;
import ax.xc.t5;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public final class b9 implements h4 {

    public static b9 T0;
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public FileLock F0;
    public FileChannel G0;
    public ArrayList H0;
    public ArrayList I0;
    public long J0;
    public final HashMap K0;
    public final HashMap L0;
    public final HashMap M0;
    public final HashMap N0;
    public j6 O0;
    public String P0;
    public t8 Q0;
    public long R0;
    public final x8 S0;
    public final b2 X;
    public v Y;
    public e2 Z;
    public f8 n0;
    public e o0;
    public final e9 p0;
    public final u2 q;
    public f6 q0;
    public m7 r0;
    public final p8 s0;
    public n2 t0;
    public final d3 u0;
    public final AtomicBoolean v0;
    public boolean w0;
    public long x0;
    public ArrayList y0;
    public final LinkedList z0;

    public b9(c9 p0) {
        super();
        AtomicBoolean var1 = new AtomicBoolean(false);
        this.v0 = var1;
        LinkedList var2 = new LinkedList();
        this.z0 = var2;
        HashMap var3 = new HashMap();
        this.N0 = var3;
        x8 var4 = new x8(this);
        this.S0 = var4;
        d3 var5 = d3.r(p0.q, null, null);
        this.u0 = var5;
        this.J0 = -1L;
        g8 var6 = new g8(this);
        this.s0 = var6;
        n8 var7 = new n8(this);
        var7.k();
        this.p0 = var7;
        n8 var8 = new n8(this);
        var8.k();
        this.X = var8;
        u2 var9 = new u2(this);
        var9.k();
        this.q = var9;
        HashMap var10 = new HashMap();
        this.K0 = var10;
        HashMap var11 = new HashMap();
        this.L0 = var11;
        HashMap var12 = new HashMap();
        this.M0 = var12;
        z2 var13 = this.c();
        q8 var14 = new q8(this, p0);
        var13.r(var14);
        return;
    }

    public static b9 B(Service p0) {
        Context var1 = p0.getApplicationContext();
        k.g(var1);
        if (b9.T0 == null) {
            if (b9.T0 == null) {
                c9 var2 = new c9(p0);
                b9 var3 = new b9(var2);
                b9.T0 = var3;
            } else {
            }
            throw var4;
        }
        return b9.T0;
    }

    public static final void C(j5 p0, String p1) {
        List var1 = p0.l();
        int var2 = var1.size();
        if (0 < var2) {
            Object var3 = var1.get(0);
            String var4 = var3.r();
            boolean var5 = p1.equals(var4);
            if (var5) {
                p0.g();
                p0.X.F(0);
                return;
            }
            continue;
        }
        return;
    }

    public static String K(String p0, Map p1) {
        if (p1 == null) {
        } else {
            Set var1 = p1.entrySet();
            Iterator var2 = var1.iterator();
            boolean var3 = var2.hasNext();
            if (var3) {
                Object var4 = var2.next();
                Object var5 = var4.getKey();
                boolean var6 = p0.equalsIgnoreCase(var5);
                if (!var6) { continue; }
                Object var7 = var4.getValue();
                boolean var8 = var7.isEmpty();
                if (!var8) {
                    Object var9 = var4.getValue();
                    Object var10 = var9.get(0);
                    return var10;
                }
            }
        }
        return null;
    }

    public static void Q(Context p0, Intent p1) {
        if (Build$VERSION.SDK_INT < 34) {
            p0.sendBroadcast(p1);
            return;
        }
        BroadcastOptions var1 = BroadcastOptions.makeBasic();
        BroadcastOptions var2 = var1.setShareIdentityEnabled(true);
        Bundle var3 = var2.toBundle();
        p0.sendBroadcast(p1, null, var3);
        return;
    }

    public static final boolean R(l9 p0) {
        boolean var1 = TextUtils.isEmpty(p0.X);
        if (!var1) {
            return true;
        }
        return false;
    }

    public static final void S(t5 p0) {
        p0.g();
        p0.X.i0(9223372036854775807L, r2);
        p0.g();
        p0.X.j0(-9223372036854775808L, r2);
        int var1 = p0.a0();
        if (0 < var1) {
            k5 var2 = p0.X.U1(0);
            long var3 = var2.v();
            long var4 = p0.X.b2();
            if (r6 < 0) {
                long var5 = var2.v();
                p0.g();
                p0.X.i0(var5, r3);
            }
            long var6 = var2.v();
            long var7 = p0.X.d2();
            if (r6 > 0) {
                long var8 = var2.v();
                p0.g();
                p0.X.j0(var8, var6);
            }
            continue;
        }
        return;
    }

    public static final void T(n8 p0) {
        if (p0 != null) {
            if (p0.Y) {
                return;
            }
            Class var1 = p0.getClass();
            String var2 = String.valueOf(var1);
            String var3 = "Component not initialized: ".concat(var2);
            d.u(var3);
            return;
        }
        d.u("Upload Component not created");
        return;
    }

    public static final Boolean U(l9 p0) {
        boolean var1 = TextUtils.isEmpty(p0.L0);
        if (!var1) {
            w0 var2 = w0.b(p0.L0);
            int var3 = var2.a.ordinal();
            if (var3 != 0) {
                if (var3 != 1) {
                    if (var3 != 2) {
                        if (var3 != 3) {
                        } else {
                            return Boolean.FALSE;
                            return Boolean.TRUE;
                            return null;
                        }
                    }
                }
            }
        }
        return p0.y0;
    }

    public static final void d0(j5 p0, int p1, String p2) {
        List var1 = p0.l();
        int var2 = var1.size();
        if (0 < var2) {
            Object var3 = var1.get(0);
            String var4 = var3.r();
            boolean var5 = "_err".equals(var4);
            if (var5) {
                return;
            }
            continue;
        }
        m5 var6 = n5.C();
        var6.l("_err");
        var6.n(0, var2);
        g9 var7 = var6.i();
        m5 var8 = n5.C();
        var8.l("_ev");
        var8.m(p2);
        g9 var9 = var8.i();
        p0.n(var7);
        p0.n(var9);
        return;
    }

    public final void A() {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        if (!this.w0) {
            this.w0 = true;
            z2 var2 = this.c();
            var2.i();
            if (this.F0 != null) {
                boolean var3 = this.F0.isValid();
                if (!var3) {
                } else {
                    w1 var4 = this.b();
                    var4.w0.a("Storage concurrent access okay");
                }
            }
            File var5 = this.u0.q.getFilesDir();
            File var6 = new File(var5, "google_app_measurement.db");
            String var7 = var6.getPath();
            File var8 = new File(var7);
            RandomAccessFile var9 = new RandomAccessFile(var8, "rw");
            FileChannel var10 = e.m(var9);
            this.G0 = var10;
            FileLock var11 = var10.tryLock();
            this.F0 = var11;
            if (var11 != null) {
                w1 var12 = this.b();
                var12.w0.a("Storage concurrent access okay");
                z2 var13 = this.c();
                var13.i();
                if (this.G0 != null) {
                    boolean var14 = this.G0.isOpen();
                    if (!var14) {
                    } else {
                        ByteBuffer var15 = ByteBuffer.allocate(4);
                        FileChannel var16 = this.G0.position(0L, "rw");
                        int var17 = this.G0.read(var15);
                        if (var17 != 4) {
                            if (var17 == -1) { break; }
                            w1 var18 = this.b();
                            Integer var19 = Integer.valueOf(var17);
                            var18.r0.b(var19, "Unexpected data length. Bytes read");
                        } else {
                            Buffer var21 = var15.flip();
                            int var22 = var15.getInt();
                        }
                        w1 var23 = this.b();
                        var23.o0.b(var20, "Failed to read from channel");
                    }
                }
                w1 var24 = this.b();
                var24.o0.a("Bad channel to read from");
                l1 var25 = this.u0.q();
                var25.j();
                z2 var26 = this.c();
                var26.i();
                if (0 > var25.n0) {
                    w1 var27 = this.b();
                    Integer var28 = Integer.valueOf(0);
                    Integer var29 = Integer.valueOf(var25.n0);
                    var27.o0.c("Panic: can't downgrade version. Previous, current version", var28, var29);
                    return;
                }
                if (0 >= var25.n0) { break; }
                z2 var30 = this.c();
                var30.i();
                if (this.G0 != null) {
                    boolean var31 = this.G0.isOpen();
                    if (!var31) {
                    } else {
                        ByteBuffer var32 = ByteBuffer.allocate(4);
                        ByteBuffer var33 = var32.putInt(var25.n0);
                        Buffer var34 = var32.flip();
                        FileChannel var35 = this.G0.truncate(0L, "rw");
                        int var36 = this.G0.write(var32);
                        this.G0.force(true);
                        long var37 = this.G0.size();
                        if (1 != 0) {
                            w1 var38 = this.b();
                            long var39 = this.G0.size();
                            Long var40 = Long.valueOf(var39, 4L);
                            var38.o0.b(var40, "Error writing to channel. Bytes written");
                        } else {
                            w1 var42 = this.b();
                            Integer var43 = Integer.valueOf(0);
                            Integer var44 = Integer.valueOf(var25.n0);
                            var42.w0.c("Storage version upgraded. Previous, current version", var43, var44);
                            return;
                        }
                        w1 var45 = this.b();
                        var45.o0.b(var41, "Failed to write to channel");
                    }
                }
                w1 var46 = this.b();
                var46.o0.a("Bad channel to read from");
                w1 var47 = this.b();
                Integer var48 = Integer.valueOf(0);
                Integer var49 = Integer.valueOf(var25.n0);
                var47.o0.c("Storage version upgrade failed. Previous, current version", var48, var49);
                return;
            } else {
                w1 var53 = this.b();
                var53.o0.a("Storage concurrent data access panic");
                w1 var54 = this.b();
                var54.r0.b(var50, "Storage lock already acquired");
                w1 var55 = this.b();
                var55.o0.b(var51, "Failed to access storage lock file");
            }
            w1 var56 = this.b();
            var56.o0.b(var52, "Failed to acquire storage lock");
        }
        return;
    }

    public final int D(String p0, n p1) {
        z3 var1 = this.q.D(p0);
        if (var1 == null) {
            p1.e(k4.n0, m.s0);
            return 1;
        }
        b9.T(this.Y);
        d2 var2 = this.Y.m0(p0);
        if (var2 != null) {
            String var3 = var2.s();
            w0 var4 = w0.b(var3);
            if (var4.a == i4.Y) {
                i4 var5 = this.q.m(p0, k4.n0);
                if (var5 != i4.X) {
                    p1.e(k4.n0, m.r0);
                    if (var5 != i4.n0) { break; }
                } else {
                    p1.e(k4.n0, m.Y);
                    boolean var6 = this.q.C(p0, k4.n0);
                    if (!var6) { break; }
                }
            }
        }
        return 0;
        return 1;
    }

    public final HashMap E(k5 p0) {
        HashMap var1 = new HashMap();
        e9 var2 = this.j0();
        HashMap var3 = new HashMap();
        List var4 = p0.q();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6) {
            Object var7 = var5.next();
            String var8 = var7.r();
            boolean var9 = var8.startsWith("gad_");
            if (!var9) { continue; }
            Serializable var10 = e9.x(var7);
            if (var10 == null) { continue; }
            String var11 = var7.r();
            Object var12 = var3.put(var11, var10);
            continue;
        }
        Set var13 = var3.entrySet();
        Iterator var14 = var13.iterator();
        boolean var15 = var14.hasNext();
        if (var15) {
            Object var16 = var14.next();
            Object var17 = var16.getKey();
            Object var18 = var16.getValue();
            String var19 = String.valueOf(var18);
            Object var20 = var1.put(var17, var19);
            continue;
        }
        return var1;
    }

    public final void F() {
        z2 var1 = this.c();
        var1.i();
        boolean var2 = this.z0.isEmpty();
        if (!var2) {
            if (this.Q0 == null) {
                t8 var3 = new t8(this, this.u0);
                this.Q0 = var3;
            }
            if (r4 != 0) {
                return;
            }
            ax.nc.c var4 = this.g();
            Class var5 = var4.getClass();
            long var6 = SystemClock.elapsedRealtime();
            Object var7 = a1.C0.a(null);
            int var8 = var7.intValue();
            long var9 = Math.max(0L, r3, (var8 - (var6 - this.R0)), 0);
            w1 var10 = this.b();
            Long var11 = Long.valueOf(var9, var3);
            var10.w0.b(var11, "Scheduling notify next app runnable, delay in ms");
            if (this.Q0 == null) {
                t8 var12 = new t8(this, this.u0);
                this.Q0 = var12;
            }
            var12.b(var9, var3);
        }
        return;
    }

    public final boolean G(long p0, String p1) {
        Long var1 = Long.valueOf(1L, r6);
        v var2 = this.g0();
        var2.W();
        y8 var3 = new y8(this);
        v var4 = this.g0();
        var4.U(p1, p0, r12, this.J0, r14, var3);
        if (var3.c != null) {
            boolean var5 = var3.c.isEmpty();
            if (!var5) { break; }
        }
        c9 var6 = var3.a.k();
        var6.g();
        var6.X.b0();
        int var7 = var3.c.size();
        if (0 < var7) {
            Object var8 = var3.c.get(0);
            c9 var9 = var8.k();
            u2 var10 = this.f0();
            String var11 = var3.a.q();
            String var12 = var9.p();
            boolean var13 = var10.x(var11, var12);
            if (var13) {
                w1 var14 = this.b();
                String var15 = var3.a.q();
                v1 var16 = w1.m(var15);
                String var17 = var9.p();
                String var18 = this.u0.s0.a(var17);
                var14.r0.c("Dropping blocked raw event. appId", var16, var18);
                u2 var19 = this.f0();
                String var20 = var3.a.q();
                String var21 = var19.e(var20, "measurement.upload.blacklist_internal");
                boolean var22 = "1".equals(var21);
                if (!var22) {
                    u2 var23 = this.f0();
                    String var24 = var3.a.q();
                    String var25 = var23.e(var24, "measurement.upload.blacklist_public");
                    boolean var26 = "1".equals(var25);
                    if (var26) {
                    } else {
                        String var27 = var9.p();
                        boolean var28 = "_err".equals(var27);
                        if (!var28) {
                            j9 var29 = this.k0();
                            String var30 = var3.a.q();
                            String var31 = var9.p();
                            j9.y(this.S0, var30, 11, "_ev", var31, 0);
                        } else {
                            String var33 = var9.p();
                            boolean var34 = var33.equals("purchase");
                            if (!var34) {
                                boolean var35 = var33.equals("_iap");
                                if (var35) { break; }
                                boolean var36 = var33.equals("ecommerce_purchase");
                                if (!var36) { break; }
                            } else {
                                m5 var37 = n5.C();
                                var37.l("_ct");
                                if (0 != 0) { break; }
                                String var38 = var3.a.q();
                                boolean var39 = this.P(var38, "purchase");
                                if (!var39) { break; }
                                boolean var40 = this.P(var38, "_iap");
                                if (!var40) { break; }
                                boolean var41 = this.P(var38, "ecommerce_purchase");
                                if (!var41) { break; }
                                var37.m("returning");
                                g9 var42 = var37.i();
                                var9.n(var42);
                            }
                            String var43 = var9.p();
                            String var44 = k0.l("_ai", m4.Z, m4.X);
                            boolean var45 = var43.equals(var44);
                            if (var45) {
                                var9.g();
                                var9.X.G("_ai");
                                w1 var46 = this.b();
                                var46.w0.a("Renaming ad_impression to _ai");
                                w1 var47 = this.b();
                                String var48 = var47.o();
                                boolean var49 = Log.isLoggable(var48, 5);
                                if (!var49) { break; }
                                int var50 = var9.X.r();
                                if (0 >= var50) { break; }
                                n5 var51 = var9.m(0);
                                String var52 = var51.r();
                                boolean var53 = "ad_platform".equals(var52);
                                if (!var53) { break; }
                                n5 var54 = var9.m(0);
                                String var55 = var54.t();
                                boolean var56 = var55.isEmpty();
                                if (var56) { break; }
                                n5 var57 = var9.m(0);
                                String var58 = var57.t();
                                boolean var59 = "admob".equalsIgnoreCase(var58);
                                if (!var59) { break; }
                                w1 var60 = this.b();
                                var60.t0.a("AdMob ad impression logged from app. Potentially duplicative.");
                                continue;
                            }
                            u2 var61 = this.f0();
                            String var62 = var3.a.q();
                            String var63 = var9.p();
                            boolean var64 = var61.y(var62, var63);
                            if (!var64) {
                                e9 var65 = this.j0();
                                String var66 = var9.p();
                                k.d(var66);
                                int var67 = var66.hashCode();
                                if (var67 == 95027) { break; }
                                boolean var68 = var66.equals("_ui");
                                if (!var68) { break; }
                            }
                            int var69 = var9.X.r();
                            if (0 < var69) {
                                n5 var70 = var9.m(0);
                                String var71 = var70.r();
                                boolean var72 = "_c".equals(var71);
                                if (!var72) { break; }
                                n5 var73 = var9.m(0);
                                c9 var74 = var73.k();
                                var74.n(1L, var64);
                                g9 var75 = var74.i();
                                var9.g();
                                var9.X.B(0, var75);
                                n5 var76 = var9.m(0);
                                String var77 = var76.r();
                                boolean var78 = "_r".equals(var77);
                                if (!var78) { break; }
                                n5 var79 = var9.m(0);
                                c9 var80 = var79.k();
                                var80.n(1L, var64);
                                g9 var81 = var80.i();
                                var9.g();
                                var9.X.B(0, var81);
                                continue;
                            }
                            if (0 == 0) {
                                if (!var64) { break; }
                                w1 var82 = this.b();
                                String var83 = var9.p();
                                String var84 = this.u0.s0.a(var83);
                                var82.w0.b(var84, "Marking event as conversion");
                                m5 var85 = n5.C();
                                var85.l("_c");
                                var85.n(1L, var84);
                                var9.o(var85);
                            }
                            if (0 == 0) {
                                w1 var86 = this.b();
                                String var87 = var9.p();
                                String var88 = this.u0.s0.a(var87);
                                var86.w0.b(var88, "Marking event as real-time");
                                m5 var89 = n5.C();
                                var89.l("_r");
                                var89.n(1L, var88);
                                var9.o(var89);
                            }
                            v var90 = this.g0();
                            long var91 = this.e();
                            String var92 = var3.a.q();
                            r var93 = var90.o0(var91, r35, var92, false, true, false, 0);
                            l var94 = this.e0();
                            String var95 = var3.a.q();
                            int var96 = var94.q(var95, a1.p);
                            if (var96 > 0) {
                                b9.C(var9, "_r");
                            } else {
                            }
                            String var97 = var9.p();
                            boolean var98 = j9.i0(var97);
                            if (var98) {
                                if (!var64) { break; }
                                v var99 = this.g0();
                                long var100 = this.e();
                                String var101 = var3.a.q();
                                r var102 = var99.o0(var100, r35, var101, true, false, false, 0);
                                l var103 = this.e0();
                                String var104 = var3.a.q();
                                int var105 = var103.q(var104, a1.o);
                                if (a1.o <= 0) { break; }
                                w1 var106 = this.b();
                                String var107 = var3.a.q();
                                v1 var108 = w1.m(var107);
                                var106.r0.b(var108, "Too many conversions. Not logging as conversion. appId");
                                int var109 = var9.X.r();
                                if (0 >= var109) { break; }
                                n5 var110 = var9.m(0);
                                String var111 = var110.r();
                                boolean var112 = "_c".equals(var111);
                                if (!var112) { break; }
                                c9 var113 = var110.k();
                                String var114 = var110.r();
                                boolean var115 = "_err".equals(var114);
                                if (!var115) { break; }
                                continue;
                                if (0 == 0) { break; }
                                if (0 == 0) { break; }
                                var9.g();
                                var9.X.F(-1);
                                if (0 == 0) { break; }
                                c9 var116 = 0.h();
                                var116.l("_err");
                                var116.n(10L, 0);
                                g9 var117 = var116.i();
                                var9.g();
                                var9.X.B(-1, var117);
                                w1 var118 = this.b();
                                String var119 = var3.a.q();
                                v1 var120 = w1.m(var119);
                                var118.o0.b(var120, "Did not find conversion parameter. appId");
                            }
                            if (var64) {
                                List var121 = var9.l();
                                ArrayList var122 = new ArrayList(var121);
                                int var123 = var122.size();
                                if (0 >= var123) { break; }
                                Object var124 = var122.get(0);
                                String var125 = var124.r();
                                boolean var126 = "value".equals(var125);
                                if (!var126) { break; }
                            }
                        }
                    }
                }
            }
        }
        // ... (1407 additional opcodes)
    }

    public final void H(t5 p0, long p1, boolean p2) {
        if (1 != p2) {
        } else {
            continue;
        }
        b9.T(this.Y);
        String var1 = p0.s();
        h9 var2 = this.Y.e0(var1, "_lte");
        if (var2 != null) {
            String var3 = p0.s();
            ax.nc.c var4 = this.g();
            Class var5 = var4.getClass();
            long var6 = System.currentTimeMillis();
            long var7 = var2.e.longValue();
            Long var8 = Long.valueOf((var7 + p1), r9);
            h9 var9 = new h9(var3, "auto", "_lte", var6, r7, var8);
        } else {
            String var10 = p0.s();
            ax.nc.c var11 = this.g();
            Class var12 = var11.getClass();
            long var13 = System.currentTimeMillis();
            Long var14 = Long.valueOf(p1, r13);
            h9 var15 = new h9(var10, "auto", "_lte", var13, r7, var14);
        }
        h6 var16 = i6.B();
        var16.g();
        var16.X.D("_lte");
        ax.nc.c var17 = this.g();
        Class var18 = var17.getClass();
        long var19 = System.currentTimeMillis();
        var16.g();
        var16.X.C(var19, "auto");
        long var20 = var15.e.longValue();
        var16.g();
        var16.X.G(var20, r7);
        g9 var21 = var16.i();
        int var22 = e9.R(p0, "_lte");
        if (var22 >= 0) {
            p0.g();
            p0.X.d0(var22, var21);
        } else {
            p0.g();
            p0.X.e0(var21);
        }
        if (p0.X > 0) {
            b9.T(this.Y);
            boolean var23 = this.Y.d0(var15);
            if (1 != p2) {
            } else {
            }
            w1 var24 = this.b();
            var24.w0.c("Updated engagement user property. scope, value", "session-scoped", var15.e);
        }
        return;
    }

    public final boolean I(j5 p0, j5 p1) {
        String var1 = p0.p();
        boolean var2 = "_e".equals(var1);
        k.a(var2);
        e9 var3 = this.j0();
        g9 var4 = p0.i();
        n5 var5 = e9.q(var4, "_sc");
        if (var5 == null) {
        } else {
            String var6 = var5.t();
        }
        e9 var7 = this.j0();
        g9 var8 = p1.i();
        n5 var9 = e9.q(var8, "_pc");
        if (var9 == null) {
        } else {
            String var10 = var9.t();
        }
        if (var10 != null) {
            boolean var11 = var10.equals(var6);
            if (var11) {
                String var12 = p0.p();
                boolean var13 = "_e".equals(var12);
                k.a(var13);
                e9 var14 = this.j0();
                g9 var15 = p0.i();
                n5 var16 = e9.q(var15, "_et");
                if (var16 != null) {
                    boolean var17 = var16.u();
                    if (var17) {
                        long var18 = var16.v();
                        if (r6 <= 0) {
                        } else {
                            long var19 = var16.v();
                            e9 var20 = this.j0();
                            g9 var21 = p1.i();
                            n5 var22 = e9.q(var21, "_et");
                            if (var22 != null) {
                                long var23 = var22.v();
                                if (r8 <= 0) { break; }
                                long var24 = var22.v();
                            }
                            e9 var25 = this.j0();
                            Long var26 = Long.valueOf((var19 + var24), var9);
                            e9.o(p1, "_et", var26);
                            e9 var27 = this.j0();
                            Long var28 = Long.valueOf(1L, "_et");
                            e9.o(p0, "_fr", var28);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean J() {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        b9.T(this.Y);
        long var2 = this.Y.E("select count(1) > 0 from raw_events", null);
        if (r4 != 0) {
        } else {
            b9.T(this.Y);
            String var3 = this.Y.q();
            boolean var4 = TextUtils.isEmpty(var3);
            if (var4) { break; }
        }
        return true;
        return false;
    }

    public final void L() {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        if (r6 > 0) {
            ax.nc.c var2 = this.g();
            Class var3 = var2.getClass();
            long var4 = SystemClock.elapsedRealtime();
            long var5 = Math.abs((var4 - this.x0), r3);
            if (var5 > 0) {
                w1 var6 = this.b();
                Long var7 = Long.valueOf((3600000L - var5), r7);
                var6.w0.b(var7, "Upload has been suspended. Will update scheduling later in approximately ms");
                e2 var8 = this.h0();
                var8.a();
                b9.T(this.n0);
                this.n0.m();
                return;
            }
            this.x0 = 0L;
        }
        boolean var9 = this.u0.h();
        if (var9) {
            boolean var10 = this.J();
            if (!var10) {
            } else {
                ax.nc.c var11 = this.g();
                Class var12 = var11.getClass();
                long var13 = System.currentTimeMillis();
                l var14 = this.e0();
                Object var15 = a1.P.a(null);
                long var16 = var15.longValue();
                long var17 = Math.max(0L, r5, var16, r9);
                b9.T(this.Y);
                long var18 = this.Y.E("select count(1) > 0 from raw_events where realtime = 1", null);
                if (r13 != 0) {
                } else {
                    b9.T(this.Y);
                    long var19 = this.Y.E("select count(1) > 0 from queue where has_realtime = 1", null);
                    if (r13 != 0) {
                        continue;
                    }
                }
                if (0 != 0) {
                    l var20 = this.e0();
                    String var21 = var20.m("debug.firebase.analytics.app");
                    boolean var22 = TextUtils.isEmpty(var21);
                    if (!var22) {
                        boolean var23 = ".none.".equals(var21);
                        if (!var23) {
                            l var24 = this.e0();
                            Object var25 = a1.K.a(null);
                            long var26 = var25.longValue();
                            long var27 = Math.max(0L, r5, var26, r14);
                        } else {
                            l var28 = this.e0();
                            Object var29 = a1.J.a(null);
                            long var30 = var29.longValue();
                            long var31 = Math.max(0L, r5, var30, r14);
                            l var32 = this.e0();
                            Object var33 = a1.I.a(null);
                            long var34 = var33.longValue();
                            long var35 = Math.max(0L, r5, var34, r14);
                        }
                    }
                }
                long var36 = this.r0.q0.a();
                long var37 = this.r0.r0.a();
                b9.T(this.Y);
                long var38 = this.Y.F("select max(bundle_end_timestamp) from queue", null, 0L, r5);
                b9.T(this.Y);
                long var39 = this.Y.F("select max(timestamp) from raw_events", null, 0L, r5);
                long var40 = Math.max(var38, "select max(bundle_end_timestamp) from queue", var39, r3);
                if (this.Y == null) {
                } else {
                    long var41 = Math.abs((var40 - var13), r3);
                    long var42 = Math.abs((var36 - var13), r16);
                    long var43 = Math.abs((var37 - var13), r18);
                    long var44 = Math.max((var13 - var42), "select max(bundle_end_timestamp) from queue", (var13 - var43), r5);
                    if (0 != 0) {
                        if (this.Y > 0) {
                            long var45 = Math.min((var13 - var41), r3, var44, "select max(bundle_end_timestamp) from queue");
                        }
                    }
                    b9.T(this.p0);
                    boolean var46 = this.p0.N(var44, "select max(bundle_end_timestamp) from queue", var35, r14);
                    if (!var46) {
                    }
                    if (var46) {
                        if (var46 >= 0) {
                            l var47 = this.e0();
                            Object var48 = a1.R.a(null);
                            int var49 = var48.intValue();
                            int var50 = Math.max(0, var49);
                            int var51 = Math.min(20, var50);
                            if (0 >= var51) { break; }
                            l var52 = this.e0();
                            Object var53 = a1.Q.a(null);
                            long var54 = var53.longValue();
                            long var55 = Math.max(0L, var43, var54, var35);
                            if (var53 <= 0) { break; }
                        }
                    }
                    continue;
                    continue;
                }
                if (var40 == 0) {
                    w1 var56 = this.b();
                    var56.w0.a("Next upload time is 0");
                    e2 var57 = this.h0();
                    var57.a();
                    b9.T(this.n0);
                    this.n0.m();
                    return;
                }
                b9.T(this.X);
                boolean var58 = this.X.m();
                if (var58) {
                    long var59 = this.r0.p0.a();
                    l var60 = this.e0();
                    Object var61 = a1.G.a(null);
                    long var62 = var61.longValue();
                    long var63 = Math.max(0L, var36, var62, r5);
                    b9.T(this.p0);
                    boolean var64 = this.p0.N(var59, r3, var63, r5);
                    if (!var64) {
                        long var65 = Math.max(0L, r9, (var59 + var63), r3);
                    }
                    e2 var66 = this.h0();
                    var66.a();
                    ax.nc.c var67 = this.g();
                    Class var68 = var67.getClass();
                    long var69 = System.currentTimeMillis();
                    if (var69 <= 0) {
                        l var70 = this.e0();
                        Object var71 = a1.L.a(null);
                        long var72 = var71.longValue();
                        long var73 = Math.max(0L, var36, var72, (var59 + var63));
                        ax.nc.c var74 = this.g();
                        Class var75 = var74.getClass();
                        long var76 = System.currentTimeMillis();
                        this.r0.q0.b(var76, r3);
                    }
                    w1 var77 = this.b();
                    Long var78 = Long.valueOf(var73, r9);
                    var77.w0.b(var78, "Upload scheduled in approximately ms");
                    b9.T(this.n0);
                    this.n0.j();
                    Class var79 = this.n0.q.getClass();
                    boolean var80 = j9.a0(this.n0.q.q);
                    if (!var80) {
                        d3.m(this.n0.q.o0);
                        this.n0.q.o0.v0.a("Receiver not registered/enabled");
                    }
                    boolean var81 = j9.B(this.n0.q.q);
                    if (!var81) {
                        d3.m(this.n0.q.o0);
                        this.n0.q.o0.v0.a("Service not registered/enabled");
                    }
                    this.n0.m();
                    d3.m(this.n0.q.o0);
                    Long var82 = Long.valueOf(var73, r9);
                    this.n0.q.o0.w0.b(var82, "Scheduling upload, millis");
                    Class var83 = this.n0.q.t0.getClass();
                    long var84 = SystemClock.elapsedRealtime();
                    Object var85 = a1.M.a(null);
                    long var86 = var85.longValue();
                    long var87 = Math.max(0L, var36, var86, this.n0.q.o0.w0);
                    if (var82 < 0) {
                        if (this.n0.n0 == null) {
                            e8 var88 = new e8(this.n0, this.n0.X.u0);
                            this.n0.n0 = var88;
                        }
                        if (var82 != null) {
                        } else {
                            if (this.n0.n0 == null) {
                                e8 var89 = new e8(this.n0, this.n0.X.u0);
                                this.n0.n0 = var89;
                            }
                            var89.b(var73, r9);
                        }
                    }
                    if (Build$VERSION.SDK_INT >= 24) {
                        ComponentName var90 = new ComponentName(this.n0.q.q, "com.google.android.gms.measurement.AppMeasurementJobService");
                        int var91 = this.n0.o();
                        PersistableBundle var92 = new PersistableBundle();
                        var92.putString("action", "com.google.android.gms.measurement.UPLOAD");
                        JobInfo$Builder var93 = new JobInfo$Builder(var91, var90);
                        JobInfo$Builder var94 = var93.setMinimumLatency(var73, r9);
                        JobInfo$Builder var95 = var94.setOverrideDeadline((var73 + var73), r9);
                        JobInfo$Builder var96 = var95.setExtras(var92);
                        JobInfo var97 = var96.build();
                        a1.a(this.n0.q.q, var97);
                        return;
                    }
                    if (this.n0.Z != null) {
                        Object var98 = a1.H.a(null);
                        long var99 = var98.longValue();
                        long var100 = Math.max(var99, 24, var73, r9);
                        PendingIntent var101 = this.n0.p();
                        this.n0.Z.setInexactRepeating(2, (var84 + var73), var35, var100, var36, var101);
                    }
                    return;
                }
                w1 var102 = this.b();
                var102.w0.a("No network");
                e2 var103 = this.h0();
                var103.a.l0();
                z2 var104 = var103.a.c();
                var104.i();
                if (var103.b) {
                } else {
                    IntentFilter var105 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                    Intent var106 = var103.a.u0.q.registerReceiver(var103, var105);
                    b9.T(var103.a.X);
                    boolean var107 = var103.a.X.m();
                    var103.c = var107;
                    w1 var108 = var103.a.b();
                    Boolean var109 = Boolean.valueOf(var103.c);
                    var108.w0.b(var109, "Registering connectivity change receiver. Network connected");
                    var103.b = true;
                }
            }
        }
        // ... (16 additional opcodes)
    }

    public final void M() {
        z2 var1 = this.c();
        var1.i();
        if (!this.C0) {
            if (!this.D0) {
                if (this.E0) {
                } else {
                    w1 var2 = this.b();
                    var2.w0.a("Stopping uploading service(s)");
                    if (this.y0 == null) {
                        return;
                    }
                    int var3 = this.y0.size();
                    if (0 < var3) {
                        Object var4 = this.y0.get(0);
                        var4.run();
                        continue;
                    }
                    k.g(this.y0);
                    this.y0.clear();
                    return;
                }
            }
        }
        w1 var5 = this.b();
        Boolean var6 = Boolean.valueOf(this.C0);
        Boolean var7 = Boolean.valueOf(this.D0);
        Boolean var8 = Boolean.valueOf(this.E0);
        var5.w0.d("Not stopping services. fetch, network, upload", var6, var7, var8);
        return;
    }

    public final Boolean N(d2 p0) {
        long var1 = p0.P();
        if (r6 != 0) {
            b var2 = ax.oc.c.a(this.u0.q);
            String var3 = p0.D();
            PackageInfo var4 = var2.b(0, var3);
            long var5 = p0.P();
            if (p0 != null) { break; }
            return Boolean.TRUE;
        }
        b var6 = ax.oc.c.a(this.u0.q);
        String var7 = p0.D();
        PackageInfo var8 = var6.b(0, var7);
        String var9 = p0.N();
        if (var9 != null) {
            boolean var10 = var9.equals(var8.versionName);
            if (var10) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
        return null;
    }

    public final l9 O(String p0) {
        b9.T(this.Y);
        d2 var1 = this.Y.m0(p0);
        if (var1 != null) {
            String var2 = var1.N();
            boolean var3 = TextUtils.isEmpty(var2);
            if (var3) {
            } else {
                Boolean var4 = this.N(var1);
                if (var4 != null) {
                    boolean var5 = var4.booleanValue();
                    if (!var5) {
                        w1 var6 = this.b();
                        v1 var7 = w1.m(p0);
                        var6.o0.b(var7, "App version does not match; dropping. appId");
                        return null;
                    }
                }
                String var8 = var1.G();
                String var9 = var1.N();
                long var10 = var1.P();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                String var11 = var1.J();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                Boolean var12 = var1.w();
                long var13 = var1.b();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                l4 var14 = this.a(p0);
                String var15 = var14.g();
                boolean var16 = var1.y();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                l4 var17 = this.a(p0);
                z var18 = this.o0(p0);
                d3.m(var1.a.p0);
                var1.a.p0.i();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                String var19 = var1.C();
                String var20 = var1.s();
                int var21 = var1.t();
                l9 var22 = new l9(p0, var8, var9, var10, var9, var1.l, var1.m, new l9(), var1.n, var9, null, var1.o, 0, var11, 0L, r17, 0, var1.p, null, var12, var13, r23, var1.s, var15, "", 0, var16, var1.v, r30, var17.b, var18.b, var1.x, var1.B, r35, var19, var20, 0L, r39, var21);
                return var22;
            }
        }
        w1 var23 = this.b();
        var23.v0.b(p0, "No app data available; dropping");
        return null;
    }

    public final boolean P(String p0, String p1) {
        b9.T(this.Y);
        d0 var1 = this.Y.I("events", p0, p1);
        if (var1 != null) {
            if (r2 < 0) {
            } else {
                return false;
            }
        }
        return true;
    }

    public final void V(f9 p0, l9 p1) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        boolean var2 = b9.R(p1);
        if (!var2) {
        } else {
            if (!p1.q0) {
                d2 var3 = this.b0(p1);
                return;
            }
            j9 var4 = this.k0();
            int var5 = var4.p0(p0.X);
            if (var5 != 0) {
                j9 var6 = this.k0();
                l var7 = this.e0();
                String var8 = j9.n(p0.X, 24, true);
                if (p0.X != null) {
                    int var9 = p0.X.length();
                } else {
                }
                j9 var10 = this.k0();
                j9.y(this.S0, p1.q, var5, "_ev", var8, 0);
                return;
            }
            j9 var11 = this.k0();
            Object var12 = p0.k();
            int var13 = var11.v(var12, p0.X);
            if (var13 != 0) {
                j9 var14 = this.k0();
                l var15 = this.e0();
                String var16 = j9.n(p0.X, 24, true);
                Object var17 = p0.k();
                if (var17 != null) {
                    if ((var17 instanceof String)) { break; }
                    if ((var17 instanceof CharSequence)) {
                    } else {
                    }
                }
                String var18 = var17.toString();
                int var19 = var18.length();
                j9 var20 = this.k0();
                j9.y(this.S0, p1.q, var13, "_ev", var16, var19);
                return;
            }
            j9 var21 = this.k0();
            Object var22 = p0.k();
            Object var23 = var21.w(var22, p0.X);
            if (var23 != null) {
                boolean var24 = "_sid".equals(p0.X);
                if (var24) {
                    k.g(p1.q);
                    b9.T(this.Y);
                    h9 var25 = this.Y.e0(p1.q, "_sno");
                    if (var25 != null) {
                        if ((var25.e instanceof Long)) {
                            long var26 = var25.e.longValue();
                        } else {
                            if (var25 != null) {
                                w1 var27 = this.b();
                                var27.r0.b(var25.e, "Retrieved last session number from database does not contain a valid (long) value");
                            }
                            b9.T(this.Y);
                            d0 var28 = this.Y.I("events", p1.q, "_s");
                            if (var28 != null) {
                                w1 var29 = this.b();
                                Long var30 = Long.valueOf(var28.c, "_sid");
                                var29.w0.b(var30, "Backfill the session number. Last used session number");
                            } else {
                            }
                        }
                    }
                    Long var31 = Long.valueOf((0L + 1L), "events");
                    f9 var32 = new f9(p0.Y, r18, var31, "_sno", p0.o0);
                    this.V(var32, p1);
                } else {
                }
                k.g(p1.q);
                k.g(p0.o0);
                h9 var33 = new h9(p1.q, p0.o0, p0.X, p0.Y, var12, var23);
                w1 var34 = this.b();
                String var35 = this.u0.s0.c(var33.c);
                var34.w0.c("Setting user property", var35, var23);
                b9.T(this.Y);
                this.Y.W();
                boolean var36 = "_id".equals(var33.c);
                if (var36) {
                    b9.T(this.Y);
                    h9 var37 = this.Y.e0(p1.q, "_id");
                    if (var37 != null) {
                        boolean var38 = var33.e.equals(var37.e);
                        if (!var38) {
                            b9.T(this.Y);
                            this.Y.c0(p1.q, "_lair");
                        } else {
                            d2 var40 = this.b0(p1);
                            b9.T(this.Y);
                            boolean var41 = this.Y.d0(var33);
                            boolean var42 = "_sid".equals(p0.X);
                            if (var42) {
                                b9.T(this.p0);
                                boolean var43 = TextUtils.isEmpty(p1.D0);
                                if (!var43) { break; }
                                Charset var44 = Charset.forName("UTF-8");
                                byte[] var45 = p1.D0.getBytes(var44);
                                long var46 = this.p0.O(var45);
                                b9.T(this.Y);
                                d2 var47 = this.Y.m0(p1.q);
                                if (var47 == null) { break; }
                                var47.A(var46, r15);
                                boolean var48 = var47.o();
                                if (!var48) { break; }
                                b9.T(this.Y);
                                this.Y.n0(var47, false);
                            }
                            b9.T(this.Y);
                            this.Y.X();
                            if (!var41) {
                                w1 var49 = this.b();
                                String var50 = this.u0.s0.c(var33.c);
                                var49.o0.c("Too many unique user properties are set. Ignoring user property", var50, var33.e);
                                j9 var51 = this.k0();
                                j9.y(this.S0, p1.q, 9, null, null, 0);
                            }
                            b9.T(this.Y);
                            this.Y.Y();
                            return;
                        }
                    }
                }
                b9.T(this.Y);
                this.Y.Y();
                throw var39;
            }
        }
        return;
    }

    public final void W(String p0, l9 p1) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        boolean var2 = b9.R(p1);
        if (!var2) {
            return;
        }
        if (!p1.q0) {
            d2 var3 = this.b0(p1);
            return;
        }
        Boolean var4 = b9.U(p1);
        boolean var5 = "_npa".equals(p0);
        if (var5) {
            if (var4 != null) {
                w1 var6 = this.b();
                var6.v0.a("Falling back to manifest metadata value for ad personalization");
                ax.nc.c var7 = this.g();
                Class var8 = var7.getClass();
                long var9 = System.currentTimeMillis();
                boolean var10 = var4.booleanValue();
                if (1 != var10) {
                } else {
                }
                Long var11 = Long.valueOf(1L, "Falling back to manifest metadata value for ad personalization");
                f9 var12 = new f9(var9, r4, var11, "_npa", "auto");
                this.V(var12, p1);
                return;
            }
        }
        w1 var13 = this.b();
        String var14 = this.u0.s0.c(p0);
        var13.v0.b(var14, "Removing user property");
        b9.T(this.Y);
        this.Y.W();
        d2 var15 = this.b0(p1);
        boolean var16 = "_id".equals(p0);
        if (var16) {
            b9.T(this.Y);
            k.g(p1.q);
            this.Y.c0(p1.q, "_lair");
        } else {
            b9.T(this.Y);
            k.g(p1.q);
            this.Y.c0(p1.q, p0);
            b9.T(this.Y);
            this.Y.X();
            w1 var18 = this.b();
            String var19 = this.u0.s0.c(p0);
            var18.v0.b(var19, "User property removed");
            b9.T(this.Y);
            this.Y.Y();
            return;
        }
        b9.T(this.Y);
        this.Y.Y();
        throw var17;
    }

    public final void X(l9 p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.g(p0);
        k.d(p0.q);
        boolean var2 = b9.R(p0);
        if (!var2) {
            return;
        }
        b9.T(this.Y);
        d2 var3 = this.Y.m0(p0.q);
        if (var3 != null) {
            String var4 = var3.G();
            boolean var5 = TextUtils.isEmpty(var4);
            if (var5) {
                boolean var6 = TextUtils.isEmpty(p0.X);
                if (!var6) {
                    var3.f(0L, r14);
                    b9.T(this.Y);
                    this.Y.n0(var3, false);
                    b9.T(this.q);
                    this.q.i();
                    Object var7 = this.q.q0.remove(p0.q);
                }
            }
        }
        if (!p0.q0) {
            d2 var8 = this.b0(p0);
            return;
        }
        if (!p0.q0) {
            ax.nc.c var9 = this.g();
            Class var10 = var9.getClass();
            long var11 = System.currentTimeMillis();
        }
        if (p0.v0 != 0) {
            if (p0.v0 != 1) {
                w1 var12 = this.b();
                v1 var13 = w1.m(p0.q);
                Integer var14 = Integer.valueOf(p0.v0);
                var12.r0.c("Incorrect app type, assuming installed app. appId, appType", var13, var14);
            }
        }
        b9.T(this.Y);
        this.Y.W();
        b9.T(this.Y);
        h9 var15 = this.Y.e0(p0.q, "_npa");
        Boolean var16 = b9.U(p0);
        if (var15 != null) {
            boolean var17 = "auto".equals(var15.b);
            if (var17) {
            } else {
            }
        }
        if (var16 != null) {
            boolean var19 = var16.booleanValue();
            if (1 != var19) {
            } else {
            }
            Long var20 = Long.valueOf(1L, r16);
            f9 var21 = new f9(var11, r19, var20, "_npa", "auto");
            if (var15 != null) {
                boolean var22 = var15.e.equals(var21.Z);
                if (var22) { break; }
            }
            this.V(var21, p0);
        } else {
            if (var15 != null) {
                this.W("_npa", p0);
            }
        }
        l var23 = this.e0();
        boolean var24 = var23.s(null, a1.d1);
        if (var24) {
            this.a0(p0, p0.M0, var11);
        } else {
            this.a0(p0, var11, var16);
        }
        d2 var25 = this.b0(p0);
        if (0 == 0) {
            b9.T(this.Y);
            d0 var26 = this.Y.I("events", p0.q, "_f");
        } else {
            b9.T(this.Y);
            d0 var27 = this.Y.I("events", p0.q, "_v");
        }
        if (var27 == null) {
            if (1 == 0) {
                Long var28 = Long.valueOf((((var11 / 3600000L) + 1L) * 3600000L), r19);
                f9 var29 = new f9(var11, r19, var28, "_fot", "auto");
                this.V(var29, p0);
                z2 var30 = this.c();
                var30.i();
                k.g(this.t0);
                if (p0.q != null) {
                    boolean var31 = p0.q.isEmpty();
                    if (!var31) { break; }
                }
                d3.m(this.t0.a.p0);
                this.t0.a.p0.i();
                boolean var32 = this.t0.a();
                if (!var32) {
                    d3.m(this.t0.a.o0);
                    this.t0.a.o0.u0.a("Install Referrer Reporter is not available");
                } else {
                    m2 var33 = new m2(this.t0, p0.q);
                    d3.m(this.t0.a.p0);
                    this.t0.a.p0.i();
                    Intent var34 = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                    ComponentName var35 = new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService");
                    Intent var36 = var34.setComponent(var35);
                    PackageManager var37 = this.t0.a.q.getPackageManager();
                    if (var37 == null) {
                        d3.m(this.t0.a.o0);
                        this.t0.a.o0.s0.a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                        continue;
                    }
                    List var38 = var37.queryIntentServices(var34, 0);
                    if (var38 != null) {
                        boolean var39 = var38.isEmpty();
                        if (!var39) {
                            Object var40 = var38.get(0);
                            if (var40.serviceInfo == null) { continue; }
                            if (var40.serviceInfo.name != null) {
                                boolean var41 = "com.android.vending".equals(var40.serviceInfo.packageName);
                                if (!var41) { break; }
                                boolean var42 = this.t0.a();
                                if (!var42) { break; }
                                Intent var43 = new Intent(var34);
                                a var44 = a.a();
                                Class var45 = this.t0.a.q.getClass();
                                String var46 = var45.getName();
                                boolean var47 = var44.c(this.t0.a.q, var46, var43, var33, 1, null);
                                d3.m(this.t0.a.o0);
                                if (!var47) { break; }
                                this.t0.a.o0.w0.b("not available", "Install Referrer Service is");
                                d3.m(this.t0.a.o0);
                                String var50 = var48.getMessage();
                                this.t0.a.o0.o0.b(var50, "Exception occurred while binding to Install Referrer Service");
                            } else {
                                d3.m(this.t0.a.o0);
                                this.t0.a.o0.r0.a("Play Store version 8.3.73 or higher required for Install Referrer");
                                d3.m(this.t0.a.o0);
                                this.t0.a.o0.u0.a("Play Service for fetching Install Referrer is unavailable on device");
                                d3.m(this.t0.a.o0);
                                this.t0.a.o0.s0.a("Install Referrer Reporter was called with invalid app package name");
                            }
                        }
                    }
                }
                z2 var51 = this.c();
                var51.i();
                this.l0();
                Bundle var52 = new Bundle();
                var52.putLong("_c", 1L, var31);
                var52.putLong("_r", 1L, var31);
                var52.putLong("_uwa", 0L, var31);
                var52.putLong("_pfo", 0L, var31);
                var52.putLong("_sys", 0L, var31);
                var52.putLong("_sysu", 0L, var31);
                var52.putLong("_et", 1L, var31);
                if (p0.x0) {
                    var52.putLong("_dac", 1L, var31);
                }
                k.g(p0.q);
                b9.T(this.Y);
                k.d(p0.q);
                this.Y.i();
                this.Y.j();
                long var53 = this.Y.w(p0.q);
                PackageManager var54 = this.u0.q.getPackageManager();
                if (var54 == null) {
                    w1 var55 = this.b();
                    v1 var56 = w1.m(p0.q);
                    var55.o0.b(var56, "PackageManager is null, first open report might be inaccurate. appId");
                } else {
                    b var57 = ax.oc.c.a(this.u0.q);
                    PackageInfo var58 = var57.b(0, p0.q);
                    w1 var60 = this.b();
                    v1 var61 = w1.m(p0.q);
                    var60.o0.c("Package info is null, first open report might be inaccurate. appId", var61, var59);
                    if (var58 != null) {
                        if (0 != 0) {
                            if (var58 != null) {
                                l var62 = this.e0();
                                boolean var63 = var62.s(null, a1.J0);
                                if (!var63) { break; }
                                if (var63) { break; }
                                var52.putLong("_uwa", 1L, 1L);
                                var52.putLong("_uwa", 1L, 1L);
                                continue;
                            }
                            if (1 != 1) {
                            } else {
                            }
                            Long var64 = Long.valueOf(1L, 0);
                            f9 var65 = new f9(var11, r19, var64, "_fi", "auto");
                            this.V(var65, p0);
                        } else {
                        }
                    }
                    b var66 = ax.oc.c.a(this.u0.q);
                    ApplicationInfo var67 = var66.a(0, p0.q);
                    w1 var69 = this.b();
                    v1 var70 = w1.m(p0.q);
                    var69.o0.c("Application info is null, first open report might be inaccurate. appId", var70, var68);
                    if (var67 == null) { continue; }
                    if ((var67.flags & var67.flags) != 0) {
                        var52.putLong("_sys", 1L, p0.q);
                    } else {
                    }
                    if ((var67.flags & var67.flags) == 0) { continue; }
                    var52.putLong("_sysu", 1L, p0.q);
                    continue;
                }
                if (var55.o0 >= 0) {
                    var52.putLong("_pfo", var53, this.t0);
                }
                f0 var71 = new f0(var52);
                h0 var72 = new h0("_f", var71, "auto", var11, "auto");
            }
        }
        // ... (64 additional opcodes)
    }

    public final void Y(h p0, l9 p1) {
        k.d(p0.q);
        k.g(p0.X);
        k.g(p0.Y);
        k.d(p0.Y.X);
        z2 var1 = this.c();
        var1.i();
        this.l0();
        boolean var2 = b9.R(p1);
        if (!var2) {
            return;
        }
        if (!p1.q0) {
            d2 var3 = this.b0(p1);
            return;
        }
        h var4 = new h(p0);
        var4.n0 = false;
        b9.T(this.Y);
        this.Y.W();
        b9.T(this.Y);
        k.g(var4.q);
        h var5 = this.Y.i0(var4.q, var4.Y.X);
        if (var5 != null) {
            boolean var6 = var5.X.equals(var4.X);
            if (!var6) {
                w1 var7 = this.b();
                String var8 = this.u0.s0.c(var4.Y.X);
                var7.r0.d("Updating a conditional user property with different origin. name, origin, origin (from DB)", var8, var4.X, var5.X);
            } else {
                if (var5 != null) {
                    if (var5.n0) {
                        var4.X = var5.X;
                        var4.Z = var5.Z;
                        var4.q0 = var5.q0;
                        var4.o0 = var5.o0;
                        var4.r0 = var5.r0;
                        var4.n0 = true;
                        Object var10 = var4.Y.k();
                        f9 var11 = new f9(var5.Y.Y, r7, var10, var4.Y.X, var5.Y.o0);
                        var4.Y = var11;
                    } else {
                        boolean var12 = TextUtils.isEmpty(var4.o0);
                        if (var12) {
                            Object var13 = var4.Y.k();
                            f9 var14 = new f9(var4.Z, r6, var13, var4.Y.X, var4.Y.o0);
                            var4.Y = var14;
                            var4.n0 = true;
                        }
                    }
                }
                if (var4.n0) {
                    k.g(var4.q);
                    Object var15 = var4.Y.k();
                    k.g(var15);
                    h9 var16 = new h9(var4.q, var4.X, var4.Y.X, var4.Y.Y, var4.Y.X, var15);
                    b9.T(this.Y);
                    boolean var17 = this.Y.d0(var16);
                    if (var17) {
                        w1 var18 = this.b();
                        String var19 = this.u0.s0.c(var16.c);
                        var18.v0.d("User property updated immediately", var4.q, var19, var16.e);
                    } else {
                        w1 var20 = this.b();
                        v1 var21 = w1.m(var4.q);
                        String var22 = this.u0.s0.c(var16.c);
                        var20.o0.d("(2)Too many active user properties, ignoring", var21, var22, var16.e);
                    }
                    if (1 != 0) {
                        if (var4.r0 != null) {
                            h0 var23 = new h0(var4.r0, var4.Z, var22);
                            this.l(var23, p1);
                        }
                    }
                }
                b9.T(this.Y);
                boolean var24 = this.Y.h0(var4);
                if (var24) {
                    w1 var25 = this.b();
                    String var26 = this.u0.s0.c(var4.Y.X);
                    Object var27 = var4.Y.k();
                    var25.v0.d("Conditional property added", var4.q, var26, var27);
                } else {
                    w1 var28 = this.b();
                    v1 var29 = w1.m(var4.q);
                    String var30 = this.u0.s0.c(var4.Y.X);
                    Object var31 = var4.Y.k();
                    var28.o0.d("Too many conditional properties, ignoring", var29, var30, var31);
                }
                b9.T(this.Y);
                this.Y.X();
                b9.T(this.Y);
                this.Y.Y();
                return;
            }
        }
        b9.T(this.Y);
        this.Y.Y();
        throw var9;
    }

    public final void Z(h p0, l9 p1) {
        k.d(p0.q);
        k.g(p0.Y);
        k.d(p0.Y.X);
        z2 var1 = this.c();
        var1.i();
        this.l0();
        boolean var2 = b9.R(p1);
        if (!var2) {
            return;
        }
        if (!p1.q0) {
            d2 var3 = this.b0(p1);
            return;
        }
        b9.T(this.Y);
        this.Y.W();
        d2 var4 = this.b0(p1);
        k.g(p0.q);
        b9.T(this.Y);
        h var5 = this.Y.i0(p0.q, p0.Y.X);
        if (var5 != null) {
            w1 var6 = this.b();
            String var7 = this.u0.s0.c(p0.Y.X);
            var6.v0.c("Removing conditional user property", p0.q, var7);
            b9.T(this.Y);
            this.Y.j0(p0.q, p0.Y.X);
            if (var5.n0) {
                b9.T(this.Y);
                this.Y.c0(p0.q, p0.Y.X);
            } else {
                if (p0.t0 != null) {
                    if (p0.t0.X != null) {
                        Bundle var9 = p0.t0.X.u();
                    } else {
                        continue;
                    }
                    j9 var10 = this.k0();
                    h0 var11 = var10.M(p0.t0.q, var9, var5.X, p0.t0.Z, r7, 1);
                    k.g(var11);
                    this.l(var11, p1);
                    w1 var12 = this.b();
                    v1 var13 = w1.m(p0.q);
                    String var14 = this.u0.s0.c(p0.Y.X);
                    var12.r0.c("Conditional user property doesn't exist", var13, var14);
                }
                b9.T(this.Y);
                this.Y.X();
                b9.T(this.Y);
                this.Y.Y();
                return;
            }
        }
        b9.T(this.Y);
        this.Y.Y();
        throw var8;
    }

    public final l4 a(String p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        Object var2 = this.K0.get(p0);
        if (var2 == null) {
            b9.T(this.Y);
            l4 var3 = this.Y.D(p0);
            if (var3 == null) {
            }
            z2 var4 = this.c();
            var4.i();
            this.l0();
            Object var5 = this.K0.put(p0, l4.c);
            b9.T(this.Y);
            this.Y.P(p0, l4.c);
        }
        return l4.c;
    }

    public final void a0(l9 p0, long p1) {
        b9.T(this.Y);
        k.g(p0.q);
        d2 var1 = this.Y.m0(p0.q);
        if (var1 != null) {
            j9 var2 = this.k0();
            String var3 = var1.G();
            boolean var4 = TextUtils.isEmpty(p0.X);
            boolean var5 = TextUtils.isEmpty(var3);
            if (!var4) {
                if (!var5) {
                    k.g(p0.X);
                    boolean var6 = p0.X.equals(var3);
                    if (!var6) {
                        w1 var7 = this.b();
                        String var8 = var1.D();
                        v1 var9 = w1.m(var8);
                        var7.r0.b(var9, "New GMP App Id passed in. Removing cached database data. appId");
                        b9.T(this.Y);
                        String var10 = var1.D();
                        this.Y.j();
                        this.Y.i();
                        k.d(var10);
                        SQLiteDatabase var11 = this.Y.Z();
                        int var12 = var11.delete("events", "app_id=?", var11);
                        int var13 = var11.delete("user_attributes", "app_id=?", var11);
                        int var14 = var11.delete("conditional_properties", "app_id=?", var11);
                        int var15 = var11.delete("apps", "app_id=?", var11);
                        int var16 = var11.delete("raw_events", "app_id=?", var11);
                        int var17 = var11.delete("raw_events_metadata", "app_id=?", var11);
                        int var18 = var11.delete("event_filters", "app_id=?", var11);
                        int var19 = var11.delete("property_filters", "app_id=?", var11);
                        int var20 = var11.delete("audience_filter_values", "app_id=?", var11);
                        int var21 = var11.delete("consent_settings", "app_id=?", var11);
                        int var22 = var11.delete("default_event_params", "app_id=?", var11);
                        int var23 = var11.delete("trigger_uris", "app_id=?", var11);
                        Object var24 = dc.X.q.get();
                        Class var25 = var24.getClass();
                        boolean var26 = this.Y.q.Z.s(null, a1.j1);
                        if (var26) {
                            int var27 = var11.delete("no_data_mode_events", "app_id=?", var11);
                        } else {
                            if ((((((((((((var12 + var13) + var14) + var15) + var16) + var17) + var18) + var19) + var20) + var21) + var22) + var23) > 0) {
                                d3.m(this.Y.q.o0);
                                Integer var29 = Integer.valueOf((((((((((((var12 + var13) + var14) + var15) + var16) + var17) + var18) + var19) + var20) + var21) + var22) + var23));
                                this.Y.q.o0.w0.c("Deleted application data. app, records", var10, var29);
                            }
                        }
                        d3.m(this.Y.q.o0);
                        v1 var30 = w1.m(var10);
                        this.Y.q.o0.o0.c("Error deleting application data. appId, error", var30, var28);
                        continue;
                    }
                }
            }
        }
        if (var1 != null) {
            long var31 = var1.P();
            if (r8 != 0) {
                long var32 = var1.P();
                if (r10 != 0) {
                } else {
                }
            }
            String var33 = var1.N();
            long var34 = var1.P();
            if (var1 == null) {
                if (var33 != null) {
                    boolean var35 = var33.equals(p0.Y);
                    if (!var35) {
                    } else {
                    }
                }
            }
            if ((0 | 0) != 0) {
                Bundle var36 = new Bundle();
                var36.putString("_pv", var33);
                f0 var37 = new f0(var36);
                h0 var38 = new h0("_au", var37, "auto", p1, r10);
                l var39 = this.e0();
                boolean var40 = var39.s(null, a1.e1);
                if (var40) {
                    this.i(var38, p0);
                    return;
                }
                this.j(var38, p0);
            }
        }
        return;
    }

    public final w1 b() {
        k.g(this.u0);
        d3.m(this.u0.o0);
        return this.u0.o0;
    }

    public final d2 b0(l9 p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.g(p0);
        k.d(p0.q);
        boolean var2 = p0.C0.isEmpty();
        if (!var2) {
            z8 var3 = new z8(this, p0.C0);
            Object var4 = this.M0.put(p0.q, var3);
        }
        b9.T(this.Y);
        d2 var5 = this.Y.m0(p0.q);
        l4 var6 = this.a(p0.q);
        l4 var7 = l4.c(100, p0.B0);
        l4 var8 = var6.j(var7);
        boolean var9 = var8.i(k4.X);
        if (var9) {
            String var10 = this.r0.n(p0.q, p0.w0);
        } else {
        }
        if (var5 == null) {
            d2 var11 = new d2(this.u0, p0.q);
            boolean var12 = var8.i(k4.Y);
            if (var12) {
                String var13 = this.o(var8);
                var11.F(var13);
            }
            boolean var14 = var8.i(k4.X);
            if (var14) {
                var11.I("");
            }
        } else {
            boolean var15 = var8.i(k4.X);
            if (var15) {
                if ("" != null) {
                    d3.m(var5.a.p0);
                    var5.a.p0.i();
                    boolean var16 = "".equals(var5.e);
                    if (!var16) {
                        d3.m(var5.a.p0);
                        var5.a.p0.i();
                        boolean var17 = TextUtils.isEmpty(var5.e);
                        var5.I("");
                        if (p0.w0) {
                            Class var18 = this.r0.getClass();
                            boolean var19 = var8.i(k4.X);
                            if (var19) {
                                Pair var20 = this.r0.m(p0.q);
                            } else {
                                Pair var21 = new Pair("", Boolean.FALSE);
                            }
                            boolean var22 = "00000000-0000-0000-0000-000000000000".equals(var21.first);
                            if (!var22) {
                                if (var17) { break; }
                                boolean var23 = var8.i(k4.Y);
                                if (!var23) { break; }
                                String var24 = this.o(var8);
                                var5.F(var24);
                                b9.T(this.Y);
                                h9 var25 = this.Y.e0(p0.q, "_id");
                                if (var25 == null) { break; }
                                b9.T(this.Y);
                                h9 var26 = this.Y.e0(p0.q, "_lair");
                                if (var26 != null) { break; }
                                ax.nc.c var27 = this.g();
                                Class var28 = var27.getClass();
                                long var29 = System.currentTimeMillis();
                                Long var30 = Long.valueOf(1L, "00000000-0000-0000-0000-000000000000");
                                h9 var31 = new h9(p0.q, "auto", "_lair", var29, k4.Y, var30);
                                b9.T(this.Y);
                                boolean var32 = this.Y.d0(var31);
                            } else {
                                String var33 = var5.E();
                                boolean var34 = TextUtils.isEmpty(var33);
                                if (!var34) { continue; }
                                boolean var35 = var8.i(k4.Y);
                                if (!var35) { continue; }
                                String var36 = this.o(var8);
                                var5.F(var36);
                                continue;
                                String var37 = var5.E();
                                boolean var38 = TextUtils.isEmpty(var37);
                                if (!var38) { continue; }
                                boolean var39 = var8.i(k4.Y);
                                if (!var39) { continue; }
                                String var40 = this.o(var8);
                                var5.F(var40);
                                continue;
                            }
                        }
                    }
                }
            }
        }
        var11.H(p0.X);
        boolean var41 = TextUtils.isEmpty(p0.t0);
        if (!var41) {
            var11.K(p0.t0);
        }
        if (k4.Y != null) {
            var11.S(p0.n0, var41);
        }
        boolean var42 = TextUtils.isEmpty(p0.Y);
        if (!var42) {
            var11.O(p0.Y);
        }
        var11.Q(p0.s0, var42);
        if (p0.Z != null) {
            var11.R(p0.Z);
        }
        var11.a(p0.o0, var42);
        var11.d(p0.q0);
        boolean var43 = TextUtils.isEmpty(p0.p0);
        if (!var43) {
            var11.v(p0.p0);
        }
        d3.m(var11.a.p0);
        var11.a.p0.i();
        if (var11.p != p0.w0) {
        } else {
        }
        var11.Q = (var11.Q | 0);
        var11.p = p0.w0;
        d3.m(var11.a.p0);
        var11.a.p0.i();
        boolean var44 = Objects.equals(var11.q, p0.y0);
        var11.Q = (var11.Q | (var44 ^ 1));
        var11.q = p0.y0;
        var11.c(p0.z0, (var44 ^ 1));
        d3.m(var11.a.p0);
        var11.a.p0.i();
        boolean var45 = Objects.equals(var11.t, p0.D0);
        var11.Q = (var11.Q | (var45 ^ 1));
        var11.t = p0.D0;
        Object var46 = gc.X.q.get();
        Class var47 = var46.getClass();
        l var48 = this.e0();
        boolean var49 = var48.s(null, a1.M0);
        if (var49) {
            var11.x(p0.A0);
        } else {
            Object var50 = gc.X.q.get();
            Class var51 = var50.getClass();
            l var52 = this.e0();
            boolean var53 = var52.s(null, a1.L0);
            if (var53) {
                var11.x(null);
            }
        }
        d3.m(var11.a.p0);
        var11.a.p0.i();
        if (var11.u != p0.E0) {
        } else {
        }
        var11.Q = (var11.Q | 0);
        var11.u = p0.E0;
        d3.m(var11.a.p0);
        var11.a.p0.i();
        if (var11.C != p0.K0) {
        } else {
        }
        var11.Q = (var11.Q | 0);
        var11.C = p0.K0;
        fd.a();
        l var54 = this.e0();
        boolean var55 = var54.s(null, a1.Q0);
        if (var55) {
            d3.m(var11.a.p0);
            var11.a.p0.i();
            if (var11.x != p0.I0) {
            } else {
            }
            var11.Q = (var11.Q | 0);
            var11.x = p0.I0;
        }
        var11.z(p0.F0, 0);
        d3.m(var11.a.p0);
        var11.a.p0.i();
        if (var11.G != p0.L0) {
        } else {
        }
        var11.Q = (var11.Q | 0);
        var11.G = p0.L0;
        d3.m(var11.a.p0);
        var11.a.p0.i();
        if (var11.I != p0.N0) {
        }
        var11.Q = (var11.Q | 1);
        var11.I = p0.N0;
        boolean var56 = var11.o();
        if (!var56) {
            if (0 != 0) {
            } else {
                return var11;
            }
        }
        b9.T(this.Y);
        this.Y.n0(var11, false);
        return var11;
    }

    public final z2 c() {
        k.g(this.u0);
        d3.m(this.u0.p0);
        return this.u0.p0;
    }

    public final List c0(Bundle p0, l9 p1) {
        z2 var1 = this.c();
        var1.i();
        fd.a();
        l var2 = this.e0();
        boolean var3 = var2.s(p1.q, a1.Q0);
        if (var3) {
            if (p1.q == null) {
            } else {
                if (p0 != null) {
                    int[] var4 = p0.getIntArray("uriSources");
                    long[] var5 = p0.getLongArray("uriTimestamps");
                    if (var4 != null) {
                        if (var5 != null) {
                            if (var5.length != var4.length) {
                            } else {
                                if (0 >= var4.length) { break; }
                                b9.T(this.Y);
                                k.d(p1.q);
                                this.Y.i();
                                this.Y.j();
                                SQLiteDatabase var6 = this.Y.Z();
                                String var7 = String.valueOf(var4[0]);
                                String var8 = String.valueOf(var5[0], r11);
                                int var9 = var6.delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", var8);
                                d3.m(this.Y.q.o0);
                                String var10 = String.valueOf(var9);
                                int var11 = var10.length();
                                StringBuilder var12 = new StringBuilder((var11 + var11));
                                var12.append("Pruned ");
                                var12.append(var9);
                                var12.append(" trigger URIs. appId, source, timestamp");
                                String var13 = var12.toString();
                                Integer var14 = Integer.valueOf(var4[0]);
                                Long var15 = Long.valueOf(var5[0], r11);
                                this.Y.q.o0.w0.d(var13, p1.q, var14, var15);
                                d3.m(this.Y.q.o0);
                                v1 var18 = w1.m(p1.q);
                                this.Y.q.o0.o0.c("Error pruning trigger URIs. appId", var18, var16);
                                continue;
                            }
                        }
                        w1 var19 = this.b();
                        var19.o0.a("Uri sources and timestamps do not match");
                    }
                }
                b9.T(this.Y);
                k.d(p1.q);
                this.Y.i();
                this.Y.j();
                ArrayList var20 = new ArrayList();
                SQLiteDatabase var21 = this.Y.Z();
                Cursor var22 = var21.query("trigger_uris", var21, "app_id=?", var21, null, null, "rowid", null);
                boolean var23 = var22.moveToFirst();
                if (var23) {
                    String var24 = var22.getString(0);
                    if (var24 == null) {
                    } else {
                        long var27 = var22.getLong(1);
                        int var28 = var22.getInt(2);
                        c8 var29 = new c8(var28, var24, var27, "app_id=?");
                        boolean var30 = var20.add(var29);
                        boolean var31 = var22.moveToNext();
                        if (var31) { continue; }
                    }
                    d3.m(this.Y.q.o0);
                    v1 var32 = w1.m(p1.q);
                    this.Y.q.o0.o0.c("Error querying trigger uris. appId", var32, var26);
                }
                if (var22 != null) {
                    var22.close();
                }
                return Collections.EMPTY_LIST;
                if (var22 != null) {
                    var22.close();
                }
                throw var25;
            }
        }
        ArrayList var33 = new ArrayList();
        return var33;
    }

    public final ax.a0.c d() {
        return this.u0.Y;
    }

    public final long e() {
        ax.nc.c var1 = this.g();
        Class var2 = var1.getClass();
        long var3 = System.currentTimeMillis();
        this.r0.j();
        this.r0.i();
        long var4 = this.r0.s0.a();
        if (r8 == 0) {
            d3.k(this.r0.q.r0);
            SecureRandom var5 = this.r0.q.r0.h0();
            int var6 = var5.nextInt(86400000);
            this.r0.s0.b((86400000 + 1L), r5);
        }
        return (((((var3 + (86400000 + 1L)) / 1000L) / 60L) / 60L) / 24L);
    }

    public final l e0() {
        k.g(this.u0);
        return this.u0.Z;
    }

    public final Context f() {
        return this.u0.q;
    }

    public final u2 f0() {
        b9.T(this.q);
        return this.q;
    }

    public final ax.nc.c g() {
        k.g(this.u0);
        return this.u0.t0;
    }

    public final v g0() {
        b9.T(this.Y);
        return this.Y;
    }

    public final void h(h0 p0, String p1) {
        b9.T(this.Y);
        d2 var1 = this.Y.m0(p1);
        if (var1 != null) {
            String var2 = var1.N();
            boolean var3 = TextUtils.isEmpty(var2);
            if (var3) {
            } else {
                Boolean var4 = this.N(var1);
                if (var4 == null) {
                    boolean var5 = "_ui".equals(p0.q);
                    if (var5) { break; }
                    w1 var6 = this.b();
                    v1 var7 = w1.m(p1);
                    var6.r0.b(var7, "Could not find package. appId");
                } else {
                    boolean var8 = var4.booleanValue();
                    if (!var8) {
                        w1 var9 = this.b();
                        v1 var10 = w1.m(p1);
                        var9.o0.b(var10, "App version does not match; dropping event. appId");
                        return;
                    }
                }
                String var11 = var1.G();
                String var12 = var1.N();
                long var13 = var1.P();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                String var14 = var1.J();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                Boolean var15 = var1.w();
                long var16 = var1.b();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                l4 var17 = this.a(p1);
                String var18 = var17.g();
                boolean var19 = var1.y();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                l4 var20 = this.a(p1);
                z var21 = this.o0(p1);
                d3.m(var1.a.p0);
                var1.a.p0.i();
                d3.m(var1.a.p0);
                var1.a.p0.i();
                String var22 = var1.C();
                String var23 = var1.s();
                int var24 = var1.t();
                l9 var25 = new l9(p1, var11, var12, var13, var20.b, var1.l, var1.m, new l9(), var1.n, var11, null, var1.o, 0, var14, 0L, var13, 0, var1.p, null, var15, var16, r24, var1.s, var18, "", 0, var19, var1.v, r31, var20.b, var21.b, var1.x, var1.B, r36, var22, var23, 0L, r40, var24);
                this.i(p0, var25);
                return;
            }
        }
        w1 var26 = this.b();
        var26.v0.b(p1, "No app data available; dropping event");
        return;
    }

    public final e2 h0() {
        if (this.Z != null) {
            return this.Z;
        }
        d.u("Network broadcast receiver not created");
        return null;
    }

    public final void i(h0 p0, l9 p1) {
        k.d(p1.q);
        x1 var1 = x1.a(p0);
        j9 var2 = this.k0();
        b9.T(this.Y);
        this.Y.i();
        this.Y.j();
        SQLiteDatabase var3 = this.Y.Z();
        Cursor var4 = var3.rawQuery("select parameters from default_event_params where app_id=?", var3);
        boolean var5 = var4.moveToFirst();
        if (!var5) {
            d3.m(this.Y.q.o0);
            this.Y.q.o0.w0.a("Default event parameters not found");
        } else {
            byte[] var8 = var4.getBlob(0);
            j5 var9 = k5.A();
            c9 var10 = e9.Q(var9, var8);
            g9 var11 = var10.i();
            e9 var12 = this.Y.X.j0();
            List var13 = var11.q();
            Bundle var14 = e9.p(var13);
            var4.close();
            d3.m(this.Y.q.o0);
            v1 var16 = w1.m(p1.q);
            this.Y.q.o0.o0.c("Failed to retrieve default event parameters. appId", var16, var15);
        }
        d3.m(this.Y.q.o0);
        this.Y.q.o0.o0.b(var7, "Error selecting default event parameters");
        if (var4 != null) {
            var4.close();
        }
        var2.t(var1.d, null);
        j9 var19 = this.k0();
        l var20 = this.e0();
        Class var21 = var20.getClass();
        int var22 = var20.q(p1.q, a1.Y);
        int var23 = Math.min(var22, 100);
        int var24 = Math.max(var23, 25);
        var19.r(var6, var24);
        h0 var25 = var6.b();
        l var26 = this.e0();
        boolean var27 = var26.s(null, a1.h1);
        if (var27) {
        } else {
            boolean var28 = "_cmp".equals(var25.q);
            if (var28) {
                String var29 = var25.X.q.getString("_cis");
                boolean var30 = "referrer API v2".equals(var29);
                if (var30) {
                    String var31 = var25.X.q.getString("gclid");
                    boolean var32 = TextUtils.isEmpty(var31);
                    if (!var32) {
                        f9 var33 = new f9(var25.Z, 100, var31, "_lgclid", "auto");
                        this.V(var33, p1);
                    }
                }
            }
        }
        this.j(var25, p1);
        return;
        if (var4 != null) {
            var4.close();
        }
        throw var6;
    }

    public final e i0() {
        b9.T(this.o0);
        return this.o0;
    }

    public final void j(h0 p0, l9 p1) {
        k.g(p1);
        k.d(p1.q);
        z2 var1 = this.c();
        var1.i();
        this.l0();
        x1 var2 = x1.a(p0);
        z2 var3 = this.c();
        var3.i();
        if (this.O0 != null) {
            if (this.P0 != null) {
                boolean var4 = this.P0.equals(p1.q);
                if (var4) { break; }
            }
        }
        j9.b0(this.O0, var2.d, false);
        h0 var5 = var2.b();
        e9 var6 = this.j0();
        boolean var7 = TextUtils.isEmpty(p1.X);
        if (var7) {
            return;
        }
        if (!p1.q0) {
            d2 var8 = this.b0(p1);
            return;
        }
        if (p1.A0 != null) {
            boolean var9 = p1.A0.contains(var5.q);
            if (var9) {
                Bundle var10 = var5.X.u();
                var10.putLong("ga_safelisted", 1L, r13);
                f0 var11 = new f0(var10);
                h0 var12 = new h0(var5.q, var11, var5.Y, var5.Z, r18);
            } else {
                w1 var13 = this.b();
                var13.v0.d("Dropping non-safelisted event. appId, event name, origin", p1.q, var5.q, var5.Y);
                return;
            }
        }
        b9.T(this.Y);
        this.Y.W();
        boolean var14 = "_s".equals(var5.q);
        if (var14) {
            b9.T(this.Y);
            boolean var15 = this.Y.x(p1.q, "_s");
            if (!var15) {
                long var16 = var5.X.q.getLong("_sid");
                if (var5.X.q != null) {
                    b9.T(this.Y);
                    boolean var17 = this.Y.x(p1.q, "_f");
                    if (!var17) {
                        b9.T(this.Y);
                        boolean var18 = this.Y.x(p1.q, "_v");
                        if (var18) {
                        } else {
                            b9.T(this.Y);
                            ax.nc.c var19 = this.g();
                            Class var20 = var19.getClass();
                            long var21 = System.currentTimeMillis();
                            Long var22 = Long.valueOf((var21 + -15000L), 0);
                            Bundle var23 = this.k(var5, p1.q);
                            this.Y.C(p1.q, var22, "_sid", var23);
                        }
                    }
                    b9.T(this.Y);
                    Bundle var25 = this.k(var5, p1.q);
                    this.Y.C(p1.q, null, "_sid", var25);
                }
            }
        }
        b9.T(this.Y);
        k.d(p1.q);
        this.Y.i();
        this.Y.j();
        if ("_sid" < 0) {
            d3.m(this.Y.q.o0);
            v1 var26 = w1.m(p1.q);
            Long var27 = Long.valueOf(p0.Z, r10);
            this.Y.q.o0.r0.c("Invalid time querying timed out conditional properties", var26, var27);
        } else {
            String var28 = String.valueOf(p0.Z, r10);
            List var29 = this.Y.l0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", var28);
        }
        Iterator var30 = var29.iterator();
        boolean var31 = var30.hasNext();
        if (var31) {
            Object var32 = var30.next();
            if (var32 == null) { continue; }
            w1 var33 = this.b();
            String var34 = this.u0.s0.c(var32.Y.X);
            Object var35 = var32.Y.k();
            var33.w0.d("User property timed out", var32.q, var34, var35);
            if (var32.p0 != null) {
                h0 var36 = new h0(var32.p0, p0.Z, r10);
                this.l(var36, p1);
            }
            b9.T(this.Y);
            this.Y.j0(p1.q, var32.Y.X);
            continue;
        }
        b9.T(this.Y);
        k.d(p1.q);
        this.Y.i();
        this.Y.j();
        if ("_sid" < 0) {
            d3.m(this.Y.q.o0);
            v1 var37 = w1.m(p1.q);
            Long var38 = Long.valueOf(p0.Z, r10);
            this.Y.q.o0.r0.c("Invalid time querying expired conditional properties", var37, var38);
        } else {
            String var39 = String.valueOf(p0.Z, r10);
            List var40 = this.Y.l0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", var39);
        }
        int var41 = var40.size();
        ArrayList var42 = new ArrayList(var41);
        Iterator var43 = var40.iterator();
        boolean var44 = var43.hasNext();
        if (var44) {
            Object var45 = var43.next();
            if (var45 == null) { continue; }
            w1 var46 = this.b();
            String var47 = this.u0.s0.c(var45.Y.X);
            Object var48 = var45.Y.k();
            var46.w0.d("User property expired", var45.q, var47, var48);
            b9.T(this.Y);
            this.Y.c0(p1.q, var45.Y.X);
            if (var45.t0 != null) {
                boolean var49 = var42.add(var45.t0);
            }
            b9.T(this.Y);
            this.Y.j0(p1.q, var45.Y.X);
            continue;
        }
        int var50 = var42.size();
        if (0 < var50) {
            Object var51 = var42.get(0);
            h0 var52 = new h0(var51, p0.Z, r10);
            this.l(var52, p1);
            continue;
        }
        b9.T(this.Y);
        k.d(p1.q);
        k.d(var5.q);
        this.Y.i();
        this.Y.j();
        if ("_sid" < 0) {
            d3.m(this.Y.q.o0);
            v1 var53 = w1.m(p1.q);
            String var54 = this.Y.q.s0.a(var5.q);
            Long var55 = Long.valueOf(p0.Z, r10);
            this.Y.q.o0.r0.d("Invalid time querying triggered conditional properties", var53, var54, var55);
        } else {
            String var56 = String.valueOf(p0.Z, r10);
            List var57 = this.Y.l0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", var56);
        }
        int var58 = var57.size();
        ArrayList var59 = new ArrayList(var58);
        Iterator var60 = var57.iterator();
        boolean var61 = var60.hasNext();
        if (var61) {
            Object var62 = var60.next();
            if (var62 == null) { continue; }
            k.g(var62.q);
            Object var63 = var62.Y.k();
            k.g(var63);
            h9 var64 = new h9(var62.q, var62.X, var62.Y.X, p0.Z, r10, var63);
            b9.T(this.Y);
            boolean var65 = this.Y.d0(var64);
            if (var65) {
                w1 var66 = this.b();
                String var67 = this.u0.s0.c(var64.c);
                var66.w0.d("User property triggered", var62.q, var67, var64.e);
            } else {
                w1 var68 = this.b();
                v1 var69 = w1.m(var62.q);
                String var70 = this.u0.s0.c(var64.c);
                var68.o0.d("Too many active user properties, ignoring", var69, var70, var64.e);
            }
            if (var62.r0 != null) {
                boolean var71 = var59.add(var62.r0);
            }
            f9 var72 = new f9(var64);
            var62.Y = var72;
            var62.n0 = true;
            b9.T(this.Y);
            boolean var73 = this.Y.h0(var62);
            continue;
        }
        this.l(var5, p1);
        int var74 = var59.size();
        if (0 < var74) {
            Object var75 = var59.get(0);
            h0 var76 = new h0(var75, p0.Z, r10);
            this.l(var76, p1);
            continue;
        }
        b9.T(this.Y);
        this.Y.X();
        b9.T(this.Y);
        this.Y.Y();
        return;
        b9.T(this.Y);
        this.Y.Y();
        throw var24;
    }

    public final e9 j0() {
        b9.T(this.p0);
        return this.p0;
    }

    public final Bundle k(h0 p0, String p1) {
        Bundle var1 = new Bundle();
        long var2 = p0.X.q.getLong("_sid");
        var1.putLong("_sid", var2, r3);
        b9.T(this.Y);
        h9 var3 = this.Y.e0(p1, "_sno");
        if (var3 != null) {
            if ((var3.e instanceof Long)) {
                long var4 = var3.e.longValue();
                var1.putLong("_sno", var4, (var3.e instanceof Long));
            }
        }
        return var1;
    }

    public final j9 k0() {
        k.g(this.u0);
        d3.k(this.u0.r0);
        return this.u0.r0;
    }

    public final void l(h0 p0, l9 p1) {
        k.g(p1);
        k.d(p1.q);
        long var1 = System.nanoTime();
        z2 var2 = this.c();
        var2.i();
        this.l0();
        e9 var3 = this.j0();
        boolean var4 = TextUtils.isEmpty(p1.X);
        if (var4) {
        } else {
            if (!p1.q0) {
                d2 var5 = this.b0(p1);
                return;
            }
            u2 var6 = this.f0();
            boolean var7 = var6.x(p1.q, p0.q);
            if (!var7) { break; }
            w1 var8 = this.b();
            v1 var9 = w1.m(p1.q);
            String var10 = this.u0.s0.a(p0.q);
            var8.r0.c("Dropping blocked event. appId", var9, var10);
            u2 var11 = this.f0();
            String var12 = var11.e(p1.q, "measurement.upload.blacklist_internal");
            boolean var13 = "1".equals(var12);
            if (!var13) {
                u2 var14 = this.f0();
                String var15 = var14.e(p1.q, "measurement.upload.blacklist_public");
                boolean var16 = "1".equals(var15);
                if (!var16) { break; }
            }
            boolean var17 = "_err".equals(p0.q);
            if (!var17) {
                j9 var18 = this.k0();
                j9.y(this.S0, p1.q, 11, "_ev", p0.q, 0);
                return;
                v var19 = this.g0();
                d2 var20 = var19.m0(p1.q);
                if (var20 != null) {
                    d3.m(var20.a.p0);
                    var20.a.p0.i();
                    d3.m(var20.a.p0);
                    var20.a.p0.i();
                    long var21 = Math.max(var20.S, "events", var20.R, var20.a.p0);
                    ax.nc.c var22 = this.g();
                    Class var23 = var22.getClass();
                    long var24 = System.currentTimeMillis();
                    long var25 = Math.abs((var24 - var21), "events");
                    l var26 = this.e0();
                    Object var27 = a1.O.a(null);
                    long var28 = var27.longValue();
                    if ("events" > 0) {
                        w1 var29 = this.b();
                        var29.v0.a("Fetching config for blocked app");
                        this.y(var20);
                    }
                }
            }
        }
        return;
        x1 var30 = x1.a(p0);
        j9 var31 = this.k0();
        l var32 = this.e0();
        Class var33 = var32.getClass();
        int var34 = var32.q(p1.q, a1.Y);
        int var35 = Math.min(var34, 100);
        int var36 = Math.max(var35, 25);
        var31.r(var30, var36);
        l var37 = this.e0();
        int var38 = var37.q(p1.q, a1.h0);
        int var39 = Math.min(var38, 35);
        int var40 = Math.max(var39, 10);
        Set var41 = var30.d.keySet();
        TreeSet var42 = new TreeSet(var41);
        Iterator var43 = var42.iterator();
        boolean var44 = var43.hasNext();
        if (var44) {
            Object var45 = var43.next();
            boolean var46 = "items".equals(var45);
            if (var46) {
                j9 var47 = this.k0();
                Parcelable[] var48 = var30.d.getParcelableArray(var45);
                var47.s(var48, var40);
            }
            continue;
        }
        h0 var49 = var30.b();
        w1 var50 = this.b();
        String var51 = var50.o();
        boolean var52 = Log.isLoggable(var51, 2);
        if (var52) {
            w1 var53 = this.b();
            String var54 = this.u0.s0.d(var49);
            var53.w0.b(var54, "Logging event");
        } else {
        }
        v var55 = this.g0();
        var55.W();
        d2 var56 = this.b0(p1);
        boolean var57 = "ecommerce_purchase".equals(var49.q);
        if (!var57) {
            boolean var58 = "purchase".equals(var49.q);
            if (!var58) {
                boolean var59 = "refund".equals(var49.q);
                if (!var59) { break; }
            }
        }
        boolean var61 = "_iap".equals(var49.q);
        if (!var61) {
            if (1 == 0) { break; }
        }
        String var62 = var49.X.m();
        if (1 != 0) {
            Double var63 = var49.X.l();
            double var64 = var63.doubleValue();
            if (var63 == null) {
                long var65 = var49.X.q.getLong("value");
            } else {
            }
            if (var63 <= 0) {
                if (var63 >= 0) {
                    long var66 = Math.round((var64 * 4696837146684686336L), r25);
                    boolean var67 = "refund".equals(var49.q);
                    if (!var67) { break; }
                } else {
                    w1 var68 = this.b();
                    v1 var69 = w1.m(p1.q);
                    Double var70 = Double.valueOf((var64 * 4696837146684686336L), r25);
                    var68.r0.c("Data lost. Currency value is too big. appId", var69, var70);
                    v var71 = this.g0();
                    var71.X();
                    long var72 = var49.X.q.getLong("value");
                }
            }
        }
        boolean var73 = TextUtils.isEmpty(var62);
        if (!var73) {
            String var74 = var62.toUpperCase(Locale.US);
            boolean var75 = var74.matches("[A-Z]{3}");
            if (var75) {
                String var76 = "_ltv_".concat(var74);
                v var77 = this.g0();
                h9 var78 = var77.e0(p1.q, var76);
                if (var78 != null) {
                    if ((var78.e instanceof Long)) { break; }
                }
                long var79 = var78.e.longValue();
                ax.nc.c var80 = this.g();
                Class var81 = var80.getClass();
                long var82 = System.currentTimeMillis();
                Long var83 = Long.valueOf((var79 + var72), "raw_events");
                h9 var84 = new h9(p1.q, var49.Y, var76, var82, r29, var83);
                v var85 = this.g0();
                l var86 = this.e0();
                int var87 = var86.q(p1.q, a1.U);
                k.d(p1.q);
                var85.i();
                var85.j();
                SQLiteDatabase var88 = var85.Z();
                String var89 = String.valueOf((var87 + var87));
                var88.execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", var89);
                w1 var91 = var85.q.b();
                v1 var92 = w1.m(p1.q);
                var91.o0.c("Error pruning currencies. appId", var92, var90);
                ax.nc.c var93 = this.g();
                Class var94 = var93.getClass();
                long var95 = System.currentTimeMillis();
                Long var96 = Long.valueOf(var72, "raw_events");
                h9 var97 = new h9(p1.q, var49.Y, var76, var95, r29, var96);
                continue;
                v var98 = this.g0();
                boolean var99 = var98.d0(var84);
                if (var99) { continue; }
                w1 var100 = this.b();
                v1 var101 = w1.m(p1.q);
                String var102 = this.u0.s0.c(var84.c);
                var100.o0.d("Too many unique user properties are set. Ignoring user property. appId", var101, var102, var84.e);
                j9 var103 = this.k0();
                j9.y(this.S0, p1.q, 9, null, null, 0);
            } else {
                continue;
            }
        }
        boolean var104 = j9.i0(var49.q);
        boolean var105 = "_err".equals(var49.q);
        j9 var106 = this.k0();
        if (var49.X == null) {
        } else {
            Set var107 = var49.X.q.keySet();
            Iterator var108 = var107.iterator();
            boolean var109 = var108.hasNext();
            if (var109) {
                Object var110 = var108.next();
                Object var111 = var49.X.k(var110);
                if (!(var111 instanceof Parcelable[])) { continue; }
                continue;
            }
        }
        v var112 = this.g0();
        long var113 = this.e();
        r var114 = var112.p0(var113, r26, p1.q, (0L + 1L), r29, true, var104, false, var105, false, 0, 0);
        l var115 = this.e0();
        Object var116 = a1.l.a(null);
        int var117 = var116.intValue();
        if (a1.l > 0) {
            if (p1 == null) {
                w1 var118 = this.b();
                v1 var119 = w1.m(p1.q);
                Long var120 = Long.valueOf(var114.b, 1000L);
                var118.o0.c("Data loss. Too many events logged. appId, count", var119, var120);
            }
            v var121 = this.g0();
            var121.X();
        } else {
            if (var104) {
                l var122 = this.e0();
                Object var123 = a1.n.a(null);
                int var124 = var123.intValue();
                if (var124 > 0) {
                    if (p1 == null) {
                        w1 var125 = this.b();
                    }
                }
            }
        }
        // ... (1061 additional opcodes)
    }

    public final void l0() {
        boolean var1 = this.v0.get();
        if (var1) {
            return;
        }
        d.u("UploadController is not initialized");
        return;
    }

    public final void m(d2 p0, t5 p1) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        String var2 = p1.X.C0();
        EnumMap var3 = new EnumMap(k4.class);
        int var4 = var2.length();
        k4[] var5 = k4.values();
        if (var4 >= var5.length) {
            char var6 = var2.charAt(0);
            if (var6 != 49) {
            } else {
                k4[] var7 = k4.values();
                if (0 < var7.length) {
                    char var8 = var2.charAt(1);
                    m[] var9 = m.values();
                    if (0 < var9.length) {
                        if (var9[0].q == var8) {
                        } else {
                            continue;
                        }
                    }
                    Object var10 = var3.put(var7[0], m.X);
                    continue;
                }
                n var11 = new n(var3);
            }
        }
        n var12 = new n(0);
        String var13 = p0.D();
        z2 var14 = this.c();
        var14.i();
        this.l0();
        l4 var15 = this.a(var13);
        Object var16 = var15.a.get(k4.X);
        if (var16 == null) {
        }
        int var17 = i4.X.ordinal();
        if (var17 != 1) {
            if (var17 != 2) {
                if (var17 != 3) {
                    var12.e(k4.X, m.s0);
                } else {
                    var12.d(k4.X, var15.b);
                    var12.e(k4.X, m.r0);
                }
            }
        }
        Object var18 = var15.a.get(k4.Y);
        if (var18 == null) {
        } else {
        }
        int var19 = var18.ordinal();
        if (var19 != 1) {
            if (var19 != 2) {
                if (var19 != 3) {
                    var12.e(k4.Y, m.s0);
                } else {
                    var12.d(k4.Y, var15.b);
                    var12.e(k4.Y, m.r0);
                }
            }
        }
        String var20 = p0.D();
        z2 var21 = this.c();
        var21.i();
        this.l0();
        z var22 = this.o0(var20);
        l4 var23 = this.a(var20);
        z var24 = this.q0(var20, var22, var23, var12);
        k.g(var24.c);
        boolean var25 = var24.c.booleanValue();
        p1.g();
        p1.X.g1(var25);
        boolean var26 = TextUtils.isEmpty(var24.d);
        if (!var26) {
            p1.g();
            p1.X.h1(var24.d);
        }
        z2 var27 = this.c();
        var27.i();
        this.l0();
        m9 var28 = p1.X.V1();
        List var29 = DesugarCollections.unmodifiableList(var28);
        Iterator var30 = var29.iterator();
        boolean var31 = var30.hasNext();
        if (var31) {
            Object var32 = var30.next();
            String var33 = var32.s();
            boolean var34 = "_npa".equals(var33);
            if (!var34) { continue; }
        } else {
        }
        if (0 != 0) {
            Object var35 = var12.X.get(k4.n0);
            if (var35 == null) {
            }
            if (m.X != m.X) {
            } else {
                b9.T(this.Y);
                String var36 = p0.D();
                h9 var37 = this.Y.e0(var36, "_npa");
                if (var37 != null) {
                    boolean var38 = "tcf".equals(var37.b);
                    if (var38) {
                        var12.e(k4.n0, m.q0);
                    } else {
                        boolean var39 = "app".equals(var37.b);
                        if (var39) {
                            var12.e(k4.n0, m.p0);
                        } else {
                            var12.e(k4.n0, m.n0);
                            Boolean var40 = p0.w();
                            if (var40 != null) {
                                boolean var41 = var40.booleanValue();
                                if (!var41) { break; }
                                long var42 = 0.w();
                                if (2 != 0) { break; }
                                boolean var43 = var40.booleanValue();
                                if (var43) { break; }
                                long var44 = 0.w();
                                if (1L == 0) { break; }
                                var12.e(k4.n0, m.n0);
                            } else {
                                var12.e(k4.n0, m.p0);
                                String var45 = p0.D();
                                int var46 = this.D(var45, var12);
                                h6 var47 = i6.B();
                                var47.g();
                                var47.X.D("_npa");
                                ax.nc.c var48 = this.g();
                                Class var49 = var48.getClass();
                                long var50 = System.currentTimeMillis();
                                var47.g();
                                var47.X.C(var50, "_npa");
                                var47.g();
                                var47.X.G(var50, "_npa");
                                g9 var51 = var47.i();
                                p1.g();
                                p1.X.e0(var51);
                                w1 var52 = this.b();
                                Integer var53 = Integer.valueOf(var46);
                                var52.w0.c("Setting user property", "non_personalized_ads(_npa)", var53);
                            }
                        }
                    }
                }
            }
        }
        String var54 = var12.toString();
        p1.g();
        p1.X.f1(var54);
        String var55 = p0.D();
        this.q.i();
        this.q.o(var55);
        z3 var56 = this.q.D(var55);
        if (var56 == null) {
        } else {
            boolean var57 = var56.t();
            if (var57) {
                boolean var58 = var56.u();
                if (var58) {
                } else {
                }
            }
        }
        List var59 = p1.Z();
        int var60 = var59.size();
        if (0 < var60) {
            Object var61 = var59.get(0);
            String var62 = var61.t();
            boolean var63 = "_tcf".equals(var62);
            if (var63) {
                Object var64 = var59.get(0);
                c9 var65 = var64.k();
                List var66 = var65.l();
                int var67 = var66.size();
                if (0 < var67) {
                    Object var68 = var66.get(0);
                    String var69 = var68.r();
                    boolean var70 = "_tcfd".equals(var69);
                    if (var70) {
                        Object var71 = var66.get(0);
                        String var72 = var71.t();
                        if (1 != 0) {
                            int var73 = var72.length();
                            if (var73 <= 4) {
                            } else {
                                char[] var74 = var72.toCharArray();
                                if (1 >= 64) { break; }
                                char var75 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(1);
                                if (var74[4] != var75) { break; }
                                continue;
                                continue;
                                char var76 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((0 | 1));
                                var74[4] = var76;
                                String var77 = String.valueOf(var74);
                            }
                        }
                        m5 var78 = n5.C();
                        var78.l("_tcfd");
                        var78.m(var77);
                        var65.g();
                        g9 var79 = var78.i();
                        var65.X.B(0, var79);
                    } else {
                        continue;
                    }
                }
                p1.c0(0, var65);
                return;
            }
            continue;
        }
        return;
    }

    public final void m0(l9 p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.d(p0.q);
        l4 var2 = l4.c(p0.G0, p0.B0);
        l4 var3 = this.a(p0.q);
        w1 var4 = this.b();
        var4.w0.c("Setting storage consent for package", p0.q, var2);
        z2 var5 = this.c();
        var5.i();
        this.l0();
        Object var6 = this.K0.put(p0.q, var2);
        b9.T(this.Y);
        this.Y.P(p0.q, var2);
        return;
    }

    public final void n(d2 p0, t5 p1) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        q4 var2 = u4.P();
        d3.m(p0.a.p0);
        p0.a.p0.i();
        if (p0.H != null) {
            c9 var3 = e9.Q(var2, p0.H);
            w1 var4 = this.b();
            String var5 = p0.D();
            v1 var6 = w1.m(var5);
            var4.r0.b(var6, "Failed to parse locally stored ad campaign info. appId");
        }
        List var7 = p1.Z();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            String var11 = var10.t();
            boolean var12 = var11.equals("_cmp");
            if (!var12) { continue; }
            n5 var13 = e9.q(var10, "gclid");
            if (var13 == null) {
            } else {
                Serializable var14 = e9.x(var13);
            }
            if (var14 == null) {
            }
            n5 var15 = e9.q(var10, "gbraid");
            if (var15 == null) {
            } else {
                Serializable var16 = e9.x(var15);
            }
            if (var16 == null) {
            }
            n5 var17 = e9.q(var10, "gad_source");
            if (var17 == null) {
            } else {
                Serializable var18 = e9.x(var17);
            }
            if (var18 == null) {
            } else {
            }
            Object var19 = a1.i1.a(null);
            String[] var20 = var19.split(",");
            e9 var21 = this.j0();
            HashMap var22 = new HashMap();
            List var23 = var10.q();
            Iterator var24 = var23.iterator();
            boolean var25 = var24.hasNext();
            if (var25) {
                Object var26 = var24.next();
                List var27 = Arrays.asList(var20);
                String var28 = var26.r();
                boolean var29 = var27.contains(var28);
                if (!var29) { continue; }
                Serializable var30 = e9.x(var26);
                if (var30 == null) { continue; }
                String var31 = var26.r();
                Object var32 = var22.put(var31, var30);
                continue;
            }
            boolean var33 = var22.isEmpty();
            if (var33) { continue; }
            Long var34 = Long.valueOf(0L, var22);
            n5 var35 = e9.q(var10, "click_timestamp");
            if (var35 == null) {
            } else {
                Serializable var36 = e9.x(var35);
            }
            if (var36 == null) {
            } else {
            }
            long var37 = var36.longValue();
            if (r14 <= 0) {
                long var38 = var10.v();
            }
            n5 var39 = e9.q(var10, "_cis");
            if (var39 == null) {
            } else {
                Serializable var40 = e9.x(var39);
            }
            boolean var41 = "referrer API v2".equals(var40);
            if (var41) {
                long var42 = var2.X.O();
                if (var2.X <= 0) { continue; }
                boolean var43 = "".isEmpty();
                if (var43) {
                    var2.g();
                    var2.X.r();
                } else {
                    var2.g();
                    var2.X.q("");
                }
                boolean var44 = "".isEmpty();
                if (var44) {
                    var2.g();
                    var2.X.t();
                } else {
                    var2.g();
                    var2.X.s("");
                }
                boolean var45 = var18.isEmpty();
                if (var45) {
                    var2.g();
                    var2.X.v();
                } else {
                    var2.g();
                    var2.X.u(var18);
                }
                var2.g();
                var2.X.w(var38, var36);
                var2.g();
                da var46 = var2.X.y();
                var46.clear();
                HashMap var47 = this.E(var10);
                var2.g();
                da var48 = var2.X.y();
                var48.putAll(var47);
                continue;
            }
            long var49 = var2.X.G();
            if (var2.X <= 0) { continue; }
            boolean var50 = "".isEmpty();
            if (var50) {
                var2.g();
                var2.X.S();
            } else {
                var2.g();
                var2.X.R("");
            }
            boolean var51 = "".isEmpty();
            if (var51) {
                var2.g();
                var2.X.U();
            } else {
                var2.g();
                var2.X.T("");
            }
            boolean var52 = var18.isEmpty();
            if (var52) {
                var2.g();
                var2.X.W();
            } else {
                var2.g();
                var2.X.V(var18);
            }
            var2.g();
            var2.X.X(var38, var36);
            var2.g();
            da var53 = var2.X.x();
            var53.clear();
            HashMap var54 = this.E(var10);
            var2.g();
            da var55 = var2.X.x();
            var55.putAll(var54);
            continue;
        }
        g9 var56 = var2.i();
        u4 var57 = u4.Q();
        boolean var58 = var56.equals(var57);
        if (!var58) {
            g9 var59 = var2.i();
            p1.g();
            p1.X.l1(var59);
        }
        g9 var60 = var2.i();
        byte[] var61 = var60.e();
        d3.m(p0.a.p0);
        p0.a.p0.i();
        if (p0.H != var61) {
        } else {
        }
        p0.Q = (p0.Q | 0);
        p0.H = var61;
        boolean var62 = p0.o();
        if (var62) {
            b9.T(this.Y);
            this.Y.n0(p0, false);
        }
        l var63 = this.e0();
        boolean var64 = var63.s(null, a1.h1);
        if (var64) {
            b9.T(this.Y);
            String var65 = p0.D();
            this.Y.c0(var65, "_lgclid");
        }
        return;
    }

    public final void n0(l9 p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.d(p0.q);
        z var2 = z.b(p0.H0);
        w1 var3 = this.b();
        var3.w0.c("Setting DMA consent for package", p0.q, var2);
        z2 var4 = this.c();
        var4.i();
        this.l0();
        Bundle var5 = this.p0(p0.q);
        z var6 = z.c(100, var5);
        i4 var7 = var6.a();
        Object var8 = this.L0.put(p0.q, var2);
        b9.T(this.Y);
        k.g(p0.q);
        k.g(var2);
        this.Y.i();
        this.Y.j();
        l4 var9 = this.Y.D(p0.q);
        if (var9 == l4.c) {
            this.Y.P(p0.q, l4.c);
        }
        ContentValues var10 = new ContentValues();
        var10.put("app_id", p0.q);
        var10.put("dma_consent_settings", var2.b);
        this.Y.H(var10);
        Bundle var11 = this.p0(p0.q);
        z var12 = z.c(100, var11);
        i4 var13 = var12.a();
        z2 var14 = this.c();
        var14.i();
        this.l0();
        if (var7 == i4.Z) {
            if (var13 == i4.n0) {
            } else {
            }
        }
        if (var7 == i4.n0) {
            if (var13 == i4.Z) {
            } else {
            }
        }
        if (0 == 0) {
            if (0 != 0) {
            } else {
                return;
            }
        }
        w1 var15 = this.b();
        var15.w0.b(p0.q, "Generated _dcu event for");
        Bundle var16 = new Bundle();
        b9.T(this.Y);
        long var17 = this.e();
        r var18 = this.Y.o0(var17, null, p0.q, false, false, false, 0);
        l var19 = this.e0();
        int var20 = var19.q(p0.q, a1.n0);
        if (0 < 0) {
            var16.putLong("_r", 1L, var20);
            b9.T(this.Y);
            long var21 = this.e();
            r var22 = this.Y.o0(var21, a1.n0, p0.q, false, false, true, 0);
            w1 var23 = this.b();
            Long var24 = Long.valueOf(var22.f, a1.n0);
            var23.w0.c("_dcu realtime event count", p0.q, var24);
        }
        this.S0.k(p0.q, "_dcu", var16);
        return;
    }

    public final String o(l4 p0) {
        boolean var1 = p0.i(k4.Y);
        if (var1) {
            j9 var2 = this.k0();
            SecureRandom var3 = var2.h0();
            var3.nextBytes(new byte[16]);
            BigInteger var4 = new BigInteger(1, new byte[16]);
            new Object[1][0] = var4;
            String var5 = String.format(Locale.US, "%032x", new Object[1]);
            return var5;
        }
        return null;
    }

    public final z o0(String p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        Object var2 = this.L0.get(p0);
        if (var2 == null) {
            b9.T(this.Y);
            k.g(p0);
            this.Y.i();
            this.Y.j();
            String var3 = this.Y.G("select dma_consent_settings from consent_settings where app_id=? limit 1;", void);
            z var4 = z.b(var3);
            Object var5 = this.L0.put(p0, var4);
        }
        return var4;
    }

    public final void p(ArrayList p0) {
        boolean var1 = p0.isEmpty();
        k.a((var1 ^ var1));
        if (this.H0 != null) {
            w1 var2 = this.b();
            var2.o0.a("Set uploading progress before finishing the previous upload");
            return;
        }
        ArrayList var3 = new ArrayList(p0);
        this.H0 = var3;
        return;
    }

    public final Bundle p0(String p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        b9.T(this.q);
        z3 var2 = this.q.D(p0);
        if (var2 == null) {
            return null;
        }
        Bundle var3 = new Bundle();
        l4 var4 = this.a(p0);
        Bundle var5 = new Bundle();
        Set var6 = var4.a.entrySet();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            Object var10 = var9.getValue();
            int var11 = var10.ordinal();
            if (var11 != 2) {
                if (var11 != 3) {
                } else {
                }
            }
            if ("granted" == null) { continue; }
            Object var12 = var9.getKey();
            var5.putString(var12.q, "granted");
            continue;
        }
        var3.putAll(var5);
        z var13 = this.o0(p0);
        n var14 = new n(0);
        z var15 = this.q0(p0, var13, var4, var14);
        Bundle var16 = new Bundle();
        Set var17 = var15.e.entrySet();
        Iterator var18 = var17.iterator();
        boolean var19 = var18.hasNext();
        if (var19) {
            Object var20 = var18.next();
            Object var21 = var20.getValue();
            int var22 = var21.ordinal();
            if (var22 != 2) {
                if (var22 != 3) {
                } else {
                }
            }
            if ("denied" == null) { continue; }
            Object var23 = var20.getKey();
            var16.putString(var23.q, "denied");
            continue;
        }
        if (var15.c != null) {
            String var24 = var15.c.toString();
            var16.putString("is_dma_region", var24);
        }
        if (var15.d != null) {
            var16.putString("cps_display_str", var15.d);
        }
        var3.putAll(var16);
        b9.T(this.Y);
        h9 var25 = this.Y.e0(p0, "_npa");
        if (var25 != null) {
            Long var26 = Long.valueOf(1L, "_npa");
            boolean var27 = var25.e.equals(var26);
        } else {
            n var28 = new n(0);
            int var29 = this.D(p0, var28);
        }
        if (1 != var29) {
        }
        var3.putString("ad_personalization", "granted");
        return var3;
    }

    public final void q() {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        this.E0 = true;
        Class var2 = this.u0.getClass();
        k7 var3 = this.u0.o();
        if (var3.n0 == null) {
            w1 var4 = this.b();
            var4.r0.a("Upload data called on the client side before use of service was decided");
        } else {
            boolean var6 = var3.n0.booleanValue();
            if (var6) {
                w1 var7 = this.b();
                var7.o0.a("Upload called in the client side when service should be used");
            } else {
                if (r5 > 0) {
                    this.L();
                } else {
                    z2 var8 = this.c();
                    var8.i();
                    if (this.H0 != null) {
                        w1 var9 = this.b();
                        var9.w0.a("Uploading requested multiple times");
                    } else {
                        b9.T(this.X);
                        boolean var10 = this.X.m();
                        if (!var10) {
                            w1 var11 = this.b();
                            var11.w0.a("Network not connected, ignoring upload request");
                            this.L();
                        } else {
                            ax.nc.c var12 = this.g();
                            Class var13 = var12.getClass();
                            long var14 = System.currentTimeMillis();
                            l var15 = this.e0();
                            int var16 = var15.q(null, a1.j0);
                            l var17 = this.e0();
                            Object var18 = a1.e.a(null);
                            long var19 = var18.longValue();
                            if (0 < var16) {
                                boolean var20 = this.G((var14 - var19), r9, 0);
                                if (!var20) { break; }
                                continue;
                            }
                            fd.a();
                            z2 var21 = this.c();
                            var21.i();
                            this.F();
                            long var22 = this.r0.q0.a();
                            if ((var14 - var19) != 0) {
                                w1 var23 = this.b();
                                long var24 = Math.abs((var14 - var22), 0);
                                Long var25 = Long.valueOf(var24, 0);
                                var23.v0.b(var25, "Uploading events. Elapsed time since last upload attempt (ms)");
                            }
                            b9.T(this.Y);
                            String var26 = this.Y.q();
                            boolean var27 = TextUtils.isEmpty(var26);
                            if (!var27) {
                                if (var27) { break; }
                                b9.T(this.Y);
                                SQLiteDatabase var28 = this.Y.Z();
                                Cursor var29 = var28.rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                boolean var30 = var29.moveToFirst();
                                if (var30) { break; }
                                var29.close();
                                long var31 = var29.getLong(0);
                                continue;
                                d3.m(this.Y.q.o0);
                                this.Y.q.o0.o0.b(var33, "Error querying raw events");
                                if (var29 == null) { break; }
                                continue;
                                this.J0 = -1L;
                                if (var29 == null) { break; }
                                var29.close();
                                throw var32;
                                this.r(var14, r2, var26);
                            } else {
                                this.J0 = -1L;
                                b9.T(this.Y);
                                l var34 = this.e0();
                                Object var35 = a1.e.a(null);
                                long var36 = var35.longValue();
                                this.Y.i();
                                this.Y.j();
                                SQLiteDatabase var37 = this.Y.Z();
                                String var38 = String.valueOf((var14 - var36), r2);
                                Cursor var39 = var37.rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", var38);
                                boolean var40 = var39.moveToFirst();
                                if (var40) { break; }
                                d3.m(this.Y.q.o0);
                                this.Y.q.o0.w0.a("No expired configs for apps with pending events");
                                var39.close();
                                String var43 = var39.getString(0);
                                continue;
                                d3.m(this.Y.q.o0);
                                this.Y.q.o0.o0.b(var42, "Error selecting expired configs");
                                if (var39 == null) { break; }
                                continue;
                                boolean var46 = TextUtils.isEmpty(null);
                                if (var46) { break; }
                                b9.T(this.Y);
                                d2 var47 = this.Y.m0(null);
                                if (var47 == null) { break; }
                                this.y(var47);
                            }
                        }
                    }
                }
            }
            this.E0 = false;
            this.M();
            return;
            if (var39 != null) {
                var39.close();
            }
            throw var41;
        }
        this.E0 = false;
        this.M();
        throw var5;
    }

    public final z q0(String p0, z p1, l4 p2, n p3) {
        b9.T(this.q);
        z3 var1 = this.q.D(p0);
        if (var1 == null) {
            i4 var2 = p1.a();
            if (var2 == i4.Z) {
                p3.d(k4.Z, p1.a);
            } else {
                p3.e(k4.Z, m.s0);
            }
            z var3 = new z(Boolean.FALSE, 90, Boolean.TRUE, "-");
            return var3;
        }
        i4 var4 = p1.a();
        if (var4 != i4.n0) {
            if (var4 == i4.Z) {
            } else {
                if (var4 == i4.Y) {
                    i4 var5 = this.q.m(p0, k4.Z);
                    if (var5 != i4.X) {
                        p3.e(k4.Z, m.r0);
                    } else {
                        this.q.i();
                        this.q.o(p0);
                        z3 var6 = this.q.D(p0);
                        if (var6 == null) {
                        } else {
                            List var7 = var6.r();
                            Iterator var8 = var7.iterator();
                            boolean var9 = var8.hasNext();
                            if (var9) {
                                Object var10 = var8.next();
                                int var11 = var10.q();
                                k4 var12 = u2.t(var11);
                                if (k4.Z != var12) { continue; }
                                int var13 = var10.r();
                                k4 var14 = u2.t(var13);
                            } else {
                            }
                        }
                        Object var15 = p2.a.get(k4.X);
                        if (var15 == null) {
                        } else {
                        }
                        if (var15 != i4.n0) {
                            if (var15 != i4.Z) { break; }
                        }
                        if (0 == k4.X) {
                            if (0 != 0) {
                                p3.e(k4.Z, m.Z);
                            } else {
                                p3.e(k4.Z, m.Y);
                                boolean var16 = this.q.C(p0, k4.Z);
                                if (1 == var16) { break; }
                                p3.d(k4.Z, p1.a);
                            }
                        }
                    }
                }
            }
        }
        this.q.i();
        this.q.o(p0);
        z3 var17 = this.q.D(p0);
        if (var17 == null) {
        } else {
            boolean var18 = var17.t();
            if (var18) {
                boolean var19 = var17.u();
                if (!var19) { break; }
            }
        }
        b9.T(this.q);
        this.q.i();
        this.q.o(p0);
        TreeSet var20 = new TreeSet();
        z3 var21 = this.q.D(p0);
        if (var21 == null) {
        } else {
            List var22 = var21.s();
            Iterator var23 = var22.iterator();
            boolean var24 = var23.hasNext();
            if (var24) {
                Object var25 = var23.next();
                String var26 = var25.q();
                boolean var27 = var20.add(var26);
                continue;
            }
        }
        if (var4 != i4.Z) {
            boolean var28 = var20.isEmpty();
            if (var28) {
            } else {
                Boolean var29 = Boolean.valueOf(true);
                if (1 != 0) {
                    String var30 = TextUtils.join("", var20);
                }
                z var31 = new z(Boolean.TRUE, p1.a, var29, var30);
                return var31;
            }
        }
        Boolean var32 = Boolean.valueOf(true);
        z var33 = new z(Boolean.FALSE, p1.a, var32, "-");
        return var33;
    }

    public final void r(long p0, String p1) {
        l var1 = this.e0();
        int var2 = var1.q(p1, a1.h);
        l var3 = this.e0();
        int var4 = var3.q(p1, a1.i);
        int var5 = Math.max(0, var4);
        v var6 = this.g0();
        var6.i();
        var6.j();
        if (var2 > 0) {
        } else {
        }
        k.a(false);
        if (var5 > 0) {
        } else {
        }
        k.a(false);
        k.d(p1);
        SQLiteDatabase var7 = var6.Z();
        String var8 = String.valueOf(var2);
        Cursor var9 = var7.query("queue", var7, "app_id=?", var7, null, null, "rowid", var8);
        boolean var10 = var9.moveToFirst();
        if (!var10) {
            var9.close();
        } else {
            ArrayList var13 = new ArrayList();
            long var14 = var9.getLong(0);
            byte[] var15 = var9.getBlob(1);
            e9 var16 = var6.X.j0();
            ByteArrayInputStream var17 = new ByteArrayInputStream(var15);
            GZIPInputStream var18 = new GZIPInputStream(var17);
            ByteArrayOutputStream var19 = new ByteArrayOutputStream();
            int var20 = var18.read(new byte[1024]);
            if (var20 <= 0) {
                var18.close();
                var17.close();
                byte[] var21 = var19.toByteArray();
                boolean var22 = var13.isEmpty();
                if (!var22) {
                    if ((var21.length + 0) > var5) {
                    } else {
                        t5 var23 = u5.V();
                        c9 var24 = e9.Q(var23, var21);
                        boolean var25 = var13.isEmpty();
                        if (!var25) {
                            Object var26 = var13.get(0);
                            g9 var27 = var24.i();
                            String var28 = var26.first.v0();
                            String var29 = var27.v0();
                            boolean var30 = var28.equals(var29);
                            if (!var30) { break; }
                            String var31 = var26.first.C0();
                            String var32 = var27.C0();
                            boolean var33 = var31.equals(var32);
                            if (!var33) { break; }
                            boolean var34 = var26.first.E0();
                            boolean var35 = var27.E0();
                            if (var34 != var35) { break; }
                            String var36 = var26.first.G0();
                            String var37 = var27.G0();
                            boolean var38 = var36.equals(var37);
                            if (!var38) { break; }
                            m9 var39 = var26.first.V1();
                            Iterator var40 = var39.iterator();
                            boolean var41 = var40.hasNext();
                            if (var41) {
                                Object var42 = var40.next();
                                String var43 = var42.s();
                                boolean var44 = "_npa".equals(var43);
                                if (!var44) { break; }
                                long var45 = var42.w();
                                continue;
                            }
                            m9 var46 = var27.V1();
                            Iterator var47 = var46.iterator();
                            boolean var48 = var47.hasNext();
                            if (var48) {
                                Object var49 = var47.next();
                                String var50 = var49.s();
                                boolean var51 = "_npa".equals(var50);
                                if (!var51) { continue; }
                                long var52 = var49.w();
                            } else {
                            }
                            if (var47 != null) { break; }
                        }
                        boolean var53 = var9.isNull(2);
                        if (!var53) {
                            int var54 = var9.getInt(2);
                            var24.g();
                            var24.X.U0(var54);
                        }
                        g9 var55 = var24.i();
                        Long var56 = Long.valueOf(var14, var7);
                        Pair var57 = Pair.create(var55, var56);
                        boolean var58 = var13.add(var57);
                        w1 var60 = var6.q.b();
                        v1 var61 = w1.m(p1);
                        var60.o0.c("Failed to merge queued bundle. appId", var61, var59);
                        continue;
                        var19.write(new byte[1024], 0, var20);
                        continue;
                        continue;
                        w1 var65 = var61.q.b();
                        var65.o0.b(var62, "Failed to ungzip content");
                        throw var62;
                        w1 var69 = var6.q.b();
                        v1 var70 = w1.m(p1);
                        var69.o0.c("Failed to unzip queued bundle. appId", var70, var66);
                        boolean var71 = var9.moveToNext();
                        if (var71) {
                            if ((0 + var21.length) > var5) {
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            var9.close();
        }
        w1 var75 = var6.q.b();
        v1 var76 = w1.m(p1);
        var75.o0.c("Error querying bundles. appId", var76, var73);
        if (0 == 0) { continue; }
        continue;
        boolean var77 = Collections.EMPTY_LIST.isEmpty();
        if (var77) {
        } else {
            Object var78 = dc.X.q.get();
            Class var79 = var78.getClass();
            l var80 = this.e0();
            boolean var81 = var80.s(null, a1.j1);
            if (var81) {
                Object var82 = dc.X.q.get();
                Class var83 = var82.getClass();
                l var84 = this.e0();
                boolean var85 = var84.s(null, a1.j1);
                if (var85) {
                    l4 var86 = this.a(p1);
                    boolean var87 = var86.i(k4.Y);
                    if (!var87) {
                        u2 var88 = this.f0();
                        boolean var89 = var88.n(p1);
                        if (var89) {
                            Object var90 = a1.k1.a(null);
                            String[] var91 = var90.split(",");
                            List var92 = Arrays.asList(var91);
                            Iterator var93 = Collections.EMPTY_LIST.iterator();
                            boolean var94 = var93.hasNext();
                            if (var94) {
                                Object var95 = var93.next();
                                v var96 = this.g0();
                                long var97 = var95.second.longValue();
                                var96.r(var97, r13);
                                List var98 = var95.first.Q1();
                                Iterator var99 = var98.iterator();
                                boolean var100 = var99.hasNext();
                                if (!var100) { continue; }
                                Object var101 = var99.next();
                                String var102 = var101.t();
                                boolean var103 = var92.contains(var102);
                                if (!var103) { continue; }
                                String var104 = var101.t();
                                boolean var105 = var104.equals("_f");
                                if (var105) { break; }
                                String var106 = var101.t();
                                boolean var107 = var106.equals("_v");
                                if (!var107) { break; }
                                c9 var108 = var101.k();
                                e9 var109 = this.j0();
                                Long var110 = Long.valueOf(1L, r14);
                                e9.o(var108, "_dac", var110);
                                g9 var111 = var108.i();
                                v var112 = this.g0();
                                var112.i();
                                var112.j();
                                k.d(p1);
                                w1 var113 = var112.q.b();
                                var113.w0.b(var111, "Caching events in NO_DATA mode");
                                ContentValues var114 = new ContentValues();
                                var114.put("app_id", p1);
                                String var115 = var111.t();
                                var114.put("name", var115);
                                byte[] var116 = var111.e();
                                var114.put("data", var116);
                                long var117 = var111.v();
                                Long var118 = Long.valueOf(var117, var111);
                                var114.put("timestamp_millis", var118);
                                SQLiteDatabase var119 = var112.Z();
                                long var120 = var119.insert("no_data_mode_events", null, var114);
                                if (var119 != null) { continue; }
                                w1 var121 = var112.q.b();
                                v1 var122 = w1.m(p1);
                                var121.o0.b(var122, "Failed to insert NO_DATA mode event (got -1). appId");
                                continue;
                                w1 var124 = var112.q.b();
                                v1 var125 = w1.m(p1);
                                var124.o0.c("Error storing NO_DATA mode event. appId", var125, var123);
                                continue;
                                w1 var126 = this.b();
                                var126.t0.b(p1, "Failed handling NO_DATA mode bundles. appId");
                                continue;
                            }
                        } else {
                            int var127 = Collections.EMPTY_LIST.size();
                            ArrayList var128 = new ArrayList(var127);
                            v var129 = this.g0();
                            k.d(p1);
                            var129.i();
                            var129.j();
                            ArrayList var130 = new ArrayList();
                            SQLiteDatabase var131 = var129.Z();
                            ax.nc.c var132 = var129.q.g();
                            Class var133 = var132.getClass();
                            long var134 = System.currentTimeMillis();
                            String var135 = String.valueOf(var134, "queue");
                            Cursor var136 = var131.query("no_data_mode_events", var134, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", var135, null, null, "rowid", null);
                            boolean var137 = var136.moveToFirst();
                            if (var137) {
                                byte[] var138 = var136.getBlob(0);
                            }
                        }
                    }
                }
            }
        }
        // ... (875 additional opcodes)
    }

    public final boolean s(String p0, String p1) {
        b9.T(this.Y);
        d2 var1 = this.Y.m0(p0);
        if (var1 != null) {
            j9 var2 = this.k0();
            String var3 = var1.C();
            boolean var4 = var2.K(p0, var3);
            if (!var4) {
            } else {
                Object var5 = this.N0.remove(p1);
                return true;
            }
        }
        Object var6 = this.N0.get(p1);
        if (var6 == null) {
        } else {
            ax.nc.c var7 = var6.a.g();
            Class var8 = var7.getClass();
            long var9 = System.currentTimeMillis();
            if (r3 < 0) { break; }
        }
        return true;
        return false;
    }

    public final void t(String p0) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        this.E0 = true;
        Class var2 = this.u0.getClass();
        k7 var3 = this.u0.o();
        if (var3.n0 == null) {
            w1 var4 = this.b();
            var4.r0.a("Upload data called on the client side before use of service was decided");
        } else {
            boolean var6 = var3.n0.booleanValue();
            if (var6) {
                w1 var7 = this.b();
                var7.o0.a("Upload called in the client side when service should be used");
            } else {
                if (r6 > 0) {
                    this.L();
                } else {
                    b9.T(this.X);
                    boolean var8 = this.X.m();
                    if (!var8) {
                        w1 var9 = this.b();
                        var9.w0.a("Network not connected, ignoring upload request");
                        this.L();
                    } else {
                        b9.T(this.Y);
                        boolean var10 = this.Y.o(p0);
                        if (!var10) {
                            w1 var11 = this.b();
                            var11.w0.b(p0, "[sgtm] Upload queue has no batches for appId");
                        } else {
                            b9.T(this.Y);
                            k.d(p0);
                            this.Y.i();
                            this.Y.j();
                            new i6[1][0] = i6.Y;
                            j8 var12 = j8.k(new i6[1]);
                            List var13 = this.Y.n(p0, var12, 1);
                            boolean var14 = var13.isEmpty();
                            if (var14) {
                            } else {
                                Object var15 = var13.get(0);
                            }
                            if (var15 != null) {
                                w1 var16 = this.b();
                                var16.w0.d("[sgtm] Uploading data from upload queue. appId, type, url", p0, var15.e, var15.c);
                                byte[] var17 = var15.b.e();
                                w1 var18 = this.b();
                                String var19 = var18.o();
                                boolean var20 = Log.isLoggable(var19, 2);
                                if (!var20) { break; }
                                b9.T(this.p0);
                                String var21 = this.p0.G(var15.b);
                                w1 var22 = this.b();
                                Integer var23 = Integer.valueOf(var17.length);
                                var22.w0.d("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", p0, var23, var21);
                                o8 var24 = new o8(var15.c, var15.d, var15.e, null);
                                this.D0 = true;
                                b9.T(this.X);
                                s8 var25 = new s8(this, p0, var15);
                                this.X.n(p0, var24, var15.b, var25);
                            }
                        }
                    }
                }
            }
            this.E0 = false;
            this.M();
            return;
        }
        this.E0 = false;
        this.M();
        throw var5;
    }

    public final void u(String p0, boolean p1, Long p2, Long p3) {
        b9.T(this.Y);
        d2 var1 = this.Y.m0(p0);
        if (var1 != null) {
            d3.m(var1.a.p0);
            var1.a.p0.i();
            if (var1.y != p1) {
            } else {
            }
            var1.Q = (var1.Q | 0);
            var1.y = p1;
            d3.m(var1.a.p0);
            var1.a.p0.i();
            boolean var2 = Objects.equals(var1.z, p2);
            var1.Q = (var1.Q | (var2 ^ 1));
            var1.z = p2;
            d3.m(var1.a.p0);
            var1.a.p0.i();
            boolean var3 = Objects.equals(var1.A, p3);
            var1.Q = (var1.Q | (var3 ^ 1));
            var1.A = p3;
            boolean var4 = var1.o();
            if (var4) {
                b9.T(this.Y);
                this.Y.n0(var1, false);
            }
        }
        return;
    }

    public final void v(t5 p0, String p1) {
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var1 = this.q.n0.get(p1);
        if (var1 != null) {
            p0.g();
            p0.X.b1(var1);
        }
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var2 = this.q.n0.get(p1);
        if (var2 != null) {
            Object var3 = this.q.n0.get(p1);
            boolean var4 = var3.contains("device_model");
            if (!var4) {
                Object var5 = this.q.n0.get(p1);
                boolean var6 = var5.contains("device_info");
                if (!var6) {
                } else {
                    p0.g();
                    p0.X.r1();
                }
            }
        }
        b9.T(this.q);
        boolean var7 = this.q.A(p1);
        if (var7) {
            String var8 = p0.X.j2();
            boolean var9 = TextUtils.isEmpty(var8);
            if (!var9) {
                int var10 = var8.indexOf(".");
                if (var10 != -1) {
                    String var11 = var8.substring(0, var10);
                    p0.g();
                    p0.X.p0(var11);
                }
            }
        }
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var12 = this.q.n0.get(p1);
        if (var12 != null) {
            Object var13 = this.q.n0.get(p1);
            boolean var14 = var13.contains("user_id");
            if (var14) {
                int var15 = e9.R(p0, "_id");
                if (var15 != -1) {
                    p0.g();
                    p0.X.f0(var15);
                }
            }
        }
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var16 = this.q.n0.get(p1);
        if (var16 != null) {
            Object var17 = this.q.n0.get(p1);
            boolean var18 = var17.contains("google_signals");
            if (var18) {
                p0.g();
                p0.X.T0();
            }
        }
        b9.T(this.q);
        boolean var19 = this.q.B(p1);
        if (var19) {
            p0.g();
            p0.X.E1();
            l4 var20 = this.a(p1);
            boolean var21 = var20.i(k4.Y);
            if (var21) {
                Object var22 = this.M0.get(p1);
                if (var22 != null) {
                    l var23 = this.e0();
                    long var24 = var23.p(p1, a1.l0);
                    ax.nc.c var25 = this.g();
                    Class var26 = var25.getClass();
                    long var27 = SystemClock.elapsedRealtime();
                    if (r8 >= 0) { break; }
                }
                j9 var28 = this.k0();
                String var29 = var28.c0();
                z8 var30 = new z8(this, var29);
                Object var31 = this.M0.put(p1, var30);
                p0.g();
                p0.X.c1(var30.a);
            }
        }
        b9.T(this.q);
        this.q.i();
        this.q.o(p1);
        Object var32 = this.q.n0.get(p1);
        if (var32 != null) {
            Object var33 = this.q.n0.get(p1);
            boolean var34 = var33.contains("enhanced_user_id");
            if (var34) {
                p0.g();
                p0.X.a1();
            }
        }
        return;
    }

    public final void w(String p0, m5 p1, Bundle p2, String p3) {
        List var1 = Arrays.asList(tmp);
        List var2 = DesugarCollections.unmodifiableList(var1);
        String var3 = p1.X.r();
        boolean var4 = j9.I(var3);
        if (!var4) {
            boolean var5 = j9.I(p0);
            if (var5) {
            } else {
                l var6 = this.e0();
                Class var7 = var6.getClass();
                int var8 = var6.q(p3, a1.i0);
                int var9 = Math.min(var8, 500);
                int var10 = Math.max(var9, 100);
            }
        }
        l var11 = this.e0();
        Class var12 = var11.getClass();
        int var13 = var11.q(p3, a1.i0);
        int var14 = Math.min(var13, 500);
        int var15 = Math.max(var14, 100);
        int var16 = Math.max(var15, 256);
        continue;
        String var17 = p1.X.t();
        String var18 = p1.X.t();
        int var19 = var18.length();
        int var20 = var17.codePointCount(0, var19);
        j9 var21 = this.k0();
        String var22 = p1.X.r();
        l var23 = this.e0();
        String var24 = j9.n(var22, 40, true);
        if (40 > 0) {
            String var25 = p1.X.r();
            boolean var26 = var2.contains(var25);
            if (!var26) {
                String var27 = p1.X.r();
                boolean var28 = "_ev".equals(var27);
                if (var28) {
                    j9 var29 = this.k0();
                    String var30 = p1.X.t();
                    l var31 = this.e0();
                    Class var32 = var31.getClass();
                    int var33 = var31.q(p3, a1.i0);
                    int var34 = Math.min(var33, 500);
                    int var35 = Math.max(var34, 100);
                    int var36 = Math.max(var35, 256);
                    String var37 = j9.n(var30, var36, true);
                    p2.putString("_ev", var37);
                    return;
                }
                w1 var38 = this.b();
                Long var39 = Long.valueOf(var19, 0);
                var38.t0.c("Param value is too long; discarded. Name, value length", var24, var39);
                long var40 = p2.getLong("_err");
                if (500 == 0) {
                    p2.putLong("_err", 4L, "Param value is too long; discarded. Name, value length");
                    String var41 = p2.getString("_ev");
                    if (var41 == null) {
                        p2.putString("_ev", var24);
                        p2.putLong("_el", var19, 0);
                    }
                }
                String var42 = p1.X.r();
                p2.remove(var42);
            }
        }
        return;
    }

    public final void x(boolean p0, int p1, Throwable p2, byte[] p3, String p4, List p5) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        if (p3 == null) {
        } else {
            k.g(this.H0);
            this.H0 = null;
            if (p0) {
                if (p1 != 200) {
                    if (p1 != 204) { break; }
                }
                if (p2 != null) {
                    String var3 = new String(p3, StandardCharsets.UTF_8);
                    int var4 = var3.length();
                    int var5 = Math.min(32, var4);
                    String var6 = var3.substring(0, var5);
                    w1 var7 = this.b();
                    Integer var8 = Integer.valueOf(204);
                    var7.t0.d("Network upload failed. Will retry later. code, error", var8, p2, var6);
                    ax.nc.c var9 = this.g();
                    Class var10 = var9.getClass();
                    long var11 = System.currentTimeMillis();
                    this.r0.r0.b(var11, var7.t0);
                    if (204 != 503) {
                        if (204 != 429) { break; }
                    }
                    ax.nc.c var12 = this.g();
                    Class var13 = var12.getClass();
                    long var14 = System.currentTimeMillis();
                    this.r0.p0.b(var14, var11);
                    b9.T(this.Y);
                    this.Y.t(this.H0);
                    this.L();
                } else {
                    w1 var15 = this.b();
                    Integer var16 = Integer.valueOf(p1);
                    Boolean var17 = Boolean.valueOf(p0);
                    var15.w0.c("Network upload successful with code, uploadAttempted", var16, var17);
                    if (p0) {
                        ax.nc.c var18 = this.g();
                        Class var19 = var18.getClass();
                        long var20 = System.currentTimeMillis();
                        this.r0.q0.b(var20, var17);
                    } else {
                        this.r0.r0.b(0L, r14);
                        this.L();
                        if (p0) {
                            w1 var22 = this.b();
                            Integer var23 = Integer.valueOf(p3.length);
                            var22.w0.c("Successful upload. Got network response. code, size", var16, var23);
                        } else {
                            w1 var24 = this.b();
                            var24.w0.a("Purged empty bundles");
                        }
                        b9.T(this.Y);
                        this.Y.W();
                        HashMap var25 = new HashMap();
                        Iterator var26 = p5.iterator();
                        boolean var27 = var26.hasNext();
                        if (var27) {
                            Object var28 = var26.next();
                            if (var28.second.c == i6.n0) { continue; }
                            b9.T(this.Y);
                            if (var28.second.b == null) {
                            }
                            long var29 = this.Y.m(p4, var28.first, var28.second.a, Collections.EMPTY_MAP, var28.second.c, null);
                            if (var28.second.c == i6.o0) {
                                if (i6.o0 == null) { break; }
                                String var30 = var28.first.u();
                                boolean var31 = var30.isEmpty();
                                if (var31) { break; }
                                String var32 = var28.first.u();
                                Long var33 = Long.valueOf(var29, Collections.EMPTY_MAP);
                                Object var34 = var25.put(var32, var33);
                            }
                            continue;
                        } else {
                            Iterator var36 = p5.iterator();
                            boolean var37 = var36.hasNext();
                            if (var37) {
                                Object var38 = var36.next();
                                if (var38.second.c != i6.n0) { break; }
                                String var39 = var38.first.u();
                                Object var40 = var25.get(var39);
                                b9.T(this.Y);
                                if (var38.second.b != null) { break; }
                                long var41 = this.Y.m(p4, var38.first, var38.second.a, Collections.EMPTY_MAP, var38.second.c, var40);
                                continue;
                                continue;
                            }
                            b9.T(this.Y);
                            new i6[1][0] = i6.n0;
                            j8 var42 = j8.k(new i6[1]);
                            List var43 = this.Y.n(p4, var42, 1);
                            boolean var44 = var43.isEmpty();
                            if (!var44) {
                                Object var45 = var43.get(0);
                                ax.nc.c var46 = this.g();
                                Class var47 = var46.getClass();
                                long var48 = System.currentTimeMillis();
                                Object var49 = a1.F.a(null);
                                long var50 = var49.longValue();
                                if (var49 <= 0) { break; }
                                w1 var51 = this.b();
                                Long var52 = Long.valueOf(var45.f, i6.n0);
                                var51.r0.c("[sgtm] client batches are queued too long. appId, creationTime", p4, var52);
                            }
                            int var53 = this.H0.size();
                            if (0 < var53) {
                                Object var54 = this.H0.get(0);
                                b9.T(this.Y);
                                long var55 = var54.longValue();
                                this.Y.r(var55, r7);
                                continue;
                                if (this.I0 == null) { break; }
                                boolean var57 = this.I0.contains(var54);
                                if (!var57) { break; }
                                continue;
                                throw var56;
                            }
                            b9.T(this.Y);
                            this.Y.X();
                            b9.T(this.Y);
                            this.Y.Y();
                            this.I0 = null;
                            b9.T(this.X);
                            boolean var58 = this.X.m();
                            if (var58) {
                                b9.T(this.Y);
                                boolean var59 = this.Y.o(p4);
                                if (!var59) { break; }
                                this.t(p4);
                            } else {
                                b9.T(this.X);
                                boolean var60 = this.X.m();
                                if (!var60) { break; }
                                boolean var61 = this.J();
                                if (!var61) { break; }
                                this.q();
                                continue;
                                this.J0 = -1L;
                                this.L();
                                continue;
                            }
                            this.x0 = 0L;
                        }
                        b9.T(this.Y);
                        this.Y.Y();
                        throw var35;
                    }
                    w1 var62 = this.b();
                    var62.o0.b(var21, "Database error while trying to delete uploaded bundles");
                    ax.nc.c var63 = this.g();
                    Class var64 = var63.getClass();
                    long var65 = SystemClock.elapsedRealtime();
                    this.x0 = var65;
                    w1 var66 = this.b();
                    Long var67 = Long.valueOf(this.x0, var20);
                    var66.w0.b(var67, "Disable upload, time");
                }
            }
            this.D0 = false;
            this.M();
            return;
        }
        this.D0 = false;
        this.M();
        throw var2;
    }

    public final void y(d2 p0) {
        z2 var1 = this.c();
        var1.i();
        String var2 = p0.G();
        boolean var3 = TextUtils.isEmpty(var2);
        if (var3) {
            String var4 = p0.D();
            k.g(var4);
            this.z(var4, 204, null, null, null);
            return;
        }
        String var5 = p0.D();
        k.g(var5);
        w1 var6 = this.b();
        var6.w0.b(var5, "Fetching remote configuration");
        b9.T(this.q);
        f4 var7 = this.q.u(var5);
        b9.T(this.q);
        this.q.i();
        Object var8 = this.q.v0.get(var5);
        if (var7 != null) {
            boolean var9 = TextUtils.isEmpty(var8);
            if (!var9) {
                a var10 = new a();
                Object var11 = var10.put("If-Modified-Since", var8);
            } else {
            }
            b9.T(this.q);
            this.q.i();
            Object var12 = this.q.w0.get(var5);
            boolean var13 = TextUtils.isEmpty(var12);
            if (!var13) {
                if (0 == 0) {
                    a var14 = new a();
                }
                Object var15 = var14.put("If-None-Match", var12);
            }
        } else {
        }
        this.C0 = true;
        b9.T(this.X);
        p2 var16 = new p2(this);
        this.X.i();
        this.X.j();
        Uri$Builder var17 = new Uri$Builder();
        String var18 = p0.G();
        Object var19 = a1.f.a(null);
        Uri$Builder var20 = var17.scheme(var19);
        Object var21 = a1.g.a(null);
        Uri$Builder var22 = var20.encodedAuthority(var21);
        String var23 = String.valueOf(var18);
        String var24 = "config/app/".concat(var23);
        Uri$Builder var25 = var22.path(var24);
        Uri$Builder var26 = var25.appendQueryParameter("platform", "android");
        this.X.X.s0.q.Z.n();
        String var27 = String.valueOf(130000L, "android");
        Uri$Builder var28 = var26.appendQueryParameter("gmp_version", var27);
        Uri$Builder var29 = var28.appendQueryParameter("runtime_version", "0");
        Uri var30 = var17.build();
        String var31 = var30.toString();
        URI var32 = new URI(var31);
        URL var33 = var32.toURL();
        d3.m(this.X.q.p0);
        String var34 = p0.D();
        a2 var35 = new a2(this.X, var34, var33, null, null, var16);
        this.X.q.p0.u(var35);
        return;
        d3.m(this.X.q.o0);
        String var36 = p0.D();
        v1 var37 = w1.m(var36);
        this.X.q.o0.o0.c("Failed to parse config URL. Not fetching. appId", var37, var31);
        return;
    }

    public final void z(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        z2 var1 = this.c();
        var1.i();
        this.l0();
        k.d(p0);
        if (p3 == null) {
        } else {
            w1 var3 = this.b();
            Integer var4 = Integer.valueOf(p3.length);
            var3.w0.b(var4, "onConfigFetched. Response size");
            b9.T(this.Y);
            this.Y.W();
            b9.T(this.Y);
            d2 var5 = this.Y.m0(p0);
            if (p1 != 200) {
                if (p1 != 204) {
                    if (p1 == 304) {
                    } else {
                    }
                }
            }
            if (p2 != null) { continue; }
            if (var5 == null) {
                w1 var6 = this.b();
                v1 var7 = w1.m(p0);
                var6.r0.b(var7, "App does not exist in onConfigFetched. appId");
            } else {
                if (1 == 0) {
                    if (p1 == 404) {
                    } else {
                        ax.nc.c var9 = this.g();
                        Class var10 = var9.getClass();
                        long var11 = System.currentTimeMillis();
                        var5.g(var11, p4);
                        b9.T(this.Y);
                        this.Y.n0(var5, false);
                        w1 var12 = this.b();
                        Integer var13 = Integer.valueOf(p1);
                        var12.w0.c("Fetching config failed. code, error", var13, p2);
                        b9.T(this.q);
                        this.q.i();
                        Object var14 = this.q.v0.put(p0, null);
                        ax.nc.c var15 = this.g();
                        Class var16 = var15.getClass();
                        long var17 = System.currentTimeMillis();
                        this.r0.r0.b(var17, var12.w0);
                        if (p1 != 503) {
                            if (p1 != 429) { break; }
                        }
                        ax.nc.c var18 = this.g();
                        Class var19 = var18.getClass();
                        long var20 = System.currentTimeMillis();
                        this.r0.p0.b(var20, var17);
                        this.L();
                    }
                }
                String var21 = b9.K("Last-Modified", p4);
                String var22 = b9.K("ETag", p4);
                if (p1 != 404) {
                    if (p1 == 304) {
                    } else {
                        b9.T(this.q);
                        this.q.w(p0, var21, var22, p3);
                    }
                }
                b9.T(this.q);
                f4 var23 = this.q.u(p0);
                if (var23 == null) {
                    b9.T(this.q);
                    this.q.w(p0, null, null, null);
                }
                ax.nc.c var24 = this.g();
                Class var25 = var24.getClass();
                long var26 = System.currentTimeMillis();
                var5.f(var26, p3);
                b9.T(this.Y);
                this.Y.n0(var5, false);
                if (p1 == 404) {
                    w1 var27 = this.b();
                    var27.t0.b(p0, "Config not found. Using empty config. appId");
                } else {
                    w1 var28 = this.b();
                    Integer var29 = Integer.valueOf(p1);
                    var28.w0.c("Successfully fetched config. Got network response. code, size", var29, var4);
                }
                b9.T(this.X);
                boolean var30 = this.X.m();
                if (var30) {
                    boolean var31 = this.J();
                    if (var31) {
                        this.q();
                    } else {
                        b9.T(this.X);
                        boolean var32 = this.X.m();
                        if (var32) {
                            b9.T(this.Y);
                            String var33 = var5.D();
                            boolean var34 = this.Y.o(var33);
                            if (var34) {
                                String var35 = var5.D();
                                this.t(var35);
                            } else {
                                this.L();
                            }
                        }
                    }
                }
                b9.T(this.Y);
                this.Y.X();
                b9.T(this.Y);
                this.Y.Y();
                this.C0 = false;
                this.M();
                return;
            }
            b9.T(this.Y);
            this.Y.Y();
            throw var8;
        }
        this.C0 = false;
        this.M();
        throw var2;
    }
}
