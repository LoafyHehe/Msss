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
        new g4(p0);
        new g4(p0).q0 = 0;
        new AtomicLong(0L, r1);
        new g4(p0).Z = new AtomicLong(0L, r1);
        return;
    }

    public static long A(byte[] p0) {
        k.g(p0);
        if (r0 <= 0) {
            // jump to target [offset 26]
        }
        if (r0 < 0) {
            // jump to target [offset 20]
        }
        if (r0 < r4) {
            // jump to target [offset 15]
        }
        return 0L;
        u.k();
        return 0L;
    }

    public static boolean B(Context p0) {
        k.g(p0);
        if (Build$VERSION.SDK_INT < 24) {
            // jump to target [offset 9]
        }
        boolean var5 = j9.C(p0, "com.google.android.gms.measurement.AppMeasurementJobService");
        return var5;
        boolean var7 = j9.C(var5, "com.google.android.gms.measurement.AppMeasurementService");
        return var7;
    }

    public static boolean C(Context p0, String p1) {
        PackageManager var1 = p0.getPackageManager();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        new ComponentName(p0, p1);
        ServiceInfo var6 = var1.getServiceInfo(new ComponentName(p0, p1), 0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 8]
        }
        if (var6.enabled == null || var6.enabled == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static int E() {
        if (Build$VERSION.SDK_INT < 30) {
            // jump to target [offset 17]
        }
        int var4 = SdkExtensions.getExtensionVersion(30);
        if (var4 <= 3) {
            // jump to target [offset 10]
        }
        int var8 = SdkExtensions.getExtensionVersion(1000000);
        return var8;
        return 0;
    }

    public static boolean G(String p0) {
        Object var1 = a1.s0.a(0);
        boolean var2 = var1.equals("*");
        if (var2 != null && var2 != 0) {
            // jump to target [offset 21]
        }
        String[] var6 = var1.split(",");
        List var7 = Arrays.asList(var6);
        boolean var8 = var7.contains(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean I(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        boolean var5 = p0.startsWith("_");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean J(String p0, String[] p1) {
        k.g(p1);
        if (0 >= r2) {
            // jump to target [offset 15]
        }
        boolean var5 = Objects.equals(p0, p1[idx]);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static byte[] O(Parcelable p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Parcel var5 = Parcel.obtain();
        0.writeToParcel(var5, 0);
        byte[] var7 = var5.marshall();
        var5.recycle();
        return var7;
        var5.recycle();
        throw var7;
    }

    public static ArrayList Z(List p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 9]
        }
        new ArrayList(0);
        return new ArrayList(0);
        int var6 = new ArrayList(0).size();
        new ArrayList(var6);
        Iterator var8 = new ArrayList(0).iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 171]
        }
        Object var13 = var8.next();
        new Bundle();
        new Bundle().putString("app_id", var13.q);
        new Bundle().putString("origin", var13.X);
        new Bundle().putLong("creation_timestamp", var13.Z, "origin");
        new Bundle().putString("name", var13.Y.X);
        Object var19 = var13.Y.k();
        k.g(var19);
        k0.j(new Bundle(), var19);
        new Bundle().putBoolean("active", var13.n0);
        if (var13.o0 == null || var13.o0 == 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString("trigger_event_name", var13.o0);
        if (var13.p0 == null || var13.p0 == 0) {
            // jump to target [offset 22]
        }
        new Bundle().putString("timed_out_event_name", var13.p0.q);
        if (var13.p0.X == null || var13.p0.X == 0) {
            // jump to target [offset 11]
        }
        Bundle var34 = var13.p0.X.u();
        new Bundle().putBundle("timed_out_event_params", var34);
        new Bundle().putLong("trigger_timeout", var13.q0, "timed_out_event_params");
        if (var13.r0 == null || var13.r0 == 0) {
            // jump to target [offset 22]
        }
        new Bundle().putString("triggered_event_name", var13.r0.q);
        if (var13.r0.X == null || var13.r0.X == 0) {
            // jump to target [offset 11]
        }
        Bundle var44 = var13.r0.X.u();
        new Bundle().putBundle("triggered_event_params", var44);
        new Bundle().putLong("triggered_timestamp", var13.Y.Y, "triggered_event_params");
        new Bundle().putLong("time_to_live", var13.s0, "triggered_event_params");
        if (var13.t0 == null || var13.t0 == 0) {
            // jump to target [offset 22]
        }
        new Bundle().putString("expired_event_name", var13.t0.q);
        if (var13.t0.X == null || var13.t0.X == 0) {
            // jump to target [offset 11]
        }
        Bundle var55 = var13.t0.X.u();
        new Bundle().putBundle("expired_event_params", var55);
        boolean var57 = new ArrayList(var6).add(new Bundle());
        return new ArrayList(var6);
    }

    public static boolean a0(Context p0) {
        k.g(p0);
        PackageManager var2 = p0.getPackageManager();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        new ComponentName(p0, "com.google.android.gms.measurement.AppMeasurementReceiver");
        ActivityInfo var7 = var2.getReceiverInfo(new ComponentName(p0, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        if (var7.enabled == null || var7.enabled == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static void b0(j6 p0, Bundle p1, boolean p2) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 43]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 41]
        }
        boolean var7 = p1.containsKey("_sc");
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 6]
        }
        p1.putString("_sn", p0.a);
        p1.remove("_sn");
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 6]
        }
        p1.putString("_sc", p0.b);
        p1.remove("_sc");
        p1.putLong("_si", p0.c, "_sc");
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 15]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 13]
        }
        if (p0.b == null || p0.b == 0) {
            // jump to target [offset 11]
        }
        p1.remove(p0.c);
        p1.remove("_sc");
        p1.remove("_si");
        return;
    }

    public static final boolean d0(int p0, Bundle p1) {
        long var1 = p1.getLong("_err");
        if (r5 != null && r5 != 0) {
            // jump to target [offset 8]
        }
        p1.putLong("_err", var1, r2);
        return 1;
        return 0;
    }

    public static boolean i0(String p0) {
        k.d(p0);
        char var2 = p0.charAt(0);
        if (var2 != 95) {
            // jump to target [offset 12]
        }
        boolean var6 = p0.equals("_ep");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static String n(String p0, int p1, boolean p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        int var4 = p0.length();
        int var5 = p0.codePointCount(0, var4);
        if (var5 <= p1) {
            // jump to target [offset 20]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 17]
        }
        int var12 = p0.offsetByCodePoints(0, p1);
        String var13 = p0.substring(0, var12);
        String var14 = var13.concat("...");
        return var14;
        return 0;
    }

    public static boolean s0(Object p0) {
        if ((p0 instanceof Parcelable[]) != null && (p0 instanceof Parcelable[]) != 0) {
            // jump to target [offset 13]
        }
        if ((p0 instanceof ArrayList) != null && (p0 instanceof ArrayList) != 0) {
            // jump to target [offset 9]
        }
        if ((p0 instanceof Bundle) == null || (p0 instanceof Bundle) == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static void y(i9 p0, String p1, int p2, String p3, String p4, int p5) {
        new Bundle();
        boolean var2 = j9.d0(p2, new Bundle());
        boolean var3 = TextUtils.isEmpty(p3);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 11]
        }
        boolean var7 = TextUtils.isEmpty(p4);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 5]
        }
        new Bundle().putString(p3, p4);
        if (p2 == 6) {
            // jump to target [offset 8]
        }
        if (p2 == 7) {
            // jump to target [offset 5]
        }
        if (p2 != 2) {
            // jump to target [offset 8]
        }
        new Bundle().putLong("_el", p2, 2);
        p0.k(p1, "_err", new Bundle());
        return;
    }

    public static MessageDigest z() {
        if (0 >= 2) {
            // jump to target [offset 15]
        }
        MessageDigest var4 = MessageDigest.getInstance("MD5");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return var4;
        return 0;
    }

    public final a D() {
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 137]
        }
        Class var4 = this.q.q.getClass();
        new StringBuilder("AdServicesInfo.version=");
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 7]
        }
        int var9 = b.a.a();
        StringBuilder var10 = new StringBuilder("AdServicesInfo.version=").append(0);
        String var11 = new StringBuilder("AdServicesInfo.version=").toString();
        int var12 = Log.d("MeasurementManager", var11);
        if (Build$VERSION.SDK_INT < 33) {
            // jump to target [offset 7]
        }
        int var16 = b.a.a();
        if (0 < 5) {
            // jump to target [offset 8]
        }
        new d(this.q.q);
        if (Build$VERSION.SDK_INT == 31) {
            // jump to target [offset 7]
        }
        if (Build$VERSION.SDK_INT != 32) {
            // jump to target [offset 3]
        }
        int var27 = a.a.a();
        if (var27 < 9) {
            // jump to target [offset 44]
        }
        new b(this.q.q);
        Object var32 = new b(this.q.q).invoke(this.q.q);
        new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
        if (Build$VERSION.SDK_INT == 31) {
            // jump to target [offset 4]
        }
        if (Build$VERSION.SDK_INT != 32) {
            // jump to target [offset 6]
        }
        int var40 = a.a.a();
        StringBuilder var41 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=").append(var40);
        String var42 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=").toString();
        int var43 = Log.d("MeasurementManager", var42);
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        new a$a(0);
        this.o0 = new a$a(0);
        return new a$a(0);
        return 0;
    }

    public final long F() {
        this.i();
        l1 var2 = this.q.q();
        String var3 = var2.o();
        boolean var4 = j9.G(var3);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0L;
        if (Build$VERSION.SDK_INT >= 30) {
            // jump to target [offset 5]
        }
        int var12 = SdkExtensions.getExtensionVersion(4L);
        if (var12 >= 4) {
            // jump to target [offset 5]
        }
        int var16 = j9.E();
        Object var17 = a1.m0.a(0);
        int var18 = var17.intValue();
        if (var16 >= var18) {
            // jump to target [offset 5]
        }
        boolean var22 = this.H("android.permission.ACCESS_ADSERVICES_ATTRIBUTION");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 5]
        }
        if (var22 != null && var22 != 0) {
            // jump to target [offset 98]
        }
        if (this.p0 != null && this.p0 != 0) {
            // jump to target [offset 84]
        }
        a var32 = this.D();
        if (var32 != null && var32 != 0) {
            // jump to target [offset 3]
        }
        e var36 = var32.a();
        Object var37 = var36.get(10000L, r10, TimeUnit.MILLISECONDS);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 19]
        }
        int var41 = var37.intValue();
        if (var41 != 1) {
            // jump to target [offset 12]
        }
        Boolean var45 = Boolean.valueOf(1);
        this.p0 = var45;
        d3.m(this.q.o0);
        this.q.o0.r0.b(var37, "Measurement manager api exception");
        this.p0 = Boolean.FALSE;
        d3.m(this.q.o0);
        this.q.o0.w0.b(var45, "Measurement manager api status result");
        boolean var52 = this.p0.booleanValue();
        if (var52 != null && var52 != 0) {
            // jump to target [offset 4]
        }
        if (this.p0 != null && this.p0 != 0) {
            // jump to target [offset 5]
        }
        return 1L;
        return 64L;
    }

    public final boolean H(String p0) {
        this.i();
        b var2 = c.a(this.q.q);
        int var3 = var2.a.checkCallingOrSelfPermission(p0);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        d3.m(this.q.o0);
        this.q.o0.v0.b(1, "Permission not granted");
        return 0;
    }

    public final boolean K(String p0, String p1) {
        boolean var1 = TextUtils.isEmpty(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var6 = TextUtils.isEmpty(1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var11 = this.q.Z.m("debug.firebase.analytics.app");
        boolean var12 = var11.equals(0);
        return var12;
    }

    public final Bundle L(Bundle p0) {
        new Bundle();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 59]
        }
        Set var5 = p0.keySet();
        Iterator var6 = var5.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 45]
        }
        Object var11 = var6.next();
        Object var12 = p0.get(var11);
        Object var13 = this.p(var12, var11);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 25]
        }
        d3.m(this.q.o0);
        String var18 = this.q.s0.b(var11);
        this.q.o0.t0.b(var18, "Param value can't be null");
        this.x(new Bundle(), var18, "Param value can't be null");
        return new Bundle();
    }

    public final h0 M(String p0, Bundle p1, String p2, long p3, boolean p4) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var6 = this.o0(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 52]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 8]
        }
        new Bundle(p1);
        new Bundle();
        new Bundle().putString("_o", p2);
        List var16 = Collections.singletonList("_o");
        Bundle var17 = this.q(p0, new Bundle(), var16, 1);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 6]
        }
        Bundle var21 = this.L(var17);
        k.g(var21);
        new f0(var21);
        new h0(p0, new f0(var21), p2, p3, r5);
        return new h0(p0, new f0(var21), p2, p3, r5);
        d3.m(this.q.o0);
        String var27 = this.q.s0.c(p0);
        this.q.o0.o0.b(var27, "Invalid conditional property event name");
        l.n();
        return p0;
    }

    public final boolean N(Context p0, String p1) {
        new X500Principal("CN=Android Debug,O=Android,C=US");
        b var2 = c.a(p0);
        PackageInfo var3 = var2.b(64, p1);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 71]
        }
        if (var3.signatures == null || var3.signatures == 0) {
            // jump to target [offset 67]
        }
        if (p1 <= 0) {
            // jump to target [offset 64]
        }
        CertificateFactory var13 = CertificateFactory.getInstance("X.509");
        byte[] var14 = var3.signatures[idx].toByteArray();
        new ByteArrayInputStream(var14);
        Certificate var16 = var13.generateCertificate(new ByteArrayInputStream(var14));
        X500Principal var17 = var16.getSubjectX500Principal();
        boolean var18 = var17.equals(new X500Principal("CN=Android Debug,O=Android,C=US"));
        return var18;
        d3.m(this.q.o0);
        this.q.o0.o0.b(var18, "Package name not found");
        d3.m("Package name not found".o0);
        "Package name not found".o0.o0.b(var18, "Error obtaining certificate");
        return 1;
    }

    public final boolean P(int p0) {
        k7 var1 = this.q.o();
        int var2 = this.Q();
        if (var2 >= p0) {
            // jump to target [offset 13]
        }
        if (var1.n0 == null || var1.n0 == 0) {
            // jump to target [offset 9]
        }
        boolean var9 = var1.n0.booleanValue();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public final int Q() {
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 44]
        }
        Class var4 = g.b.getClass();
        PackageManager var5 = this.q.q.getPackageManager();
        PackageInfo var6 = var5.getPackageInfo("com.google.android.gms", 0);
        int var7 = Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
        Integer var8 = Integer.valueOf(var6.versionCode);
        this.q0 = var8;
        int var10 = var8.intValue();
        return var10;
    }

    public final void R(Bundle p0, long p1) {
        long var1 = p0.getLong("_et");
        if (r5 == null || r5 == 0) {
            // jump to target [offset 23]
        }
        d3.m(this.q.o0);
        Long var6 = Long.valueOf(var1, r2);
        this.q.o0.r0.b(var6, "Params already contained engagement");
        p0.putLong("_et", p1, r9);
        return;
    }

    public final void S(String p0, i1 p1) {
        new Bundle();
        new Bundle().putString("r", p0);
        p1.W0(new Bundle());
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(p0, "Error returning string value to wrapper");
        return;
    }

    public final void T(i1 p0, long p1) {
        new Bundle();
        new Bundle().putLong("r", p1, r5);
        p0.W0(new Bundle());
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(p0, "Error returning long value to wrapper");
        return;
    }

    public final void U(i1 p0, int p1) {
        new Bundle();
        new Bundle().putInt("r", p1);
        p0.W0(new Bundle());
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(p0, "Error returning int value to wrapper");
        return;
    }

    public final void V(i1 p0, byte[] p1) {
        new Bundle();
        new Bundle().putByteArray("r", p1);
        p0.W0(new Bundle());
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(p0, "Error returning byte array to wrapper");
        return;
    }

    public final void W(i1 p0, boolean p1) {
        new Bundle();
        new Bundle().putBoolean("r", p1);
        p0.W0(new Bundle());
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(p0, "Error returning boolean value to wrapper");
        return;
    }

    public final void X(i1 p0, Bundle p1) {
        p0.W0(p1);
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(p0, "Error returning bundle value to wrapper");
        return;
    }

    public final void Y(i1 p0, ArrayList p1) {
        new Bundle();
        new Bundle().putParcelableArrayList("r", p1);
        p0.W0(new Bundle());
        return;
        d3.m(this.q.o0);
        this.q.o0.r0.b(p0, "Error returning bundle list to wrapper");
        return;
    }

    public final String c0() {
        SecureRandom var1 = this.h0();
        var1.nextBytes(new byte[16]);
        new BigInteger(1, new byte[16]);
        array[idx] = new BigInteger(1, new byte[16]);
        String var5 = String.format(Locale.US, "%032x", new Object[1]);
        return var5;
    }

    public final Object e0(int p0, Object p1, boolean p2, boolean p3) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        if ((p1 instanceof Long) != null && (p1 instanceof Long) != 0) {
            // jump to target [offset 173]
        }
        if ((p1 instanceof Double) == null || (p1 instanceof Double) == 0) {
            // jump to target [offset 3]
        }
        return p1;
        if ((p1 instanceof Integer) == null || (p1 instanceof Integer) == 0) {
            // jump to target [offset 14]
        }
        int var14 = p1.intValue();
        Long var15 = Long.valueOf(var14, p1);
        return var15;
        if ((p1 instanceof Byte) == null || (p1 instanceof Byte) == 0) {
            // jump to target [offset 14]
        }
        byte var20 = p1.byteValue();
        Long var21 = Long.valueOf(var20, p1);
        return var21;
        if ((p1 instanceof Short) == null || (p1 instanceof Short) == 0) {
            // jump to target [offset 14]
        }
        short var26 = p1.shortValue();
        Long var27 = Long.valueOf(var26, p1);
        return var27;
        if ((p1 instanceof Boolean) == null || (p1 instanceof Boolean) == 0) {
            // jump to target [offset 21]
        }
        boolean var32 = p1.booleanValue();
        if (1 == var32) {
            // jump to target [offset 5]
        }
        Long var36 = Long.valueOf(1L, 1);
        return var36;
        if ((1 instanceof Float) == null || (1 instanceof Float) == 0) {
            // jump to target [offset 13]
        }
        double var41 = 1.doubleValue();
        Double var42 = Double.valueOf(var41, 1);
        return var42;
        if ((1 instanceof String) != null && (1 instanceof String) != 0) {
            // jump to target [offset 69]
        }
        if ((1 instanceof Character) != null && (1 instanceof Character) != 0) {
            // jump to target [offset 65]
        }
        if ((1 instanceof CharSequence) == null || (1 instanceof CharSequence) == 0) {
            // jump to target [offset 3]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 56]
        }
        if ((1 instanceof Bundle[]) != null && (1 instanceof Bundle[]) != 0) {
            // jump to target [offset 6]
        }
        if ((1 instanceof Parcelable[]) == null || (1 instanceof Parcelable[]) == 0) {
            // jump to target [offset 48]
        }
        new ArrayList();
        if (0 >= p2) {
            // jump to target [offset 26]
        }
        if ((1[idx] instanceof Bundle) == null || (1[idx] instanceof Bundle) == 0) {
            // jump to target [offset 17]
        }
        Bundle var69 = this.L(1[idx]);
        boolean var70 = var69.isEmpty();
        if (var70 != null && var70 != 0) {
            // jump to target [offset 5]
        }
        boolean var74 = new ArrayList().add(var69);
        int var75 = new ArrayList().size();
        Object[] var76 = new ArrayList().toArray(new Bundle[var75]);
        return var76;
        return 0;
        String var79 = new Bundle[var75].toString();
        String var80 = j9.n(var79, 0, p2);
        return var80;
        return var79;
    }

    public final int f0(String p0) {
        boolean var1 = "_ldl".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        return 2048;
        boolean var6 = "_id".equals(2048);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        return 256;
        boolean var11 = "_lgclid".equals(256);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 7]
        }
        return 100;
        return 36;
    }

    public final long g0() {
        long var1 = this.Z.get();
        if (r5 != null && r5 != 0) {
            // jump to target [offset 43]
        }
        long var5 = System.nanoTime();
        Class var6 = this.q.t0.getClass();
        long var7 = System.currentTimeMillis();
        new Random(var5, 0L);
        long var9 = new Random(var5, 0L).nextLong();
        this.n0 = this.n0;
        return var9;
        throw var9;
        boolean var13 = this.Z.compareAndSet(-1L, var5, 1L, var7);
        long var14 = this.Z.getAndIncrement();
        return var14;
        throw var14;
    }

    public final SecureRandom h0() {
        this.i();
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 9]
        }
        new SecureRandom();
        this.Y = new SecureRandom();
        return new SecureRandom();
    }

    public final boolean j() {
        return 1;
    }

    public final Bundle j0(Uri p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 439]
        }
        boolean var4 = p0.isHierarchical();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 52]
        }
        String var8 = p0.getQueryParameter("utm_campaign");
        String var9 = p0.getQueryParameter("utm_source");
        String var10 = p0.getQueryParameter("utm_medium");
        String var11 = p0.getQueryParameter("gclid");
        String var12 = p0.getQueryParameter("gbraid");
        String var13 = p0.getQueryParameter("utm_id");
        String var14 = p0.getQueryParameter("dclid");
        String var15 = p0.getQueryParameter("srsltid");
        String var16 = p0.getQueryParameter("sfmc_id");
        boolean var17 = TextUtils.isEmpty(0);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 52]
        }
        boolean var21 = TextUtils.isEmpty(0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 46]
        }
        boolean var25 = TextUtils.isEmpty(0);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 40]
        }
        boolean var29 = TextUtils.isEmpty(0);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 34]
        }
        boolean var33 = TextUtils.isEmpty(0);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 28]
        }
        boolean var37 = TextUtils.isEmpty(0);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 22]
        }
        boolean var41 = TextUtils.isEmpty(0);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 16]
        }
        boolean var45 = TextUtils.isEmpty(0);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 10]
        }
        boolean var49 = TextUtils.isEmpty(0);
        if (var49 != null && var49 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new Bundle();
        boolean var55 = TextUtils.isEmpty(0);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 10]
        }
        new Bundle().putString("campaign", 0);
        boolean var60 = TextUtils.isEmpty(0);
        if (var60 != null && var60 != 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString("source", 0);
        boolean var65 = TextUtils.isEmpty(0);
        if (var65 != null && var65 != 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString("medium", 0);
        boolean var70 = TextUtils.isEmpty(0);
        if (var70 != null && var70 != 0) {
            // jump to target [offset 5]
        }
        new Bundle().putString("gclid", 0);
        boolean var75 = TextUtils.isEmpty(0);
        if (var75 != null && var75 != 0) {
            // jump to target [offset 5]
        }
        new Bundle().putString("gbraid", 0);
        String var80 = p0.getQueryParameter("gad_source");
        boolean var81 = TextUtils.isEmpty(var80);
        if (var81 != null && var81 != 0) {
            // jump to target [offset 5]
        }
        new Bundle().putString("gad_source", var80);
        String var86 = p0.getQueryParameter("utm_term");
        boolean var87 = TextUtils.isEmpty(var86);
        if (var87 != null && var87 != 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString("term", var86);
        String var92 = p0.getQueryParameter("utm_content");
        boolean var93 = TextUtils.isEmpty(var92);
        if (var93 != null && var93 != 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString("content", var92);
        String var98 = p0.getQueryParameter("aclid");
        boolean var99 = TextUtils.isEmpty(var98);
        if (var99 != null && var99 != 0) {
            // jump to target [offset 5]
        }
        new Bundle().putString("aclid", var98);
        String var104 = p0.getQueryParameter("cp1");
        boolean var105 = TextUtils.isEmpty(var104);
        if (var105 != null && var105 != 0) {
            // jump to target [offset 5]
        }
        new Bundle().putString("cp1", var104);
        String var110 = p0.getQueryParameter("anid");
        boolean var111 = TextUtils.isEmpty(var110);
        if (var111 != null && var111 != 0) {
            // jump to target [offset 5]
        }
        new Bundle().putString("anid", var110);
        boolean var116 = TextUtils.isEmpty(0);
        if (var116 != null && var116 != 0) {
            // jump to target [offset 7]
        }
        new Bundle().putString("campaign_id", 0);
        // ... (69 additional opcodes)
    }

    public final boolean k0(String p0, String p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.q0.b(p0, "Name is required and can't be null. Type");
        return 0;
        int var7 = this.q.o0.q0.length();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 15]
        }
        d3.m("Name is required and can't be null. Type".o0);
        "Name is required and can't be null. Type".o0.q0.b(p0, "Name is required and can't be empty. Type");
        return 0;
        int var14 = "Name is required and can't be null. Type".o0.q0.codePointAt(0);
        boolean var15 = Character.isLetter(var14);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 15]
        }
        d3.m("Name is required and can't be empty. Type".o0);
        "Name is required and can't be empty. Type".o0.q0.c("Name must start with a letter. Type, name", p0, "Name is required and can't be null. Type".o0.q0);
        return 0;
        int var22 = "Name is required and can't be null. Type".o0.q0.length();
        int var23 = Character.charCount("Name must start with a letter. Type, name");
        if (var23 >= var22) {
            // jump to target [offset 36]
        }
        int var27 = "Name is required and can't be null. Type".o0.q0.codePointAt(var23);
        if (var27 == 95) {
            // jump to target [offset 22]
        }
        boolean var31 = Character.isLetterOrDigit(var27);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        d3.m("Name is required and can't be empty. Type".o0.q0.o0);
        "Name is required and can't be empty. Type".o0.q0.o0.q0.c("Name must consist of letters, digits or _ (underscores). Type, name", p0, "Name is required and can't be null. Type".o0.q0);
        return 0;
        int var38 = Character.charCount(var27);
        return 1;
    }

    public final boolean l0(String p0, String p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.q0.b(p0, "Name is required and can't be null. Type");
        return 0;
        int var7 = this.q.o0.q0.length();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 15]
        }
        d3.m("Name is required and can't be null. Type".o0);
        "Name is required and can't be null. Type".o0.q0.b(p0, "Name is required and can't be empty. Type");
        return 0;
        int var14 = "Name is required and can't be null. Type".o0.q0.codePointAt(0);
        boolean var15 = Character.isLetter(var14);
        if (var15 != null && var15 != 0) {
            // jump to target [offset 20]
        }
        if (var14 != 95) {
            // jump to target [offset 5]
        }
        d3.m("Name is required and can't be empty. Type".o0);
        "Name is required and can't be empty. Type".o0.q0.c("Name must start with a letter or _ (underscore). Type, name", p0, "Name is required and can't be null. Type".o0.q0);
        return 0;
        int var25 = "Name is required and can't be null. Type".o0.q0.length();
        int var26 = Character.charCount("Name must start with a letter or _ (underscore). Type, name");
        if (var26 >= var25) {
            // jump to target [offset 34]
        }
        int var30 = "Name is required and can't be null. Type".o0.q0.codePointAt(var26);
        if (var30 == 95) {
            // jump to target [offset 22]
        }
        boolean var34 = Character.isLetterOrDigit(var30);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 3]
        }
        d3.m("Name is required and can't be empty. Type".o0.q0.o0);
        "Name is required and can't be empty. Type".o0.q0.o0.q0.c("Name must consist of letters, digits or _ (underscores). Type, name", p0, "Name is required and can't be null. Type".o0.q0);
        return 0;
        int var41 = Character.charCount(var30);
        return 1;
    }

    public final boolean m(String p0) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 32]
        }
        k.g(p0);
        boolean var6 = p0.matches("^1:\\d+:android:[a-f0-9]+$");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        v1 var11 = w1.m(p0);
        this.q.o0.q0.b(var11, "Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id");
        return 0;
        return 1;
        d3.m(this.q.o0.q0.o0);
        this.q.o0.q0.o0.q0.a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
        return 0;
    }

    public final boolean m0(String p0, String[] p1, String[] p2, String p3) {
        if (p3 != null && p3 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.q0.b(p0, "Name is required and can't be null. Type");
        return 0;
        if (0 >= 3) {
            // jump to target [offset 28]
        }
        boolean var10 = p3.startsWith(j9.r0[idx]);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.q0.c("Name starts with reserved prefix. Type, name", p0, p3);
        return 0;
        if (this.q.o0.q0 == null || this.q.o0.q0 == 0) {
            // jump to target [offset 29]
        }
        boolean var20 = j9.J(p3, this.q.o0.q0);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 23]
        }
        if ("Name starts with reserved prefix. Type, name" == null || "Name starts with reserved prefix. Type, name" == 0) {
            // jump to target [offset 8]
        }
        boolean var27 = j9.J(p3, "Name starts with reserved prefix. Type, name");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.q0.c("Name is reserved. Type, name", p0, p3);
        return 0;
        return 1;
    }

    public final boolean n0(String p0, int p1, String p2) {
        if (p2 != null && p2 != 0) {
            // jump to target [offset 15]
        }
        d3.m(this.q.o0);
        this.q.o0.q0.b(p0, "Name is required and can't be null. Type");
        return 0;
        int var7 = "Name is required and can't be null. Type".length();
        int var8 = "Name is required and can't be null. Type".codePointCount(0, var7);
        if (var8 <= this.q.o0.q0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        Integer var13 = Integer.valueOf(this.q.o0.q0);
        this.q.o0.q0.d("Name is too long. Type, maximum supported length, name", p0, var13, "Name is required and can't be null. Type");
        return 0;
        return 1;
    }

    public final int o(String p0, String p1, Object p2, Bundle p3, List p4, boolean p5, boolean p6) {
        this.i();
        boolean var2 = j9.s0(p2);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 139]
        }
        if (p6 == null || p6 == 0) {
            // jump to target [offset 139]
        }
        boolean var9 = j9.J(p1, n4.Z);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 5]
        }
        return 20;
        k7 var14 = this.q.o();
        var14.i();
        var14.j();
        boolean var17 = var14.p();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        d3.k(var14.q.r0);
        int var22 = var14.q.r0.Q();
        if (var22 >= 200900) {
            // jump to target [offset 5]
        }
        return 25;
        if ((p2 instanceof Parcelable[]) == null || (p2 instanceof Parcelable[]) == 0) {
            // jump to target [offset 7]
        }
        if ((p2 instanceof ArrayList) == null || (p2 instanceof ArrayList) == 0) {
            // jump to target [offset 75]
        }
        int var33 = p2.size();
        if (var33 <= 200) {
            // jump to target [offset 64]
        }
        d3.m(this.q.o0);
        Integer var38 = Integer.valueOf(var33);
        this.q.o0.t0.d("Parameter array is too long; discarded. Value kind, name, array length", "param", p1, var38);
        if ((p2 instanceof Parcelable[]) == null || (p2 instanceof Parcelable[]) == 0) {
            // jump to target [offset 18]
        }
        if (this.q.o0.t0 <= 200) {
            // jump to target [offset 43]
        }
        Object[] var46 = Arrays.copyOf(p2, 200);
        p3.putParcelableArray(p1, var46);
        if ((p2 instanceof ArrayList) == null || (p2 instanceof ArrayList) == 0) {
            // jump to target [offset 29]
        }
        int var51 = p2.size();
        if (var51 <= 200) {
            // jump to target [offset 20]
        }
        List var55 = p2.subList(0, 200);
        new ArrayList(var55);
        p3.putParcelableArrayList(p1, new ArrayList(var55));
        return 21;
        boolean var59 = j9.I(p0);
        if (var59 != null && var59 != 0) {
            // jump to target [offset 15]
        }
        boolean var63 = j9.I(p1);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 3]
        }
        Class var67 = this.q.Z.getClass();
        Class var68 = this.q.Z.getClass();
        int var69 = Math.max(500, 256);
        boolean var70 = this.t0("param", p1, var69, p2);
        if (var70 == null || var70 == 0) {
            // jump to target [offset 4]
        }
        if (p6 == null || p6 == 0) {
            // jump to target [offset 129]
        }
        if ((p2 instanceof Bundle) == null || (p2 instanceof Bundle) == 0) {
            // jump to target [offset 16]
        }
        this.u0(p0, p1, p2, p4, p5);
        return 0;
        if ((p2 instanceof Parcelable[]) == null || (p2 instanceof Parcelable[]) == 0) {
            // jump to target [offset 47]
        }
        if (0 >= new ArrayList(var55)) {
            // jump to target [offset 100]
        }
        if ((p2[idx] instanceof Bundle) != null && (p2[idx] instanceof Bundle) != 0) {
            // jump to target [offset 19]
        }
        d3.m(this.q.o0);
        Class var92 = p2[idx].getClass();
        this.q.o0.t0.c("All Parcelable[] elements must be of type Bundle. Value type, name", var92, p1);
        this.u0(p0, p1, var92, p4, p5);
        if ((p2 instanceof ArrayList) == null || (p2 instanceof ArrayList) == 0) {
            // jump to target [offset 58]
        }
        int var98 = p2.size();
        if (0 >= var98) {
            // jump to target [offset 48]
        }
        Object var102 = p2.get(0);
        if ((var102 instanceof Bundle) != null && (var102 instanceof Bundle) != 0) {
            // jump to target [offset 24]
        }
        d3.m(this.q.o0);
        if (var102 == null || var102 == 0) {
            // jump to target [offset 7]
        }
        Class var110 = var102.getClass();
        this.q.o0.t0.c("All ArrayList elements must be of type Bundle. Value type, name", "null", p1);
        this.u0(p0, p1, "null", p4, p5);
        return 0;
        return 4;
    }

    public final int o0(String p0) {
        boolean var1 = this.l0("event", p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 2;
        boolean var6 = this.m0("event", m4.X, m4.Y, p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 5]
        }
        return 13;
        boolean var11 = this.n0("event", 40, 13);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 2;
        return 0;
    }

    public final Object p(Object p0, String p1) {
        boolean var1 = "_ev".equals(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 16]
        }
        Class var5 = this.q.Z.getClass();
        int var6 = Math.max(500, 256);
        Object var7 = this.e0(var6, p0, 1, 1);
        return var7;
        boolean var9 = j9.I(var6);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 12]
        }
        Class var13 = this.q.Z.getClass();
        int var14 = Math.max(500, 256);
        Class var15 = this.q.Z.getClass();
        Object var16 = this.e0(var14, var7, 0, 1);
        return var16;
    }

    public final int p0(String p0) {
        boolean var1 = this.l0("user property", p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 6;
        boolean var6 = this.m0("user property", o4.X, 0, p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 5]
        }
        return 15;
        boolean var11 = this.n0("user property", 24, 15);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 6;
        return 0;
    }

    public final Bundle q(String p0, Bundle p1, List p2, boolean p3) {
        boolean var1 = j9.J(p0, m4.n0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 261]
        }
        new Bundle(p1);
        d3.k(this.q.Z.q.r0);
        boolean var7 = this.q.Z.q.r0.P(201500000);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        Set var11 = p1.keySet();
        new TreeSet(var11);
        Iterator var13 = new TreeSet(var11).iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 196]
        }
        Object var18 = var13.next();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 11]
        }
        boolean var22 = p2.contains(var18);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        if (p3 != null && p3 != 0) {
            // jump to target [offset 7]
        }
        int var29 = this.q0(var18);
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        int var33 = this.r0(var18);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 18]
        }
        if (var33 != 3) {
            // jump to target [offset 4]
        }
        this.u(new Bundle(p1), var33, var18, 0);
        new Bundle(p1).remove(var18);
        Object var42 = p1.get(var18);
        int var43 = this.o(p0, var18, var42, new Bundle(p1), p2, p3, var1);
        if (var43 != 17) {
            // jump to target [offset 8]
        }
        this.u(new Bundle(p1), 17, var18, Boolean.FALSE);
        if (Boolean.FALSE == null || Boolean.FALSE == 0) {
            // jump to target [offset 28]
        }
        boolean var51 = "_ev".equals(var18);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 20]
        }
        if (Boolean.FALSE != 21) {
            // jump to target [offset 4]
        }
        Object var58 = p1.get(var18);
        this.u(new Bundle(p1), Boolean.FALSE, var18, var58);
        new Bundle(p1).remove(var18);
        boolean var61 = j9.i0(var18);
        if (var61 == null || var61 == 0) {
            // jump to target [offset -56]
        }
        if (0 <= 25) {
            // jump to target [offset 85]
        }
        boolean var68 = this.q.Z.s(0, a1.g1);
        if (var68 == null || var68 == 0) {
            // jump to target [offset 8]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        String var75 = String.valueOf(25);
        int var76 = var75.length();
        new StringBuilder(var76);
        StringBuilder var78 = new StringBuilder(var76).append("Event can't contain more than ");
        StringBuilder var79 = new StringBuilder(var76).append(25);
        StringBuilder var80 = new StringBuilder(var76).append(" params");
        String var81 = new StringBuilder(var76).toString();
        d3.m(this.q.o0);
        String var83 = this.q.s0.a(p0);
        String var84 = this.q.s0.e(p1);
        this.q.o0.q0.c(var81, var83, var84);
        boolean var86 = j9.d0(5, new Bundle(p1));
        new Bundle(p1).remove(var18);
        return new Bundle(p1);
        return 0;
    }

    public final int q0(String p0) {
        boolean var1 = this.k0("event param", p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 3;
        boolean var6 = this.m0("event param", 0, 0, p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 5]
        }
        return 14;
        boolean var11 = this.n0("event param", 40, 14);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 3;
        return 0;
    }

    public final void r(x1 p0, int p1) {
        Set var1 = p0.d.keySet();
        new TreeSet(var1);
        Iterator var3 = new TreeSet(var1).iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 98]
        }
        Object var8 = var3.next();
        boolean var9 = j9.i0(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset -16]
        }
        if (0 <= p1) {
            // jump to target [offset -20]
        }
        boolean var16 = this.q.Z.s(0, a1.g1);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 58]
        }
        String var23 = String.valueOf(p1);
        int var24 = var23.length();
        new StringBuilder(var24);
        StringBuilder var26 = new StringBuilder(var24).append("Event can't contain more than ");
        StringBuilder var27 = new StringBuilder(var24).append(p1);
        StringBuilder var28 = new StringBuilder(var24).append(" params");
        String var29 = new StringBuilder(var24).toString();
        d3.m(this.q.o0);
        String var31 = this.q.s0.a(p0.a);
        String var32 = this.q.s0.e(p0.d);
        this.q.o0.q0.c(var29, var31, var32);
        boolean var34 = j9.d0(5, p0.d);
        p0.d.remove(var8);
        return;
    }

    public final int r0(String p0) {
        boolean var1 = this.l0("event param", p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 3;
        boolean var6 = this.m0("event param", 0, 0, p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 5]
        }
        return 14;
        boolean var11 = this.n0("event param", 40, 14);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 3]
        }
        return 3;
        return 0;
    }

    public final void s(Parcelable[] p0, int p1) {
        k.g(p0);
        if (0 >= r0) {
            // jump to target [offset 134]
        }
        Set var5 = p0[idx].keySet();
        new TreeSet(var5);
        Iterator var7 = new TreeSet(var5).iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 105]
        }
        Object var12 = var7.next();
        boolean var13 = j9.i0(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset -16]
        }
        boolean var17 = j9.J(var12, n4.n0);
        if (var17 != null && var17 != 0) {
            // jump to target [offset -24]
        }
        if (0 <= p1) {
            // jump to target [offset -28]
        }
        boolean var24 = this.q.Z.s(0, a1.g1);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 52]
        }
        d3.m(this.q.o0);
        String var32 = String.valueOf(p1);
        int var33 = var32.length();
        new StringBuilder(var33);
        StringBuilder var35 = new StringBuilder(var33).append("Param can't contain more than ");
        StringBuilder var36 = new StringBuilder(var33).append(p1);
        StringBuilder var37 = new StringBuilder(var33).append(" item-scoped custom parameters");
        String var38 = new StringBuilder(var33).toString();
        String var39 = this.q.s0.b(var12);
        String var40 = this.q.s0.e(p0[idx]);
        this.q.o0.q0.c(var38, var39, var40);
        boolean var42 = j9.d0(28, p0[idx]);
        p0[idx].remove(var12);
        return;
    }

    public final void t(Bundle p0, Bundle p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        Set var4 = p1.keySet();
        Iterator var5 = var4.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 31]
        }
        Object var10 = var5.next();
        boolean var11 = p0.containsKey(var10);
        if (var11 != null && var11 != 0) {
            // jump to target [offset -16]
        }
        d3.k(this.q.r0);
        Object var16 = p1.get(var10);
        this.q.r0.x(p0, var10, var16);
        return;
    }

    public final boolean t0(String p0, String p1, int p2, Object p3) {
        if (p3 != null && p3 != 0) {
            // jump to target [offset 3]
        }
        if ((p3 instanceof Long) != null && (p3 instanceof Long) != 0) {
            // jump to target [offset 81]
        }
        if ((p3 instanceof Float) != null && (p3 instanceof Float) != 0) {
            // jump to target [offset 77]
        }
        if ((p3 instanceof Integer) != null && (p3 instanceof Integer) != 0) {
            // jump to target [offset 73]
        }
        if ((p3 instanceof Byte) != null && (p3 instanceof Byte) != 0) {
            // jump to target [offset 69]
        }
        if ((p3 instanceof Short) != null && (p3 instanceof Short) != 0) {
            // jump to target [offset 65]
        }
        if ((p3 instanceof Boolean) != null && (p3 instanceof Boolean) != 0) {
            // jump to target [offset 61]
        }
        if ((p3 instanceof Double) == null || (p3 instanceof Double) == 0) {
            // jump to target [offset 3]
        }
        if ((p3 instanceof String) != null && (p3 instanceof String) != 0) {
            // jump to target [offset 12]
        }
        if ((p3 instanceof Character) != null && (p3 instanceof Character) != 0) {
            // jump to target [offset 8]
        }
        if ((p3 instanceof CharSequence) == null || (p3 instanceof CharSequence) == 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var35 = p3.toString();
        int var36 = var35.length();
        int var37 = var35.codePointCount(0, var36);
        if (var37 <= p2) {
            // jump to target [offset 27]
        }
        d3.m(this.q.o0);
        int var42 = var35.length();
        Integer var43 = Integer.valueOf(var42);
        this.q.o0.t0.d("Value is too long; discarded. Value kind, name, value length", p0, p1, var43);
        return 0;
        return 1;
    }

    public final void u(Bundle p0, int p1, String p2, Object p3) {
        boolean var1 = j9.d0(p1, p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 44]
        }
        String var5 = j9.n(p2, 40, 1);
        p0.putString("_ev", var5);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 24]
        }
        if ((p3 instanceof String) != null && (p3 instanceof String) != 0) {
            // jump to target [offset 6]
        }
        if ((p3 instanceof CharSequence) == null || (p3 instanceof CharSequence) == 0) {
            // jump to target [offset 16]
        }
        String var16 = p3.toString();
        int var17 = var16.length();
        p0.putLong("_el", 1, r1);
        return;
    }

    public final void u0(String p0, String p1, Bundle p2, List p3, boolean p4) {
        d3.k(this.q.Z.q.r0);
        boolean var2 = this.q.Z.q.r0.P(231100000);
        if (1 == var2) {
            // jump to target [offset 4]
        }
        Set var6 = p2.keySet();
        new TreeSet(var6);
        Iterator var8 = new TreeSet(var6).iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 250]
        }
        Object var13 = var8.next();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 11]
        }
        boolean var17 = p3.contains(var13);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 3]
        }
        if (p4 != null && p4 != 0) {
            // jump to target [offset 7]
        }
        int var24 = this.q0(var13);
        if (0 != null && 0 != 0) {
            // jump to target [offset 6]
        }
        int var28 = this.r0(var13);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 16]
        }
        if (var28 != 3) {
            // jump to target [offset 3]
        }
        this.u(p2, var28, var13, var13);
        p2.remove(var13);
        Object var37 = p2.get(var13);
        boolean var38 = j9.s0(var37);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 18]
        }
        d3.m(this.q.o0);
        this.q.o0.t0.d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", p0, p1, var13);
        Object var44 = p2.get(var13);
        int var45 = this.o(p0, var13, var44, p2, p3, p4, 0);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 22]
        }
        boolean var49 = "_ev".equals(var13);
        if (var49 != null && var49 != 0) {
            // jump to target [offset 14]
        }
        Object var53 = p2.get(var13);
        this.u(p2, var45, var13, var53);
        p2.remove(var13);
        boolean var56 = j9.i0(var13);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 131]
        }
        boolean var60 = j9.J(var13, n4.n0);
        if (var60 != null && var60 != 0) {
            // jump to target [offset 123]
        }
        boolean var64 = this.P(231100000);
        if (var64 != null && var64 != 0) {
            // jump to target [offset 29]
        }
        d3.m(this.q.o0);
        String var69 = this.q.s0.a(p0);
        String var70 = this.q.s0.e(p2);
        this.q.o0.q0.c("Item array not supported on client's version of Google Play Services (Android Only)", var69, var70);
        boolean var72 = j9.d0(23, p2);
        p2.remove(var13);
        if (var60 <= 35) {
            // jump to target [offset 79]
        }
        boolean var77 = this.q.Z.s("Item array not supported on client's version of Google Play Services (Android Only)", a1.g1);
        if (var77 == null || var77 == 0) {
            // jump to target [offset 4]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 50]
        }
        d3.m(this.q.o0);
        String var85 = String.valueOf(35);
        int var86 = var85.length();
        new StringBuilder(var86);
        StringBuilder var88 = new StringBuilder(var86).append("Item can't contain more than ");
        StringBuilder var89 = new StringBuilder(var86).append(35);
        StringBuilder var90 = new StringBuilder(var86).append(" item-scoped custom params");
        String var91 = new StringBuilder(var86).toString();
        String var92 = this.q.s0.a(p0);
        String var93 = this.q.s0.e(p2);
        this.q.o0.q0.c(var91, var92, var93);
        boolean var95 = j9.d0(28, p2);
        p2.remove(var13);
        return;
    }

    public final int v(Object p0, String p1) {
        boolean var1 = "_ldl".equals(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        int var5 = this.f0(p1);
        boolean var6 = this.t0("user property referrer", p1, var5, p0);
        int var7 = this.f0(p1);
        boolean var8 = this.t0("user property", p1, var7, var6);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 7;
    }

    public final Object w(Object p0, String p1) {
        boolean var1 = "_ldl".equals(p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        int var5 = this.f0(p1);
        Object var6 = this.e0(var5, p0, 1, 0);
        return var6;
        int var8 = this.f0(var5);
        Object var9 = this.e0(var8, var6, 0, 0);
        return var9;
    }

    public final void x(Bundle p0, String p1, Object p2) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        if ((p2 instanceof Long) == null || (p2 instanceof Long) == 0) {
            // jump to target [offset 12]
        }
        long var7 = p2.longValue();
        p0.putLong(p1, var7, r1);
        return;
        if ((p2 instanceof String) == null || (p2 instanceof String) == 0) {
            // jump to target [offset 10]
        }
        String var13 = String.valueOf(p2);
        p0.putString(p1, var13);
        return;
        if ((var13 instanceof Double) == null || (var13 instanceof Double) == 0) {
            // jump to target [offset 12]
        }
        double var19 = var13.doubleValue();
        p0.putDouble(p1, var19, r1);
        return;
        if ((var13 instanceof Bundle[]) == null || (var13 instanceof Bundle[]) == 0) {
            // jump to target [offset 8]
        }
        p0.putParcelableArray(p1, var13);
        return;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 36]
        }
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        Class var33 = var13.getClass();
        String var34 = var33.getSimpleName();
        d3.m(this.q.o0);
        String var36 = this.q.s0.b(p1);
        this.q.o0.t0.c("Not putting event parameter. Invalid value type. name, type", var36, 0);
        return;
    }
}
