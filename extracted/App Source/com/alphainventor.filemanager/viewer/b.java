// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import ax.e2.c;
import ax.n7.d;
import ax.v7.a;
import ax.x6.l;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import com.android.ex.photo.c;
import com.android.ex.photo.f;
import java.util.ArrayList;
import java.util.List;

public class b extends f {

    private List Y0;
    private List Z0;
    private boolean a1;
    private boolean b1;
    private k c1;
    private d d1;
    private Cursor e1;
    private Cursor f1;
    private Boolean g1;
    private b$d h1;

    public b(f$g p0, List p1, k p2) {
        super(p0);
        this.Y0 = p1;
        this.c1 = p2;
        Context var4 = p0.a();
        d var5 = new d(var4, this.c1);
        this.d1 = var5;
        return;
    }

    public static void E0(b p0, boolean p1) {
        p0.m1(p1);
        return;
    }

    public static void F0(b p0, l p1, c p2) {
        p0.g1(p1, p2);
        return;
    }

    public static boolean G0(b p0) {
        boolean var1 = p0.X();
        return var1;
    }

    public static List H0(b p0) {
        List var1 = p0.V0();
        return var1;
    }

    public static boolean I0(b p0, int p1) {
        boolean var1 = p0.e1(p1);
        return var1;
    }

    public static k J0(b p0) {
        return p0.c1;
    }

    public static d K0(b p0) {
        return p0.d1;
    }

    private static void L0(MatrixCursor p0, k p1, j p2) {
        boolean var1 = e0.U(p2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        String var5 = e0.b0(p2);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        String var9 = var5.F(p2);
        b.e("what case is this?");
        String var11 = e0.d0(p2);
        boolean var12 = e0.M(p2);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 14]
        }
        long var16 = p2.i();
        if (r4 >= 0) {
            // jump to target [offset 3]
        }
        MatrixCursor$RowBuilder var20 = p0.newRow();
        String var21 = p2.H();
        MatrixCursor$RowBuilder var22 = var20.add(var21);
        String var23 = p2.s();
        MatrixCursor$RowBuilder var24 = var22.add(var23);
        String var25 = p2.H();
        MatrixCursor$RowBuilder var26 = var24.add(var25);
        MatrixCursor$RowBuilder var27 = var26.add(0);
        String var28 = p2.m();
        MatrixCursor$RowBuilder var29 = var27.add(var28);
        return;
    }

    public static MatrixCursor M0(ArrayList p0, k p1) {
        MatrixCursor var1 = new MatrixCursor(a.a);
        int var2 = p0.size();
        if (0 >= var2) {
            // jump to target [offset 14]
        }
        Object var6 = p0.get(0);
        b.L0(var1, p1, var6);
        return var1;
    }

    private ArrayList O0(List p0, boolean p1, int p2) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 34]
        }
        Object var7 = var2.next();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        Uri var11 = HttpServerService.m(p2, var7);
        Uri var12 = w.L(var7, 0);
        String var13 = var7.H();
        e$a var14 = new e$a(var12, var13, 0);
        boolean var15 = var1.add(var14);
        return var1;
    }

    private b$f P0(Context p0, boolean p1, j p2, Uri p3, boolean p4) {
        boolean var1 = x0.L3(p0, p3);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        return b$f.q;
        boolean var6 = x0.N3(b$f.q, c$a.X, p2, p4);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        boolean var10 = x0.Q3(b$f.q, c$a.X, p2, p4);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 5]
        }
        return b$f.X;
        boolean var15 = j.G(b$f.X);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 15]
        }
        String var19 = p2.m();
        boolean var20 = d0.T(var19, var1);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 5]
        }
        return b$f.q;
        Intent var25 = b.Y0(b$f.q, p2, 1, p4);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 11]
        }
        boolean var29 = w.U(var25);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 5]
        }
        return b$f.q;
        return b$f.Y;
    }

    private void Q0(ArrayList p0, j p1) {
        String var1 = p1.H();
        int var2 = p0.size();
        if (0 >= var2) {
            // jump to target [offset 21]
        }
        Object var6 = p0.get(0);
        String var7 = var6.H();
        boolean var8 = v.j(var1, var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset -18]
        }
        return;
        p0.add(0, p1);
        return;
    }

    private ArrayList R0(Context p0, Uri p1, List p2) {
        boolean var1 = x0.L3(p0, p1);
        ArrayList var2 = new ArrayList();
        Iterator var3 = p2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 18]
        }
        Object var8 = var3.next();
        boolean var9 = d0.I(var8, var1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset -16]
        }
        boolean var13 = var2.add(var8);
        return var2;
    }

    private j S0(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        List var5 = this.V0();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var10 = var5.size();
        if (0 >= var10) {
            // jump to target [offset 22]
        }
        Object var14 = var5.get(0);
        String var15 = var14.H();
        boolean var16 = p0.equals(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        return var14;
        return 0;
    }

    private int T0(Uri p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        List var5 = this.V0();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        int var10 = var5.size();
        if (0 >= var10) {
            // jump to target [offset 53]
        }
        Object var14 = var5.get(0);
        boolean var15 = e0.M(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        Uri var19 = w.L(var14, 0);
        boolean var20 = p0.equals(var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 28]
        }
        boolean var24 = d0.R(var20);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 21]
        }
        f$g var28 = this.N();
        Context var29 = var28.a();
        Uri var30 = b.Z0(var29, var20);
        boolean var31 = p0.equals(var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    private void U0(a p0) {
        f$g var1 = this.N();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        f$g var5 = this.N();
        var5.i();
        return;
    }

    private List V0() {
        if (this.a1 == null || this.a1 == 0) {
            // jump to target [offset 5]
        }
        return this.Z0;
        return this.Y0;
    }

    public static Intent Y0(Context p0, j p1, boolean p2, boolean p3) {
        String var1 = x.e(p1, "application/octet-stream");
        boolean var2 = e0.M(p1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        Uri var6 = x0.H3(p1);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 7]
        }
        Uri var10 = b.Z0(p0, var6);
        File var11 = var10.Q();
        Uri var12 = w.w(var11);
        Intent var13 = x0.C3(p0, c$a.Y, var6, var1, 1, p2);
        return var13;
    }

    public static Uri Z0(Context p0, j p1) {
        b var1 = b.i(p0);
        int var2 = var1.l();
        Uri var3 = HttpServerService.m(var2, p1);
        return var3;
    }

    private View a1() {
        View var1 = this.M(2131361977);
        return var1;
    }

    private View b1(a p0) {
        View var1 = p0.T0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        View var6 = 0.T0();
        View var7 = var6.findViewById(2131362076);
        return var7;
    }

    private void c1(a p0) {
        View var1 = this.b1(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        var1.setVisibility(8);
        return;
    }

    private boolean e1(int p0) {
        List var1 = this.V0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var6 = var1.size();
        if (p0 >= var6) {
            // jump to target [offset 6]
        }
        if (p0 < 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void g1(l p0, c p1) {
        f$g var1 = this.N();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        f$g var6 = this.N();
        Context var7 = var6.a();
        Uri var8 = MyFileProvider.p(p0, p1.c, r3, p1.d, r5, p1.f);
        Intent var9 = y.e(var7, var8);
        boolean var10 = this.q();
        Boolean var11 = Boolean.valueOf(var10);
        this.g1 = var11;
        var7.startActivityForResult(var9, 36002);
        return;
        this.g1 = 0;
        Toast var16 = Toast.makeText(var7, 2131951934, 1);
        var16.show();
        return;
    }

    private void i1() {
        f$g var1 = this.N();
        if ((var1 instanceof ImageViewerActivity) == null || (var1 instanceof ImageViewerActivity) == 0) {
            // jump to target [offset 11]
        }
        f$g var5 = this.N();
        var5.i1();
        return;
    }

    private void j1(a p0) {
        View var1 = this.b1(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 6]
        }
        b.f();
        return;
        String var7 = p0.b3();
        Uri var8 = Uri.parse(var7);
        boolean var9 = this.k(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 20]
        }
        p0.X2(0);
        var1.setVisibility(0);
        b$a var15 = new b$a(this, var8);
        var1.setOnClickListener(var15);
        boolean var17 = var1.requestFocus();
        var1.setVisibility(8);
        boolean var19 = this.u(p0);
        if (var19 != null && var19 != 0) {
            // jump to target [offset 6]
        }
        p0.p3(0);
        return;
        View var25 = this.a1();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 6]
        }
        b.f();
        return;
        String var31 = p0.b3();
        j var32 = this.S0(var31);
        c var33 = p0.a3();
        boolean var34 = e0.M(var32);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 55]
        }
        if (var33 == null || var33 == 0) {
            // jump to target [offset 53]
        }
        if (var33.g != var32) {
            // jump to target [offset 49]
        }
        if (var33.b == null || var33.b == 0) {
            // jump to target [offset 45]
        }
        if (r9 < 0) {
            // jump to target [offset 37]
        }
        if (r9 <= 0) {
            // jump to target [offset 31]
        }
        b$b var53 = new b$b(this, p0);
        p0.p3(var53);
        boolean var55 = p0.h3();
        this.m1(var55);
        b$c var57 = new b$c(this, var32, var33);
        var25.setOnClickListener(var57);
        boolean var59 = var25.requestFocus();
        return;
        var57.p3(var53);
        this.m1(0);
        return;
    }

    private void m1(boolean p0) {
        f$g var1 = this.N();
        if ((var1 instanceof ImageViewerActivity) == null || (var1 instanceof ImageViewerActivity) == 0) {
            // jump to target [offset 11]
        }
        f$g var5 = this.N();
        var5.u1(p0);
        return;
    }

    public c C(int p0, Bundle p1) {
        if (p0 != 100) {
            // jump to target [offset 20]
        }
        f$g var4 = this.N();
        Context var5 = var4.a();
        b$e var6 = new b$e(var5, this.Y0, this.c1);
        return var6;
        c var8 = super.C(var6, var5);
        return var8;
    }

    public void C0() {
        int var1 = this.w0.getCurrentItem();
        if (this.s0 < 0) {
            // jump to target [offset 4]
        }
        List var5 = this.V0();
        if (this.t0 != null && this.t0 != 0) {
            // jump to target [offset 94]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 92]
        }
        if (r1 <= 0) {
            // jump to target [offset 90]
        }
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        if (this.s0 <= 1) {
            // jump to target [offset 63]
        }
        f$g var21 = this.N();
        Resources var22 = var21.getResources();
        Integer var23 = Integer.valueOf(r1);
        Integer var24 = Integer.valueOf(this.s0);
        new Object[2][0] = var23;
        new Object[2][1] = var24;
        String var27 = var22.getString(2131952518, new Object[2]);
        this.G0 = var27;
        boolean var29 = this.e1(var1);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 20]
        }
        Object var33 = var5.get(var1);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 9]
        }
        String var37 = var33.s();
        this.H0 = var37;
        this.H0 = "";
        this.H0 = "";
        Object var41 = var5.get(0);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 9]
        }
        String var45 = var41.s();
        this.G0 = var45;
        this.G0 = "";
        this.G0 = 0;
        f$g var49 = this.N();
        a var50 = var49.n();
        this.v0(var50);
        return;
    }

    public void N0() {
        ArrayList var1 = new ArrayList(this.Y0);
        Collections.shuffle(var1);
        this.Z0 = var1;
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 5]
        }
        this.f1.close();
        MatrixCursor var8 = b.M0(var1, this.c1);
        this.f1 = var8;
        return;
    }

    public String W0() {
        int var1 = this.w0.getCurrentItem();
        List var2 = this.V0();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (var1 < 0) {
            // jump to target [offset 20]
        }
        int var10 = var2.size();
        if (var1 < var10) {
            // jump to target [offset 3]
        }
        Object var14 = var2.get(var1);
        String var15 = var14.s();
        return var15;
        return 0;
    }

    public String X0() {
        int var1 = this.w0.getCurrentItem();
        Cursor var2 = this.y0.x();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        boolean var6 = var2.isClosed();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 12]
        }
        boolean var10 = var2.moveToPosition(var1);
        String var11 = this.y0.E(var2);
        return var11;
        return 0;
    }

    public void b(boolean p0) {
        super.b(p0);
        this.i1();
        return;
    }

    public boolean d1() {
        int var1 = this.w0.getCurrentItem();
        Cursor var2 = this.y0.x();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 26]
        }
        boolean var6 = var2.isClosed();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 20]
        }
        boolean var10 = var2.moveToPosition(var1);
        String var11 = this.y0.E(var2);
        Uri var12 = Uri.parse(var11);
        boolean var13 = this.k(var12);
        return var13;
        return 0;
    }

    public void e(int p0) {
        this.m1(0);
        super.e(p0);
        f$g var3 = this.N();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 9]
        }
        f$g var7 = this.N();
        var7.e(p0);
        if (this.h1 == null || this.h1 == 0) {
            // jump to target [offset 21]
        }
        boolean var12 = this.h1.isCancelled();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 15]
        }
        boolean var16 = o.n(this.h1);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 7]
        }
        boolean var20 = this.h1.e();
        b$d var21 = new b$d(this, p0);
        this.h1 = var21;
        o var23 = var21.i(new Void[0]);
        return;
    }

    public void f1(int p0, int p1, Intent p2) {
        if (p0 != 36001) {
            // jump to target [offset 24]
        }
        if (p1 != -1) {
            // jump to target [offset 21]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 19]
        }
        Uri var10 = p2.getData();
        int var11 = this.T0(var10);
        if (var11 < 0) {
            // jump to target [offset 9]
        }
        PhotoViewPager var15 = this.U();
        var15.setCurrentItem(var11);
        return;
    }

    public void g(c p0, View p1) {
        f$g var1 = this.N();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        Object var6 = p1.getTag();
        if ((var6 instanceof b) == null || (var6 instanceof b) == 0) {
            // jump to target [offset 5]
        }
        b var10 = new b(p1);
        p1.setTag(var10);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 13]
        }
        String var15 = this.X0();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 7]
        }
        j var19 = this.S0(var15);
        f$g var20 = this.N();
        Context var21 = var20.a();
        var10.d(var21, p0, 0);
        return;
    }

    public boolean h1(j p0, int p1, int p2) {
        f$g var1 = this.N();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        f$g var6 = this.N();
        Context var7 = var6.a();
        boolean var8 = d0.R(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 10]
        }
        Toast var12 = Toast.makeText(var7, 2131951934, 1);
        var12.show();
        return 0;
        Uri var15 = b.Z0(var7, var12);
        ArrayList var16 = new ArrayList();
        String var17 = var12.H();
        e$a var18 = new e$a(var15, var17, 0);
        boolean var19 = var16.add(var18);
        Intent var20 = y.j(var7, var15, var16, 1, 0);
        Intent var21 = var20.putExtra("slide_interval", p1);
        Intent var22 = var20.putExtra("finish_after_play", 1);
        b var23 = b.i(var7);
        boolean var24 = var23.d(var12);
        Context var25 = var7.getApplicationContext();
        i var26 = this.c1.S();
        int var27 = this.c1.y();
        HttpServerService.s(var25, var26, var27, 0, 1, 0, var20);
        var7.startActivityForResult(var20, p2);
        return 1;
        Toast var31 = Toast.makeText(var7, 2131951934, 1);
        var31.show();
        b var33 = c.h();
        b var34 = var33.f();
        b var35 = var34.b("PVI NETWORK SLIDE:");
        b var36 = var35.l(var20);
        var36.h();
        return 0;
    }

    public void i0(c p0, Cursor p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        if (p1 != this.e1) {
            // jump to target [offset 3]
        }
        this.e1 = p1;
        super.i0(p0, p1);
        b var9 = c.h();
        b var10 = var9.d("IVOLF:");
        b var11 = var10.l(p0);
        var11.h();
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 23]
        }
        this.b1 = 0;
        f$g var17 = this.N();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 14]
        }
        f$g var21 = this.N();
        var21.k1();
        this.C0();
        return;
    }

    public boolean k(Uri p0) {
        String var1 = p0.getPath();
        String var2 = h1.k(var1);
        c0 var3 = d0.h(var2);
        if (c0.Z != var3) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void k1() {
        this.b1 = 1;
        this.t0 = 1;
        f$g var3 = this.N();
        a var4 = var3.getSupportLoaderManager();
        c var5 = var4.d(100, 0, this);
        return;
    }

    public void l1() {
        e$b var1 = this.O();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        var1.m();
        return;
    }

    public void m0() {
        super.m0();
        f$g var2 = this.N();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        if (this.g1 == null || this.g1 == 0) {
            // jump to target [offset 13]
        }
        boolean var9 = this.g1.booleanValue();
        this.w0(var9, 0);
        this.g1 = 0;
        return;
        f$g var13 = this.N();
        boolean var14 = var13.t();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 5]
        }
        this.w0(0, 0);
        return;
    }

    public void n1(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 13]
        }
        this.N0();
        this.a1 = 1;
        this.B0(this.f1, 1);
        return;
        if (this.e1 != null && this.e1 != 0) {
            // jump to target [offset 6]
        }
        b.f();
        return;
        this.a1 = 0;
        this.B0(this.e1, 1);
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 10]
        }
        this.f1.close();
        this.f1 = 0;
        this.Z0 = 0;
        return;
    }

    public void p(Uri p0, boolean p1) {
        f$g var1 = this.N();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        String var5 = p0.toString();
        j var6 = this.S0(var5);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 4]
        }
        List var10 = this.V0();
        boolean var11 = e0.M(var6);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 23]
        }
        t var15 = var6.F();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 17]
        }
        boolean var19 = e0.K(var15, var6);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 11]
        }
        List var23 = Collections.singletonList(var15);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 11]
        }
        b.e("what case is this?");
        List var28 = Collections.singletonList(var15);
        f$g var29 = this.N();
        Context var30 = var29.a();
        boolean var31 = e0.M(var15);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 194]
        }
        b$f var35 = this.P0(var30, p1, var15, p0, 0);
        if (var35 != b$f.q) {
            // jump to target [offset 103]
        }
        Uri var39 = w.L(var15, 0);
        ArrayList var40 = this.R0(var30, var39, var28);
        this.Q0(var40, var15);
        ArrayList var42 = this.O0(var40, 0, 0);
        a var43 = a.i();
        a$b var44 = var43.m("command", "file_open");
        a$b var45 = var44.c("loc", "ImageViewerActivity");
        String var46 = var15.r();
        a$b var47 = var45.c("ext", var46);
        a$b var48 = var47.c("result", "success");
        var48.e();
        Intent var50 = y.j(var30, var39, var42, 1, 0);
        var30.startActivityForResult(var50, 36001);
        Toast var52 = Toast.makeText(var30, 2131951934, 1);
        var52.show();
        b var54 = c.h();
        b var55 = var54.f();
        b var56 = var55.b("PVI:");
        b var57 = var56.l(var50);
        var57.h();
        if ("PVI:" != b$f.X) {
            // jump to target [offset 35]
        }
        f$g var62 = this.N();
        Fragment var63 = var62.l();
        if ((var63 instanceof h0) == null || (var63 instanceof h0) == 0) {
            // jump to target [offset 359]
        }
        String var67 = 1.m();
        var63.P2(c$a.X, 1, var67, 0, 0);
        f$g var69 = this.N();
        Fragment var70 = var69.l();
        if ((var70 instanceof h0) == null || (var70 instanceof h0) == 0) {
            // jump to target [offset 324]
        }
        String var74 = 1.m();
        var70.P2(c$a.Y, 1, var74, 0, 0);
        boolean var76 = d0.R(var70);
        if (var76 == null || var76 == 0) {
            // jump to target [offset 230]
        }
        Uri var80 = b.Z0((var70 instanceof h0), var70);
        b$f var81 = this.P0((var70 instanceof h0), p1, var70, var80, 1);
        if (var81 != b$f.q) {
            // jump to target [offset 132]
        }
        ArrayList var85 = this.R0((var70 instanceof h0), var80, var28);
        this.Q0(var85, var70);
        int var87 = var80.getPort();
        ArrayList var88 = this.O0(var85, 1, var87);
        a var89 = a.i();
        a$b var90 = var89.m("command", "file_open");
        a$b var91 = var90.c("loc", "ImageViewerActivity");
        String var92 = var70.r();
        a$b var93 = var91.c("ext", var92);
        a$b var94 = var93.c("result", "success");
        var94.e();
        Intent var96 = y.j((var70 instanceof h0), var80, var88, 1, 0);
        b var97 = b.i((var70 instanceof h0));
        boolean var98 = var97.d(var70);
        b var99 = b.i((var70 instanceof h0));
        var99.b(var85);
        Context var101 = (var70 instanceof h0).getApplicationContext();
        i var102 = this.c1.S();
        int var103 = this.c1.y();
        HttpServerService.s(var101, var102, var103, 0, 1, 0, var96);
        (var70 instanceof h0).startActivityForResult(var96, 36001);
        Toast var106 = Toast.makeText((var70 instanceof h0), 2131951934, 1);
        var106.show();
        b var108 = c.h();
        b var109 = var108.f();
        b var110 = var109.b("PVI NETWORK:");
        b var111 = var110.l(this.c1);
        var111.h();
        b var113 = b.i(var110);
        boolean var114 = var113.d(var70);
        b var115 = b.i(var110);
        var115.b(var94);
        Context var117 = var110.getApplicationContext();
        i var118 = this.c1.S();
        int var119 = this.c1.y();
        HttpServerService.s(var117, var118, var119, 0, 1, 0, 0);
        // ... (53 additional opcodes)
    }

    public void r(a p0) {
        super.r(p0);
        this.j1(p0);
        this.U0(p0);
        return;
    }

    public c v(int p0, Bundle p1, String p2) {
        if (p0 == 1) {
            // jump to target [offset 13]
        }
        if (p0 == 2) {
            // jump to target [offset 12]
        }
        if (p0 == 3) {
            // jump to target [offset 7]
        }
        c var10 = super.v(p0, p1, p2);
        return var10;
        f$g var12 = this.N();
        Context var13 = var12.a();
        c var14 = new c(var13, this.c1, 0, p2, 1, 0);
        return var14;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 10]
        }
        boolean var19 = p1.getBoolean("use_factory_if_possible", var14);
        f$g var20 = this.N();
        Context var21 = var20.a();
        j var22 = this.S0(p2);
        c var23 = new c(var21, this.c1, var22, p2, 0, 1);
        return var23;
    }

    public void w(a p0, boolean p1) {
        super.w(p0, p1);
        this.j1(p0);
        this.U0(p0);
        if (p1 != null && p1 != 0) {
            // jump to target [offset 48]
        }
        this.j1(p0);
        String var8 = p0.b3();
        Uri var9 = Uri.parse(var8);
        boolean var10 = this.k(var9);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 31]
        }
        String var14 = var9.toString();
        j var15 = this.S0(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 18]
        }
        boolean var19 = var15.h();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 12]
        }
        TextView var23 = p0.Z2();
        var23.setVisibility(8);
        return;
        this.c1(var23);
        return;
    }

    public void w0(boolean p0, boolean p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 20]
        }
        f$g var4 = this.N();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 14]
        }
        f$g var8 = this.N();
        boolean var9 = var8.p();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        super.w0(0, 0);
        return;
    }

    public void y(c p0, Object p1) {
        this.i0(p0, p1);
        return;
    }
}
