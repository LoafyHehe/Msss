// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.ShortcutActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import ax.n.e;
import ax.y6.h0;
import com.alphainventor.filemanager.bookmark.Bookmark;

public class ShortcutActivity extends e {

    h0 q;

    public ShortcutActivity() {
        super();
        return;
    }

    private void I(Uri p0, Bookmark p1) {
        String var1 = p1.w();
        t var2 = t.z0(var1);
        Intent var3 = x0.D3(this, var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 14]
        }
        boolean var7 = w.S(var3);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 8]
        }
        Intent var11 = y.d(this, var2, 0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 11]
        }
        boolean var15 = w.T(var11);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 5]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 35]
        }
        String var22 = var2.r();
        boolean var23 = w.R(var22);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 25]
        }
        boolean var27 = w.W(0);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 19]
        }
        Uri var31 = 0.getData();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 13]
        }
        Uri var35 = 0.getData();
        String var36 = var35.getPath();
        if (var36 == null || var36 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        boolean var43 = j.D(this);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 13]
        }
        boolean var47 = d0.F(var2, 0);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 7]
        }
        Intent var51 = y.d(this, var2, 0);
        boolean var52 = j.G(this);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 22]
        }
        boolean var56 = d0.J(var2);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 16]
        }
        boolean var60 = x0.N3(this, c$a.X, var2, 0);
        if (var60 != null && var60 != 0) {
            // jump to target [offset 8]
        }
        Intent var64 = y.i(this, var2, -1, 0);
        boolean var65 = j.E(this);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 15]
        }
        boolean var69 = d0.G(var2);
        if (var69 == null || var69 == 0) {
            // jump to target [offset 9]
        }
        boolean var73 = x0.M3(this, var2, 0);
        if (var73 != null && var73 != 0) {
            // jump to target [offset 3]
        }
        boolean var77 = j.F(this);
        if (var77 == null || var77 == 0) {
            // jump to target [offset 13]
        }
        boolean var81 = d0.H(var2);
        if (var81 == null || var81 == 0) {
            // jump to target [offset 7]
        }
        Intent var85 = y.g(this, 0, var2);
        boolean var86 = a0.A8(this, var2);
        if (var86 != null && var86 != 0) {
            // jump to target [offset -124]
        }
        this.q.T2(1);
        String var91 = var2.m();
        this.q.S2(c$a.X, var2, var91, 0, 1);
        return;
        if (var86 == null || var86 == 0) {
            // jump to target [offset 19]
        }
        boolean var97 = w.a0(var86);
        if (var97 != null && var97 != 0) {
            // jump to target [offset 13]
        }
        String var101 = var2.r();
        this.L(var86, 0, var101);
        this.finish();
        return;
        this.J(var101);
        return;
        Toast var107 = Toast.makeText(this, 2131951941, var97);
        var107.show();
        0.printStackTrace();
        this.finish();
        return;
    }

    private void J(Uri p0) {
        w.f0(this, p0);
        this.finish();
        return;
    }

    private void L(Intent p0, int p1, String p2) {
        boolean var1 = y.m(this, p0, p1, 0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        Uri var8 = p0.getData();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 19]
        }
        Uri var12 = p0.getData();
        String var13 = var12.getPath();
        String var14 = h1.h(var13);
        String var15 = h1.j(var14);
        String var16 = var14.getAction();
        boolean var17 = "com.filemanager.plugin.action.LAUNCH_FILE_URI".equals(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 34]
        }
        boolean var21 = var14.hasExtra("com.filemanager.plugin.extra.DATA");
        if (var21 == null || var21 == 0) {
            // jump to target [offset 26]
        }
        String var25 = var14.getStringExtra("com.filemanager.plugin.extra.DATA");
        if (var25 == null || var25 == 0) {
            // jump to target [offset 25]
        }
        Uri var29 = Uri.parse(var25);
        String var30 = var29.getPath();
        String var31 = h1.h(var30);
        String var32 = h1.j(var31);
        b.g("What case is this?");
        a$b var34 = l.e("command", "file_open", "loc", "ShortCut");
        a$b var35 = var34.c("ext", "");
        a$b var36 = var35.c("result", "failure");
        var36.e();
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, 1);
        super.onCreate(p0);
        Intent var3 = this.getIntent();
        String var4 = var3.getAction();
        boolean var5 = "com.alphainventor.filemanager.OPEN_SHORTCUT".equals(var4);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 13]
        }
        Toast var9 = Toast.makeText(this, 2131951934, 1);
        var9.show();
        this.finish();
        return;
        FragmentManager var13 = this.getSupportFragmentManager();
        Fragment var14 = var13.C("headless_fragment");
        this.q = var14;
        if (var14 != null && var14 != 0) {
            // jump to target [offset 30]
        }
        h0 var19 = h0.N2("Shortcut");
        this.q = var19;
        FragmentManager var21 = this.getSupportFragmentManager();
        Class var22 = var21.getClass();
        a var23 = new a(var21);
        var23.e(0, this.q, "headless_fragment", 1);
        int var25 = var23.i(0);
        boolean var26 = var9.hasExtra("IS_DIRECTORY");
        if (var26 == null || var26 == 0) {
            // jump to target [offset 11]
        }
        boolean var30 = var9.getBooleanExtra("IS_DIRECTORY", 0);
        Boolean var31 = Boolean.valueOf(var30);
        Uri var32 = var9.getData();
        Bookmark var33 = Bookmark.c(this, var32);
        if (var33 != null && var33 != 0) {
            // jump to target [offset 37]
        }
        StringBuilder var37 = new StringBuilder("shortcut error:");
        StringBuilder var38 = var37.append(var32);
        String var39 = var37.toString();
        Exception var40 = new Exception(var39);
        d.d("shotcuturinull", var40);
        Toast var42 = Toast.makeText(this, 2131951934, 1);
        var42.show();
        this.finish();
        return;
        if ("shotcuturinull" == null || "shotcuturinull" == 0) {
            // jump to target [offset 26]
        }
        boolean var49 = "shotcuturinull".booleanValue();
        if (var49 != null && var49 != 0) {
            // jump to target [offset 20]
        }
        i var53 = "shortcut error:".s();
        boolean var54 = i.v0(var53);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 10]
        }
        Uri var58 = var42.getData();
        this.I(var58, "shortcut error:");
        return;
        Uri var61 = var58.getData();
        this.J(var61);
        return;
    }
}
