// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        Looper var1 = Looper.getMainLooper();
        Handler var2 = new Handler(var1);
        this.q = var2;
        HashMap var3 = new HashMap();
        this.Y = var3;
        return;
    }

    public static boolean A(Uri p0) {
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        if (!var2) {
            return false;
        }
        MyFileProvider$c var3 = MyFileProvider$c.b(p0);
        boolean var4 = var3.i();
        return var4;
        return false;
    }

    public static boolean B(Uri p0) {
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        if (!var2) {
            return false;
        }
        MyFileProvider$c var3 = MyFileProvider$c.b(p0);
        boolean var4 = var3.k();
        return var4;
        return false;
    }

    public static boolean C(Uri p0) {
        boolean var1 = MyFileProvider.D(p0);
        if (var1) {
            String var2 = p0.getQueryParameter("motion_photo");
            boolean var3 = "1".equals(var2);
            if (var3) {
                return true;
            }
        }
        return false;
    }

    public static boolean D(Uri p0) {
        if (p0 == null) {
            return false;
        }
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        return var2;
    }

    public static boolean E(Uri p0) {
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        if (!var2) {
            return false;
        }
        MyFileProvider$c var3 = MyFileProvider$c.b(p0);
        boolean var4 = var3.l();
        return var4;
        return false;
    }

    private static int F(String p0) {
        boolean var1 = "r".equals(p0);
        if (var1) {
            return 268435456;
        }
        boolean var2 = "w".equals(p0);
        if (!var2) {
            boolean var3 = "wt".equals(p0);
            if (var3) {
            } else {
                boolean var4 = "wa".equals(p0);
                if (var4) {
                    return 704643072;
                }
                boolean var5 = "rw".equals(p0);
                if (var5) {
                    return 939524096;
                }
                boolean var6 = "rwt".equals(p0);
                if (var6) {
                    return 1006632960;
                }
                String var7 = e.a("Invalid mode: ", p0);
                g.l(var7);
                return 0;
            }
        }
        return 738197504;
    }

    private ParcelFileDescriptor G(File p0, String p1) {
        int var1 = MyFileProvider.F(p1);
        a var2 = a.j();
        a$d var3 = var2.k();
        var3.b(p0);
        MyFileProvider$a var4 = new MyFileProvider$a(this, var3, p0);
        ParcelFileDescriptor var5 = ParcelFileDescriptor.open(p0, var1, this.q, var4);
        return var5;
        String var7 = var6.getMessage();
        FileNotFoundException var8 = new FileNotFoundException(var7);
        throw var8;
    }

    private ParcelFileDescriptor H(MyFileProvider$c p0, String p1) {
        int var1 = MyFileProvider.F(p1);
        k var2 = p0.d();
        if (var2 != null) {
            c var3 = this.q();
            ParcelFileDescriptor var4 = var3.b(var2, var1);
            return var4;
            var5.printStackTrace();
            String var6 = var5.getMessage();
            FileNotFoundException var7 = new FileNotFoundException(var6);
            throw var7;
        }
        b.g("location uri is not valid");
        FileNotFoundException var8 = new FileNotFoundException("location uri is not valid");
        throw var8;
    }

    private MatrixCursor b(String[] p0) {
        if (p0 == null) {
        }
        MatrixCursor var1 = new MatrixCursor(MyFileProvider.o0, 0);
        return var1;
    }

    private MatrixCursor c(String[] p0, j p1) {
        if (p0 == null) {
        }
        if (0 < MyFileProvider.o0.length) {
            boolean var1 = "_display_name".equals(MyFileProvider.o0[0]);
            if (var1) {
                new String[MyFileProvider.o0.length][0] = "_display_name";
                String var2 = p1.s();
                new Object[MyFileProvider.o0.length][0] = var2;
            } else {
                boolean var3 = "_size".equals(MyFileProvider.o0[0]);
                if (var3) {
                    new String[MyFileProvider.o0.length][0] = "_size";
                    long var4 = p1.i();
                    Long var5 = Long.valueOf(var4, var3);
                    new Object[MyFileProvider.o0.length][0] = var5;
                    continue;
                }
                boolean var6 = "mime_type".equals(MyFileProvider.o0[0]);
                if (var6) {
                    new String[MyFileProvider.o0.length][0] = "mime_type";
                    String var7 = p1.m();
                    new Object[MyFileProvider.o0.length][0] = var7;
                    continue;
                }
                boolean var8 = "_data".equals(MyFileProvider.o0[0]);
                if (var8) {
                    new String[MyFileProvider.o0.length][0] = "_data";
                    new Object[MyFileProvider.o0.length][0] = 0;
                    continue;
                }
            }
            continue;
        }
        String[] var9 = MyFileProvider.g(new String[MyFileProvider.o0.length], 0);
        Object[] var10 = MyFileProvider.f(new Object[MyFileProvider.o0.length], 0);
        MatrixCursor var11 = new MatrixCursor(var9, 1);
        var11.addRow(var10);
        return var11;
    }

    private MatrixCursor d(Uri p0, String[] p1) {
        if (p1 == null) {
        }
        MyFileProvider$c var1 = MyFileProvider$c.b(p0);
        long var2 = MyFileProvider.o(p0, "length");
        if (0 < MyFileProvider.o0.length) {
            boolean var3 = "_display_name".equals(MyFileProvider.o0[0]);
            if (var3) {
                new String[MyFileProvider.o0.length][0] = "_display_name";
                StringBuilder var4 = new StringBuilder();
                File var5 = new File(var1.d);
                String var6 = var5.getName();
                var4.append(var6);
                var4.append(".mp4");
                String var7 = var4.toString();
                new Object[MyFileProvider.o0.length][0] = var7;
            } else {
                boolean var8 = "_size".equals(MyFileProvider.o0[0]);
                if (var8) {
                    new String[MyFileProvider.o0.length][0] = "_size";
                    Long var9 = Long.valueOf(var2, r4);
                    new Object[MyFileProvider.o0.length][0] = var9;
                    continue;
                }
                boolean var10 = "mime_type".equals(MyFileProvider.o0[0]);
                if (var10) {
                    new String[MyFileProvider.o0.length][0] = "mime_type";
                    String var11 = MyFileProvider.n(p0);
                    new Object[MyFileProvider.o0.length][0] = var11;
                    continue;
                }
                boolean var12 = "_data".equals(MyFileProvider.o0[0]);
                if (var12) {
                    new String[MyFileProvider.o0.length][0] = "_data";
                    new Object[MyFileProvider.o0.length][0] = 0;
                    continue;
                }
            }
            continue;
        }
        String[] var13 = MyFileProvider.g(new String[MyFileProvider.o0.length], 0);
        MatrixCursor var14 = new MatrixCursor(var13, 1);
        Object[] var15 = MyFileProvider.f(new Object[MyFileProvider.o0.length], 0);
        var14.addRow(var15);
        return var14;
    }

    public static k e(Uri p0) {
        String var1 = p0.getAuthority();
        boolean var2 = "com.cxinventor.file.explorer.fileprovider".equals(var1);
        if (!var2) {
            return null;
        }
        MyFileProvider$c var3 = MyFileProvider$c.b(p0);
        k var4 = var3.d();
        return var4;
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
        if (var1 != null) {
            k var2 = z.e(var1);
            boolean var3 = var2.a();
            if (var3) {
                var2.n0();
                j var4 = var2.A(p0.d);
                var2.Q(var4);
                var2.k0(true);
                return;
                var2.k0(true);
                throw var5;
            }
            a.m("Not connected");
            return;
        }
        a.m("Bad Uri");
        return;
    }

    public static Uri i(Uri p0) {
        MyFileProvider$c var1 = MyFileProvider$c.b(p0);
        boolean var2 = var1.k();
        b.c(var2);
        Uri var3 = MyFileProvider.u("external_files", var1.d);
        return var3;
    }

    private ParcelFileDescriptor j(MyFileProvider$c p0, String p1) {
        o0 var1 = p0.e();
        if (var1 != null) {
            k var2 = z.e(var1);
            boolean var3 = var2.a();
            if (!var3) {
                i var4 = var2.S();
                boolean var5 = i.X(var4);
                if (!var5) {
                    i var6 = var2.S();
                    boolean var7 = i.i0(var6);
                    if (var7) {
                    } else {
                        StringBuilder var8 = new StringBuilder("not document location?");
                        i var9 = var2.S();
                        String var10 = var9.A();
                        var8.append(var10);
                        String var11 = var8.toString();
                        b.g(var11);
                        h var12 = new h("Not connected");
                        throw var12;
                    }
                }
                var2.h(null);
                boolean var13 = var2.a();
                if (var13) {
                } else {
                    h var14 = new h("Not connected");
                    throw var14;
                }
            }
            var2.n0();
            j var15 = var2.A(p0.d);
            Uri var16 = n.l(var15);
            Context var17 = this.getContext();
            ParcelFileDescriptor var18 = n.o(var17, var16, p1);
            var2.k0(false);
            return var18;
            var2.k0(false);
            throw var19;
        }
        a.m("Bad Uri");
        return null;
    }

    private static j k(MyFileProvider$c p0) {
        boolean var1 = p0.j();
        if (!var1) {
            boolean var2 = p0.i();
            if (!var2) {
                StringBuilder var3 = new StringBuilder();
                var3.append(p0.c);
                var3.append(":");
                var3.append(p0.d);
                String var4 = var3.toString();
                b.g(var4);
            }
        }
        o0 var5 = p0.e();
        if (var5 != null) {
            k var6 = z.e(var5);
            boolean var7 = var6.a();
            if (var7) {
                var6.n0();
                j var8 = var6.A(p0.d);
                var6.k0(false);
                return var8;
                var6.k0(false);
                throw var9;
            }
            a.m("Not connected");
            return null;
        }
        a.m("Bad Uri");
        return null;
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
        if (!var2) {
            return var1;
        }
        return "video/mp4";
    }

    private static long o(Uri p0, String p1) {
        String var1 = p0.getQueryParameter(p1);
        if (var1 == null) {
            return -1L;
        }
        long var2 = Long.parseLong(var1);
        return var2;
        return -1L;
    }

    public static Uri p(j p0, long p1, long p2, String p3) {
        boolean var1 = e0.M(p0);
        if (var1) {
            if (r2 >= 0) {
                if (r2 > 0) {
                    if ((p0 instanceof t)) {
                        Uri var2 = MyFileProvider.t(p0);
                    } else {
                        Uri var3 = MyFileProvider$c.g(p0);
                    }
                    Uri$Builder var4 = var3.buildUpon();
                    Uri$Builder var5 = var4.appendQueryParameter("motion_photo", "1");
                    String var6 = Long.toString(p1, r5);
                    Uri$Builder var7 = var5.appendQueryParameter("offset", var6);
                    String var8 = Long.toString(p2, r7);
                    Uri$Builder var9 = var7.appendQueryParameter("length", var8);
                    Uri$Builder var10 = var9.appendQueryParameter("mimetype", p3);
                    Uri var11 = var10.build();
                    return var11;
                }
            }
        }
        g.l("Invalid Motion Photo video range");
        return null;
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
        var1.append(var2);
        String var3 = Uri.encode(p1, "/");
        var1.append(var3);
        String var4 = var1.toString();
        Uri$Builder var5 = new Uri$Builder();
        Uri$Builder var6 = var5.scheme("content");
        Uri$Builder var7 = var6.authority("com.cxinventor.file.explorer.fileprovider");
        Uri$Builder var8 = var7.encodedPath(var4);
        Uri var9 = var8.build();
        return var9;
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
        if (MyFileProvider.q0 != null) {
            MyFileProvider.q0.a(var1, p0);
        }
        return var1;
    }

    public static void y(Context p0) {
        if (p0 != null) {
            if (!MyFileProvider.p0) {
                Uri var1 = Uri.parse("content://com.cxinventor.file.explorer.fileprovider/");
                p0.grantUriPermission("com.android.systemui", var1, 129);
                MyFileProvider.p0 = true;
            }
        }
        return;
    }

    public void a(Uri p0, j p1) {
        Object var1 = this.Y.put(p0, p1);
        return;
    }

    public void attachInfo(Context p0, ProviderInfo p1) {
        super.attachInfo(p0, p1);
        if (!p1.exported) {
            if (p1.grantUriPermissions) {
                return;
            }
            SecurityException var1 = new SecurityException("Provider must grant uri permissions");
            throw var1;
        }
        SecurityException var2 = new SecurityException("Provider must not be exported");
        throw var2;
    }

    public int delete(Uri p0, String p1, String[] p2) {
        MyFileProvider$c var1 = MyFileProvider$c.b(p0);
        boolean var2 = var1.k();
        if (var2) {
            File var3 = var1.c();
            boolean var4 = var3.delete();
            return var4;
        }
        boolean var5 = var1.l();
        if (var5) {
            Context var6 = this.getContext();
            b var7 = c.i(var6);
            b var8 = var7.f();
            b var9 = var8.b("PROXY FILE DELETE REQUESTED");
            var9.h();
            return 0;
        }
        this.h(var1);
        return 1;
        return 0;
    }

    public String getType(Uri p0) {
        boolean var1 = MyFileProvider.C(p0);
        if (var1) {
            String var2 = MyFileProvider.n(p0);
            return var2;
        }
        MyFileProvider$c var3 = MyFileProvider$c.b(p0);
        String var4 = var3.f();
        return var4;
    }

    public Uri insert(Uri p0, ContentValues p1) {
        UnsupportedOperationException var1 = new UnsupportedOperationException("No external inserts");
        throw var1;
    }

    public boolean onCreate() {
        Context var1 = this.getContext();
        b.k(var1);
        MyFileProvider.q0 = this;
        return true;
    }

    public AssetFileDescriptor openAssetFile(Uri p0, String p1) {
        boolean var1 = MyFileProvider.C(p0);
        if (!var1) {
            AssetFileDescriptor var2 = super.openAssetFile(p0, p1);
            return var2;
        }
        boolean var3 = "r".equals(p1);
        if (var3) {
            long var4 = MyFileProvider.o(p0, "offset");
            long var5 = MyFileProvider.o(p0, "length");
            if ("length" >= 0) {
                if ("length" > 0) {
                    if ("length" <= 0) {
                        Uri$Builder var6 = p0.buildUpon();
                        Uri$Builder var7 = var6.clearQuery();
                        Uri var8 = var7.build();
                        ParcelFileDescriptor var9 = this.openFile(var8, "r");
                        if (var9 != null) {
                            long var10 = var9.getStatSize();
                            if ("length" >= 0) {
                                if ("length" > 0) { break; }
                                var9.close();
                                FileNotFoundException var11 = new FileNotFoundException("Motion Photo video range exceeds file size");
                                throw var11;
                            }
                            AssetFileDescriptor var12 = new AssetFileDescriptor(var9, var4, r4, var5, r6);
                            return var12;
                        }
                        FileNotFoundException var13 = new FileNotFoundException("Unable to open Motion Photo");
                        throw var13;
                    }
                }
            }
            FileNotFoundException var14 = new FileNotFoundException("Invalid Motion Photo video range");
            throw var14;
        }
        FileNotFoundException var15 = new FileNotFoundException("Motion Photo is read-only");
        throw var15;
    }

    public ParcelFileDescriptor openFile(Uri p0, String p1) {
        Context var1 = this.getContext();
        b.f(var1, false);
        boolean var2 = MyFileProvider.C(p0);
        if (!var2) {
            Context var3 = this.getContext();
            MyFileProvider$c var4 = MyFileProvider$c.b(p0);
            boolean var5 = t.Z1();
            if (!var5) {
                File var6 = var4.c();
                ParcelFileDescriptor var7 = this.G(var6, p1);
                return var7;
            }
            boolean var8 = var4.k();
            if (var8) {
                File var9 = var4.c();
                k var10 = z.f(var9);
                String var11 = var9.getAbsolutePath();
                j var12 = var10.A(var11);
                if (var12 != null) {
                    boolean var13 = var12.U0();
                    if (var13) {
                        c var14 = c.t();
                        String var15 = var12.v();
                        ParcelFileDescriptor var16 = var14.w(var15);
                        return var16;
                    } else {
                        if (var12 != null) {
                            boolean var18 = var12.Z();
                            if (var18) {
                                Context var19 = this.getContext();
                                if (var19 == null) { break; }
                                Uri var20 = n.l(var12);
                                Context var21 = this.getContext();
                                ContentResolver var22 = var21.getContentResolver();
                                ParcelFileDescriptor var23 = var22.openFileDescriptor(var20, p1);
                                if (var23 == null) { break; }
                                ParcelFileDescriptor var24 = var23.dup();
                                return var24;
                                return null;
                            }
                        }
                        ParcelFileDescriptor var25 = this.G(var9, p1);
                        return var25;
                        ParcelFileDescriptor var26 = this.G(var25, p1);
                        return var26;
                        FileNotFoundException var27 = new FileNotFoundException();
                        throw var27;
                    }
                }
                var17.printStackTrace();
                FileNotFoundException var28 = new FileNotFoundException();
                throw var28;
            }
            boolean var29 = var4.l();
            if (var29) {
                boolean var30 = t.w1();
                if (var30) {
                    ParcelFileDescriptor var31 = this.H(var4, p1);
                    return var31;
                }
                b.g("API VERSION NOT SUPPORTED");
                FileNotFoundException var32 = new FileNotFoundException("API VERSION NOT SUPPORTED");
                throw var32;
            }
            ParcelFileDescriptor var33 = this.j(var4, p1);
            if (var33 != null) {
                ParcelFileDescriptor var34 = var33.dup();
                return var34;
            } else {
                return null;
                String var37 = var35.getMessage();
                FileNotFoundException var38 = new FileNotFoundException(var37);
                throw var38;
            }
            if (!(var36 instanceof t)) {
                if ((var36 instanceof h)) {
                } else {
                    if ((var36 instanceof r)) {
                        b var39 = c.h();
                        b var40 = var39.f();
                        b var41 = var40.b("MyFileProvider error 1");
                        b var42 = var41.l(var36);
                        StringBuilder var43 = new StringBuilder("uri:");
                        var43.append(var35.d);
                        String var44 = var43.toString();
                        b var45 = var42.g(var44);
                        var45.h();
                    } else {
                        b var46 = c.h();
                        b var47 = var46.f();
                        b var48 = var47.b("MyFileProvider error 2");
                        b var49 = var48.l(var36);
                        var49.h();
                    }
                }
            }
            boolean var50 = var35.j();
            if (var50) {
                File var51 = var35.c();
                ParcelFileDescriptor var52 = this.G(var51, p1);
                return var52;
            }
            String var53 = var36.getMessage();
            FileNotFoundException var54 = new FileNotFoundException(var53);
            throw var54;
        }
        FileNotFoundException var55 = new FileNotFoundException("Motion Photo must be opened as an asset file");
        throw var55;
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        Context var1 = this.getContext();
        b.f(var1, false);
        boolean var2 = MyFileProvider.C(p0);
        if (var2) {
            MatrixCursor var3 = this.d(p0, p1);
            return var3;
        }
        MyFileProvider$c var4 = MyFileProvider$c.b(p0);
        boolean var5 = var4.k();
        if (var5) {
            File var6 = var4.c();
            k var7 = z.f(var6);
            String var8 = var6.getAbsolutePath();
            j var9 = var7.A(var8);
            boolean var10 = var9.R0();
            if (p1 == null) {
                if ((var10 ^ 1) != 0) {
                } else {
                }
            }
            if (0 < MyFileProvider.o0.length) {
                boolean var11 = "_display_name".equals(MyFileProvider.o0[0]);
                if (var11) {
                    new String[MyFileProvider.o0.length][0] = "_display_name";
                    String var12 = var6.getName();
                    new Object[MyFileProvider.o0.length][0] = var12;
                } else {
                    boolean var13 = "_size".equals(MyFileProvider.o0[0]);
                    if (var13) {
                        new String[MyFileProvider.o0.length][0] = "_size";
                        long var14 = var6.length();
                        Long var15 = Long.valueOf(var14, var13);
                        new Object[MyFileProvider.o0.length][0] = var15;
                        continue;
                    }
                    boolean var16 = "_data".equals(MyFileProvider.o0[0]);
                    if (var16) {
                        new String[MyFileProvider.o0.length][0] = "_data";
                        String var17 = var6.getAbsolutePath();
                        new Object[MyFileProvider.o0.length][0] = var17;
                    } else {
                        boolean var18 = "mime_type".equals(MyFileProvider.o0[0]);
                        if (var18) {
                            new String[MyFileProvider.o0.length][0] = "mime_type";
                            String var19 = var4.f();
                            new Object[MyFileProvider.o0.length][0] = var19;
                            continue;
                        }
                    }
                }
                continue;
            }
            String[] var20 = MyFileProvider.g(new String[MyFileProvider.o0.length], 0);
            Object[] var21 = MyFileProvider.f(new Object[MyFileProvider.o0.length], 0);
            MatrixCursor var22 = new MatrixCursor(var20, 1);
            var22.addRow(var21);
            return var22;
        }
        boolean var23 = var4.l();
        if (var23) {
            Object var24 = this.Y.get(p0);
            if (var24 != null) {
                MatrixCursor var25 = this.c(p1, var24);
                return var25;
            }
            CountDownLatch var26 = new CountDownLatch(1);
            MyFileProvider$b var27 = new MyFileProvider$b(var4, var26);
            o var28 = var27.i(new Void[0]);
            var26.await();
            j var29 = var27.x();
            if (var29 != null) {
                MatrixCursor var30 = this.c(p1, var29);
                return var30;
            }
            MatrixCursor var31 = this.b(p1);
            return var31;
        }
        j var32 = MyFileProvider.k(var4);
        MatrixCursor var33 = this.c(p1, var32);
        return var33;
        a.l(var34);
        return null;
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        UnsupportedOperationException var1 = new UnsupportedOperationException("No external updates");
        throw var1;
    }

    public void z() {
        if (this.X == null) {
            Context var1 = this.getContext();
            c var2 = new c(var1);
            this.X = var2;
        } else {
            return;
        }
        throw var3;
    }
}
