// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.sharing.QuickShareProvider (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.sharing;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import com.alphainventor.filemanager.file.j;
import java.io.File;
import java.util.List;
import java.util.Map;

public class QuickShareProvider extends ContentProvider {

    public static final String[] n0;
    private static QuickShareProvider o0;
    private static Boolean p0;
    private j X;
    private final List Y;
    private Map Z;
    private final List q;

    static {
        QuickShareProvider.n0 = tmp;
        return;
    }

    public QuickShareProvider() {
        super();
        ArrayList var2 = new ArrayList();
        this.q = var2;
        ArrayList var4 = new ArrayList();
        this.Y = var4;
        HashMap var6 = new HashMap();
        this.Z = var6;
        return;
    }

    public static boolean a(Context p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (QuickShareProvider.p0 != null && QuickShareProvider.p0 != 0) {
            // jump to target [offset 79]
        }
        boolean var8 = t.x1();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 69]
        }
        Intent var12 = QuickShareProvider.d(1);
        PackageManager var13 = p0.getPackageManager();
        List var14 = var13.queryIntentActivities(var12, 65536);
        boolean var15 = var14.isEmpty();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 39]
        }
        Object var19 = var14.get(0);
        if (var19.activityInfo == null || var19.activityInfo == 0) {
            // jump to target [offset 29]
        }
        boolean var23 = "com.google.android.gms.nearby.sharing.send.SendActivity".equals(var19.activityInfo.name);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 15]
        }
        boolean var27 = "com.google.android.gms.nearby.sharing.main.MainActivity".equals(var19.activityInfo.name);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        QuickShareProvider.p0 = Boolean.TRUE;
        if (QuickShareProvider.p0 != null && QuickShareProvider.p0 != 0) {
            // jump to target [offset 11]
        }
        QuickShareProvider.p0 = Boolean.FALSE;
        QuickShareProvider.p0 = Boolean.FALSE;
        boolean var37 = Boolean.FALSE.booleanValue();
        return var37;
    }

    public static boolean b(Context p0) {
        boolean var1 = QuickShareProvider.a(p0);
        return var1;
    }

    private static Intent c() {
        Intent var1 = new Intent("android.intent.action.SEND");
        Intent var2 = var1.setType("application/zip");
        Intent var3 = var2.setPackage("com.samsung.android.app.sharelive");
        return var3;
    }

    private static Intent d(int p0) {
        Intent var1 = new Intent();
        Intent var2 = var1.setAction("com.google.android.gms.nearby.SEND_FOLDER");
        Intent var3 = var1.putExtra("com.google.android.gms.nearby.SEND_FOLDER_CONTENT_URI", "content://com.cxinventor.file.explorer.foldershare.provider");
        Intent var4 = var1.putExtra("com.google.android.gms.nearby.FILE_COUNT", p0);
        Intent var5 = var1.setPackage("com.google.android.gms");
        return var1;
    }

    public static QuickShareProvider e() {
        return QuickShareProvider.o0;
    }

    private static String f(j p0, List p1, Map p2, j p3) {
        String var1 = p3.K();
        boolean var2 = i.a0(p0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 25]
        }
        String var6 = p0.v();
        boolean var7 = h1.H(var6, var1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return "";
        boolean var12 = h1.J(var6, var1);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        String var16 = h1.o(var6, var1);
        return var16;
        return 0;
        Iterator var19 = var12.iterator();
        boolean var20 = var19.hasNext();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 108]
        }
        Object var24 = var19.next();
        boolean var25 = var24.isDirectory();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 17]
        }
        String var29 = var24.v();
        String var30 = p3.v();
        boolean var31 = h1.H(var29, var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset -30]
        }
        return "";
        String var36 = var31.v();
        boolean var37 = h1.H(var36, var1);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 25]
        }
        StringBuilder var41 = new StringBuilder("/");
        String var42 = var31.v();
        Object var43 = p2.get(var42);
        StringBuilder var44 = var41.append(var43);
        String var45 = var41.toString();
        return var45;
        String var47 = var43.v();
        boolean var48 = h1.J(var47, var1);
        if (var48 == null || var48 == 0) {
            // jump to target [offset -76]
        }
        StringBuilder var52 = new StringBuilder("/");
        String var53 = var43.v();
        Object var54 = p2.get(var53);
        StringBuilder var55 = var52.append(var54);
        String var56 = var43.v();
        String var57 = h1.o(var56, var1);
        StringBuilder var58 = var52.append(var57);
        String var59 = var52.toString();
        return var59;
        return 0;
    }

    public static void g(Context p0, File p1) {
        Uri var1 = w.u(p0, p1);
        Intent var2 = QuickShareProvider.c();
        Intent var3 = var2.putExtra("android.intent.extra.STREAM", var1);
        String var4 = p1.getName();
        ClipData$Item var5 = new ClipData$Item(var1);
        ClipData var6 = new ClipData(var4, var4, var5);
        var2.setClipData(var6);
        Intent var8 = var2.addFlags(1);
        p0.startActivity(var2);
        return;
    }

    public int delete(Uri p0, String p1, String[] p2) {
        return 0;
    }

    public String getType(Uri p0) {
        UnsupportedOperationException var1 = new UnsupportedOperationException("Operation not supported.");
        throw var1;
    }

    public void h(Context p0, j p1, List p2, List p3) {
        this.X = p1;
        this.Y.clear();
        boolean var3 = this.Y.addAll(p2);
        Map var4 = e0.h(p2, 1);
        this.Z = var4;
        this.q.clear();
        boolean var7 = this.q.addAll(p3);
        int var8 = p3.size();
        Intent var9 = QuickShareProvider.d(var8);
        Uri var10 = Uri.parse("content://com.cxinventor.file.explorer.foldershare.provider");
        p0.grantUriPermission("com.google.android.gms", var10, 1);
        p0.startActivity(var9);
        return;
        throw p0;
    }

    public Uri insert(Uri p0, ContentValues p1) {
        return 0;
    }

    public boolean onCreate() {
        Context var1 = this.getContext();
        b.k(var1);
        QuickShareProvider.o0 = this;
        return 1;
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        String var1 = this.getCallingPackage();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 129]
        }
        boolean var5 = var1.equals("com.google.android.gms");
        if (var5 == null || var5 == 0) {
            // jump to target [offset 121]
        }
        MatrixCursor var9 = new MatrixCursor(QuickShareProvider.n0);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 103]
        }
        Iterator var13 = this.q.iterator();
        boolean var14 = var13.hasNext();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 91]
        }
        Object var18 = var13.next();
        if ((var18 instanceof l) == null || (var18 instanceof l) == 0) {
            // jump to target [offset 50]
        }
        Uri var22 = w.v(var18);
        Context var23 = this.getContext();
        var23.grantUriPermission("com.google.android.gms", var22, 1);
        String var25 = QuickShareProvider.f(this.X, this.Y, this.Z, var18);
        if (var25 == null || var25 == 0) {
            // jump to target [offset -46]
        }
        String var29 = var22.toString();
        String var30 = var18.m();
        var9.addRow(var30);
        if (var30 == null || var30 == 0) {
            // jump to target [offset -64]
        }
        StringBuilder var35 = new StringBuilder();
        StringBuilder var36 = var35.append("Invalid file info class:");
        Class var37 = var30.getClass();
        String var38 = var37.getName();
        StringBuilder var39 = var35.append(var38);
        String var40 = var35.toString();
        b.g(var40);
        return var9;
        throw var9;
        return 0;
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        return 0;
    }
}
