// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.ArchiveActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.view.KeyEvent;
import android.view.MenuItem;
import ax.m6.c;
import ax.q0.b;
import ax.t7.y;
import ax.y6.j;
import com.alphainventor.filemanager.bookmark.Bookmark;
import com.alphainventor.filemanager.file.k;
import java.io.File;
import java.util.ArrayList;

public class ArchiveActivity extends c {

    private ax.y6.i J0;
    ax.t7.i K0;
    private y L0;
    private ArrayList M0;
    private boolean N0;

    public ArchiveActivity() {
        super();
        ArrayList var1 = new ArrayList();
        this.M0 = var1;
        return;
    }

    public static File X0(ArchiveActivity p0, String p1) {
        File var1 = p0.h1(p1);
        return var1;
    }

    public static boolean Y0(ArchiveActivity p0) {
        return p0.N0;
    }

    public static ArrayList Z0(ArchiveActivity p0) {
        return p0.M0;
    }

    public static void a1(ArchiveActivity p0, Uri p1, String p2, ParcelFileDescriptor p3, Uri p4) {
        p0.c1(p1, p2, p3, p4);
        return;
    }

    public static void b1(ArchiveActivity p0, String p1, File p2, int p3, Uri p4) {
        p0.f1(p1, p2, p3, p4);
        return;
    }

    private void c1(Uri p0, String p1, ParcelFileDescriptor p2, Uri p3) {
        ax.y6.i var1 = new ax.y6.i();
        Bundle var2 = new Bundle();
        var2.putParcelable("archive_uri", p0);
        var2.putInt("archive_file_type", 3);
        var2.putString("archive_name", p1);
        int var3 = p2.getFd();
        var2.putInt("file_descriptor", var3);
        int var4 = b.S0(p0);
        var2.putInt("location_key", var4);
        var1.x2(var2);
        this.d1(var1, p3);
        return;
    }

    private void d1(ax.y6.i p0, Uri p1) {
        this.J0 = p0;
        if (p1 != null) {
            k var1 = k.a(p1);
            o0 var2 = var1.e();
            o0 var3 = p0.E3();
            if (var2 == var3) {
                String var4 = var1.f();
                p0.g4(var4);
            } else {
                b.g("location unit does not match");
            }
        }
        boolean var5 = this.isFinishing();
        if (!var5) {
            FragmentManager var6 = this.getSupportFragmentManager();
            if (!var6.H) {
                FragmentManager var7 = this.getSupportFragmentManager();
                Class var8 = var7.getClass();
                a var9 = new a(var7);
                var9.g(2131362349, this.J0, "archive");
                var9.c("archive");
                int var10 = var9.i(true);
            }
        }
        return;
    }

    private void e1(String p0, Uri p1, int p2, Uri p3, k p4) {
        ax.y6.i var1 = new ax.y6.i();
        Bundle var2 = new Bundle();
        var2.putParcelable("archive_uri", p1);
        var2.putInt("archive_file_type", p2);
        var2.putString("archive_name", p0);
        var2.putParcelable("open_uri", p3);
        if (p4 != null) {
            var1.vb(p4);
            int var3 = p4.y();
            var2.putInt("location_key", var3);
        } else {
            int var4 = b.S0(p1);
            var2.putInt("location_key", var4);
        }
        var1.x2(var2);
        this.d1(var1, p3);
        return;
    }

    private void f1(String p0, File p1, int p2, Uri p3) {
        Uri var1 = w.w(p1);
        this.e1(p0, var1, p2, p3, null);
        return;
    }

    private File h1(String p0) {
        File var1 = a.n(this, "archive-tmp");
        StringBuilder var2 = new StringBuilder("");
        long var3 = System.currentTimeMillis();
        var2.append(var3, r4);
        String var4 = var2.toString();
        File var5 = new File(var1, var4);
        boolean var6 = var5.mkdir();
        File var7 = new File(var5, p0);
        return var7;
    }

    public void C0(ax.l6.i p0, int p1, String p2, boolean p3) {
        return;
    }

    public void F0(ax.l6.i p0, int p1, String p2, boolean p3) {
        if (p3) {
            this.W0();
        }
        return;
    }

    public void G0() {
        return;
    }

    public void V0() {
        this.invalidateOptionsMenu();
        return;
    }

    public void f0(ax.l6.i p0, int p1, String p2) {
        this.finish();
        return;
    }

    public j g1() {
        return this.J0;
    }

    public j i0() {
        return this.J0;
    }

    public boolean isContentClipToPadding(boolean p0) {
        boolean var1 = this.s0();
        if (!var1) {
            if (this.L0 != null) {
                boolean var2 = this.L0.n();
                if (var2) {
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public ax.t7.i k0() {
        return this.K0;
    }

    public y n0() {
        if (this.L0 == null) {
            View var1 = this.findViewById(2131362708);
            View var2 = this.findViewById(2131362709);
            y var3 = new y(this, var1, var2);
            this.L0 = var3;
            var3.F();
        }
        return this.L0;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        return;
    }

    public void onBackPressed() {
        if (this.J0 != null) {
            boolean var1 = this.J0.Z2();
            if (!var1) {
            } else {
                return;
            }
        }
        this.finish();
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558428);
        boolean var1 = t.R1();
        if (var1) {
            boolean var2 = u.w(this);
            if (var2) {
                Window var3 = this.getWindow();
                h.r(var3, -16777216);
            }
        }
        View var4 = this.findViewById(2131363059);
        ax.t7.i var5 = new ax.t7.i(this, var4);
        this.K0 = var5;
        Intent var6 = this.getIntent();
        boolean var7 = var6.hasExtra("open_uri");
        if (var7) {
            Intent var8 = this.getIntent();
            Parcelable var9 = var8.getParcelableExtra("open_uri");
        } else {
            continue;
        }
        Intent var10 = this.getIntent();
        boolean var11 = var10.hasExtra("data_uri");
        if (var11) {
            Intent var12 = this.getIntent();
            Parcelable var13 = var12.getParcelableExtra("data_uri");
        } else {
            Intent var14 = this.getIntent();
            Uri var15 = var14.getData();
            continue;
        }
        if (p0 != null) {
        } else {
        }
        this.N0 = false;
        if (p0 != null) {
            FragmentManager var16 = this.getSupportFragmentManager();
            Fragment var17 = var16.B(2131362349);
            if (var17 != null) {
                FragmentManager var18 = this.getSupportFragmentManager();
                Class var19 = var18.getClass();
                a var20 = new a(var18);
                a var21 = var20.f(var17);
                int var22 = var20.i(true);
            }
        }
        this.q0();
        if (var9 != null) {
            String var23 = var9.getScheme();
            boolean var24 = k.k(var23, ax.l6.i.f1);
            if (var24) {
                k var25 = k.a(var9);
                o0 var26 = var25.e();
                k var27 = z.e(var26);
                boolean var28 = var27.a();
                if (var28) {
                    com.alphainventor.filemanager.file.i var29 = var27.u();
                    String var30 = var29.c1();
                    this.e1(var30, var13, 4, var9, var27);
                    this.K0.q(var30);
                    Intent var31 = this.getIntent();
                    boolean var32 = var31.getBooleanExtra("open_uri_release", false);
                    if (var32) {
                        var27.k0(false);
                    }
                    return;
                }
            }
        }
        if (var13 == null) {
            Toast var33 = Toast.makeText(this, 2131951952, 1);
            var33.show();
            this.finish();
            return;
        }
        String var34 = var13.getPath();
        String var35 = var13.getScheme();
        boolean var36 = "content".equals(var35);
        if (var36) {
            boolean var37 = MyFileProvider.B(var13);
            if (var37) {
                File var38 = MyFileProvider.m(var13);
                String var39 = var38.getName();
                String var40 = var38.getAbsolutePath();
                t var41 = t.z0(var40);
                boolean var42 = var41.a0();
                if (var42) {
                    ArchiveActivity$b var43 = new ArchiveActivity$b(this, this, var13, var41, var9);
                    o var44 = var43.h(new Void[0]);
                } else {
                    this.f1(var39, var38, 1, var9);
                }
                this.f1(var39, var38, 1, var9);
                this.K0.q(var39);
                return;
            }
            b1 var45 = e0.C(this, var13, "zip");
            String var46 = var45.a();
            ArchiveActivity$a var47 = new ArchiveActivity$a(this, this, var13, var46, var45.b, 1, var9);
            o var48 = var47.h(new Void[0]);
            this.K0.q(var46);
            return;
        }
        boolean var49 = "file".equals(var35);
        if (var49) {
            boolean var50 = h1.C(var34);
            if (var50) {
                String var51 = h1.h(var34);
                File var52 = new File(var34);
                this.f1(var51, var52, 1, var9);
                this.K0.q(var51);
                return;
            }
        }
        boolean var53 = k.k(var35, ax.l6.i.f1);
        if (var53) {
            b.g("Archive LocationUri");
            k var54 = k.a(var13);
            o0 var55 = var54.e();
            k var56 = z.e(var55);
            boolean var57 = var56.a();
            if (var57) {
                com.alphainventor.filemanager.file.i var58 = var56.u();
                String var59 = var58.c1();
                this.e1(var59, var13, 4, var9, var56);
                this.K0.q(var59);
                return;
            }
            Toast var60 = Toast.makeText(this, 2131951952, 1);
            var60.show();
            this.finish();
            return;
        }
        b var61 = c.h();
        b var62 = var61.d("AA");
        String var63 = var13.toString();
        b var64 = var62.g(var63);
        var64.h();
        Toast var65 = Toast.makeText(this, 2131951952, 1);
        var65.show();
        this.finish();
        return;
    }

    public void onDestroy() {
        super.onDestroy();
        int var1 = this.M0.size();
        if (0 < var1) {
            Object var2 = this.M0.get(0);
            var2.close();
            continue;
            continue;
        }
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        j var1 = this.g1();
        if (var1 != null) {
            j var2 = this.g1();
            boolean var3 = var2.f4(p0, p1);
            if (var3) {
                return true;
            }
        }
        boolean var4 = super.onKeyDown(p0, p1);
        return var4;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        if (var1 != 16908332) {
            boolean var2 = super.onOptionsItemSelected(p0);
            return var2;
        }
        if (this.J0 == null) {
            this.finish();
        } else {
            this.J0.cb("toolbar_back");
        }
        return true;
    }

    public void onStart() {
        super.onStart();
        return;
    }

    public void w0() {
        ax.t7.i var1 = this.k0();
        var1.b();
        return;
    }

    public void x0(String p0) {
        this.finish();
        return;
    }

    public void y0(Bookmark p0) {
        return;
    }
}
