// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z5 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.os.Bundle;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public final class z5 extends d1 {

    public final o9 A0;
    public boolean B0;
    public e5 C0;
    public v5 D0;
    public b5 E0;
    public final i5 F0;
    public p5 Y;
    public w8 Z;
    public final CopyOnWriteArraySet n0;
    public boolean o0;
    public final AtomicReference p0;
    public final Object q0;
    public boolean r0;
    public int s0;
    public w4 t0;
    public t4 u0;
    public PriorityQueue v0;
    public boolean w0;
    public l4 x0;
    public final AtomicLong y0;
    public long z0;

    public z5(d3 p0) {
        super(p0);
        CopyOnWriteArraySet var1 = new CopyOnWriteArraySet();
        this.n0 = var1;
        Object var2 = new Object();
        this.q0 = var2;
        this.r0 = false;
        this.s0 = 1;
        this.B0 = true;
        Object var3 = new Object();
        var3.q = this;
        this.F0 = var3;
        AtomicReference var4 = new AtomicReference();
        this.p0 = var4;
        this.x0 = l4.c;
        this.z0 = -1L;
        AtomicLong var5 = new AtomicLong(0L, r2);
        this.y0 = var5;
        o9 var6 = new o9(p0);
        this.A0 = var6;
        return;
    }

    public final void A() {
        Context var1 = this.q.q.getApplicationContext();
        if ((var1 instanceof Application)) {
            if (this.Y != null) {
                Context var2 = this.q.q.getApplicationContext();
                var2.unregisterActivityLifecycleCallbacks(this.Y);
            }
        }
        return;
    }

    public final void B(Bundle p0, int p1, long p2) {
        this.j();
        if (0 < j4.X.q.length) {
            boolean var1 = p0.containsKey(j4.X.q[0].q);
            if (var1) {
                String var2 = p0.getString(j4.X.q[0].q);
                if (var2 != null) {
                    boolean var3 = var2.equals("granted");
                    if (var3) {
                    } else {
                        boolean var4 = var2.equals("denied");
                        if (var4) {
                        } else {
                        }
                    }
                    if (0 == 0) {
                    } else {
                        continue;
                    }
                }
            }
        }
        if (0 != 0) {
            d3.m(this.q.o0);
            this.q.o0.t0.b(null, "Ignoring invalid consent setting");
            d3.m(this.q.o0);
            this.q.o0.t0.a("Valid consent values are 'granted', 'denied'");
        }
        d3.m(this.q.p0);
        boolean var5 = this.q.p0.o();
        l4 var6 = l4.b(p1, p0);
        Collection var7 = var6.a.values();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            if (var10 == i4.X) { continue; }
            this.D(var6, var5);
        }
        z var11 = z.c(p1, p0);
        Collection var12 = var11.e.values();
        Iterator var13 = var12.iterator();
        boolean var14 = var13.hasNext();
        if (var14) {
            Object var15 = var13.next();
            if (var15 == i4.X) { continue; }
            this.C(var11, var5);
        }
        if (p0 == null) {
        } else {
            String var16 = p0.getString("ad_personalization");
            i4 var17 = l4.d(var16);
            int var18 = var17.ordinal();
            if (var18 != 2) {
                if (var18 != 3) {
                } else {
                }
            }
        }
        if (Boolean.FALSE != null) {
            if (p1 == -30) {
            } else {
            }
            if (var5) {
                String var19 = Boolean.FALSE.toString();
                this.t(p2, r2, var19, "app", "allow_personalized_ads");
                return;
            }
            String var20 = Boolean.FALSE.toString();
            this.s("app", "allow_personalized_ads", var20, false, p2, var15);
        }
        return;
    }

    public final void C(z p0, boolean p1) {
        l5 var1 = new l5(this, p0, 0);
        if (p1) {
            this.i();
            var1.run();
            return;
        }
        d3.m(this.q.p0);
        this.q.p0.r(var1);
        return;
    }

    public final void D(l4 p0, boolean p1) {
        this.j();
        if (p0.b != -10) {
            Object var1 = p0.a.get(k4.X);
            if (var1 == null) {
            }
            if (i4.X == i4.X) {
                Object var2 = p0.a.get(k4.Y);
                if (var2 == null) {
                }
                if (i4.X != i4.X) {
                } else {
                    d3.m(this.q.o0);
                    this.q.o0.t0.a("Ignoring empty consent settings");
                    return;
                }
            }
        }
        boolean var3 = l4.l(p0.b, this.x0.b);
        if (var3) {
            Set var4 = p0.a.keySet();
            Object[] var5 = var4.toArray(new k4[0]);
            if (0 < var5.length) {
                Object var6 = p0.a.get(var5[0]);
                Object var7 = this.x0.a.get(var5[0]);
                if (var6 == i4.Z) {
                    if (var7 != i4.Z) {
                    } else {
                        continue;
                    }
                }
            }
            boolean var8 = p0.i(k4.Y);
            if (var8) {
                boolean var9 = this.x0.i(k4.Y);
                if (!var9) {
                } else {
                    l4 var11 = p0.k(this.x0);
                    this.x0 = var11;
                    continue;
                    if (1 == 0) {
                        d3.m(this.q.o0);
                        this.q.o0.u0.b(var11, "Ignoring lower-priority consent settings, proposed settings");
                        return;
                    }
                    long var12 = this.y0.getAndIncrement();
                    if (0 != 0) {
                        this.p0.set(null);
                        m5 var13 = new m5(this, var11, var12, var5.length, 0);
                        if (p1) {
                            this.i();
                            var13.run();
                            return;
                        }
                        d3.m(this.q.p0);
                        this.q.p0.t(var13);
                        return;
                    }
                    n5 var14 = new n5(this, var11, var12, var5.length, 0);
                    if (p1) {
                        this.i();
                        var14.run();
                        return;
                    }
                    if (p0.b != 30) {
                        if (p0.b == -10) {
                        } else {
                            d3.m(this.q.p0);
                            this.q.p0.r(var14);
                            return;
                        }
                    }
                    d3.m(this.q.p0);
                    this.q.p0.t(var14);
                    return;
                }
            }
        }
        throw var10;
    }

    public final void E() {
        fd.a();
        boolean var1 = this.q.Z.s(null, a1.R0);
        if (var1) {
            d3.m(this.q.p0);
            boolean var2 = this.q.p0.o();
            if (!var2) {
                boolean var3 = c.o();
                if (!var3) {
                    this.j();
                    d3.m(this.q.o0);
                    this.q.o0.w0.a("Getting trigger URIs (FE)");
                    AtomicReference var4 = new AtomicReference();
                    d3.m(this.q.p0);
                    r5 var5 = new r5(this, var4);
                    Object var6 = this.q.p0.s(var4, 10000L, r5, "get trigger URIs", var5);
                    Object var7 = var4.get();
                    if (var7 == null) {
                        d3.m(this.q.o0);
                        this.q.o0.q0.a("Timed out waiting for get trigger URIs");
                        return;
                    }
                    d3.m(this.q.p0);
                    s5 var8 = new s5(this, var7);
                    this.q.p0.r(var8);
                    return;
                }
                d3.m(this.q.o0);
                this.q.o0.o0.a("Cannot get trigger URIs from main thread");
                return;
            }
            d3.m(this.q.o0);
            this.q.o0.o0.a("Cannot get trigger URIs from analytics worker thread");
        }
        return;
    }

    public final PriorityQueue F() {
        if (this.v0 == null) {
            Comparator var1 = Comparator$-CC.comparing(t5.a, u5.q);
            PriorityQueue var2 = new PriorityQueue(var1);
            this.v0 = var2;
            return var2;
        }
        return this.v0;
    }

    public final void G() {
        this.i();
        this.w0 = false;
        PriorityQueue var1 = this.F();
        boolean var2 = var1.isEmpty();
        if (!var2) {
            if (this.r0) {
            } else {
                PriorityQueue var3 = this.F();
                Object var4 = var3.poll();
                if (var4 != null) {
                    d3.k(this.q.r0);
                    a var5 = this.q.r0.D();
                    if (var5 != null) {
                        this.r0 = true;
                        d3.m(this.q.o0);
                        this.q.o0.w0.b(var4.q, "Registering trigger URI");
                        Uri var6 = Uri.parse(var4.q);
                        e var7 = var5.b(var6);
                        if (var7 == null) {
                            this.r0 = false;
                            PriorityQueue var8 = this.F();
                            boolean var9 = var8.add(var4);
                            return;
                        }
                        u4 var10 = new u4(this);
                        v4 var11 = new v4(this, var4);
                        c.a(var7, var11, var10);
                    }
                }
            }
        }
        return;
    }

    public final boolean l() {
        return false;
    }

    public final void m(l4 p0) {
        this.i();
        boolean var1 = p0.i(k4.Y);
        if (var1) {
            boolean var2 = p0.i(k4.X);
            if (!var2) {
            } else {
            }
        }
        k7 var3 = this.q.o();
        boolean var4 = var3.r();
        if (var4) {
            continue;
        }
        d3.m(this.q.p0);
        this.q.p0.i();
        if (0 != this.q.I0) {
            d3.m(this.q.p0);
            this.q.p0.i();
            this.q.I0 = false;
            d3.k(this.q.n0);
            this.q.n0.i();
            SharedPreferences var5 = this.q.n0.m();
            boolean var6 = var5.contains("measurement_enabled_from_api");
            if (var6) {
                SharedPreferences var7 = this.q.n0.m();
                boolean var8 = var7.getBoolean("measurement_enabled_from_api", true);
                Boolean var9 = Boolean.valueOf(var8);
            } else {
            }
            if (0 != 0) {
                if (0 != 0) {
                    boolean var10 = 0.booleanValue();
                    if (!var10) { break; }
                }
            }
            Boolean var11 = Boolean.valueOf(false);
            this.y(var11, false);
        }
        return;
    }

    public final void n(String p0, String p1, Bundle p2, boolean p3, boolean p4, long p5) {
        if (p2 == null) {
            Bundle var1 = new Bundle();
        } else {
        }
        boolean var2 = Objects.equals(p1, "screen_view");
        if (var2) {
            d3.l(this.q.u0);
            if (!this.q.u0.t0) {
                d3.m(this.q.u0.q.o0);
                this.q.u0.q.o0.t0.a("Cannot log screen view event when the app is in the background.");
                return;
            } else {
                String var4 = p2.getString("screen_name");
                if (var4 != null) {
                    int var5 = var4.length();
                    if (var5 > 0) {
                        int var6 = var4.length();
                        Class var7 = this.q.u0.q.Z.getClass();
                        if (var6 <= 500) { break; }
                    }
                    d3.m(this.q.u0.q.o0);
                    int var8 = var4.length();
                    Integer var9 = Integer.valueOf(var8);
                    this.q.u0.q.o0.t0.b(var9, "Invalid screen name length for screen view. Length");
                    return;
                }
                String var10 = p2.getString("screen_class");
                if (var10 != null) {
                    int var11 = var10.length();
                    if (var11 > 0) {
                        int var12 = var10.length();
                        Class var13 = this.q.u0.q.Z.getClass();
                        if (var12 <= 500) { break; }
                    }
                    d3.m(this.q.u0.q.o0);
                    int var14 = var10.length();
                    Integer var15 = Integer.valueOf(var14);
                    this.q.u0.q.o0.t0.b(var15, "Invalid screen class length for screen view. Length");
                    return;
                }
                if (var10 == null) {
                    if (this.q.u0.p0 == null) { break; }
                    String var16 = this.q.u0.p(this.q.u0.p0.X);
                }
                continue;
                if (this.q.u0.q0) {
                    if (this.q.u0.Y != null) {
                        this.q.u0.q0 = false;
                        boolean var17 = Objects.equals(this.q.u0.Y.b, var16);
                        boolean var18 = Objects.equals(this.q.u0.Y.a, var4);
                        if (var17) {
                            if (var18) {
                                d3.m(this.q.u0.q.o0);
                                this.q.u0.q.o0.t0.a("Ignoring call to log screen view event with duplicate parameters.");
                                return;
                            }
                        }
                    }
                }
                d3.m(this.q.u0.q.o0);
                if (var4 == null) {
                } else {
                }
                this.q.u0.q.o0.w0.c("Logging screen view with name, class", var4, var16);
                if (this.q.u0.Y == null) {
                } else {
                }
                d3.k(this.q.u0.q.r0);
                long var19 = this.q.u0.q.r0.g0();
                j6 var20 = new j6(var4, var19, r7, var16, p5, r10, 1);
                this.q.u0.Y = var20;
                this.q.u0.Z = this.q.u0.Y;
                this.q.u0.r0 = var20;
                Class var21 = this.q.u0.q.t0.getClass();
                long var22 = SystemClock.elapsedRealtime();
                d3.m(this.q.u0.q.p0);
                k6 var23 = new k6(this.q.u0, p2, var20, this.q.u0.Y, var22, r19);
                this.q.u0.q.p0.r(var23);
                return;
            }
            throw var3;
        }
        if (p4) {
            if (this.Z != null) {
                boolean var24 = j9.I(p1);
                if (!var24) { break; }
            }
        }
        if (p0 == null) {
        }
        Bundle var25 = new Bundle(p2);
        Set var26 = var25.keySet();
        Iterator var27 = var26.iterator();
        boolean var28 = var27.hasNext();
        if (var28) {
            Object var29 = var27.next();
            Object var30 = var25.get(var29);
            if ((var30 instanceof Bundle)) {
                Bundle var31 = new Bundle(var30);
                var25.putBundle(var29, var31);
                continue;
            }
            if ((var30 instanceof Parcelable[])) {
                if (0 >= var30.length) { continue; }
                if ((var30[0] instanceof Bundle)) {
                    Bundle var32 = new Bundle(var30[0]);
                    var30[0] = var32;
                }
                continue;
            }
            if (!(var30 instanceof List)) { continue; }
            int var33 = var30.size();
            if (0 >= var33) { continue; }
            Object var34 = var30.get(0);
            if ((var34 instanceof Bundle)) {
                Bundle var35 = new Bundle(var34);
                Object var36 = var30.set(0, var35);
            }
            continue;
        }
        d3.m(this.q.p0);
        c5 var37 = new c5(this, "app", p1, p5, r7, var25, p4, false, p3);
        this.q.p0.r(var37);
        return;
    }

    public final void o() {
        this.i();
        d3.m(this.q.o0);
        this.q.o0.v0.a("Handle tcf update.");
        d3.k(this.q.n0);
        SharedPreferences var1 = this.q.n0.n();
        HashMap var2 = new HashMap();
        Object var3 = a1.a1.a(null);
        boolean var4 = var3.booleanValue();
        if (var4) {
            AbstractMap$SimpleImmutableEntry var5 = new AbstractMap$SimpleImmutableEntry(u7.X, z7.q);
            AbstractMap$SimpleImmutableEntry var6 = new AbstractMap$SimpleImmutableEntry(u7.Y, z7.X);
            AbstractMap$SimpleImmutableEntry var7 = new AbstractMap$SimpleImmutableEntry(u7.Z, z7.q);
            AbstractMap$SimpleImmutableEntry var8 = new AbstractMap$SimpleImmutableEntry(u7.n0, z7.q);
            AbstractMap$SimpleImmutableEntry var9 = new AbstractMap$SimpleImmutableEntry(u7.o0, z7.X);
            AbstractMap$SimpleImmutableEntry var10 = new AbstractMap$SimpleImmutableEntry(u7.p0, z7.X);
            AbstractMap$SimpleImmutableEntry var11 = new AbstractMap$SimpleImmutableEntry(u7.q0, z7.X);
            new Map$Entry[7][0] = var5;
            new Map$Entry[7][1] = var6;
            new Map$Entry[7][2] = var7;
            new Map$Entry[7][3] = var8;
            new Map$Entry[7][4] = var9;
            new Map$Entry[7][5] = var10;
            new Map$Entry[7][6] = var11;
            y var12 = y.n(new Map$Entry[7]);
            z var13 = z.z("CH");
            boolean var14 = var1.contains("IABTCF_TCString");
            int var15 = var1.getInt("IABTCF_CmpSdkID", -1);
            int var16 = var1.getInt("IABTCF_PolicyVersion", -1);
            int var17 = var1.getInt("IABTCF_gdprApplies", -1);
            continue;
            int var18 = var1.getInt("IABTCF_PurposeOneTreatment", -1);
            int var19 = var1.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
            String var20 = a8.a(var1, "IABTCF_PublisherCC");
            y$a var21 = y.a();
            z var22 = var12.j();
            y0 var23 = var22.l();
            boolean var24 = var23.hasNext();
            if (var24) {
                Object var25 = var23.next();
                int var26 = var25.a();
                String var27 = String.valueOf(var26);
                int var28 = var27.length();
                StringBuilder var29 = new StringBuilder((var18 + var28));
                var29.append("IABTCF_PublisherRestrictions");
                var29.append(var26);
                String var30 = var29.toString();
                String var31 = a8.a(var1, var30);
                boolean var32 = TextUtils.isEmpty(var31);
                if (!var32) {
                    int var33 = var31.length();
                    if (var33 < 755) {
                    } else {
                        char var34 = var31.charAt(754);
                        int var35 = Character.digit(var34, 10);
                        if (var35 < 0) { break; }
                        v7[] var36 = v7.values();
                        if (var35 > var36.length) {
                        } else {
                            if (var35 != 0) {
                                if (var35 == 1) { break; }
                                if (var35 == 2) { break; }
                                continue;
                                continue;
                            }
                        }
                    }
                }
                y$a var37 = var21.f(var25, v7.X);
                continue;
            }
            y var38 = var21.c();
            String var39 = a8.a(var1, "IABTCF_PurposeConsents");
            String var40 = a8.a(var1, "IABTCF_VendorConsents");
            boolean var41 = TextUtils.isEmpty(var40);
            if (!var41) {
                int var42 = var40.length();
                if (var42 >= 755) {
                    char var43 = var40.charAt(754);
                    if (var43 == 49) {
                    } else {
                    }
                }
            }
            String var44 = a8.a(var1, "IABTCF_PurposeLegitimateInterests");
            String var45 = a8.a(var1, "IABTCF_VendorLegitimateInterests");
            boolean var46 = TextUtils.isEmpty(var45);
            if (!var46) {
                int var47 = var45.length();
                if (var47 >= 755) {
                    char var48 = var45.charAt(754);
                    if (var48 == 49) {
                    } else {
                    }
                }
            }
            new char[5][0] = 50;
            Object var49 = a1.b1.a(null);
            boolean var50 = var49.booleanValue();
            if (var50) {
                if (var14) {
                } else {
                    y var51 = y.k();
                }
            }
            Object var52 = var38.get(u7.X);
            Object var53 = var38.get(u7.Z);
            Object var54 = var38.get(u7.n0);
            Object var55 = var38.get(u7.o0);
            y$a var56 = y.a();
            y$a var57 = var56.f("Version", "2");
            if (1 != 0) {
            } else {
                continue;
            }
            y$a var58 = var57.f("VendorConsent", "0");
            if (1 != 0) {
            } else {
                continue;
            }
            y$a var59 = var58.f("VendorLegitimateInterest", "0");
            if (var17 != 1) {
            } else {
            }
            y$a var60 = var59.f("gdprApplies", "1");
            if (var19 != 1) {
            } else {
                continue;
            }
            y$a var61 = var60.f("EnableAdvertiserConsentMode", "0");
            String var62 = String.valueOf(var16);
            y$a var63 = var61.f("PolicyVersion", var62);
            String var64 = String.valueOf(var15);
            y$a var65 = var63.f("CmpSdkID", var64);
            if (var18 != 1) {
            } else {
            }
            y$a var66 = var65.f("PurposeOneTreatment", "1");
            y$a var67 = var66.f("PublisherCC", var20);
            if (var52 != null) {
                int var68 = var52.a();
            } else {
                int var69 = v7.n0.a();
            }
            String var70 = String.valueOf(var69);
            y$a var71 = var67.f("PublisherRestrictions1", var70);
            if (var53 != null) {
                int var72 = var53.a();
            } else {
                int var73 = v7.n0.a();
            }
            String var74 = String.valueOf(var73);
            y$a var75 = var71.f("PublisherRestrictions3", var74);
            if (var54 != null) {
                int var76 = var54.a();
            } else {
                int var77 = v7.n0.a();
            }
            String var78 = String.valueOf(var77);
            y$a var79 = var75.f("PublisherRestrictions4", var78);
            if (var55 != null) {
                int var80 = var55.a();
            } else {
                int var81 = v7.n0.a();
            }
            String var82 = String.valueOf(var81);
            y$a var83 = var79.f("PublisherRestrictions7", var82);
            String var84 = a8.d(u7.X, var39, var44);
            String var85 = a8.d(u7.Z, var39, var44);
            String var86 = a8.d(u7.n0, var39, var44);
            String var87 = a8.d(u7.o0, var39, var44);
            y var88 = y.l("Purpose1", var84, "Purpose3", var85, "Purpose4", var86, "Purpose7", var87);
            y$a var89 = var83.i(var88);
            boolean var90 = a8.b(u7.X, var12, var38, var13, new char[5], var19, var17, var18, var20, var39, var44, false, false);
            if (1 != var90) {
            } else {
                continue;
            }
            boolean var91 = a8.b(u7.Z, var12, var38, var13, new char[5], var19, var17, var18, var20, var39, var44, false, false);
            if (1 != var91) {
            } else {
                continue;
            }
            boolean var92 = a8.b(u7.n0, var12, var38, var13, new char[5], var19, var17, var18, var20, var39, var44, false, false);
            if (1 != var92) {
            } else {
                continue;
            }
            boolean var93 = a8.b(u7.o0, var12, var38, var13, new char[5], var19, var17, var18, var20, var39, var44, false, false);
            if (1 != var93) {
            } else {
            }
            String var94 = new String(new char[5]);
            y var95 = y.m("AuthorizePurpose1", "0", "AuthorizePurpose3", "0", "AuthorizePurpose4", "0", "AuthorizePurpose7", "1", "PurposeDiagnostics", var94);
            y$a var96 = var89.i(var95);
            y var97 = var96.c();
            y7 var98 = new y7(var97);
        } else {
            String var99 = a8.a(var1, "IABTCF_VendorConsents");
            boolean var100 = "".equals(var99);
            if (!var100) {
                int var101 = var99.length();
                if (var101 > 754) {
                    char var102 = var99.charAt(754);
                    String var103 = String.valueOf(var102);
                    Object var104 = var2.put("GoogleConsent", var103);
                }
            }
            int var105 = var1.getInt("IABTCF_gdprApplies", -1);
            if (var105 != -1) {
                String var106 = String.valueOf(var105);
                Object var107 = var2.put("gdprApplies", var106);
            }
            int var108 = var1.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
            if (var108 != -1) {
                String var109 = String.valueOf(var108);
                Object var110 = var2.put("EnableAdvertiserConsentMode", var109);
            }
            int var111 = var1.getInt("IABTCF_PolicyVersion", -1);
            if (var111 != -1) {
                String var112 = String.valueOf(var111);
            }
        }
        // ... (194 additional opcodes)
    }

    public final void p(String p0, String p1, Bundle p2) {
        this.i();
        Class var1 = this.q.t0.getClass();
        long var2 = System.currentTimeMillis();
        this.q(var2, r3, p2, p0, p1);
        return;
    }

    public final void q(long p0, Bundle p1, String p2, String p3) {
        this.i();
        if (this.Z != null) {
            boolean var1 = j9.I(p3);
            if (!var1) { break; }
        }
        this.r(p2, p3, p0, r4, p1, true, false, 1);
        return;
    }

    public final void r(String p0, String p1, long p2, Bundle p3, boolean p4, boolean p5, boolean p6) {
        k.d(p0);
        k.g(p3);
        this.i();
        this.j();
        boolean var1 = this.q.a();
        if (var1) {
            l1 var2 = this.q.q();
            if (var2.t0 != null) {
                boolean var3 = var2.t0.contains(p1);
                if (var3) {
                } else {
                    d3.m(this.q.o0);
                    this.q.o0.v0.c("Dropping non-safelisted event. event name, origin", p1, p0);
                    return;
                }
            }
            if (!this.o0) {
                this.o0 = true;
                if (!this.q.X) {
                    ClassLoader var4 = this.q.q.getClassLoader();
                    Class var5 = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, var4);
                } else {
                    Class var6 = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                    new Class[1][0] = Context.class;
                    Method var7 = var6.getDeclaredMethod("initialize", new Class[1]);
                    new Object[1][0] = this.q.q;
                    Object var8 = var7.invoke(null, new Object[1]);
                    d3.m(this.q.o0);
                    this.q.o0.r0.b(var9, "Failed to invoke Tag Manager's initialize() method");
                }
                d3.m(this.q.o0);
                this.q.o0.u0.a("Tag Manager is not found and thus will not be used");
            } else {
            }
            boolean var11 = this.q.Z.s(null, a1.h1);
            if (!var11) {
                boolean var12 = "_cmp".equals(p1);
                if (var12) {
                    boolean var13 = p3.containsKey("gclid");
                    if (var13) {
                        String var14 = p3.getString("gclid");
                        Class var15 = this.q.t0.getClass();
                        long var16 = System.currentTimeMillis();
                        this.t(var16, null, var14, "auto", "_lgclid");
                    } else {
                    }
                }
            }
            if (p4) {
                boolean var17 = j9.s0[0].equals(p1);
                if (!var17) {
                    d3.k(this.q.r0);
                    d3.k(this.q.n0);
                    Bundle var18 = this.q.n0.H0.a();
                    this.q.r0.t(p3, var18);
                } else {
                }
            }
            if (!p6) {
                boolean var19 = "_iap".equals(p1);
                if (!var19) {
                    d3.k(this.q.r0);
                    boolean var20 = this.q.r0.k0("event", p1);
                    if (!var20) {
                    } else {
                        boolean var21 = this.q.r0.m0("event", m4.X, m4.Y, p1);
                        if (!var21) {
                        } else {
                            boolean var22 = this.q.r0.n0("event", 40, p1);
                            if (!var22) {
                                continue;
                            }
                        }
                    }
                    if (0 != 0) {
                        d3.m(this.q.o0);
                        String var23 = this.q.s0.a(p1);
                        this.q.o0.q0.b(var23, "Invalid public event name. Event will not be logged (FE)");
                        d3.k(this.q.r0);
                        String var24 = j9.n(p1, 40, true);
                        if (p1 != null) {
                            int var25 = p1.length();
                        } else {
                        }
                        j9.y(this.F0, null, 0, "_ev", var24, 0);
                        return;
                    }
                }
            }
            d3.l(this.q.u0);
            j6 var26 = this.q.u0.o(false);
            if (var26 != null) {
                boolean var27 = p3.containsKey("_sc");
                if (!var27) {
                    var26.d = true;
                }
            }
            if (p4) {
                if (!p6) {
                } else {
                }
            }
            j9.b0(var26, p3, false);
            boolean var28 = "am".equals(p0);
            boolean var29 = j9.I(p1);
            if (p4) {
                if (this.Z != null) {
                    if (!var29) {
                        if (var28) {
                        } else {
                            d3.m(this.q.o0);
                            String var30 = this.q.s0.a(p1);
                            String var31 = this.q.s0.e(p3);
                            this.q.o0.v0.c("Passing event to registered event handler (FE)", var30, var31);
                            k.g(this.Z);
                            Class var32 = this.Z.getClass();
                            this.Z.q.Z(p2, var30, p3, p0, p1);
                            if (this.Z.X.e == null) { break; }
                            d3.m(this.Z.X.e.o0);
                            this.Z.X.e.o0.r0.b(var33, "Event interceptor threw exception");
                            continue;
                        }
                    }
                }
            }
            boolean var34 = this.q.h();
            if (!var34) {
            } else {
                d3.k(this.q.r0);
                int var35 = this.q.r0.o0(p1);
                if (var35 != 0) {
                    d3.m(this.q.o0);
                    String var36 = this.q.s0.a(p1);
                    this.q.o0.q0.b(var36, "Invalid event name. Event will not be logged (FE)");
                    String var37 = j9.n(p1, 40, true);
                    if (p1 != null) {
                        int var38 = p1.length();
                    } else {
                    }
                    d3.k(this.q.r0);
                    j9.y(this.F0, null, var35, "_ev", var37, 0);
                    return;
                }
                List var39 = Arrays.asList(void);
                List var40 = DesugarCollections.unmodifiableList(var39);
                Bundle var41 = this.q.r0.q(p1, p3, var40, p6);
                k.g(var41);
                d3.l(this.q.u0);
                j6 var42 = this.q.u0.o(false);
                if (var42 != null) {
                    boolean var43 = "_ae".equals(p1);
                    if (var43) {
                        d3.l(this.q.q0);
                        Class var44 = this.q.q0.o0.d.q.t0.getClass();
                        long var45 = SystemClock.elapsedRealtime();
                        this.q.q0.o0.b = var45;
                        if (var45 <= 0) { break; }
                        this.q.r0.R(var41, (var45 - this.q.q0.o0.b), "_o");
                    } else {
                    }
                }
                boolean var46 = "auto".equals(p0);
                if (!var46) {
                    boolean var47 = "_ssr".equals(p1);
                    if (var47) {
                        String var48 = var41.getString("_ffr");
                        if (var48 != null) {
                            String var49 = var48.trim();
                            boolean var50 = var49.isEmpty();
                            if (var50) {
                            } else {
                                if (var48 == null) { break; }
                                String var51 = var48.trim();
                            }
                        }
                        d3.k(this.q.r0.q.n0);
                        String var52 = this.q.r0.q.n0.E0.a();
                        boolean var53 = Objects.equals(null, var52);
                        if (!var53) {
                            d3.k(this.q.r0.q.n0);
                            this.q.r0.q.n0.E0.b(null);
                        } else {
                            d3.m(this.q.r0.q.o0);
                            this.q.r0.q.o0.v0.a("Not logging duplicate session_start_with_rollout event");
                            return;
                            boolean var54 = "_ae".equals(p1);
                            if (var54) {
                                d3.k(this.q.r0.q.n0);
                                String var55 = this.q.r0.q.n0.E0.a();
                                boolean var56 = TextUtils.isEmpty(var55);
                                if (var56) { break; }
                                var41.putString("_ffr", var55);
                            }
                        }
                    }
                }
                ArrayList var57 = new ArrayList();
                boolean var58 = var57.add(var41);
                boolean var59 = this.q.Z.s(null, a1.V0);
                if (var59) {
                    d3.l(this.q.q0);
                    this.q.q0.i();
                } else {
                    d3.k(this.q.n0);
                    boolean var60 = this.q.n0.B0.a();
                }
                d3.k(this.q.n0);
                long var61 = this.q.n0.y0.a();
                if (this.q.Z > 0) {
                    boolean var62 = this.q.n0.s(p2, var29);
                    if (var62) {
                        if (var60) {
                            d3.m(this.q.o0);
                            this.q.o0.w0.a("Current session is expired, remove the session number, ID, and engagement time");
                            Class var63 = this.q.t0.getClass();
                            long var64 = System.currentTimeMillis();
                            this.t(var64, var29, null, "auto", "_sid");
                            long var65 = System.currentTimeMillis();
                            this.t(var65, var29, null, "auto", "_sno");
                            long var66 = System.currentTimeMillis();
                        }
                    }
                }
            }
        }
        // ... (187 additional opcodes)
    }

    public final void s(String p0, String p1, Object p2, boolean p3, long p4) {
        if (p3) {
            d3.k(this.q.r0);
            int var1 = this.q.r0.p0(p1);
        } else {
            d3.k(this.q.r0);
            boolean var2 = this.q.r0.k0("user property", p1);
            if (!var2) {
            } else {
                boolean var3 = this.q.r0.m0("user property", o4.X, null, p1);
                if (!var3) {
                } else {
                    boolean var4 = this.q.r0.n0("user property", 24, p1);
                    if (!var4) {
                        continue;
                    }
                }
            }
        }
        if (0 != 0) {
            d3.k(this.q.r0);
            String var5 = j9.n(p1, 24, true);
            if (p1 != null) {
                int var6 = p1.length();
            }
            d3.k(this.q.r0);
            j9.y(this.F0, null, 0, "_ev", var5, var6);
            return;
        }
        if (p0 == null) {
        } else {
        }
        if (p2 != null) {
            d3.k(this.q.r0);
            int var7 = this.q.r0.v(p2, p1);
            if (var7 != 0) {
                d3.k(this.q.r0);
                String var8 = j9.n(p1, 24, true);
                if (!(p2 instanceof String)) {
                    if (!(p2 instanceof CharSequence)) { break; }
                }
                String var9 = p2.toString();
                int var10 = var9.length();
                d3.k(this.q.r0);
                j9.y(this.F0, null, var7, "_ev", var8, var10);
                return;
            }
            d3.k(this.q.r0);
            Object var11 = this.q.r0.w(p2, p1);
            if (var11 != null) {
                d3.m(this.q.p0);
                d5 var12 = new d5(this, p0, p1, var11, p4, this.F0);
                this.q.p0.r(var12);
            }
            return;
        }
        d3.m(this.q.p0);
        d5 var13 = new d5(this, p0, p1, null, p4, this.F0);
        this.q.p0.r(var13);
        return;
    }

    public final void t(long p0, Object p1, String p2, String p3) {
        k.d(p2);
        k.d(p3);
        this.i();
        this.j();
        boolean var1 = "allow_personalized_ads".equals(p3);
        if (var1) {
            if ((p1 instanceof String)) {
                boolean var2 = TextUtils.isEmpty(p1);
                if (!var2) {
                    String var3 = p1.toLowerCase(Locale.ENGLISH);
                    boolean var4 = "false".equals(var3);
                    if (1 != var4) {
                    } else {
                    }
                    Long var5 = Long.valueOf(1L, r9);
                    d3.k(this.q.n0);
                    if (r10 == 0) {
                    }
                    this.q.n0.v0.b("true");
                } else {
                    if (p1 == null) {
                        d3.k(this.q.n0);
                        this.q.n0.v0.b("unset");
                    } else {
                    }
                }
            }
            d3.m(this.q.o0);
            this.q.o0.w0.c("Setting user property(FE)", "non_personalized_ads(_npa)", p1);
        } else {
            continue;
        }
        boolean var6 = this.q.a();
        if (!var6) {
            d3.m(this.q.o0);
            this.q.o0.w0.a("User property not set since app measurement is disabled");
            return;
        }
        boolean var7 = this.q.h();
        if (!var7) {
            return;
        }
        f9 var8 = new f9(p0, r9, p1, p3, p2);
        k7 var9 = this.q.o();
        var9.i();
        var9.j();
        var9.u();
        o1 var10 = var9.q.n();
        Class var11 = var10.getClass();
        Parcel var12 = Parcel.obtain();
        g9.a(var8, var12);
        byte[] var13 = var12.marshall();
        var12.recycle();
        if (var13.length > 131072) {
            d3.m(var10.q.o0);
            var10.q.o0.p0.a("User property too long for local database. Sending directly to service");
        } else {
            boolean var14 = var10.p(1, var13);
        }
        l9 var15 = var9.y(true);
        u6 var16 = new u6(var9, var15, var14, var8);
        var9.w(var16);
        return;
    }

    public final void u() {
        this.i();
        this.j();
        boolean var1 = this.q.h();
        if (!var1) {
        } else {
            Class var2 = this.q.Z.q.getClass();
            Boolean var3 = this.q.Z.u("google_analytics_deferred_deep_link_enabled");
            if (var3 != null) {
                boolean var4 = var3.booleanValue();
                if (var4) {
                    d3.m(this.q.o0);
                    this.q.o0.v0.a("Deferred Deep Link feature enabled.");
                    d3.m(this.q.p0);
                    w5 var5 = new w5(this);
                    this.q.p0.r(var5);
                }
            }
            k7 var6 = this.q.o();
            var6.i();
            var6.j();
            l9 var7 = var6.y(true);
            var6.u();
            boolean var8 = var6.q.Z.s(null, a1.d1);
            o1 var9 = var6.q.n();
            boolean var10 = var9.p(3, new byte[0]);
            n3 var11 = new n3(var6, var7, 1);
            var6.w(var11);
            this.B0 = false;
            d3.k(this.q.n0);
            this.q.n0.i();
            SharedPreferences var12 = this.q.n0.m();
            String var13 = var12.getString("previous_os_version", null);
            b0 var14 = this.q.n0.q.p();
            var14.k();
            boolean var15 = TextUtils.isEmpty(Build$VERSION.RELEASE);
            if (!var15) {
                boolean var16 = Build$VERSION.RELEASE.equals(var13);
                if (!var16) {
                    SharedPreferences var17 = this.q.n0.m();
                    SharedPreferences$Editor var18 = var17.edit();
                    SharedPreferences$Editor var19 = var18.putString("previous_os_version", Build$VERSION.RELEASE);
                    var18.apply();
                }
            }
            boolean var20 = TextUtils.isEmpty(var13);
            if (!var20) {
                b0 var21 = this.q.p();
                var21.k();
                boolean var22 = var13.equals(Build$VERSION.RELEASE);
                if (!var22) {
                    Bundle var23 = new Bundle();
                    var23.putString("_po", var13);
                    this.p("auto", "_ou", var23);
                }
            }
        }
        return;
    }

    public final void v(Bundle p0, long p1) {
        k.g(p0);
        Bundle var1 = new Bundle(p0);
        String var2 = var1.getString("app_id");
        boolean var3 = TextUtils.isEmpty(var2);
        if (!var3) {
            d3.m(this.q.o0);
            this.q.o0.r0.a("Package name should be null when calling setConditionalUserProperty");
        }
        var1.remove("app_id");
        Object var4 = k0.k(var1, "app_id", String.class, null);
        Object var5 = k0.k(var1, "origin", String.class, null);
        Object var6 = k0.k(var1, "name", String.class, null);
        Object var7 = k0.k(var1, "value", Object.class, null);
        Object var8 = k0.k(var1, "trigger_event_name", String.class, null);
        Long var9 = Long.valueOf(0L, r8);
        Object var10 = k0.k(var1, "trigger_timeout", Long.class, var9);
        Object var11 = k0.k(var1, "timed_out_event_name", String.class, null);
        Object var12 = k0.k(var1, "timed_out_event_params", Bundle.class, null);
        Object var13 = k0.k(var1, "triggered_event_name", String.class, null);
        Object var14 = k0.k(var1, "triggered_event_params", Bundle.class, null);
        Object var15 = k0.k(var1, "time_to_live", Long.class, var9);
        Object var16 = k0.k(var1, "expired_event_name", String.class, null);
        Object var17 = k0.k(var1, "expired_event_params", Bundle.class, null);
        String var18 = var1.getString("name");
        k.d(var18);
        String var19 = var1.getString("origin");
        k.d(var19);
        Object var20 = var1.get("value");
        k.g(var20);
        var1.putLong("creation_timestamp", p1, r15);
        String var21 = var1.getString("name");
        Object var22 = var1.get("value");
        d3.k(this.q.r0);
        int var23 = this.q.r0.p0(var21);
        if (var23 == 0) {
            d3.k(this.q.r0);
            int var24 = this.q.r0.v(var22, var21);
            if (var24 == 0) {
                Object var25 = this.q.r0.w(var22, var21);
                if (var25 == null) {
                    d3.m(this.q.o0);
                    String var26 = this.q.s0.c(var21);
                    this.q.o0.o0.c("Unable to normalize conditional user property value", var26, var22);
                    return;
                }
                k0.j(var1, var25);
                long var27 = var1.getLong("trigger_timeout");
                String var28 = var1.getString("trigger_event_name");
                boolean var29 = TextUtils.isEmpty(var28);
                if (!var29) {
                    if (var29 <= 0) {
                        if (var29 >= 0) { break; }
                    }
                    d3.m(this.q.o0);
                    String var30 = this.q.s0.c(var21);
                    Long var31 = Long.valueOf(var27, var25);
                    this.q.o0.o0.c("Invalid conditional user property timeout", var30, var31);
                    return;
                }
                long var32 = var1.getLong("time_to_live");
                if (var29 <= 0) {
                    if (var29 < 0) {
                    } else {
                        d3.m(this.q.p0);
                        a3 var33 = new a3(this, var1, 1);
                        this.q.p0.r(var33);
                        return;
                    }
                }
                d3.m(this.q.o0);
                String var34 = this.q.s0.c(var21);
                Long var35 = Long.valueOf(var32, var25);
                this.q.o0.o0.c("Invalid conditional user property time to live", var34, var35);
                return;
            }
            d3.m(this.q.o0);
            String var36 = this.q.s0.c(var21);
            this.q.o0.o0.c("Invalid conditional user property value", var36, var22);
            return;
        }
        d3.m(this.q.o0);
        String var37 = this.q.s0.c(var21);
        this.q.o0.o0.b(var37, "Invalid conditional user property name");
        return;
    }

    public final void w(String p0, String p1, Bundle p2) {
        Class var1 = this.q.t0.getClass();
        long var2 = System.currentTimeMillis();
        k.d(p0);
        Bundle var3 = new Bundle();
        var3.putString("name", p0);
        var3.putLong("creation_timestamp", var2, r2);
        if (p1 != null) {
            var3.putString("expired_event_name", p1);
            var3.putBundle("expired_event_params", p2);
        }
        d3.m(this.q.p0);
        b3 var4 = new b3(this, var3, 1);
        this.q.p0.r(var4);
        return;
    }

    public final void x(l4 p0, long p1, boolean p2) {
        this.i();
        this.j();
        d3.k(this.q.n0);
        l4 var1 = this.q.n0.p();
        if (r6 <= 0) {
            boolean var2 = l4.l(var1.b, p0.b);
            if (!var2) {
            } else {
                d3.m(this.q.o0);
                this.q.o0.u0.b(p0, "Dropped out-of-date consent setting, proposed settings");
                return;
            }
        }
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var3 = this.q.n0.m();
        int var4 = var3.getInt("consent_source", 100);
        boolean var5 = l4.l(p0.b, var4);
        if (var5) {
            SharedPreferences var6 = this.q.n0.m();
            SharedPreferences$Editor var7 = var6.edit();
            String var8 = p0.g();
            SharedPreferences$Editor var9 = var7.putString("consent_settings", var8);
            SharedPreferences$Editor var10 = var7.putInt("consent_source", p0.b);
            var7.apply();
            d3.m(this.q.o0);
            this.q.o0.w0.b(p0, "Setting storage consent(FE)");
            this.z0 = p1;
            k7 var11 = this.q.o();
            boolean var12 = var11.s();
            if (var12) {
                k7 var13 = this.q.o();
                var13.i();
                var13.j();
                c2 var14 = new c2(var13, 1);
                var13.w(var14);
            } else {
                k7 var15 = this.q.o();
                var15.i();
                var15.j();
                boolean var16 = var15.r();
                if (var16) {
                    l9 var17 = var15.y(false);
                    f3 var18 = new f3(var15, var17);
                    var15.w(var18);
                }
            }
            if (p2) {
                k7 var19 = this.q.o();
                AtomicReference var20 = new AtomicReference();
                var19.m(var20);
            }
            return;
        }
        d3.m(this.q.o0);
        Integer var21 = Integer.valueOf(p0.b);
        this.q.o0.u0.b(var21, "Lower precedence consent source ignored, proposed source");
        return;
    }

    public final void y(Boolean p0, boolean p1) {
        this.i();
        this.j();
        d3.m(this.q.o0);
        this.q.o0.v0.b(p0, "Setting app measurement enabled (FE)");
        d3.k(this.q.n0);
        this.q.n0.i();
        SharedPreferences var1 = this.q.n0.m();
        SharedPreferences$Editor var2 = var1.edit();
        if (p0 != null) {
            boolean var3 = p0.booleanValue();
            SharedPreferences$Editor var4 = var2.putBoolean("measurement_enabled", var3);
        } else {
            SharedPreferences$Editor var5 = var2.remove("measurement_enabled");
        }
        var2.apply();
        if (p1) {
            this.q.n0.i();
            SharedPreferences var6 = this.q.n0.m();
            SharedPreferences$Editor var7 = var6.edit();
            if (p0 != null) {
                boolean var8 = p0.booleanValue();
                SharedPreferences$Editor var9 = var7.putBoolean("measurement_enabled_from_api", var8);
            } else {
                SharedPreferences$Editor var10 = var7.remove("measurement_enabled_from_api");
            }
            var7.apply();
        }
        d3.m(this.q.p0);
        this.q.p0.i();
        if (!this.q.I0) {
            if (p0 != null) {
                boolean var11 = p0.booleanValue();
                if (!var11) {
                } else {
                    return;
                }
            }
        }
        this.z();
        return;
    }

    public final void z() {
        this.i();
        d3.k(this.q.n0);
        String var1 = this.q.n0.v0.a();
        if (var1 != null) {
            boolean var2 = "unset".equals(var1);
            if (var2) {
                Class var3 = this.q.t0.getClass();
                long var4 = System.currentTimeMillis();
                this.t(var4, this.q.t0, null, "app", "_npa");
            } else {
                boolean var5 = "true".equals(var1);
                if (1 != var5) {
                } else {
                }
                Long var6 = Long.valueOf(1L, var1);
                Class var7 = this.q.t0.getClass();
                long var8 = System.currentTimeMillis();
                this.t(var8, this.q.t0, var6, "app", "_npa");
            }
        }
        boolean var9 = this.q.a();
        if (var9) {
            if (this.B0) {
                d3.m(this.q.o0);
                this.q.o0.v0.a("Recording app launch after enabling measurement for the first time (FE)");
                this.u();
                d3.l(this.q.q0);
                this.q.q0.n0.a();
                d3.m(this.q.p0);
                y4 var10 = new y4(this, 0);
                this.q.p0.r(var10);
                return;
            }
        }
        d3.m(this.q.o0);
        this.q.o0.v0.a("Updating Scion state (FE)");
        k7 var11 = this.q.o();
        var11.i();
        var11.j();
        l9 var12 = var11.y(true);
        a7 var13 = new a7(var11, var12);
        var11.w(var13);
        return;
    }
}
