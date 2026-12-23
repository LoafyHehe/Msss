// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.o1;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class u extends i {

    private Map h;

    public u() {
        super();
        this.h = Collections.EMPTY_MAP;
        return;
    }

    private int n0(Uri p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 36]
        }
        ContentValues var4 = new ContentValues();
        Integer var5 = Integer.valueOf(0);
        var4.put("is_trashed", var5);
        Context var7 = this.p();
        ContentResolver var8 = var7.getContentResolver();
        Bundle var9 = u.v0();
        int var10 = var8.update(p0, var4, var9);
        return var10;
        Context var12 = this.p();
        ContentResolver var13 = var12.getContentResolver();
        Bundle var14 = u.v0();
        int var15 = var13.delete(var10, var14);
        return var15;
        j var17 = new j("Could not change MediaStore recycle bin item", var15);
        throw var17;
    }

    private String p0() {
        o0 var1 = this.v();
        int var2 = var1.b();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 5]
        }
        return "external";
        if ("external" == 1) {
            // jump to target [offset 16]
        }
        if ("external" == 2) {
            // jump to target [offset 13]
        }
        if ("external" < 100) {
            // jump to target [offset 3]
        }
        a.m("Invalid MediaStore trash storage key");
        return 0;
        o0 var18 = a.r("Invalid MediaStore trash storage key");
        String var19 = var18.e();
        boolean var20 = TextUtils.isEmpty(var19);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 48]
        }
        Context var24 = this.p();
        Object var25 = var24.getSystemService("storage");
        if (var25 == null || var25 == 0) {
            // jump to target [offset 12]
        }
        File var29 = new File(var19);
        StorageVolume var30 = var25.getStorageVolume(var29);
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        String var34 = 0.getMediaStoreVolumeName();
        boolean var35 = TextUtils.isEmpty(0);
        if (var35 != null && var35 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        a.m("MediaStore trash volume unavailable");
        return 0;
        a.m("MediaStore trash storage unavailable");
        return 0;
    }

    public static o1 r0(Context p0) {
        boolean var1 = t.k1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        o1 var5 = new o1(0L, r1, 0L, r1);
        return var5;
        o1 var7 = u.u0(var5);
        return var7;
    }

    private InputStream s0(Uri p0) {
        Context var1 = this.p();
        ContentResolver var2 = var1.getContentResolver();
        Size var3 = new Size(512, 512);
        Bitmap var4 = var2.loadThumbnail(p0, var3, 0);
        ByteArrayOutputStream var5 = new ByteArrayOutputStream();
        boolean var6 = var4.compress(Bitmap$CompressFormat.PNG, 100, var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 6]
        }
        var4.recycle();
        return 0;
        byte[] var12 = var5.toByteArray();
        ByteArrayInputStream var13 = new ByteArrayInputStream(var12);
        var4.recycle();
        return var13;
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        var4.recycle();
        throw var4;
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        var4.recycle();
        return var4;
    }

    private List t0() {
        ArrayList var1 = new ArrayList();
        Context var2 = this.p();
        ContentResolver var3 = var2.getContentResolver();
        String var4 = this.p0();
        Uri var5 = MediaStore$Files.getContentUri(var4);
        Bundle var6 = u.v0();
        Cursor var7 = var3.query(var5, tmp, var6, 0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 150]
        }
        boolean var11 = var7.moveToNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 138]
        }
        long var15 = var7.getLong(0);
        String var16 = var7.getString(1);
        String var17 = var7.getString(2);
        String var18 = var7.getString(3);
        boolean var19 = TextUtils.isEmpty(var16);
        if (var19 != null && var19 != 0) {
            // jump to target [offset -30]
        }
        boolean var23 = TextUtils.isEmpty(var17);
        if (var23 != null && var23 != 0) {
            // jump to target [offset -36]
        }
        boolean var27 = h1.B(var17);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 3]
        }
        Uri var31 = MediaStore$Files.getContentUri(var16);
        Uri var32 = ContentUris.withAppendedId(var31, var15, var5);
        StringBuilder var33 = new StringBuilder();
        StringBuilder var34 = var33.append("/");
        StringBuilder var35 = var33.append(var16);
        StringBuilder var36 = var33.append("/");
        StringBuilder var37 = var33.append(var15, var5);
        StringBuilder var38 = var33.append("/");
        StringBuilder var39 = var33.append(var17);
        String var40 = var33.toString();
        StringBuilder var41 = new StringBuilder();
        StringBuilder var42 = var41.append("/");
        if (var18 != null && var18 != 0) {
            // jump to target [offset 8]
        }
        StringBuilder var46 = var41.append("");
        StringBuilder var47 = var41.append(var17);
        String var48 = var41.toString();
        long var49 = var7.getLong(6);
        long var50 = var7.getLong(7);
        String var51 = var7.getString(4);
        long var52 = var7.getLong(5);
        s0 var53 = new s0(this, var40, var32, var48, var51, var52, r17, r18, r19, var50, r21);
        boolean var54 = "/".add(var53);
        var7.close();
        return "/";
        j var57 = new j("Could not query MediaStore recycle bin");
        throw var57;
        if (var7 == null || var7 == 0) {
            // jump to target [offset 10]
        }
        var7.close();
        "/".addSuppressed(var57);
        throw "/";
        j var65 = new j("Could not query MediaStore recycle bin", var57);
        throw var65;
    }

    private static o1 u0(Context p0) {
        ContentResolver var1 = p0.getContentResolver();
        Uri var2 = MediaStore$Files.getContentUri("external");
        Bundle var3 = u.v0();
        Cursor var4 = var1.query(var2, var2, var3, 0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 34]
        }
        boolean var8 = var4.moveToNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        long var12 = var4.getLong(0);
        o1 var13 = new o1(0L, var2, 0L, 0);
        var4.close();
        return var13;
        j var16 = new j("Could not query MediaStore recycle bin size");
        throw var16;
        if (var4 == null || var4 == 0) {
            // jump to target [offset 10]
        }
        var4.close();
        var16.addSuppressed(var4);
        throw var16;
        j var24 = new j("Could not query MediaStore recycle bin size", var4);
        throw var24;
    }

    private static Bundle v0() {
        Bundle var1 = new Bundle();
        var1.putInt("android:query-arg-match-trashed", 3);
        var1.putString("android:query-arg-sql-selection", "is_trashed = 1");
        return var1;
    }

    public j A(String p0) {
        Object var1 = this.h.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        s0 var6 = new s0(this, p0);
        return var6;
    }

    public InputStream B(String p0, String p1, String p2) {
        boolean var1 = t.k1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        boolean var5 = TextUtils.isEmpty(p2);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        Uri var9 = Uri.parse(p2);
        InputStream var10 = this.s0(var9);
        return var10;
        return 0;
    }

    public boolean C(j p0) {
        return 0;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = h1.F(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 47]
        }
        boolean var5 = t.k1();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 5]
        }
        return Collections.EMPTY_LIST;
        List var10 = this.t0();
        HashMap var11 = new HashMap();
        Iterator var12 = var10.iterator();
        boolean var13 = var12.hasNext();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 16]
        }
        Object var17 = var12.next();
        String var18 = var17.v();
        Object var19 = var11.put(var18, var17);
        this.h = var11;
        return var10;
        a.m("MediaStore recycle bin has no subfolders");
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = t.k1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 54]
        }
        boolean var5 = p0.isDirectory();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 48]
        }
        if ((p0 instanceof s0) != null && (p0 instanceof s0) != 0) {
            // jump to target [offset 3]
        }
        String var12 = p0.m();
        Uri var13 = p0.W();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 30]
        }
        if (var12 == null || var12 == 0) {
            // jump to target [offset 28]
        }
        boolean var20 = var12.startsWith("image/");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 11]
        }
        boolean var24 = var12.startsWith("video/");
        if (var24 != null && var24 != 0) {
            // jump to target [offset 3]
        }
        String var28 = var13.toString();
        String var29 = e0.g0(p0, var28);
        return var29;
        return 0;
    }

    public void G(j p0) {
        this.Q(p0);
        return;
    }

    public InputStream H(j p0, long p1) {
        j var1 = new j("Restore the file before opening");
        throw var1;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        this.g0(p2, 1, 0);
        return;
    }

    public boolean J() {
        return 0;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        j var1 = new j("Cannot write to the MediaStore recycle bin");
        throw var1;
    }

    public void L(j p0, j p1, c p2, i p3) {
        j var1 = new j("Restore the file before copying");
        throw var1;
    }

    public void M(j p0, j p1, c p2, i p3) {
        j var1 = new j("Restore the file before moving");
        throw var1;
    }

    public boolean N(j p0) {
        return 0;
    }

    public boolean O(j p0) {
        return 0;
    }

    public boolean P() {
        return 0;
    }

    public void Q(j p0) {
        int var1 = this.o0(p0, 0);
        return;
    }

    public boolean R(j p0, j p1) {
        return 0;
    }

    public boolean a() {
        return 1;
    }

    public void b() {
        this.h = Collections.EMPTY_MAP;
        return;
    }

    public boolean d0(j p0) {
        return 0;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        j var1 = new j("Use the recycle bin name filter");
        throw var1;
    }

    public int o0(j p0, boolean p1) {
        boolean var1 = t.k1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 39]
        }
        if ((p0 instanceof s0) == null || (p0 instanceof s0) == 0) {
            // jump to target [offset 35]
        }
        o0 var8 = this.v();
        o0 var9 = p0.I();
        boolean var10 = var8.equals(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 21]
        }
        Uri var14 = p0.W();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 7]
        }
        int var18 = this.n0(var14, p1);
        return var18;
        a.m("Cannot change the recycle bin root");
        return 0;
        a.m("Invalid MediaStore recycle bin item");
        return 0;
    }

    public Uri q0(j p0) {
        boolean var1 = t.k1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 129]
        }
        if ((p0 instanceof s0) != null && (p0 instanceof s0) != 0) {
            // jump to target [offset 4]
        }
        Uri var8 = p0.W();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Context var13 = this.p();
        ContentResolver var14 = var13.getContentResolver();
        Cursor var15 = var14.query(var8, var14, 0, 0, 0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 86]
        }
        boolean var19 = var15.moveToFirst();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 80]
        }
        int var23 = var15.getInt(1);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        String var27 = var15.getString(0);
        boolean var28 = TextUtils.isEmpty(var27);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 25]
        }
        boolean var32 = var27.startsWith("/");
        if (var32 != null && var32 != 0) {
            // jump to target [offset 3]
        }
        String var36 = h1.V(var27);
        String var37 = h1.s(var36);
        boolean var38 = TextUtils.isEmpty(var37);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 6]
        }
        var15.close();
        return 0;
        j var44 = j.G();
        o0 var45 = var44.K(var37, 0);
        String var46 = e0.Z(var45, var37);
        Uri var47 = Uri.parse(var46);
        var15.close();
        return var47;
        var15.close();
        var47.addSuppressed(var47);
        throw var47;
        if (var47 == null || var47 == 0) {
            // jump to target [offset 3]
        }
        return 0;
    }
}
