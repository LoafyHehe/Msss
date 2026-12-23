// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.bookmark.Bookmark (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.bookmark;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import ax.l6.i;
import ax.u6.s;
import ax.x6.o0;
import java.io.Serializable;
import java.util.List;

public class Bookmark implements Serializable {

    private o0 X;
    @c(value = "type")
    private int Y;
    @c(value = "name")
    private String Z;
    @c(value = "location_key")
    private final int n0;
    @c(value = "path")
    private String o0;
    @c(value = "file_id")
    private final String p0;
    private long q;
    @c(value = "is_dir")
    private final boolean q0;
    @c(value = "location")
    private i r0;
    @c(value = "time_millis")
    private long s0;

    private Bookmark(int p0, String p1, o0 p2, String p3, String p4, boolean p5, long p6) {
        super();
        this.Y = p0;
        this.Z = p1;
        this.X = p2;
        i var5 = p2.d();
        this.r0 = var5;
        int var7 = p2.b();
        this.n0 = var7;
        this.o0 = p3;
        this.p0 = p4;
        this.q0 = p5;
        this.s0 = p6;
        return;
    }

    public static String J(List p0) {
        Bookmark$1 var1 = new Bookmark$1();
        a var2 = new a();
        a var3 = var2.d(i.class, var1);
        Gson var4 = var3.b();
        String var5 = var4.t(p0);
        return var5;
    }

    public static Bookmark a(Context p0) {
        o0 var1 = b.u(p0);
        String var2 = var1.f(p0);
        b var3 = b.F(p0);
        File var4 = var3.v();
        String var5 = var4.getAbsolutePath();
        Bookmark var6 = Bookmark.b(5, var2, var1, var5, 0, 1, -1L, r7);
        return var6;
    }

    private static Bookmark b(int p0, String p1, o0 p2, String p3, String p4, boolean p5, long p6) {
        Bookmark var1 = new Bookmark(p0, p1, p2, p3, p4, p5, p6, r8);
        return var1;
    }

    public static Bookmark c(Context p0, Uri p1) {
        String var1 = p1.getScheme();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 32]
        }
        String var5 = p1.getHost();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 26]
        }
        String var9 = p1.getPath();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        k var13 = k.a(p1);
        o0 var14 = var13.e();
        String var15 = var13.f();
        Bookmark var16 = Bookmark.d(p0, var14, var15);
        return var16;
        return 0;
    }

    public static Bookmark d(Context p0, o0 p1, String p2) {
        String var1 = p1.f(p0);
        Bookmark var2 = Bookmark.b(5, var1, p1, p2, 0, 1, -1L, r7);
        return var2;
    }

    public static Bookmark e(Cursor p0) {
        int var1 = p0.getColumnIndex("type");
        int var2 = p0.getInt(var1);
        int var3 = p0.getColumnIndex("display_name");
        String var4 = p0.getString(var3);
        int var5 = p0.getColumnIndex("location_name");
        String var6 = p0.getString(var5);
        i var7 = i.j(var6);
        int var8 = p0.getColumnIndex("location_key");
        int var9 = p0.getInt(var8);
        o0 var10 = o0.a(var7, var9);
        int var11 = p0.getColumnIndex("path");
        String var12 = p0.getString(var11);
        int var13 = p0.getColumnIndex("file_id");
        String var14 = p0.getString(var13);
        int var15 = p0.getColumnIndex("is_directory");
        int var16 = p0.getInt(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        int var20 = p0.getColumnIndex("timestamp");
        long var21 = p0.getLong(var20);
        Bookmark var22 = Bookmark.b(var2, var4, var10, var12, var14, 0, var21, r8);
        int var23 = p0.getColumnIndex("_id");
        long var24 = p0.getLong(var23);
        var22.E(var24, var4);
        return var22;
    }

    public static Bookmark f(Bookmark p0) {
        o0 var1 = p0.u();
        long var2 = p0.y();
        Bookmark var3 = Bookmark.b(p0.Y, p0.Z, var1, p0.o0, p0.p0, p0.q0, var2, r7);
        return var3;
    }

    public static Bookmark g(Context p0, String p1) {
        k var1 = z.g(p1);
        o0 var2 = var1.T();
        Bookmark var3 = Bookmark.d(p0, var2, p1);
        return var3;
    }

    public static Bookmark h(String p0, o0 p1, String p2, String p3, boolean p4) {
        long var1 = System.currentTimeMillis();
        Bookmark var2 = new Bookmark(2, p0, p1, p2, p3, p4, var1, r8);
        return var2;
    }

    public static Bookmark i(Context p0, o0 p1, String p2) {
        String var1 = p1.f(p0);
        long var2 = System.currentTimeMillis();
        Bookmark var3 = Bookmark.b(5, var1, p1, p2, 0, 1, var2, r7);
        return var3;
    }

    public static Bookmark j(o0 p0, String p1, String p2, boolean p3, long p4) {
        Bookmark var1 = new Bookmark(3, 0, p0, p1, p2, p3, p4, r8);
        return var1;
    }

    public static Bookmark k(Bookmark p0) {
        Bookmark var1 = Bookmark.f(p0);
        var1.I(4);
        long var3 = p0.y();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 9]
        }
        long var7 = System.currentTimeMillis();
        var1.H(var7, r2);
        return var1;
    }

    public static Bookmark l(Context p0, i p1) {
        o0 var1 = o0.a(p1, 0);
        Bookmark var2 = Bookmark.n(p0, var1);
        return var2;
    }

    public static Bookmark m(Context p0, i p1, int p2) {
        o0 var1 = o0.a(p1, p2);
        Bookmark var2 = Bookmark.n(p0, var1);
        return var2;
    }

    public static Bookmark n(Context p0, o0 p1) {
        String var1 = p1.f(p0);
        String var2 = p1.e();
        Bookmark var3 = new Bookmark(1, var1, p1, var2, 0, 1, -1L, r8);
        return var3;
    }

    public static Bookmark o(s p0) {
        o0 var1 = p0.f();
        String var2 = p0.e();
        boolean var3 = TextUtils.isEmpty(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 29]
        }
        k var7 = z.e(var1);
        boolean var8 = var7.a();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 13]
        }
        String var12 = var7.w();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        String var16 = var7.w();
        String var17 = var1.e();
        String var18 = p0.e();
        String var19 = p0.g();
        Bookmark var20 = new Bookmark(1, var19, var1, var17, var17, 1, -1L, r8);
        return var20;
    }

    public static List p(String p0) {
        Bookmark$2 var1 = new Bookmark$2();
        a var2 = new a();
        a var3 = var2.d(i.class, var1);
        Gson var4 = var3.b();
        Bookmark$a var5 = new Bookmark$a();
        Type var6 = var5.d();
        Object var7 = var4.l(p0, var6);
        return var7;
        b var9 = c.h();
        b var10 = var9.b("GSON TYPE TOKEN");
        b var11 = var10.l(var7);
        var11.h();
        return 0;
    }

    public boolean A() {
        return this.q0;
    }

    public boolean B(i p0, int p1) {
        i var1 = this.s();
        if (var1 != p0) {
            // jump to target [offset 10]
        }
        int var5 = this.t();
        if (var5 != p1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean C(Bookmark p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        i var5 = this.s();
        i var6 = p0.s();
        if (var5 != var6) {
            // jump to target [offset 14]
        }
        int var10 = this.t();
        int var11 = p0.t();
        if (var10 != var11) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean D(Bookmark p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var5 = this.C(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 18]
        }
        String var9 = p0.w();
        String var10 = this.w();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void E(long p0) {
        this.q = p0;
        return;
    }

    public void F(String p0) {
        this.Z = p0;
        return;
    }

    public void G(String p0) {
        this.o0 = p0;
        return;
    }

    public void H(long p0) {
        this.s0 = p0;
        return;
    }

    public void I(int p0) {
        this.Y = p0;
        return;
    }

    public String q() {
        return this.p0;
    }

    public Drawable r(Context p0) {
        boolean var1 = this.A();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        Drawable var5 = a.c(p0, 2131231339);
        return var5;
        String var7 = this.w();
        Drawable var8 = d0.g(var5, var7, 1);
        return var8;
    }

    public i s() {
        return this.r0;
    }

    public int t() {
        return this.n0;
    }

    public o0 u() {
        if (this.X != null && this.X != 0) {
            // jump to target [offset 12]
        }
        o0 var4 = o0.a(this.r0, this.n0);
        this.X = var4;
        return var4;
    }

    public String v() {
        return this.Z;
    }

    public String w() {
        return this.o0;
    }

    public String x() {
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        o0 var5 = this.u();
        Boolean var6 = Boolean.valueOf(this.q0);
        String var7 = h1.w(var5, this.o0, var6);
        return var7;
    }

    public long y() {
        return this.s0;
    }

    public int z() {
        return this.Y;
    }
}
