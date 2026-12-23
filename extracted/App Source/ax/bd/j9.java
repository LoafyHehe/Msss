// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.j9 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import ax.xc.i1;
import ax.y4.a;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public final class j9 extends g4 {

    public static final String[] r0;
    public static final String[] s0;
    public SecureRandom Y;
    public final AtomicLong Z;
    public int n0;
    public a$a o0;
    public Boolean p0;
    public Integer q0;

    static {
        j9.r0 = tmp;
        j9.s0 = tmp;
        return;
    }

    public j9(d3 p0) {
        super(p0);
        this.q0 = null;
        AtomicLong var1 = new AtomicLong(0L, r1);
        this.Z = var1;
        return;
    }

    public static long A(byte[] p0) {
        k.g(p0);
        if (p0.length > 0) {
            if ((p0.length + p0.length) >= 0) {
                if ((p0.length + p0.length) >= (p0.length + p0.length)) {
                    continue;
                }
            }
            return 0L;
        }
        u.k();
        return 0L;
    }

    public static boolean B(Context p0) {
        k.g(p0);
        if (Build$VERSION.SDK_INT >= 24) {
            boolean var1 = j9.C(p0, "com.google.android.gms.measurement.AppMeasurementJobService");
            return var1;
        }
        boolean var2 = j9.C(p0, "com.google.android.gms.measurement.AppMeasurementService");
        return var2;
    }

    public static boolean C(Context p0, String p1) {
        PackageManager var1 = p0.getPackageManager();
        if (var1 == null) {
        } else {
            ComponentName var2 = new ComponentName(p0, p1);
            ServiceInfo var3 = var1.getServiceInfo(var2, 0);
            if (var3 != null) {
                if (var3.enabled) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int E() {
        if (Build$VERSION.SDK_INT >= 30) {
            int var1 = SdkExtensions.getExtensionVersion(30);
            if (var1 > 3) {
                int var2 = SdkExtensions.getExtensionVersion(1000000);
                return var2;
            }
        }
        return 0;
    }

    public static boolean G(String p0) {
        Object var1 = a1.s0.a(null);
        boolean var2 = var1.equals("*");
        if (!var2) {
            String[] var3 = var1.split(",");
            List var4 = Arrays.asList(var3);
            boolean var5 = var4.contains(p0);
            if (var5) {
            } else {
                return false;
            }
        }
        return true;
    }

    public static boolean I(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (!var1) {
            boolean var2 = p0.startsWith("_");
            if (var2) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(String p0, String[] p1) {
        k.g(p1);
        if (0 < p1.length) {
            boolean var1 = Objects.equals(p0, p1[0]);
            if (var1) {
                return true;
            }
            continue;
        }
        return false;
    }

    public static byte[] O(Parcelable p0) {
        if (p0 == null) {
            return null;
        }
        Parcel var1 = Parcel.obtain();
        p0.writeToParcel(var1, 0);
        byte[] var2 = var1.marshall();
        var1.recycle();
        return var2;
        var1.recycle();
        throw var3;
    }

    public static ArrayList Z(List p0) {
        if (p0 == null) {
            ArrayList var1 = new ArrayList(0);
            return var1;
        }
        int var2 = p0.size();
        ArrayList var3 = new ArrayList(var2);
        Iterator var4 = p0.iterator();
        boolean var5 = var4.hasNext();
        if (var5) {
            Object var6 = var4.next();
            Bundle var7 = new Bundle();
            var7.putString("app_id", var6.q);
            var7.putString("origin", var6.X);
            var7.putLong("creation_timestamp", var6.Z, "origin");
            var7.putString("name", var6.Y.X);
            Object var8 = var6.Y.k();
            k.g(var8);
            k0.j(var7, var8);
            var7.putBoolean("active", var6.n0);
            if (var6.o0 != null) {
                var7.putString("trigger_event_name", var6.o0);
            }
            if (var6.p0 != null) {
                var7.putString("timed_out_event_name", var6.p0.q);
                if (var6.p0.X != null) {
                    Bundle var9 = var6.p0.X.u();
                    var7.putBundle("timed_out_event_params", var9);
                }
            }
            var7.putLong("trigger_timeout", var6.q0, "timed_out_event_params");
            if (var6.r0 != null) {
                var7.putString("triggered_event_name", var6.r0.q);
                if (var6.r0.X != null) {
                    Bundle var10 = var6.r0.X.u();
                    var7.putBundle("triggered_event_params", var10);
                }
            }
            var7.putLong("triggered_timestamp", var6.Y.Y, "triggered_event_params");
            var7.putLong("time_to_live", var6.s0, "triggered_event_params");
            if (var6.t0 != null) {
                var7.putString("expired_event_name", var6.t0.q);
                if (var6.t0.X != null) {
                    Bundle var11 = var6.t0.X.u();
                    var7.putBundle("expired_event_params", var11);
                }
            }
            boolean var12 = var3.add(var7);
            continue;
        }
        return var3;
    }

    public static boolean a0(Context p0) {
        k.g(p0);
        PackageManager var1 = p0.getPackageManager();
        if (var1 == null) {
        } else {
            ComponentName var2 = new ComponentName(p0, "com.google.android.gms.measurement.AppMeasurementReceiver");
            ActivityInfo var3 = var1.getReceiverInfo(var2, 0);
            if (var3 != null) {
                if (var3.enabled) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void b0(j6 p0, Bundle p1, boolean p2) {
        if (p1 != null) {
            if (p0 != null) {
                boolean var1 = p1.containsKey("_sc");
                if (var1) {
                    if (p2) {
                    } else {
                    }
                }
                if (p0.a != null) {
                    p1.putString("_sn", p0.a);
                } else {
                    p1.remove("_sn");
                }
                if (p0.b != null) {
                    p1.putString("_sc", p0.b);
                } else {
                    p1.remove("_sc");
                }
                p1.putLong("_si", p0.c, "_sc");
                return;
            }
        }
        if (p1 != null) {
            if (p0 == null) {
                if (p2) {
                    p1.remove("_sn");
                    p1.remove("_sc");
                    p1.remove("_si");
                }
            }
        }
        return;
    }

    public static final boolean d0(int p0, Bundle p1) {
        long var1 = p1.getLong("_err");
        if (r5 == 0) {
            p1.putLong("_err", var1, r2);
            return true;
        }
        return false;
    }

    public static boolean i0(String p0) {
        k.d(p0);
        char var1 = p0.charAt(0);
        if (var1 == 95) {
            boolean var2 = p0.equals("_ep");
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public static String n(String p0, int p1, boolean p2) {
        if (p0 == null) {
        } else {
            int var1 = p0.length();
            int var2 = p0.codePointCount(0, var1);
            if (var2 <= p1) { break; }
            if (p2) {
                int var3 = p0.offsetByCodePoints(0, p1);
                String var4 = p0.substring(0, var3);
                String var5 = var4.concat("...");
                return var5;
            }
        }
        return null;
    }

    public static boolean s0(Object p0) {
        if (!(p0 instanceof Parcelable[])) {
            if (!(p0 instanceof ArrayList)) {
                if ((p0 instanceof Bundle)) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static void y(i9 p0, String p1, int p2, String p3, String p4, int p5) {
        Bundle var1 = new Bundle();
        boolean var2 = j9.d0(p2, var1);
        boolean var3 = TextUtils.isEmpty(p3);
        if (!var3) {
            boolean var4 = TextUtils.isEmpty(p4);
            if (!var4) {
                var1.putString(p3, p4);
            }
        }
        if (p2 != 6) {
            if (p2 != 7) {
                if (p2 != 2) { break; }
            }
        }
        var1.putLong("_el", p2, 2);
        p0.k(p1, "_err", var1);
        return;
    }

    public static MessageDigest z() {
        if (0 < 2) {
            MessageDigest var1 = MessageDigest.getInstance("MD5");
            if (var1 == null) {
            } else {
                return var1;
            }
            continue;
        }
        return null;
    }

    public final a D() {
        if (this.o0 == null) {
            Class var1 = this.q.q.getClass();
            StringBuilder var2 = new StringBuilder("AdServicesInfo.version=");
            if (Build$VERSION.SDK_INT >= 33) {
                int var3 = b.a.a();
            } else {
            }
            var2.append(0);
            String var4 = var2.toString();
            int var5 = Log.d("MeasurementManager", var4);
            if (Build$VERSION.SDK_INT >= 33) {
                int var6 = b.a.a();
            } else {
            }
            if (0 >= 5) {
                d var7 = new d(this.q.q);
            } else {
                if (Build$VERSION.SDK_INT != 31) {
                    if (Build$VERSION.SDK_INT == 32) {
                    } else {
                    }
                }
                int var8 = a.a.a();
                if (var8 >= 9) {
                    b var9 = new b(this.q.q);
                    Object var10 = var9.invoke(this.q.q);
                    StringBuilder var11 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
                    if (Build$VERSION.SDK_INT != 31) {
                        if (Build$VERSION.SDK_INT != 32) { break; }
                    }
                    int var12 = a.a.a();
                    var11.append(var12);
                    String var13 = var11.toString();
                    int var14 = Log.d("MeasurementManager", var13);
                } else {
                }
            }
            if (0 != 0) {
                a$a var15 = new a$a(null);
            }
            this.o0 = var15;
            return var15;
        }
        return this.o0;
    }

    public final long F() {
        this.i();
        l1 var1 = this.q.q();
        String var2 = var1.o();
        boolean var3 = j9.G(var2);
        if (!var3) {
            return 0L;
        }
        if (Build$VERSION.SDK_INT < 30) {
        } else {
            int var4 = SdkExtensions.getExtensionVersion(30);
            if (var4 < 4) {
            } else {
                int var5 = j9.E();
                Object var6 = a1.m0.a(null);
                int var7 = var6.intValue();
                if (var5 < var7) {
                } else {
                }
            }
        }
        boolean var8 = this.H("android.permission.ACCESS_ADSERVICES_ATTRIBUTION");
        if (!var8) {
        }
        if (!var8) {
            if (this.p0 == null) {
                a var9 = this.D();
                if (var9 == null) {
                } else {
                    e var10 = var9.a();
                    Object var11 = var10.get(10000L, r10, TimeUnit.MILLISECONDS);
                    if (var11 != null) {
                        int var12 = var11.intValue();
                        if (var12 == 1) {
                        } else {
                            Boolean var17 = Boolean.valueOf(false);
                            this.p0 = var17;
                        }
                    }
                    d3.m(this.q.o0);
                    this.q.o0.r0.b(var18, "Measurement manager api exception");
                    this.p0 = Boolean.FALSE;
                    d3.m(this.q.o0);
                    this.q.o0.w0.b(var17, "Measurement manager api status result");
                    boolean var22 = this.p0.booleanValue();
                }
            }
            if (!var22) {
            }
        }
        if (this.p0 == null) {
            return 1L;
        }
        return 64L;
    }

    public final boolean H(String p0) {
        this.i();
        b var1 = c.a(this.q.q);
        int var2 = var1.a.checkCallingOrSelfPermission(p0);
        if (var2 == 0) {
            return true;
        }
        d3.m(this.q.o0);
        this.q.o0.v0.b(p0, "Permission not granted");
        return false;
    }

    public final boolean K(String p0, String p1) {
        boolean var1 = TextUtils.isEmpty(p1);
        if (!var1) {
            return true;
        }
        boolean var2 = TextUtils.isEmpty(p0);
        if (var2) {
            return false;
        }
        String var3 = this.q.Z.m("debug.firebase.analytics.app");
        boolean var4 = var3.equals(p0);
        return var4;
    }

    public final Bundle L(Bundle p0) {
        Bundle var1 = new Bundle();
        if (p0 != null) {
            Set var2 = p0.keySet();
            Iterator var3 = var2.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                Object var6 = p0.get(var5);
                Object var7 = this.p(var6, var5);
                if (var7 == null) {
                    d3.m(this.q.o0);
                    String var8 = this.q.s0.b(var5);
                    this.q.o0.t0.b(var8, "Param value can't be null");
                    continue;
                }
                this.x(var1, var5, var7);
                continue;
            }
        }
        return var1;
    }

    public final h0 M(String p0, Bundle p1, String p2, long p3, boolean p4) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1) {
            return null;
        }
        int var2 = this.o0(p0);
        if (var2 == 0) {
            if (p1 != null) {
                Bundle var3 = new Bundle(p1);
            } else {
                Bundle var4 = new Bundle();
            }
            var4.putString("_o", p2);
            List var5 = Collections.singletonList("_o");
            Bundle var6 = this.q(p0, var4, var5, true);
            if (p4) {
                Bundle var7 = this.L(var6);
            }
            k.g(var7);
            f0 var8 = new f0(var7);
            h0 var9 = new h0(p0, var8, p2, p3, r5);
            return var9;
        }
        d3.m(this.q.o0);
        String var10 = this.q.s0.c(p0);
        this.q.o0.o0.b(var10, "Invalid conditional property event name");
        l.n();
        return null;
    }

    public final boolean N(Context p0, String p1) {
        X500Principal var1 = new X500Principal("CN=Android Debug,O=Android,C=US");
        b var2 = c.a(p0);
        PackageInfo var3 = var2.b(64, p1);
        if (var3 != null) {
            if (var3.signatures != null) {
                if (var3.signatures.length > 0) {
                    CertificateFactory var4 = CertificateFactory.getInstance("X.509");
                    byte[] var5 = var3.signatures[0].toByteArray();
                    ByteArrayInputStream var6 = new ByteArrayInputStream(var5);
                    Certificate var7 = var4.generateCertificate(var6);
                    X500Principal var8 = var7.getSubjectX500Principal();
                    boolean var9 = var8.equals(var1);
                    return var9;
                    d3.m(this.q.o0);
                    this.q.o0.o0.b(var10, "Package name not found");
                    d3.m(this.q.o0);
                    this.q.o0.o0.b(var11, "Error obtaining certificate");
                }
            }
        }
        return true;
    }

    public final boolean P(int p0) {
        k7 var1 = this.q.o();
        int var2 = this.Q();
        if (var2 < (p0 / p0)) {
            if (var1.n0 != null) {
                boolean var3 = var1.n0.booleanValue();
                if (!var3) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public final int Q() {
        if (this.q0 == null) {
            Class var1 = g.b.getClass();
            PackageManager var2 = this.q.q.getPackageManager();
            PackageInfo var3 = var2.getPackageInfo("com.google.android.gms", 0);
            int var4 = Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            Integer var5 = Integer.valueOf((var3.versionCode / var3.versionCode));
            this.q0 = var5;
        }
        int var6 = var5.intValue();
        return var6;
    }

    public final void R(Bundle p0, long p1) {
        long var1 = p0.getLong("_et");
        if (r5 != 0) {
            d3.m(this.q.o0);
            Long var2 = Long.valueOf(var1, r2);
            this.q.o0.r0.b(var2, "Params already contained engagement");
        } else {
        }
        p0.putLong("_et", (p1 + 0L), r9);
        return;
    }

    public final void S(String p0, i1 p1) {
        Bundle var1 = new Bundle();
        var1.putString("r", p0);
        p1.W0(var1);
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var2, "Error returning string value to wrapper");
        return;
    }

    public final void T(i1 p0, long p1) {
        Bundle var1 = new Bundle();
        var1.putLong("r", p1, r5);
        p0.W0(var1);
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var2, "Error returning long value to wrapper");
        return;
    }

    public final void U(i1 p0, int p1) {
        Bundle var1 = new Bundle();
        var1.putInt("r", p1);
        p0.W0(var1);
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var2, "Error returning int value to wrapper");
        return;
    }

    public final void V(i1 p0, byte[] p1) {
        Bundle var1 = new Bundle();
        var1.putByteArray("r", p1);
        p0.W0(var1);
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var2, "Error returning byte array to wrapper");
        return;
    }

    public final void W(i1 p0, boolean p1) {
        Bundle var1 = new Bundle();
        var1.putBoolean("r", p1);
        p0.W0(var1);
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var2, "Error returning boolean value to wrapper");
        return;
    }

    public final void X(i1 p0, Bundle p1) {
        p0.W0(p1);
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var1, "Error returning bundle value to wrapper");
        return;
    }

    public final void Y(i1 p0, ArrayList p1) {
        Bundle var1 = new Bundle();
        var1.putParcelableArrayList("r", p1);
        p0.W0(var1);
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var2, "Error returning bundle list to wrapper");
        return;
    }

    public final String c0() {
        SecureRandom var1 = this.h0();
        var1.nextBytes(new byte[16]);
        BigInteger var2 = new BigInteger(1, new byte[16]);
        new Object[1][0] = var2;
        String var3 = String.format(Locale.US, "%032x", new Object[1]);
        return var3;
    }

    public final Object e0(int p0, Object p1, boolean p2, boolean p3) {
        if (p1 == null) {
        } else {
            if ((p1 instanceof Long)) { break; }
            if ((p1 instanceof Double)) {
                return p1;
            }
            if ((p1 instanceof Integer)) {
                int var1 = p1.intValue();
                Long var2 = Long.valueOf(var1, p1);
                return var2;
            }
            if ((p1 instanceof Byte)) {
                byte var3 = p1.byteValue();
                Long var4 = Long.valueOf(var3, p1);
                return var4;
            }
            if ((p1 instanceof Short)) {
                short var5 = p1.shortValue();
                Long var6 = Long.valueOf(var5, p1);
                return var6;
            }
            if ((p1 instanceof Boolean)) {
                boolean var7 = p1.booleanValue();
                if (1 != var7) {
                } else {
                }
                Long var8 = Long.valueOf(1L, 1);
                return var8;
            }
            if ((p1 instanceof Float)) {
                double var9 = p1.doubleValue();
                Double var10 = Double.valueOf(var9, p1);
                return var10;
            }
            if ((p1 instanceof String)) { break; }
            if ((p1 instanceof Character)) { break; }
            if ((p1 instanceof CharSequence)) {
            } else {
                if (p3) {
                    if (!(p1 instanceof Bundle[])) {
                        if (!(p1 instanceof Parcelable[])) { break; }
                    }
                    ArrayList var11 = new ArrayList();
                    if (0 < p1.length) {
                        if ((p1[0] instanceof Bundle)) {
                            Bundle var12 = this.L(p1[0]);
                            boolean var13 = var12.isEmpty();
                            if (!var13) {
                                boolean var14 = var11.add(var12);
                            }
                        }
                        continue;
                    }
                    int var15 = var11.size();
                    Object[] var16 = var11.toArray(new Bundle[var15]);
                    return var16;
                }
                return null;
            }
        }
        String var17 = p1.toString();
        String var18 = j9.n(var17, p0, p2);
        return var18;
        return p1;
    }

    public final int f0(String p0) {
        boolean var1 = "_ldl".equals(p0);
        if (var1) {
            return 2048;
        }
        boolean var2 = "_id".equals(p0);
        if (var2) {
            return 256;
        }
        boolean var3 = "_lgclid".equals(p0);
        if (var3) {
            return 100;
        }
        return 36;
    }

    public final long g0() {
        long var1 = this.Z.get();
        if (r5 == 0) {
            long var2 = System.nanoTime();
            Class var3 = this.q.t0.getClass();
            long var4 = System.currentTimeMillis();
            Random var5 = new Random((var2 ^ var4), 0L);
            long var6 = var5.nextLong();
            this.n0 = (this.n0 + this.n0);
            return (var6 + (this.n0 + this.n0));
            throw var7;
        }
        boolean var8 = this.Z.compareAndSet(-1L, r2, 1L, r4);
        long var9 = this.Z.getAndIncrement();
        return var9;
        throw var10;
    }

    public final SecureRandom h0() {
        this.i();
        if (this.Y == null) {
            SecureRandom var1 = new SecureRandom();
            this.Y = var1;
        }
        return var1;
    }

    public final boolean j() {
        return true;
    }

    public final Bundle j0(Uri p0) {
        if (p0 != null) {
            boolean var1 = p0.isHierarchical();
            if (var1) {
                String var2 = p0.getQueryParameter("utm_campaign");
                String var3 = p0.getQueryParameter("utm_source");
                String var4 = p0.getQueryParameter("utm_medium");
                String var5 = p0.getQueryParameter("gclid");
                String var6 = p0.getQueryParameter("gbraid");
                String var7 = p0.getQueryParameter("utm_id");
                String var8 = p0.getQueryParameter("dclid");
                String var9 = p0.getQueryParameter("srsltid");
                String var10 = p0.getQueryParameter("sfmc_id");
            } else {
                boolean var12 = TextUtils.isEmpty(null);
                if (var12) {
                    boolean var13 = TextUtils.isEmpty(null);
                    if (var13) {
                        boolean var14 = TextUtils.isEmpty(null);
                        if (var14) {
                            boolean var15 = TextUtils.isEmpty(null);
                            if (var15) {
                                boolean var16 = TextUtils.isEmpty(null);
                                if (!var16) { break; }
                                boolean var17 = TextUtils.isEmpty(null);
                                if (!var17) { break; }
                                boolean var18 = TextUtils.isEmpty(null);
                                if (!var18) { break; }
                                boolean var19 = TextUtils.isEmpty(null);
                                if (!var19) { break; }
                                boolean var20 = TextUtils.isEmpty(null);
                                if (var20) { break; }
                                return null;
                            }
                        }
                    }
                }
                Bundle var21 = new Bundle();
                boolean var22 = TextUtils.isEmpty(null);
                if (!var22) {
                    var21.putString("campaign", null);
                } else {
                }
                boolean var23 = TextUtils.isEmpty(null);
                if (!var23) {
                    var21.putString("source", null);
                }
                boolean var24 = TextUtils.isEmpty(null);
                if (!var24) {
                    var21.putString("medium", null);
                }
                boolean var25 = TextUtils.isEmpty(null);
                if (!var25) {
                    var21.putString("gclid", null);
                }
                boolean var26 = TextUtils.isEmpty(null);
                if (!var26) {
                    var21.putString("gbraid", null);
                }
                String var27 = p0.getQueryParameter("gad_source");
                boolean var28 = TextUtils.isEmpty(var27);
                if (!var28) {
                    var21.putString("gad_source", var27);
                }
                String var29 = p0.getQueryParameter("utm_term");
                boolean var30 = TextUtils.isEmpty(var29);
                if (!var30) {
                    var21.putString("term", var29);
                }
                String var31 = p0.getQueryParameter("utm_content");
                boolean var32 = TextUtils.isEmpty(var31);
                if (!var32) {
                    var21.putString("content", var31);
                }
                String var33 = p0.getQueryParameter("aclid");
                boolean var34 = TextUtils.isEmpty(var33);
                if (!var34) {
                    var21.putString("aclid", var33);
                }
                String var35 = p0.getQueryParameter("cp1");
                boolean var36 = TextUtils.isEmpty(var35);
                if (!var36) {
                    var21.putString("cp1", var35);
                }
                String var37 = p0.getQueryParameter("anid");
                boolean var38 = TextUtils.isEmpty(var37);
                if (!var38) {
                    var21.putString("anid", var37);
                }
                boolean var39 = TextUtils.isEmpty(null);
                if (!var39) {
                    var21.putString("campaign_id", null);
                }
                boolean var40 = TextUtils.isEmpty(null);
                if (!var40) {
                    var21.putString("dclid", null);
                }
                String var41 = p0.getQueryParameter("utm_source_platform");
                boolean var42 = TextUtils.isEmpty(var41);
                if (!var42) {
                    var21.putString("source_platform", var41);
                }
                String var43 = p0.getQueryParameter("utm_creative_format");
                boolean var44 = TextUtils.isEmpty(var43);
                if (!var44) {
                    var21.putString("creative_format", var43);
                }
                String var45 = p0.getQueryParameter("utm_marketing_tactic");
                boolean var46 = TextUtils.isEmpty(var45);
                if (!var46) {
                    var21.putString("marketing_tactic", var45);
                }
                boolean var47 = TextUtils.isEmpty(null);
                if (!var47) {
                    var21.putString("srsltid", null);
                }
                boolean var48 = TextUtils.isEmpty(null);
                if (!var48) {
                    var21.putString("sfmc_id", null);
                }
                Set var49 = p0.getQueryParameterNames();
                Iterator var50 = var49.iterator();
                boolean var51 = var50.hasNext();
                if (var51) {
                    Object var52 = var50.next();
                    boolean var53 = var52.startsWith("gad_");
                    if (!var53) { continue; }
                    String var54 = p0.getQueryParameter(var52);
                    boolean var55 = TextUtils.isEmpty(var54);
                    if (var55) { continue; }
                    var21.putString(var52, var54);
                    continue;
                }
                return var21;
            }
            d3.m(this.q.o0);
            this.q.o0.r0.b(var11, "Install referrer url isn't a hierarchical URI");
            return null;
        }
        return null;
    }

    public final boolean k0(String p0, String p1) {
        if (p1 == null) {
            d3.m(this.q.o0);
            this.q.o0.q0.b(p0, "Name is required and can't be null. Type");
            return false;
        }
        int var1 = p1.length();
        if (var1 == 0) {
            d3.m(this.q.o0);
            this.q.o0.q0.b(p0, "Name is required and can't be empty. Type");
            return false;
        }
        int var2 = p1.codePointAt(0);
        boolean var3 = Character.isLetter(var2);
        if (!var3) {
            d3.m(this.q.o0);
            this.q.o0.q0.c("Name must start with a letter. Type, name", p0, p1);
            return false;
        }
        int var4 = p1.length();
        int var5 = Character.charCount(var2);
        if (var5 < var4) {
            int var6 = p1.codePointAt(var5);
            if (var6 != 95) {
                boolean var7 = Character.isLetterOrDigit(var6);
                if (var7) {
                } else {
                    d3.m(this.q.o0);
                    this.q.o0.q0.c("Name must consist of letters, digits or _ (underscores). Type, name", p0, p1);
                    return false;
                }
            }
            int var8 = Character.charCount(var6);
            continue;
        }
        return true;
    }

    public final boolean l0(String p0, String p1) {
        if (p1 == null) {
            d3.m(this.q.o0);
            this.q.o0.q0.b(p0, "Name is required and can't be null. Type");
            return false;
        }
        int var1 = p1.length();
        if (var1 == 0) {
            d3.m(this.q.o0);
            this.q.o0.q0.b(p0, "Name is required and can't be empty. Type");
            return false;
        }
        int var2 = p1.codePointAt(0);
        boolean var3 = Character.isLetter(var2);
        if (!var3) {
            if (var2 == 95) {
            } else {
                d3.m(this.q.o0);
                this.q.o0.q0.c("Name must start with a letter or _ (underscore). Type, name", p0, p1);
                return false;
            }
        }
        int var4 = p1.length();
        int var5 = Character.charCount(var2);
        if (var5 < var4) {
            int var6 = p1.codePointAt(var5);
            if (var6 != 95) {
                boolean var7 = Character.isLetterOrDigit(var6);
                if (var7) {
                } else {
                    d3.m(this.q.o0);
                    this.q.o0.q0.c("Name must consist of letters, digits or _ (underscores). Type, name", p0, p1);
                    return false;
                }
            }
            int var8 = Character.charCount(var6);
            continue;
        }
        return true;
    }

    public final boolean m(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (!var1) {
            k.g(p0);
            boolean var2 = p0.matches("^1:\\d+:android:[a-f0-9]+$");
            if (!var2) {
                d3.m(this.q.o0);
                v1 var3 = w1.m(p0);
                this.q.o0.q0.b(var3, "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
                return false;
            }
            return true;
        }
        d3.m(this.q.o0);
        this.q.o0.q0.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
        return false;
    }

    public final boolean m0(String p0, String[] p1, String[] p2, String p3) {
        if (p3 == null) {
            d3.m(this.q.o0);
            this.q.o0.q0.b(p0, "Name is required and can't be null. Type");
            return false;
        }
        if (0 < 3) {
            boolean var1 = p3.startsWith(j9.r0[0]);
            if (var1) {
                d3.m(this.q.o0);
                this.q.o0.q0.c("Name starts with reserved prefix. Type, name", p0, p3);
                return false;
            }
            continue;
        }
        if (p1 != null) {
            boolean var2 = j9.J(p3, p1);
            if (var2) {
                if (p2 != null) {
                    boolean var3 = j9.J(p3, p2);
                    if (var3) { break; }
                }
                d3.m(this.q.o0);
                this.q.o0.q0.c("Name is reserved. Type, name", p0, p3);
                return false;
            }
        }
        return true;
    }

    public final boolean n0(String p0, int p1, String p2) {
        if (p2 == null) {
            d3.m(this.q.o0);
            this.q.o0.q0.b(p0, "Name is required and can't be null. Type");
            return false;
        }
        int var1 = p2.length();
        int var2 = p2.codePointCount(0, var1);
        if (var2 > p1) {
            d3.m(this.q.o0);
            Integer var3 = Integer.valueOf(p1);
            this.q.o0.q0.d("Name is too long. Type, maximum supported length, name", p0, var3, p2);
            return false;
        }
        return true;
    }

    public final int o(String p0, String p1, Object p2, Bundle p3, List p4, boolean p5, boolean p6) {
        this.i();
        boolean var1 = j9.s0(p2);
        if (var1) {
            if (!p6) { break; }
            boolean var2 = j9.J(p1, n4.Z);
            if (!var2) {
                return 20;
            }
            k7 var3 = this.q.o();
            var3.i();
            var3.j();
            boolean var4 = var3.p();
            if (!var4) {
            } else {
                d3.k(var3.q.r0);
                int var5 = var3.q.r0.Q();
                if (var5 < 200900) {
                    return 25;
                }
            }
            if ((p2 instanceof Parcelable[])) {
            } else {
                if (!(p2 instanceof ArrayList)) { break; }
                int var6 = p2.size();
            }
            if (var6 > 200) {
                d3.m(this.q.o0);
                Integer var7 = Integer.valueOf(var6);
                this.q.o0.t0.d("Parameter array is too long; discarded. Value kind, name, array length", "param", p1, var7);
                if ((p2 instanceof Parcelable[])) {
                    if (p2.length <= 200) { break; }
                    Object[] var8 = Arrays.copyOf(p2, 200);
                    p3.putParcelableArray(p1, var8);
                } else {
                    if ((p2 instanceof ArrayList)) {
                        int var9 = p2.size();
                        if (var9 > 200) {
                            List var10 = p2.subList(0, 200);
                            ArrayList var11 = new ArrayList(var10);
                            p3.putParcelableArrayList(p1, var11);
                            return 21;
                        }
                    }
                }
            }
        }
        boolean var12 = j9.I(p0);
        if (!var12) {
            boolean var13 = j9.I(p1);
            if (var13) {
            } else {
                Class var14 = this.q.Z.getClass();
            }
        }
        Class var15 = this.q.Z.getClass();
        int var16 = Math.max(500, 256);
        boolean var17 = this.t0("param", p1, var16, p2);
        if (var17) {
        } else {
            if (!p6) { break; }
            if ((p2 instanceof Bundle)) {
                this.u0(p0, p1, p2, p4, p5);
                return 17;
            }
            if ((p2 instanceof Parcelable[])) {
                if (0 >= p2.length) { break; }
                if (!(p2[0] instanceof Bundle)) {
                    d3.m(this.q.o0);
                    Class var18 = p2[0].getClass();
                    this.q.o0.t0.c("All Parcelable[] elements must be of type Bundle. Value type, name", var18, p1);
                } else {
                    this.u0(p0, p1, p2[0], p4, p5);
                    continue;
                    if ((p2 instanceof ArrayList)) {
                        int var19 = p2.size();
                        if (0 < var19) {
                            Object var20 = p2.get(0);
                            if (!(var20 instanceof Bundle)) {
                                d3.m(this.q.o0);
                                if (var20 == null) { break; }
                                Class var21 = var20.getClass();
                                this.q.o0.t0.c("All ArrayList elements must be of type Bundle. Value type, name", "null", p1);
                            } else {
                                this.u0(p0, p1, var20, p4, p5);
                                continue;
                                return 17;
                            }
                        }
                    }
                }
            }
        }
        return 4;
    }

    public final int o0(String p0) {
        boolean var1 = this.l0("event", p0);
        if (!var1) {
            return 2;
        }
        boolean var2 = this.m0("event", m4.X, m4.Y, p0);
        if (!var2) {
            return 13;
        }
        boolean var3 = this.n0("event", 40, p0);
        if (!var3) {
            return 2;
        }
        return 0;
    }

    public final Object p(Object p0, String p1) {
        boolean var1 = "_ev".equals(p1);
        if (var1) {
            Class var2 = this.q.Z.getClass();
            int var3 = Math.max(500, 256);
            Object var4 = this.e0(var3, p0, true, true);
            return var4;
        }
        boolean var5 = j9.I(p1);
        if (var5) {
            Class var6 = this.q.Z.getClass();
            int var7 = Math.max(500, 256);
        } else {
            Class var8 = this.q.Z.getClass();
        }
        Object var9 = this.e0(500, p0, false, true);
        return var9;
    }

    public final int p0(String p0) {
        boolean var1 = this.l0("user property", p0);
        if (!var1) {
            return 6;
        }
        boolean var2 = this.m0("user property", o4.X, null, p0);
        if (!var2) {
            return 15;
        }
        boolean var3 = this.n0("user property", 24, p0);
        if (!var3) {
            return 6;
        }
        return 0;
    }

    public final Bundle q(String p0, Bundle p1, List p2, boolean p3) {
        boolean var1 = j9.J(p0, m4.n0);
        if (p1 != null) {
            Bundle var2 = new Bundle(p1);
            d3.k(this.q.Z.q.r0);
            boolean var3 = this.q.Z.q.r0.P(201500000);
            if (var3) {
            } else {
            }
            Set var4 = p1.keySet();
            TreeSet var5 = new TreeSet(var4);
            Iterator var6 = var5.iterator();
            boolean var7 = var6.hasNext();
            if (var7) {
                Object var8 = var6.next();
                if (p2 != null) {
                    boolean var9 = p2.contains(var8);
                    if (!var9) {
                    } else {
                    }
                }
                if (!p3) {
                    int var10 = this.q0(var8);
                } else {
                }
                if (0 == 0) {
                    int var11 = this.r0(var8);
                }
                if (var11 != 0) {
                    if (var11 == 3) {
                    } else {
                    }
                    this.u(var2, var11, var8, null);
                    var2.remove(var8);
                } else {
                    Object var12 = p1.get(var8);
                    int var13 = this.o(p0, var8, var12, var2, p2, p3, var1);
                    if (var13 == 17) {
                        this.u(var2, 17, var8, Boolean.FALSE);
                    } else {
                        if (var13 != 0) {
                            boolean var14 = "_ev".equals(var8);
                            if (!var14) {
                                if (var13 != 21) { break; }
                                Object var15 = p1.get(var8);
                                this.u(var2, var13, var8, var15);
                                var2.remove(var8);
                                continue;
                            }
                        }
                    }
                    boolean var16 = j9.i0(var8);
                    if (!var16) { continue; }
                    if ((0 + 0) <= 25) { break; }
                    boolean var17 = this.q.Z.s(null, a1.g1);
                    if (var17) {
                        if (0 == 0) {
                        } else {
                        }
                    }
                    String var18 = String.valueOf(25);
                    int var19 = var18.length();
                    StringBuilder var20 = new StringBuilder((var19 + var19));
                    var20.append("Event can't contain more than ");
                    var20.append(25);
                    var20.append(" params");
                    String var21 = var20.toString();
                    d3.m(this.q.o0);
                    String var22 = this.q.s0.a(p0);
                    String var23 = this.q.s0.e(p1);
                    this.q.o0.q0.c(var21, var22, var23);
                    boolean var24 = j9.d0(5, var2);
                    var2.remove(var8);
                }
                continue;
                continue;
            }
            return var2;
        }
        return null;
    }

    public final int q0(String p0) {
        boolean var1 = this.k0("event param", p0);
        if (!var1) {
            return 3;
        }
        boolean var2 = this.m0("event param", null, null, p0);
        if (!var2) {
            return 14;
        }
        boolean var3 = this.n0("event param", 40, p0);
        if (!var3) {
            return 3;
        }
        return 0;
    }

    public final void r(x1 p0, int p1) {
        Set var1 = p0.d.keySet();
        TreeSet var2 = new TreeSet(var1);
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            boolean var6 = j9.i0(var5);
            if (!var6) { continue; }
            if ((0 + 0) <= p1) { continue; }
            boolean var7 = this.q.Z.s(null, a1.g1);
            if (var7) {
                if (0 != 0) { break; }
            }
            String var8 = String.valueOf(p1);
            int var9 = var8.length();
            StringBuilder var10 = new StringBuilder((var9 + var9));
            var10.append("Event can't contain more than ");
            var10.append(p1);
            var10.append(" params");
            String var11 = var10.toString();
            d3.m(this.q.o0);
            String var12 = this.q.s0.a(p0.a);
            String var13 = this.q.s0.e(p0.d);
            this.q.o0.q0.c(var11, var12, var13);
            boolean var14 = j9.d0(5, p0.d);
            p0.d.remove(var5);
            continue;
        }
        return;
    }

    public final int r0(String p0) {
        boolean var1 = this.l0("event param", p0);
        if (!var1) {
            return 3;
        }
        boolean var2 = this.m0("event param", null, null, p0);
        if (!var2) {
            return 14;
        }
        boolean var3 = this.n0("event param", 40, p0);
        if (!var3) {
            return 3;
        }
        return 0;
    }

    public final void s(Parcelable[] p0, int p1) {
        k.g(p0);
        if (0 < p0.length) {
            Set var1 = p0[0].keySet();
            TreeSet var2 = new TreeSet(var1);
            Iterator var3 = var2.iterator();
            boolean var4 = var3.hasNext();
            if (var4) {
                Object var5 = var3.next();
                boolean var6 = j9.i0(var5);
                if (!var6) { continue; }
                boolean var7 = j9.J(var5, n4.n0);
                if (var7) { continue; }
                if ((0 + 0) <= p1) { continue; }
                boolean var8 = this.q.Z.s(null, a1.g1);
                if (var8) {
                    if (0 != 0) { break; }
                }
                d3.m(this.q.o0);
                String var9 = String.valueOf(p1);
                int var10 = var9.length();
                StringBuilder var11 = new StringBuilder((var10 + var10));
                var11.append("Param can't contain more than ");
                var11.append(p1);
                var11.append(" item-scoped custom parameters");
                String var12 = var11.toString();
                String var13 = this.q.s0.b(var5);
                String var14 = this.q.s0.e(p0[0]);
                this.q.o0.q0.c(var12, var13, var14);
                boolean var15 = j9.d0(28, p0[0]);
                p0[0].remove(var5);
                continue;
            }
            continue;
        }
        return;
    }

    public final void t(Bundle p0, Bundle p1) {
        if (p1 == null) {
        } else {
            Set var1 = p1.keySet();
            Iterator var2 = var1.iterator();
            boolean var3 = var2.hasNext();
            if (var3) {
                Object var4 = var2.next();
                boolean var5 = p0.containsKey(var4);
                if (var5) { continue; }
                d3.k(this.q.r0);
                Object var6 = p1.get(var4);
                this.q.r0.x(p0, var4, var6);
                continue;
            }
        }
        return;
    }

    public final boolean t0(String p0, String p1, int p2, Object p3) {
        if (p3 == null) {
        } else {
            if (!(p3 instanceof Long)) {
                if (!(p3 instanceof Float)) {
                    if (!(p3 instanceof Integer)) {
                        if (!(p3 instanceof Byte)) {
                            if (!(p3 instanceof Short)) {
                                if ((p3 instanceof Boolean)) { break; }
                                if (!(p3 instanceof Double)) { break; }
                                if ((p3 instanceof String)) { break; }
                                if ((p3 instanceof Character)) { break; }
                                if (!(p3 instanceof CharSequence)) { break; }
                                return false;
                                String var1 = p3.toString();
                                int var2 = var1.length();
                                int var3 = var1.codePointCount(0, var2);
                                if (var3 <= p2) { break; }
                                d3.m(this.q.o0);
                                int var4 = var1.length();
                                Integer var5 = Integer.valueOf(var4);
                                this.q.o0.t0.d("Value is too long; discarded. Value kind, name, value length", p0, p1, var5);
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public final void u(Bundle p0, int p1, String p2, Object p3) {
        boolean var1 = j9.d0(p1, p0);
        if (var1) {
            String var2 = j9.n(p2, 40, true);
            p0.putString("_ev", var2);
            if (p3 != null) {
                if (!(p3 instanceof String)) {
                    if (!(p3 instanceof CharSequence)) { break; }
                }
                String var3 = p3.toString();
                int var4 = var3.length();
                p0.putLong("_el", 1, r1);
            }
        }
        return;
    }

    public final void u0(String p0, String p1, Bundle p2, List p3, boolean p4) {
        d3.k(this.q.Z.q.r0);
        boolean var1 = this.q.Z.q.r0.P(231100000);
        if (1 != var1) {
        } else {
        }
        Set var2 = p2.keySet();
        TreeSet var3 = new TreeSet(var2);
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5) {
            Object var6 = var4.next();
            if (p3 != null) {
                boolean var7 = p3.contains(var6);
                if (!var7) {
                } else {
                }
            }
            if (!p4) {
                int var8 = this.q0(var6);
            } else {
            }
            if (0 == 0) {
                int var9 = this.r0(var6);
            }
            if (var9 != 0) {
                if (var9 == 3) {
                }
                this.u(p2, var9, var6, var6);
                p2.remove(var6);
            } else {
                Object var10 = p2.get(var6);
                boolean var11 = j9.s0(var10);
                if (var11) {
                    d3.m(this.q.o0);
                    this.q.o0.t0.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", p0, p1, var6);
                } else {
                    Object var12 = p2.get(var6);
                    int var13 = this.o(p0, var6, var12, p2, p3, p4, false);
                }
                if (var13 != 0) {
                    boolean var14 = "_ev".equals(var6);
                    if (!var14) {
                        Object var15 = p2.get(var6);
                        this.u(p2, var13, var6, var15);
                        p2.remove(var6);
                    } else {
                        boolean var16 = j9.i0(var6);
                        if (var16) {
                            boolean var17 = j9.J(var6, n4.n0);
                            if (!var17) {
                                boolean var18 = this.P(231100000);
                                if (var18) { break; }
                                d3.m(this.q.o0);
                                String var19 = this.q.s0.a(p0);
                                String var20 = this.q.s0.e(p2);
                                this.q.o0.q0.c("Item array not supported on client's version of Google Play Services (Android Only)", var19, var20);
                                boolean var21 = j9.d0(23, p2);
                                p2.remove(var6);
                                if ((var17 + 0) <= 35) { break; }
                                boolean var22 = this.q.Z.s(null, a1.g1);
                                if (!var22) { break; }
                                if (0 != 0) { break; }
                                d3.m(this.q.o0);
                                String var23 = String.valueOf(35);
                                int var24 = var23.length();
                                StringBuilder var25 = new StringBuilder((var24 + var24));
                                var25.append("Item can't contain more than ");
                                var25.append(35);
                                var25.append(" item-scoped custom params");
                                String var26 = var25.toString();
                                String var27 = this.q.s0.a(p0);
                                String var28 = this.q.s0.e(p2);
                                this.q.o0.q0.c(var26, var27, var28);
                                boolean var29 = j9.d0(28, p2);
                                p2.remove(var6);
                                continue;
                                continue;
                            }
                        }
                    }
                }
            }
            continue;
        }
        return;
    }

    public final int v(Object p0, String p1) {
        boolean var1 = "_ldl".equals(p1);
        if (var1) {
            int var2 = this.f0(p1);
            boolean var3 = this.t0("user property referrer", p1, var2, p0);
        } else {
            int var4 = this.f0(p1);
            boolean var5 = this.t0("user property", p1, var4, p0);
        }
        if (var5) {
            return 0;
        }
        return 7;
    }

    public final Object w(Object p0, String p1) {
        boolean var1 = "_ldl".equals(p1);
        if (var1) {
            int var2 = this.f0(p1);
            Object var3 = this.e0(var2, p0, true, false);
            return var3;
        }
        int var4 = this.f0(p1);
        Object var5 = this.e0(var4, p0, false, false);
        return var5;
    }

    public final void x(Bundle p0, String p1, Object p2) {
        if (p0 == null) {
        } else {
            if ((p2 instanceof Long)) {
                long var1 = p2.longValue();
                p0.putLong(p1, var1, r1);
                return;
            }
            if ((p2 instanceof String)) {
                String var2 = String.valueOf(p2);
                p0.putString(p1, var2);
                return;
            }
            if ((p2 instanceof Double)) {
                double var3 = p2.doubleValue();
                p0.putDouble(p1, var3, r1);
                return;
            }
            if ((p2 instanceof Bundle[])) {
                p0.putParcelableArray(p1, p2);
                return;
            }
            if (p1 != null) {
                if (p2 != null) {
                    Class var4 = p2.getClass();
                    String var5 = var4.getSimpleName();
                } else {
                }
                d3.m(this.q.o0);
                String var6 = this.q.s0.b(p1);
                this.q.o0.t0.c("Not putting event parameter. Invalid value type. name, type", var6, null);
            }
        }
        return;
    }
}
