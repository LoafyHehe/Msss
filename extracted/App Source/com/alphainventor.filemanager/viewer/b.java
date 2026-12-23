// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
import ax.n7.d;
import ax.v7.a;
import ax.x6.l;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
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
        Context var1 = p0.a();
        d var2 = new d(var1, this.c1);
        this.d1 = var2;
        return;
    }

    public static void E0(b p0, boolean p1) {
        p0.m1(p1);
        return;
    }

    public static void F0(b p0, l p1, com.android.ex.photo.c p2) {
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
        if (var1) {
            String var2 = e0.b0(p2);
        } else {
            if (p1 != null) {
                String var3 = p1.F(p2);
            } else {
                b.e("what case is this?");
                String var4 = e0.d0(p2);
            }
        }
        boolean var5 = e0.M(p2);
        if (var5) {
            long var6 = p2.i();
            if (r4 < 0) {
            }
        }
        MatrixCursor$RowBuilder var7 = p0.newRow();
        String var8 = p2.H();
        MatrixCursor$RowBuilder var9 = var7.add(var8);
        String var10 = p2.s();
        MatrixCursor$RowBuilder var11 = var9.add(var10);
        String var12 = p2.H();
        MatrixCursor$RowBuilder var13 = var11.add(var12);
        MatrixCursor$RowBuilder var14 = var13.add(null);
        String var15 = p2.m();
        MatrixCursor$RowBuilder var16 = var14.add(var15);
        return;
    }

    public static MatrixCursor M0(ArrayList p0, k p1) {
        MatrixCursor var1 = new MatrixCursor(a.a);
        int var2 = p0.size();
        if (0 < var2) {
            Object var3 = p0.get(0);
            b.L0(var1, p1, var3);
            continue;
        }
        return var1;
    }

    private ArrayList O0(List p0, boolean p1, int p2) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            if (p1) {
                Uri var5 = HttpServerService.m(p2, var4);
            } else {
                Uri var6 = w.L(var4, false);
            }
            String var7 = var4.H();
            e$a var8 = new e$a(var6, var7, null);
            boolean var9 = var1.add(var8);
            continue;
        }
        return var1;
    }

    private b$f P0(Context p0, boolean p1, j p2, Uri p3, boolean p4) {
        boolean var1 = x0.L3(p0, p3);
        if (p1) {
            return b$f.q;
        }
        boolean var2 = x0.N3(p0, c$a.X, p2, p4);
        if (var2) {
            boolean var3 = x0.Q3(p0, c$a.X, p2, p4);
            if (!var3) {
                return b$f.X;
            }
        }
        boolean var4 = j.G(p0);
        if (var4) {
            String var5 = p2.m();
            boolean var6 = d0.T(var5, var1);
            if (var6) {
                return b$f.q;
            }
        }
        Intent var7 = b.Y0(p0, p2, true, p4);
        if (var7 != null) {
            boolean var8 = w.U(var7);
            if (var8) {
                return b$f.q;
            }
        }
        return b$f.Y;
    }

    private void Q0(ArrayList p0, j p1) {
        String var1 = p1.H();
        int var2 = p0.size();
        if (0 < var2) {
            Object var3 = p0.get(0);
            String var4 = var3.H();
            boolean var5 = v.j(var1, var4);
            if (!var5) { continue; }
            return;
        }
        p0.add(0, p1);
        return;
    }

    private ArrayList R0(Context p0, Uri p1, List p2) {
        boolean var1 = x0.L3(p0, p1);
        ArrayList var2 = new ArrayList();
        Iterator var3 = p2.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            boolean var6 = d0.I(var5, var1);
            if (!var6) { continue; }
            boolean var7 = var2.add(var5);
            continue;
        }
        return var2;
    }

    private j S0(String p0) {
        if (p0 == null) {
            return null;
        }
        List var1 = this.V0();
        if (var1 == null) {
            return null;
        }
        int var2 = var1.size();
        if (0 < var2) {
            Object var3 = var1.get(0);
            String var4 = var3.H();
            boolean var5 = p0.equals(var4);
            if (var5) {
                return var3;
            }
            continue;
        }
        return null;
    }

    private int T0(Uri p0) {
        if (p0 == null) {
            return -1;
        }
        List var1 = this.V0();
        if (var1 == null) {
            return -1;
        }
        int var2 = var1.size();
        if (0 < var2) {
            Object var3 = var1.get(0);
            boolean var4 = e0.M(var3);
            if (var4) {
                Uri var5 = w.L(var3, false);
                boolean var6 = p0.equals(var5);
                if (!var6) { break; }
            } else {
                boolean var7 = d0.R(var3);
                if (!var7) { break; }
                f$g var8 = this.N();
                Context var9 = var8.a();
                Uri var10 = b.Z0(var9, var3);
                boolean var11 = p0.equals(var10);
                if (!var11) { break; }
            }
            return 0;
            continue;
        }
        return -1;
    }

    private void U0(a p0) {
        f$g var1 = this.N();
        if (var1 != null) {
            f$g var2 = this.N();
            var2.i();
        }
        return;
    }

    private List V0() {
        if (this.a1) {
            return this.Z0;
        }
        return this.Y0;
    }

    public static Intent Y0(Context p0, j p1, boolean p2, boolean p3) {
        String var1 = x.e(p1, "application/octet-stream");
        boolean var2 = e0.M(p1);
        if (var2) {
            Uri var3 = x0.H3(p1);
        } else {
            if (p3) {
                Uri var4 = b.Z0(p0, p1);
                continue;
            }
            File var5 = p1.Q();
            Uri var6 = w.w(var5);
            continue;
        }
        Intent var7 = x0.C3(p0, c$a.Y, var3, var1, true, p2);
        return var7;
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
        if (var1 == null) {
            return null;
        }
        View var2 = p0.T0();
        View var3 = var2.findViewById(2131362076);
        return var3;
    }

    private void c1(a p0) {
        View var1 = this.b1(p0);
        if (var1 != null) {
            var1.setVisibility(8);
        }
        return;
    }

    private boolean e1(int p0) {
        List var1 = this.V0();
        if (var1 == null) {
            return false;
        }
        int var2 = var1.size();
        if (p0 < var2) {
            if (p0 >= 0) {
                return true;
            }
        }
        return false;
    }

    private void g1(l p0, com.android.ex.photo.c p1) {
        f$g var1 = this.N();
        if (var1 == null) {
            return;
        }
        f$g var2 = this.N();
        Context var3 = var2.a();
        Uri var4 = MyFileProvider.p(p0, p1.c, r3, p1.d, r5, p1.f);
        Intent var5 = y.e(var3, var4);
        boolean var6 = this.q();
        Boolean var7 = Boolean.valueOf(var6);
        this.g1 = var7;
        var3.startActivityForResult(var5, 36002);
        return;
        this.g1 = null;
        Toast var8 = Toast.makeText(var3, 2131951934, 1);
        var8.show();
        return;
    }

    private void i1() {
        f$g var1 = this.N();
        if ((var1 instanceof ImageViewerActivity)) {
            f$g var2 = this.N();
            var2.i1();
        }
        return;
    }

    private void j1(a p0) {
        View var1 = this.b1(p0);
        if (var1 == null) {
            b.f();
            return;
        }
        String var2 = p0.b3();
        Uri var3 = Uri.parse(var2);
        boolean var4 = this.k(var3);
        if (var4) {
            p0.X2(false);
            var1.setVisibility(0);
            b$a var5 = new b$a(this, var3);
            var1.setOnClickListener(var5);
            boolean var6 = var1.requestFocus();
        } else {
            var1.setVisibility(8);
        }
        boolean var7 = this.u(p0);
        if (!var7) {
            p0.p3(null);
            return;
        }
        View var8 = this.a1();
        if (var8 == null) {
            b.f();
            return;
        }
        String var9 = p0.b3();
        j var10 = this.S0(var9);
        com.android.ex.photo.c var11 = p0.a3();
        boolean var12 = e0.M(var10);
        if (var12) {
            if (var11 != null) {
                if (var11.g == var10) {
                    if (var11.b) {
                        if (r9 >= 0) {
                            if (r9 > 0) {
                                b$b var13 = new b$b(this, p0);
                                p0.p3(var13);
                                boolean var14 = p0.h3();
                                this.m1((var14 ^ var14));
                                b$c var15 = new b$c(this, var10, var11);
                                var8.setOnClickListener(var15);
                                boolean var16 = var8.requestFocus();
                                return;
                            }
                        }
                    }
                }
            }
        }
        p0.p3(null);
        this.m1(false);
        return;
    }

    private void m1(boolean p0) {
        f$g var1 = this.N();
        if ((var1 instanceof ImageViewerActivity)) {
            f$g var2 = this.N();
            var2.u1(p0);
        }
        return;
    }

    public ax.e2.c C(int p0, Bundle p1) {
        if (p0 == 100) {
            f$g var1 = this.N();
            Context var2 = var1.a();
            b$e var3 = new b$e(var2, this.Y0, this.c1);
            return var3;
        }
        ax.e2.c var4 = super.C(p0, p1);
        return var4;
    }

    public void C0() {
        int var1 = this.w0.getCurrentItem();
        if (this.s0 >= 0) {
        } else {
        }
        List var2 = this.V0();
        if (!this.t0) {
            if (0 != 0) {
                if ((r1 + var1) > 0) {
                    if (var2 == null) {
                    } else {
                        if (this.s0 > 1) {
                            f$g var3 = this.N();
                            Resources var4 = var3.getResources();
                            Integer var5 = Integer.valueOf((r1 + var1));
                            Integer var6 = Integer.valueOf(this.s0);
                            new Object[2][0] = var5;
                            new Object[2][1] = var6;
                            String var7 = var4.getString(2131952518, new Object[2]);
                            this.G0 = var7;
                            boolean var8 = this.e1(var1);
                            if (var8) {
                                Object var9 = var2.get(var1);
                                if (var9 == null) { break; }
                                String var10 = var9.s();
                                this.H0 = var10;
                                this.H0 = "";
                            } else {
                                this.H0 = "";
                                Object var11 = var2.get(0);
                                if (var11 == null) { break; }
                                String var12 = var11.s();
                                this.G0 = var12;
                                this.G0 = "";
                                this.G0 = null;
                            }
                        }
                    }
                }
            }
        }
        f$g var13 = this.N();
        a var14 = var13.n();
        this.v0(var14);
        return;
    }

    public void N0() {
        ArrayList var1 = new ArrayList(this.Y0);
        Collections.shuffle(var1);
        this.Z0 = var1;
        if (this.f1 != null) {
            this.f1.close();
        }
        MatrixCursor var2 = b.M0(var1, this.c1);
        this.f1 = var2;
        return;
    }

    public String W0() {
        int var1 = this.w0.getCurrentItem();
        List var2 = this.V0();
        if (var2 == null) {
            return null;
        }
        if (var1 >= 0) {
            int var3 = var2.size();
            if (var1 >= var3) {
            } else {
                Object var4 = var2.get(var1);
                String var5 = var4.s();
                return var5;
            }
        }
        return null;
    }

    public String X0() {
        int var1 = this.w0.getCurrentItem();
        Cursor var2 = this.y0.x();
        if (var2 != null) {
            boolean var3 = var2.isClosed();
            if (!var3) {
                boolean var4 = var2.moveToPosition(var1);
                String var5 = this.y0.E(var2);
                return var5;
            }
        }
        return null;
    }

    public void b(boolean p0) {
        super.b(p0);
        this.i1();
        return;
    }

    public boolean d1() {
        int var1 = this.w0.getCurrentItem();
        Cursor var2 = this.y0.x();
        if (var2 != null) {
            boolean var3 = var2.isClosed();
            if (!var3) {
                boolean var4 = var2.moveToPosition(var1);
                String var5 = this.y0.E(var2);
                Uri var6 = Uri.parse(var5);
                boolean var7 = this.k(var6);
                return var7;
            }
        }
        return false;
    }

    public void e(int p0) {
        this.m1(false);
        super.e(p0);
        f$g var1 = this.N();
        if (var1 != null) {
            f$g var2 = this.N();
            var2.e(p0);
        }
        if (this.h1 != null) {
            boolean var3 = this.h1.isCancelled();
            if (!var3) {
                boolean var4 = o.n(this.h1);
                if (var4) {
                    boolean var5 = this.h1.e();
                }
            }
        }
        b$d var6 = new b$d(this, p0);
        this.h1 = var6;
        o var7 = var6.i(new Void[0]);
        return;
    }

    public void f1(int p0, int p1, Intent p2) {
        if (p0 == 36001) {
            if (p1 == -1) {
                if (p2 != null) {
                    Uri var1 = p2.getData();
                    int var2 = this.T0(var1);
                    if (var2 >= 0) {
                        PhotoViewPager var3 = this.U();
                        var3.setCurrentItem(var2);
                    }
                }
            }
        }
        return;
    }

    public void g(com.android.ex.photo.c p0, View p1) {
        f$g var1 = this.N();
        if (var1 == null) {
            return;
        }
        Object var2 = p1.getTag();
        if ((var2 instanceof b)) {
        } else {
            b var3 = new b(p1);
            p1.setTag(var3);
        }
        if (p0 == null) {
            String var4 = this.X0();
            if (var4 != null) {
                j var5 = this.S0(var4);
            } else {
            }
        }
        f$g var6 = this.N();
        Context var7 = var6.a();
        var3.d(var7, p0, null);
        return;
    }

    public boolean h1(j p0, int p1, int p2) {
        f$g var1 = this.N();
        if (var1 == null) {
            return false;
        }
        f$g var2 = this.N();
        Context var3 = var2.a();
        boolean var4 = d0.R(p0);
        if (!var4) {
            Toast var5 = Toast.makeText(var3, 2131951934, 1);
            var5.show();
            return false;
        }
        Uri var6 = b.Z0(var3, p0);
        ArrayList var7 = new ArrayList();
        String var8 = p0.H();
        e$a var9 = new e$a(var6, var8, null);
        boolean var10 = var7.add(var9);
        Intent var11 = y.j(var3, var6, var7, true, false);
        Intent var12 = var11.putExtra("slide_interval", p1);
        Intent var13 = var11.putExtra("finish_after_play", true);
        b var14 = b.i(var3);
        boolean var15 = var14.d(p0);
        Context var16 = var3.getApplicationContext();
        i var17 = this.c1.S();
        int var18 = this.c1.y();
        HttpServerService.s(var16, var17, var18, false, true, false, var11);
        var3.startActivityForResult(var11, p2);
        return true;
        Toast var22 = Toast.makeText(var3, 2131951934, 1);
        var22.show();
        b var23 = ax.jm.c.h();
        b var24 = var23.f();
        b var25 = var24.b("PVI NETWORK SLIDE:");
        b var26 = var25.l(var19);
        var26.h();
        return false;
    }

    public void i0(ax.e2.c p0, Cursor p1) {
        if (p1 != null) {
            if (p1 == this.e1) {
            } else {
                this.e1 = p1;
                super.i0(p0, p1);
                b var2 = ax.jm.c.h();
                b var3 = var2.d("IVOLF:");
                b var4 = var3.l(var1);
                var4.h();
                if (this.b1) {
                    this.b1 = false;
                    f$g var5 = this.N();
                    if (var5 != null) {
                        f$g var6 = this.N();
                        var6.k1();
                        this.C0();
                    }
                }
            }
        }
        return;
    }

    public boolean k(Uri p0) {
        String var1 = p0.getPath();
        String var2 = h1.k(var1);
        c0 var3 = d0.h(var2);
        if (c0.Z == var3) {
            return true;
        }
        return false;
    }

    public void k1() {
        this.b1 = true;
        this.t0 = true;
        f$g var1 = this.N();
        a var2 = var1.getSupportLoaderManager();
        ax.e2.c var3 = var2.d(100, null, this);
        return;
    }

    public void l1() {
        e$b var1 = this.O();
        if (var1 != null) {
            var1.m();
        }
        return;
    }

    public void m0() {
        super.m0();
        f$g var1 = this.N();
        if (var1 == null) {
        } else {
            if (this.g1 != null) {
                boolean var2 = this.g1.booleanValue();
                this.w0(var2, false);
                this.g1 = null;
                return;
            }
            f$g var3 = this.N();
            boolean var4 = var3.t();
            if (!var4) {
                this.w0(false, false);
            }
        }
        return;
    }

    public void n1(boolean p0) {
        if (p0) {
            this.N0();
            this.a1 = true;
            this.B0(this.f1, true);
            return;
        }
        if (this.e1 == null) {
            b.f();
            return;
        }
        this.a1 = false;
        this.B0(this.e1, true);
        if (this.f1 != null) {
            this.f1.close();
            this.f1 = null;
            this.Z0 = null;
        }
        return;
    }

    public void p(Uri p0, boolean p1) {
        f$g var1 = this.N();
        if (var1 == null) {
        } else {
            String var2 = p0.toString();
            j var3 = this.S0(var2);
            if (var3 == null) {
            } else {
                List var4 = this.V0();
                boolean var5 = e0.M(var3);
                if (!var5) {
                    t var6 = var3.F();
                    if (var6 != null) {
                        boolean var7 = e0.K(var6, var3);
                        if (var7) {
                            List var8 = Collections.singletonList(var6);
                            continue;
                        }
                    }
                }
                if (var4 == null) {
                    b.e("what case is this?");
                    List var9 = Collections.singletonList(var3);
                }
                f$g var10 = this.N();
                Context var11 = var10.a();
                boolean var12 = e0.M(var3);
                if (var12) {
                    b$f var13 = this.P0(var11, p1, var3, p0, false);
                    if (var13 == b$f.q) {
                        Uri var14 = w.L(var3, false);
                        ArrayList var15 = this.R0(var11, var14, var9);
                        this.Q0(var15, var3);
                        ArrayList var16 = this.O0(var15, false, 0);
                        a var17 = a.i();
                        a$b var18 = var17.m("command", "file_open");
                        a$b var19 = var18.c("loc", "ImageViewerActivity");
                        String var20 = var3.r();
                        a$b var21 = var19.c("ext", var20);
                        a$b var22 = var21.c("result", "success");
                        var22.e();
                        Intent var23 = y.j(var11, var14, var16, true, false);
                        var11.startActivityForResult(var23, 36001);
                        continue;
                        continue;
                        continue;
                        continue;
                        continue;
                        Toast var30 = Toast.makeText(var11, 2131951934, 1);
                        var30.show();
                        b var31 = ax.jm.c.h();
                        b var32 = var31.f();
                        b var33 = var32.b("PVI:");
                        b var34 = var33.l(var24);
                        var34.h();
                    } else {
                        if (var13 == b$f.X) {
                            f$g var35 = this.N();
                            Fragment var36 = var35.l();
                            if (!(var36 instanceof h0)) { break; }
                            String var37 = var3.m();
                            var36.P2(c$a.X, var3, var37, false, false);
                        } else {
                            f$g var38 = this.N();
                            Fragment var39 = var38.l();
                            if ((var39 instanceof h0)) {
                                String var40 = var3.m();
                                var39.P2(c$a.Y, var3, var40, false, false);
                                boolean var41 = d0.R(var3);
                                if (!var41) { break; }
                                Uri var42 = b.Z0(var11, var3);
                                b$f var43 = this.P0(var11, p1, var3, var42, true);
                                if (var43 != b$f.q) { break; }
                                ArrayList var44 = this.R0(var11, var42, var9);
                                this.Q0(var44, var3);
                                int var45 = var42.getPort();
                                ArrayList var46 = this.O0(var44, true, var45);
                                a var47 = a.i();
                                a$b var48 = var47.m("command", "file_open");
                                a$b var49 = var48.c("loc", "ImageViewerActivity");
                                String var50 = var3.r();
                                a$b var51 = var49.c("ext", var50);
                                a$b var52 = var51.c("result", "success");
                                var52.e();
                                Intent var53 = y.j(var11, var42, var46, true, false);
                                b var54 = b.i(var11);
                                boolean var55 = var54.d(var3);
                                b var56 = b.i(var11);
                                var56.b(var44);
                                Context var57 = var11.getApplicationContext();
                                i var58 = this.c1.S();
                                int var59 = this.c1.y();
                                HttpServerService.s(var57, var58, var59, false, true, false, var53);
                                var11.startActivityForResult(var53, 36001);
                                continue;
                                continue;
                                Toast var63 = Toast.makeText(var11, 2131951934, 1);
                                var63.show();
                                b var64 = ax.jm.c.h();
                                b var65 = var64.f();
                                b var66 = var65.b("PVI NETWORK:");
                                b var67 = var66.l(var60);
                                var67.h();
                                b var68 = b.i(var11);
                                boolean var69 = var68.d(var3);
                                b var70 = b.i(var11);
                                var70.b(var9);
                                Context var71 = var11.getApplicationContext();
                                i var72 = this.c1.S();
                                int var73 = this.c1.y();
                                HttpServerService.s(var71, var72, var73, false, true, false, null);
                                if (var43 != b$f.X) { break; }
                                continue;
                                f$g var74 = this.N();
                                Fragment var75 = var74.l();
                                if (!(var75 instanceof h0)) { break; }
                                String var76 = var3.m();
                                var75.R2(c$a.X, var42, var76, false, false);
                                StringBuilder var77 = new StringBuilder("PLAY VIDEO:");
                                String var78 = p0.toString();
                                var77.append(var78);
                                var77.append(",fileinfo:");
                                o0 var79 = var3.I();
                                var77.append(var79);
                                String var80 = var77.toString();
                                b var81 = ax.jm.c.h();
                                b var82 = var81.f();
                                b var83 = var82.b("NOT REACHABLE : IMAGE VIEWER");
                                b var84 = var83.j();
                                b var85 = var84.g(var80);
                                var85.h();
                                Toast var86 = Toast.makeText(var11, 2131951934, 1);
                                var86.show();
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public void r(a p0) {
        super.r(p0);
        this.j1(p0);
        this.U0(p0);
        return;
    }

    public ax.e2.c v(int p0, Bundle p1, String p2) {
        if (p0 != 1) {
            if (p0 == 2) { break; }
            if (p0 != 3) {
                ax.e2.c var1 = super.v(p0, p1, p2);
                return var1;
            }
        }
        f$g var2 = this.N();
        Context var3 = var2.a();
        ax.s7.c var4 = new ax.s7.c(var3, this.c1, null, p2, true, false);
        return var4;
        if (p1 != null) {
            boolean var5 = p1.getBoolean("use_factory_if_possible", true);
        } else {
        }
        f$g var6 = this.N();
        Context var7 = var6.a();
        j var8 = this.S0(p2);
        ax.s7.c var9 = new ax.s7.c(var7, this.c1, var8, p2, false, true);
        return var9;
    }

    public void w(a p0, boolean p1) {
        super.w(p0, p1);
        this.j1(p0);
        this.U0(p0);
        if (!p1) {
            this.j1(p0);
            String var1 = p0.b3();
            Uri var2 = Uri.parse(var1);
            boolean var3 = this.k(var2);
            if (var3) {
                String var4 = var2.toString();
                j var5 = this.S0(var4);
                if (var5 != null) {
                    boolean var6 = var5.h();
                    if (var6) {
                        TextView var7 = p0.Z2();
                        var7.setVisibility(8);
                        return;
                    }
                }
                this.c1(p0);
            }
        }
        return;
    }

    public void w0(boolean p0, boolean p1) {
        if (p0) {
            f$g var1 = this.N();
            if (var1 != null) {
                f$g var2 = this.N();
                boolean var3 = var2.p();
                if (!var3) {
                }
            }
        }
        super.w0(false, false);
        return;
    }

    public void y(ax.e2.c p0, Object p1) {
        this.i0(p0, p1);
        return;
    }
}
