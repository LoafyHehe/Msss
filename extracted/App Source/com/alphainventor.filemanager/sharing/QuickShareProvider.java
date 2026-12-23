// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        ArrayList var1 = new ArrayList();
        this.q = var1;
        ArrayList var2 = new ArrayList();
        this.Y = var2;
        HashMap var3 = new HashMap();
        this.Z = var3;
        return;
    }

    public static boolean a(Context p0) {
        if (p0 == null) {
            return false;
        }
        if (QuickShareProvider.p0 == null) {
            boolean var1 = t.x1();
            if (var1) {
                Intent var2 = QuickShareProvider.d(1);
                PackageManager var3 = p0.getPackageManager();
                List var4 = var3.queryIntentActivities(var2, 65536);
                boolean var5 = var4.isEmpty();
                if (!var5) {
                    Object var6 = var4.get(0);
                    if (var6.activityInfo != null) {
                        boolean var7 = "com.google.android.gms.nearby.sharing.send.SendActivity".equals(var6.activityInfo.name);
                        if (!var7) {
                            boolean var8 = "com.google.android.gms.nearby.sharing.main.MainActivity".equals(var6.activityInfo.name);
                            if (!var8) { break; }
                        } else {
                            QuickShareProvider.p0 = Boolean.TRUE;
                        }
                    }
                }
                if (QuickShareProvider.p0 != null) { break; }
                QuickShareProvider.p0 = Boolean.FALSE;
            } else {
                QuickShareProvider.p0 = Boolean.FALSE;
            }
        }
        boolean var9 = Boolean.FALSE.booleanValue();
        return var9;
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
        if (!var2) {
            String var3 = p0.v();
            boolean var4 = h1.H(var3, var1);
            if (var4) {
                return "";
            }
            boolean var5 = h1.J(var3, var1);
            if (var5) {
                String var6 = h1.o(var3, var1);
                return var6;
            }
            return null;
        }
        Iterator var7 = p1.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            boolean var10 = var9.isDirectory();
            if (!var10) {
                String var11 = var9.v();
                String var12 = p3.v();
                boolean var13 = h1.H(var11, var12);
                if (!var13) { continue; }
                return "";
            }
            String var14 = var9.v();
            boolean var15 = h1.H(var14, var1);
            if (var15) {
                StringBuilder var16 = new StringBuilder("/");
                String var17 = var9.v();
                Object var18 = p2.get(var17);
                var16.append(var18);
                String var19 = var16.toString();
                return var19;
            }
            String var20 = var9.v();
            boolean var21 = h1.J(var20, var1);
            if (!var21) { continue; }
            StringBuilder var22 = new StringBuilder("/");
            String var23 = var9.v();
            Object var24 = p2.get(var23);
            var22.append(var24);
            String var25 = var9.v();
            String var26 = h1.o(var25, var1);
            var22.append(var26);
            String var27 = var22.toString();
            return var27;
        }
        return null;
    }

    public static void g(Context p0, File p1) {
        Uri var1 = w.u(p0, p1);
        Intent var2 = QuickShareProvider.c();
        Intent var3 = var2.putExtra("android.intent.extra.STREAM", var1);
        String var4 = p1.getName();
        ClipData$Item var5 = new ClipData$Item(var1);
        ClipData var6 = new ClipData(var4, var4, var5);
        var2.setClipData(var6);
        Intent var7 = var2.addFlags(1);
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
        boolean var1 = this.Y.addAll(p2);
        Map var2 = e0.h(p2, true);
        this.Z = var2;
        this.q.clear();
        boolean var3 = this.q.addAll(p3);
        int var4 = p3.size();
        Intent var5 = QuickShareProvider.d(var4);
        Uri var6 = Uri.parse("content://com.cxinventor.file.explorer.foldershare.provider");
        p0.grantUriPermission("com.google.android.gms", var6, 1);
        p0.startActivity(var5);
        return;
        throw var7;
    }

    public Uri insert(Uri p0, ContentValues p1) {
        return null;
    }

    public boolean onCreate() {
        Context var1 = this.getContext();
        b.k(var1);
        QuickShareProvider.o0 = this;
        return true;
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        String var1 = this.getCallingPackage();
        if (var1 != null) {
            boolean var2 = var1.equals("com.google.android.gms");
            if (var2) {
                MatrixCursor var3 = new MatrixCursor(QuickShareProvider.n0);
                if (this.X != null) {
                    Iterator var4 = this.q.iterator();
                    boolean var5 = var4.hasNext();
                    if (var5) {
                        Object var6 = var4.next();
                        if ((var6 instanceof l)) {
                            Uri var7 = w.v(var6);
                            Context var8 = this.getContext();
                            var8.grantUriPermission("com.google.android.gms", var7, 1);
                            String var10 = QuickShareProvider.f(this.X, this.Y, this.Z, var6);
                            if (var10 == null) { continue; }
                            String var11 = var7.toString();
                            String var12 = var6.m();
                            var3.addRow(var12);
                            continue;
                        }
                        if (var6 == null) { continue; }
                        StringBuilder var13 = new StringBuilder();
                        var13.append("Invalid file info class:");
                        Class var14 = var6.getClass();
                        String var15 = var14.getName();
                        var13.append(var15);
                        String var16 = var13.toString();
                        b.g(var16);
                        continue;
                    }
                }
                return var3;
                throw var9;
            }
        }
        return null;
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        return 0;
    }
}
