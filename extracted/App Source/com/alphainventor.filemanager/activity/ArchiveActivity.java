// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.ArchiveActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.view.KeyEvent;
import android.view.MenuItem;
import ax.l6.i;
import ax.m6.c;
import ax.q0.b;
import ax.t7.i;
import ax.t7.y;
import ax.y6.i;
import ax.y6.j;
import com.alphainventor.filemanager.bookmark.Bookmark;
import com.alphainventor.filemanager.file.k;
import java.io.File;
import java.util.ArrayList;

public class ArchiveActivity extends c {

    private i J0;
    i K0;
    private y L0;
    private ArrayList M0;
    private boolean N0;

    public ArchiveActivity() {
        super();
        ArrayList var2 = new ArrayList();
        this.M0 = var2;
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
        i var1 = new i();
        Bundle var2 = new Bundle();
        var2.putParcelable("archive_uri", p0);
        var2.putInt("archive_file_type", 3);
        var2.putString("archive_name", p1);
        int var6 = p2.getFd();
        var2.putInt("file_descriptor", var6);
        int var8 = b.S0(p0);
        var2.putInt("location_key", var8);
        var1.x2(var2);
        this.d1(var1, p3);
        return;
    }

    private void d1(i p0, Uri p1) {
        this.J0 = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 31]
        }
        k var5 = k.a(p1);
        o0 var6 = var5.e();
        o0 var7 = p0.E3();
        if (var6 != var7) {
            // jump to target [offset 12]
        }
        String var11 = var5.f();
        p0.g4(var11);
        b.g("location unit does not match");
        boolean var14 = this.isFinishing();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 39]
        }
        FragmentManager var18 = this.getSupportFragmentManager();
        if (var18.H != null && var18.H != 0) {
            // jump to target [offset 31]
        }
        FragmentManager var22 = this.getSupportFragmentManager();
        Class var23 = var22.getClass();
        a var24 = new a(var22);
        var24.g(2131362349, this.J0, "archive");
        var24.c("archive");
        int var27 = var24.i(1);
        return;
    }

    private void e1(String p0, Uri p1, int p2, Uri p3, k p4) {
        i var1 = new i();
        Bundle var2 = new Bundle();
        var2.putParcelable("archive_uri", p1);
        var2.putInt("archive_file_type", p2);
        var2.putString("archive_name", p0);
        var2.putParcelable("open_uri", p3);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 13]
        }
        var1.vb(p4);
        int var11 = p4.y();
        var2.putInt("location_key", var11);
        int var13 = b.S0(var11);
        var2.putInt("location_key", var13);
        var1.x2(var2);
        this.d1(var1, p3);
        return;
    }

    private void f1(String p0, File p1, int p2, Uri p3) {
        Uri var1 = w.w(p1);
        this.e1(p0, var1, p2, p3, 0);
        return;
    }

    private File h1(String p0) {
        File var1 = a.n(this, "archive-tmp");
        StringBuilder var2 = new StringBuilder("");
        long var3 = System.currentTimeMillis();
        StringBuilder var4 = var2.append(var3, r4);
        String var5 = var2.toString();
        File var6 = new File(var1, var5);
        boolean var7 = var6.mkdir();
        File var8 = new File(var6, p0);
        return var8;
    }

    public void C0(i p0, int p1, String p2, boolean p3) {
        return;
    }

    public void F0(i p0, int p1, String p2, boolean p3) {
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        this.W0();
        return;
    }

    public void G0() {
        return;
    }

    public void V0() {
        this.invalidateOptionsMenu();
        return;
    }

    public void f0(i p0, int p1, String p2) {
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 15]
        }
        if (this.L0 == null || this.L0 == 0) {
            // jump to target [offset 9]
        }
        boolean var8 = this.L0.n();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public i k0() {
        return this.K0;
    }

    public y n0() {
        if (this.L0 != null && this.L0 != 0) {
            // jump to target [offset 26]
        }
        View var4 = this.findViewById(2131362708);
        View var5 = this.findViewById(2131362709);
        y var6 = new y(this, var4, var5);
        this.L0 = var6;
        var6.F();
        return this.L0;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        return;
    }

    public void onBackPressed() {
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.J0.Z2();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.finish();
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558428);
        boolean var3 = t.R1();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 17]
        }
        boolean var7 = u.w(this);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 11]
        }
        Window var11 = this.getWindow();
        h.r(var11, -16777216);
        View var13 = this.findViewById(2131363059);
        i var14 = new i(this, var13);
        this.K0 = var14;
        Intent var16 = this.getIntent();
        boolean var17 = var16.hasExtra("open_uri");
        if (var17 == null || var17 == 0) {
            // jump to target [offset 14]
        }
        Intent var21 = this.getIntent();
        Parcelable var22 = var21.getParcelableExtra("open_uri");
        Intent var23 = this.getIntent();
        boolean var24 = var23.hasExtra("data_uri");
        if (var24 == null || var24 == 0) {
            // jump to target [offset 14]
        }
        Intent var28 = this.getIntent();
        Parcelable var29 = var28.getParcelableExtra("data_uri");
        Intent var30 = this.getIntent();
        Uri var31 = var30.getData();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        this.N0 = 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 33]
        }
        FragmentManager var39 = this.getSupportFragmentManager();
        Fragment var40 = var39.B(2131362349);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 20]
        }
        FragmentManager var44 = this.getSupportFragmentManager();
        Class var45 = var44.getClass();
        a var46 = new a(var44);
        a var47 = var46.f(var40);
        int var48 = var46.i(1);
        this.q0();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 68]
        }
        String var53 = var22.getScheme();
        boolean var54 = k.k(var53, i.f1);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 56]
        }
        k var58 = k.a(var22);
        o0 var59 = var58.e();
        k var60 = z.e(var59);
        boolean var61 = var60.a();
        if (var61 == null || var61 == 0) {
            // jump to target [offset 38]
        }
        i var65 = var60.u();
        String var66 = var65.c1();
        this.e1(var66, var29, 4, var22, var60);
        this.K0.q(var66);
        Intent var69 = this.getIntent();
        boolean var70 = var69.getBooleanExtra("open_uri_release", 0);
        if (var70 == null || var70 == 0) {
            // jump to target [offset 5]
        }
        var60.k0(0);
        return;
        if (var29 != null && var29 != 0) {
            // jump to target [offset 13]
        }
        Toast var79 = Toast.makeText(this, 2131951952, 1);
        var79.show();
        this.finish();
        return;
        String var83 = var29.getPath();
        String var84 = var29.getScheme();
        boolean var85 = "content".equals(var84);
        if (var85 == null || var85 == 0) {
            // jump to target [offset 96]
        }
        boolean var89 = MyFileProvider.B(var29);
        if (var89 == null || var89 == 0) {
            // jump to target [offset 56]
        }
        File var93 = MyFileProvider.m(var29);
        String var94 = var93.getName();
        String var95 = var93.getAbsolutePath();
        t var96 = t.z0(var95);
        boolean var97 = var96.a0();
        if (var97 == null || var97 == 0) {
            // jump to target [offset 21]
        }
        ArchiveActivity$b var101 = new ArchiveActivity$b(this, this, var29, var96, var22);
        o var102 = var101.h(new Void[0]);
        this.f1(var94, var93, 1, var22);
        this.f1(var94, var93, 1, var22);
        this.K0.q(var94);
        return;
        b1 var107 = e0.C(this, this, "zip");
        String var108 = var107.a();
        ArchiveActivity$a var109 = new ArchiveActivity$a(this, this, this, var108, var107.b, 1, var22);
        o var110 = var109.h(new Void[new Void[0]]);
        this.K0.q(var108);
        return;
        boolean var113 = "file".equals(this);
        if (var113 == null || var113 == 0) {
            // jump to target [offset 26]
        }
        boolean var117 = h1.C(var109);
        if (var117 == null || var117 == 0) {
            // jump to target [offset 20]
        }
        // ... (54 additional opcodes)
    }

    public void onDestroy() {
        super.onDestroy();
        int var2 = this.M0.size();
        if (0 >= var2) {
            // jump to target [offset 16]
        }
        Object var6 = this.M0.get(0);
        var6.close();
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        j var1 = this.g1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        j var5 = this.g1();
        boolean var6 = var5.f4(p0, p1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var11 = super.onKeyDown(1, p1);
        return var11;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        if (var1 == 16908332) {
            // jump to target [offset 7]
        }
        boolean var5 = super.onOptionsItemSelected(p0);
        return var5;
        if (this.J0 != null && this.J0 != 0) {
            // jump to target [offset 6]
        }
        this.finish();
        this.J0.cb("toolbar_back");
        return 1;
    }

    public void onStart() {
        super.onStart();
        return;
    }

    public void w0() {
        i var1 = this.k0();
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
