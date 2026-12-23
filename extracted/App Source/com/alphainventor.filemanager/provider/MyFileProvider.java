// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.provider.MyFileProvider (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import ax.h7.c;
import ax.u6.k;
import ax.x6.o;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.t;
import java.io.File;
import java.util.HashMap;
import java.util.logging.Logger;

public class MyFileProvider extends ContentProvider {

    private static final Logger Z;
    private static final String[] n0;
    private static final String[] o0;
    private static boolean p0;
    private static MyFileProvider q0;
    private c X;
    private final HashMap Y;
    private Handler q;

    static {
        Logger var1 = Logger.getLogger("FileManager.MyFileProvider");
        MyFileProvider.Z = var1;
        MyFileProvider.n0 = var1;
        MyFileProvider.o0 = var1;
        return;
    }

    public MyFileProvider() {
        super();
        Looper var2 = Looper.getMainLooper();
        Handler var3 = new Handler(var2);
        this.q = var3;
        HashMap var5 = new HashMap();
        this.Y = var5;
        return;
    }

    public static boolean A(Uri p0) {
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MyFileProvider$c var7 = MyFileProvider$c.b(p0);
        boolean var8 = var7.i();
        return var8;
        return 0;
    }

    public static boolean B(Uri p0) {
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MyFileProvider$c var7 = MyFileProvider$c.b(p0);
        boolean var8 = var7.k();
        return var8;
        return 0;
    }

    public static boolean C(Uri p0) {
        boolean var1 = MyFileProvider.D(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        String var5 = p0.getQueryParameter("motion_photo");
        boolean var6 = "1".equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static boolean D(Uri p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var5 = 0.getAuthority();
        boolean var6 = "com.cxinventor.file.explorer.fileprovider".equals(var5);
        return var6;
    }

    public static boolean E(Uri p0) {
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MyFileProvider$c var7 = MyFileProvider$c.b(p0);
        boolean var8 = var7.l();
        return var8;
        return 0;
    }

    private static int F(String p0) {
        boolean var1 = "r".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return 268435456;
        boolean var6 = "w".equals(268435456);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 55]
        }
        boolean var10 = "wt".equals(268435456);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        boolean var14 = "wa".equals(268435456);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        return 704643072;
        boolean var19 = "rw".equals(704643072);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 5]
        }
        return 939524096;
        boolean var24 = "rwt".equals(939524096);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 5]
        }
        return 1006632960;
        String var29 = e.a("Invalid mode: ", 1006632960);
        g.l(var29);
        return 0;
        return 738197504;
    }

    private ParcelFileDescriptor G(File p0, String p1) {
        int var1 = MyFileProvider.F(p1);
        a var2 = a.j();
        a$d var3 = var2.k();
        var3.b(p0);
        MyFileProvider$a var5 = new MyFileProvider$a(this, var3, p0);
        ParcelFileDescriptor var6 = ParcelFileDescriptor.open(p0, var1, this.q, var5);
        return var6;
        String var8 = var6.getMessage();
        FileNotFoundException var9 = new FileNotFoundException(var8);
        throw var9;
    }

    private ParcelFileDescriptor H(MyFileProvider$c p0, String p1) {
        int var1 = MyFileProvider.F(p1);
        k var2 = p0.d();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 25]
        }
        c var6 = this.q();
        ParcelFileDescriptor var7 = var6.b(var2, var1);
        return var7;
        var7.printStackTrace();
        String var10 = var7.getMessage();
        FileNotFoundException var11 = new FileNotFoundException(var10);
        throw var11;
        b.g("location uri is not valid");
        FileNotFoundException var14 = new FileNotFoundException("location uri is not valid");
        throw var14;
    }

    private MatrixCursor b(String[] p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        MatrixCursor var4 = new MatrixCursor(MyFileProvider.o0, 0);
        return var4;
    }

    private MatrixCursor c(String[] p0, j p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        if (0 >= r2) {
            // jump to target [offset 85]
        }
        boolean var7 = "_display_name".equals(MyFileProvider.o0[0]);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 14]
        }
        new String[r0][0] = "_display_name";
        String var12 = p1.s();
        new Object[r1][0] = var12;
        boolean var14 = "_size".equals(MyFileProvider.o0[0]);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 17]
        }
        new String[r0][MyFileProvider.o0[0]] = "_size";
        long var19 = p1.i();
        Long var20 = Long.valueOf(var19, var14);
        new Object[r1][MyFileProvider.o0[0]] = var20;
        boolean var22 = "mime_type".equals(MyFileProvider.o0[0]);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 13]
        }
        new String[r0][MyFileProvider.o0[0]] = "mime_type";
        String var27 = p1.m();
        new Object[r1][MyFileProvider.o0[0]] = var27;
        boolean var29 = "_data".equals(MyFileProvider.o0[0]);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 10]
        }
        new String[r0][MyFileProvider.o0[0]] = "_data";
        new Object[r1][MyFileProvider.o0[0]] = 0;
        String[] var35 = MyFileProvider.g(new String[r0], MyFileProvider.o0[0]);
        Object[] var36 = MyFileProvider.f(new Object[r1], MyFileProvider.o0[0]);
        MatrixCursor var37 = new MatrixCursor(var35, 1);
        var37.addRow(var36);
        return var37;
    }

    private MatrixCursor d(Uri p0, String[] p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        MyFileProvider$c var4 = MyFileProvider$c.b(p0);
        long var5 = MyFileProvider.o(p0, "length");
        if (0 >= r5) {
            // jump to target [offset 105]
        }
        boolean var9 = "_display_name".equals(MyFileProvider.o0[0]);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 38]
        }
        new String[r0][0] = "_display_name";
        StringBuilder var14 = new StringBuilder();
        File var15 = new File(var4.d);
        String var16 = var15.getName();
        StringBuilder var17 = var14.append(var16);
        StringBuilder var18 = var14.append(".mp4");
        String var19 = var14.toString();
        new Object[r1][0] = var19;
        boolean var21 = "_size".equals(MyFileProvider.o0[0]);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 13]
        }
        new String[r0][MyFileProvider.o0[0]] = "_size";
        Long var26 = Long.valueOf(var5, r4);
        new Object[r1][MyFileProvider.o0[0]] = var26;
        boolean var28 = "mime_type".equals(MyFileProvider.o0[0]);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 13]
        }
        new String[r0][MyFileProvider.o0[0]] = "mime_type";
        String var33 = MyFileProvider.n(p0);
        new Object[r1][MyFileProvider.o0[0]] = var33;
        boolean var35 = "_data".equals(MyFileProvider.o0[0]);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 10]
        }
        new String[r0][MyFileProvider.o0[0]] = "_data";
        new Object[r1][MyFileProvider.o0[0]] = 0;
        String[] var41 = MyFileProvider.g(new String[r0], MyFileProvider.o0[0]);
        MatrixCursor var42 = new MatrixCursor(var41, 1);
        Object[] var43 = MyFileProvider.f(new Object[r1], MyFileProvider.o0[0]);
        var42.addRow(var43);
        return var42;
    }

    public static k e(Uri p0) {
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        MyFileProvider$c var7 = MyFileProvider$c.b(0);
        k var8 = var7.d();
        return var8;
    }

    private static Object[] f(Object[] p0, int p1) {
        System.arraycopy(p0, 0, new Object[p1], 0, p1);
        return new Object[p1];
    }

    private static String[] g(String[] p0, int p1) {
        System.arraycopy(p0, 0, new String[p1], 0, p1);
        return new String[p1];
    }

    private void h(MyFileProvider$c p0) {
        o0 var1 = p0.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 40]
        }
        k var5 = z.e(var1);
        boolean var6 = var5.a();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 24]
        }
        var5.n0();
        j var11 = var5.A(p0.d);
        var5.Q(var11);
        var5.k0(1);
        return;
        var5.k0(1);
        throw var11;
        a.m("Not connected");
        return;
        a.m("Bad Uri");
        return;
    }

    public static Uri i(Uri p0) {
        MyFileProvider$c var1 = MyFileProvider$c.b(p0);
        boolean var2 = var1.k();
        b.c(var2);
        Uri var4 = MyFileProvider.u("external_files", var1.d);
        return var4;
    }

    private ParcelFileDescriptor j(MyFileProvider$c p0, String p1) {
        o0 var1 = p0.e();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 113]
        }
        k var5 = z.e(var1);
        boolean var6 = var5.a();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 72]
        }
        i var10 = var5.S();
        boolean var11 = i.X(var10);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 44]
        }
        i var15 = var5.S();
        boolean var16 = i.i0(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        StringBuilder var20 = new StringBuilder("not document location?");
        i var21 = var5.S();
        String var22 = var21.A();
        StringBuilder var23 = var20.append(var22);
        String var24 = var20.toString();
        b.g(var24);
        h var26 = new h("Not connected");
        throw var26;
        var5.h(0);
        boolean var29 = var5.a();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        h var33 = new h("Not connected");
        throw var33;
        var5.n0();
        j var36 = var5.A(var33.d);
        Uri var37 = n.l(var36);
        Context var38 = this.getContext();
        ParcelFileDescriptor var39 = n.o(var38, var37, var22);
        var5.k0(0);
        return var39;
        var5.k0(0);
        throw var39;
        a.m("Bad Uri");
        return 0;
    }

    private static j k(MyFileProvider$c p0) {
        boolean var1 = p0.j();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 35]
        }
        boolean var5 = p0.i();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 29]
        }
        StringBuilder var9 = new StringBuilder();
        StringBuilder var10 = var9.append(p0.c);
        StringBuilder var11 = var9.append(":");
        StringBuilder var12 = var9.append(p0.d);
        String var13 = var9.toString();
        b.g(var13);
        o0 var15 = p0.e();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 37]
        }
        k var19 = z.e(var15);
        boolean var20 = var19.a();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 21]
        }
        var19.n0();
        j var25 = var19.A(p0.d);
        var19.k0(0);
        return var25;
        var19.k0(0);
        throw var25;
        a.m("Not connected");
        return 0;
        a.m("Bad Uri");
        return 0;
    }

    public static MyFileProvider l() {
        return MyFileProvider.q0;
    }

    public static File m(Uri p0) {
        MyFileProvider$c var1 = MyFileProvider$c.b(p0);
        File var2 = var1.c();
        return var2;
    }

    private static String n(Uri p0) {
        String var1 = p0.getQueryParameter("mimetype");
        boolean var2 = TextUtils.isEmpty(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return var1;
        return "video/mp4";
    }

    private static long o(Uri p0, String p1) {
        String var1 = p0.getQueryParameter(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return -1L;
        long var6 = Long.parseLong(var1);
        return var6;
        return -1L;
    }

    public static Uri p(j p0, long p1, long p2, String p3) {
        boolean var1 = e0.M(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 70]
        }
        if (r2 < 0) {
            // jump to target [offset 64]
        }
        if (r2 <= 0) {
            // jump to target [offset 60]
        }
        if ((p0 instanceof t) == null || (p0 instanceof t) == 0) {
            // jump to target [offset 9]
        }
        Uri var14 = MyFileProvider.t(p0);
        Uri var15 = MyFileProvider$c.g(var14);
        Uri$Builder var16 = var15.buildUpon();
        Uri$Builder var17 = var16.appendQueryParameter("motion_photo", "1");
        String var18 = Long.toString(p1, r5);
        Uri$Builder var19 = var17.appendQueryParameter("offset", var18);
        String var20 = Long.toString(p2, r7);
        Uri$Builder var21 = var19.appendQueryParameter("length", var20);
        Uri$Builder var22 = var21.appendQueryParameter("mimetype", p3);
        Uri var23 = var22.build();
        return var23;
        g.l("Invalid Motion Photo video range");
        return 0;
    }

    private c q() {
        this.z();
        return this.X;
    }

    public static Uri r(o p0) {
        Uri var1 = MyFileProvider$c.g(p0);
        return var1;
    }

    public static Uri s(File p0) {
        String var1 = p0.getAbsolutePath();
        Uri var2 = MyFileProvider.u("root", var1);
        return var2;
    }

    public static Uri t(t p0) {
        File var1 = p0.w0();
        Uri var2 = MyFileProvider.s(var1);
        return var2;
    }

    private static Uri u(String p0, String p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = Uri.encode(p0);
        StringBuilder var3 = var1.append(var2);
        String var4 = Uri.encode(p1, "/");
        StringBuilder var5 = var1.append(var4);
        String var6 = var1.toString();
        Uri$Builder var7 = new Uri$Builder();
        Uri$Builder var8 = var7.scheme("content");
        Uri$Builder var9 = var8.authority("com.cxinventor.file.explorer.fileprovider");
        Uri$Builder var10 = var9.encodedPath(var6);
        Uri var11 = var10.build();
        return var11;
    }

    public static Uri v(t p0) {
        Uri var1 = MyFileProvider$c.h(p0);
        return var1;
    }

    public static Uri w(t p0) {
        File var1 = p0.w0();
        Uri var2 = MyFileProvider.s(var1);
        return var2;
    }

    public static Uri x(j p0) {
        Uri var1 = MyFileProvider$c.g(p0);
        if (MyFileProvider.q0 == null || MyFileProvider.q0 == 0) {
            // jump to target [offset 5]
        }
        MyFileProvider.q0.a(var1, p0);
        return var1;
    }

    public static void y(Context p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 22]
        }
        if (MyFileProvider.p0 != null && MyFileProvider.p0 != 0) {
            // jump to target [offset 18]
        }
        Uri var7 = Uri.parse("content://com.cxinventor.file.explorer.fileprovider/");
        p0.grantUriPermission("com.android.systemui", var7, 129);
        MyFileProvider.p0 = 1;
        return;
    }

    public void a(Uri p0, j p1) {
        Object var1 = this.Y.put(p0, p1);
        return;
    }

    public void attachInfo(Context p0, ProviderInfo p1) {
        super.attachInfo(p0, p1);
        if (p1.exported != null && p1.exported != 0) {
            // jump to target [offset 15]
        }
        if (p1.grantUriPermissions == null || p1.grantUriPermissions == 0) {
            // jump to target [offset 3]
        }
        return;
        SecurityException var9 = new SecurityException("Provider must grant uri permissions");
        throw var9;
        SecurityException var11 = new SecurityException("Provider must not be exported");
        throw var11;
    }

    public int delete(Uri p0, String p1, String[] p2) {
        MyFileProvider$c var1 = MyFileProvider$c.b(p0);
        boolean var2 = var1.k();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        File var6 = var1.c();
        boolean var7 = var6.delete();
        return var7;
        boolean var9 = var7.l();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 24]
        }
        Context var13 = this.getContext();
        b var14 = c.i(var13);
        b var15 = var14.f();
        b var16 = var15.b("PROXY FILE DELETE REQUESTED");
        var16.h();
        return 0;
        this.h(var16);
        return 1;
        return 0;
    }

    public String getType(Uri p0) {
        boolean var1 = MyFileProvider.C(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        String var5 = MyFileProvider.n(p0);
        return var5;
        MyFileProvider$c var7 = MyFileProvider$c.b(var5);
        String var8 = var7.f();
        return var8;
    }

    public Uri insert(Uri p0, ContentValues p1) {
        UnsupportedOperationException var1 = new UnsupportedOperationException("No external inserts");
        throw var1;
    }

    public boolean onCreate() {
        Context var1 = this.getContext();
        b.k(var1);
        MyFileProvider.q0 = this;
        return 1;
    }

    public AssetFileDescriptor openAssetFile(Uri p0, String p1) {
        boolean var1 = MyFileProvider.C(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        AssetFileDescriptor var5 = super.openAssetFile(p0, p1);
        return var5;
        boolean var7 = "r".equals(p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 101]
        }
        long var11 = MyFileProvider.o(var5, "offset");
        long var12 = MyFileProvider.o(var5, "length");
        if ("length" < 0) {
            // jump to target [offset 75]
        }
        if ("length" <= 0) {
            // jump to target [offset 71]
        }
        if ("length" > 0) {
            // jump to target [offset 61]
        }
        Uri$Builder var22 = var5.buildUpon();
        Uri$Builder var23 = var22.clearQuery();
        Uri var24 = var23.build();
        ParcelFileDescriptor var25 = this.openFile(var24, "r");
        if (var25 == null || var25 == 0) {
            // jump to target [offset 35]
        }
        long var29 = var25.getStatSize();
        if ("length" < 0) {
            // jump to target [offset 20]
        }
        if ("length" > 0) {
            // jump to target [offset 3]
        }
        var25.close();
        FileNotFoundException var37 = new FileNotFoundException("Motion Photo video range exceeds file size");
        throw var37;
        AssetFileDescriptor var39 = new AssetFileDescriptor(var37, var11, r4, var12, r6);
        return var39;
        FileNotFoundException var41 = new FileNotFoundException("Unable to open Motion Photo");
        throw var41;
        FileNotFoundException var43 = new FileNotFoundException("Invalid Motion Photo video range");
        throw var43;
        FileNotFoundException var45 = new FileNotFoundException("Motion Photo is read-only");
        throw var45;
    }

    public ParcelFileDescriptor openFile(Uri p0, String p1) {
        Context var1 = this.getContext();
        b.f(var1, 0);
        boolean var3 = MyFileProvider.C(p0);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 290]
        }
        Context var7 = this.getContext();
        MyFileProvider$c var8 = MyFileProvider$c.b(p0);
        boolean var9 = t.Z1();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 11]
        }
        File var13 = var8.c();
        ParcelFileDescriptor var14 = this.G(var13, p1);
        return var14;
        boolean var16 = var14.k();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 106]
        }
        File var20 = var14.c();
        k var21 = z.f(var20);
        String var22 = var20.getAbsolutePath();
        j var23 = var21.A(var22);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 23]
        }
        boolean var27 = var23.U0();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 17]
        }
        c var31 = c.t();
        String var32 = var23.v();
        ParcelFileDescriptor var33 = var31.w(var32);
        return var33;
        if (var32 == null || var32 == 0) {
            // jump to target [offset 38]
        }
        boolean var38 = var32.Z();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 32]
        }
        Context var42 = this.getContext();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 26]
        }
        Uri var46 = n.l(var32);
        Context var47 = this.getContext();
        ContentResolver var48 = var47.getContentResolver();
        ParcelFileDescriptor var49 = var48.openFileDescriptor(var46, p1);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 7]
        }
        ParcelFileDescriptor var53 = var49.dup();
        return var53;
        return var31;
        ParcelFileDescriptor var56 = this.G(var53, p1);
        return var56;
        ParcelFileDescriptor var58 = this.G(var56, p1);
        return var58;
        FileNotFoundException var60 = new FileNotFoundException();
        throw var60;
        var60.printStackTrace();
        FileNotFoundException var63 = new FileNotFoundException();
        throw var63;
        boolean var65 = var63.l();
        if (var65 == null || var65 == 0) {
            // jump to target [offset 24]
        }
        boolean var69 = t.w1();
        if (var69 == null || var69 == 0) {
            // jump to target [offset 7]
        }
        ParcelFileDescriptor var73 = this.H(var63, p1);
        return var73;
        b.g("API VERSION NOT SUPPORTED");
        FileNotFoundException var76 = new FileNotFoundException("API VERSION NOT SUPPORTED");
        throw var76;
        ParcelFileDescriptor var78 = this.j("API VERSION NOT SUPPORTED", var76);
        if (var78 == null || var78 == 0) {
            // jump to target [offset 11]
        }
        ParcelFileDescriptor var82 = var78.dup();
        return var82;
        return var31;
        String var85 = var82.getMessage();
        FileNotFoundException var86 = new FileNotFoundException(var85);
        throw var86;
        if ((var78 instanceof t) != null && (var78 instanceof t) != 0) {
            // jump to target [offset 74]
        }
        if ((var78 instanceof h) == null || (var78 instanceof h) == 0) {
            // jump to target [offset 3]
        }
        if ((var78 instanceof r) == null || (var78 instanceof r) == 0) {
            // jump to target [offset 44]
        }
        b var97 = c.h();
        b var98 = var97.f();
        b var99 = var98.b("MyFileProvider error 1");
        b var100 = var99.l(var78);
        StringBuilder var101 = new StringBuilder("uri:");
        StringBuilder var102 = var101.append(var85.d);
        String var103 = var101.toString();
        b var104 = var100.g(var103);
        var104.h();
        b var106 = c.h();
        b var107 = var106.f();
        b var108 = var107.b("MyFileProvider error 2");
        b var109 = var108.l(var78);
        var109.h();
        boolean var111 = var85.j();
        if (var111 == null || var111 == 0) {
            // jump to target [offset 11]
        }
        File var115 = var85.c();
        ParcelFileDescriptor var116 = this.G(var115, var86);
        return var116;
        String var118 = var78.getMessage();
        FileNotFoundException var119 = new FileNotFoundException(var118);
        throw var119;
        // ... (4 additional opcodes)
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        Context var1 = this.getContext();
        b.f(var1, 0);
        boolean var3 = MyFileProvider.C(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        MatrixCursor var7 = this.d(p0, p1);
        return var7;
        MyFileProvider$c var9 = MyFileProvider$c.b(var7);
        boolean var10 = var9.k();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 151]
        }
        File var14 = var9.c();
        k var15 = z.f(var14);
        String var16 = var14.getAbsolutePath();
        j var17 = var15.A(var16);
        boolean var18 = var17.R0();
        if (p1 != null && p1 != 0) {
            // jump to target [offset 9]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 5]
        }
        if (0 >= r2) {
            // jump to target [offset 89]
        }
        boolean var28 = "_display_name".equals(MyFileProvider.o0[0]);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 14]
        }
        new String[1][0] = "_display_name";
        String var33 = var14.getName();
        new Object[var16][0] = var33;
        boolean var35 = "_size".equals(MyFileProvider.o0[0]);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 17]
        }
        new String[1][MyFileProvider.o0[0]] = "_size";
        long var40 = var14.length();
        Long var41 = Long.valueOf(var40, var35);
        new Object[var16][MyFileProvider.o0[0]] = var41;
        boolean var43 = "_data".equals(MyFileProvider.o0[0]);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 14]
        }
        new String[1][MyFileProvider.o0[0]] = "_data";
        String var48 = var14.getAbsolutePath();
        new Object[var16][MyFileProvider.o0[0]] = var48;
        boolean var50 = "mime_type".equals(var48);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 13]
        }
        new String[1]["_data"] = "mime_type";
        String var55 = var9.f();
        new Object[var16]["_data"] = var55;
        String[] var57 = MyFileProvider.g(new String[1], "_data");
        Object[] var58 = MyFileProvider.f(new Object[var16], "_data");
        MatrixCursor var59 = new MatrixCursor(var57, 1);
        var59.addRow(var58);
        return var59;
        boolean var62 = var59.l();
        if (var62 == null || var62 == 0) {
            // jump to target [offset 53]
        }
        Object var66 = this.Y.get(var57);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 7]
        }
        MatrixCursor var70 = this.c(var58, var66);
        return var70;
        CountDownLatch var72 = new CountDownLatch(1);
        MyFileProvider$b var73 = new MyFileProvider$b(var59, var72);
        o var74 = var73.i(new Void[0]);
        var72.await();
        j var76 = var73.x();
        if (var76 == null || var76 == 0) {
            // jump to target [offset 7]
        }
        MatrixCursor var80 = this.c(var58, var76);
        return var80;
        MatrixCursor var82 = this.b(var58);
        return var82;
        j var84 = MyFileProvider.k(new Void[0]);
        MatrixCursor var85 = this.c(var58, var84);
        return var85;
        a.l(var85);
        return 0;
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        UnsupportedOperationException var1 = new UnsupportedOperationException("No external updates");
        throw var1;
    }

    public void z() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 16]
        }
        Context var4 = this.getContext();
        c var5 = new c(var4);
        this.X = var5;
        return;
        throw var5;
    }
}
