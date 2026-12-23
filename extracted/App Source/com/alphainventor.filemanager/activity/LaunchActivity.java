// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.LaunchActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import ax.n.e;
import ax.x6.b1;
import ax.x6.c0;

public class LaunchActivity extends e {

    private View q;

    public LaunchActivity() {
        super();
        return;
    }

    public static View I(LaunchActivity p0) {
        return p0.q;
    }

    private void J(Uri p0, String p1, c0 p2) {
        this.N();
        b1 var2 = e0.C(this, p0, 0);
        ContentResolver var3 = this.getContentResolver();
        AssetFileDescriptor var4 = var3.openAssetFileDescriptor(p0, "r");
        this.L(var4, var2, p1, p2);
        return;
    }

    private void L(AssetFileDescriptor p0, b1 p1, String p2, c0 p3) {
        this.q.setVisibility(0);
        LaunchActivity$a var2 = new LaunchActivity$a(this, p3, p2);
        h var3 = new h(this, p0, p1, p3, var2);
        o var4 = var3.i(new Void[0]);
        return;
    }

    private void M(String p0) {
        w.b0(this, p0);
        return;
    }

    private void N() {
        this.setContentView(2131558439);
        View var2 = this.findViewById(2131362773);
        this.q = var2;
        return;
    }

    private void P(Intent p0) {
        String var1 = p0.getAction();
        Uri var2 = p0.getData();
        String var3 = p0.getType();
        Intent var4 = w.F(this, var1, var2, var3);
        Intent var5 = var4.putExtras(p0);
        this.startActivity(var4);
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, 1);
        super.onCreate(p0);
        Intent var3 = this.getIntent();
        String var4 = var3.getAction();
        boolean var5 = "android.intent.action.VIEW".equals(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 58]
        }
        Uri var9 = var3.getData();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 52]
        }
        Uri var13 = var3.getData();
        String var14 = var13.getHost();
        boolean var15 = "com.android.mtp.documents".equals(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 36]
        }
        boolean var19 = t.n1();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 18]
        }
        Uri var23 = var3.getData();
        Intent var24 = w.E(this, var4, var23);
        Intent var25 = var24.putExtras(var3);
        this.startActivity(var24);
        Toast var27 = Toast.makeText(this, 2131951934, var24);
        var27.show();
        boolean var29 = var19.equals(var4);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 75]
        }
        Uri var33 = var27.getData();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 69]
        }
        Uri var37 = var27.getData();
        String var38 = var37.getHost();
        boolean var39 = "media".equals(var38);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 53]
        }
        Uri var43 = var27.getData();
        String var44 = t0.a(this, var43);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 34]
        }
        String var48 = o0.i.e();
        if (var48 == null || var48 == 0) {
            // jump to target [offset 21]
        }
        boolean var52 = h1.I(var48, var44);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 15]
        }
        String var56 = e0.Z(o0.i, var44);
        Uri var57 = Uri.parse(var56);
        w.f0(this, var57);
        this.M(var57);
        Toast var60 = Toast.makeText(this, 2131951942, o0.i);
        var60.show();
        boolean var62 = var19.equals(var52);
        if (var62 == null || var62 == 0) {
            // jump to target [offset 162]
        }
        String var66 = var60.getType();
        boolean var67 = "resource/folder".equals(var66);
        if (var67 == null || var67 == 0) {
            // jump to target [offset 150]
        }
        Uri var71 = var60.getData();
        if (var71 == null || var71 == 0) {
            // jump to target [offset 137]
        }
        Uri var75 = var60.getData();
        String var76 = var75.getScheme();
        boolean var77 = "content".equals(var76);
        if (var77 == null || var77 == 0) {
            // jump to target [offset 123]
        }
        Uri var81 = var60.getData();
        String var82 = var81.getPath();
        if (var82 == null || var82 == 0) {
            // jump to target [offset 37]
        }
        boolean var86 = var82.startsWith("/external_files/");
        if (var86 == null || var86 == 0) {
            // jump to target [offset 29]
        }
        String var90 = var82.substring(15);
        String var91 = "/storage/emulated/0".concat(var90);
        File var92 = new File(var91);
        boolean var93 = var92.exists();
        if (var93 == null || var93 == 0) {
            // jump to target [offset 6]
        }
        this.M(var91);
        if (0 != null && 0 != 0) {
            // jump to target [offset 74]
        }
        boolean var101 = t.S0();
        if (var101 == null || var101 == 0) {
            // jump to target [offset 68]
        }
        ComponentCaller var105 = this.getCaller();
        if (var105 == null || var105 == 0) {
            // jump to target [offset 62]
        }
        Uri var109 = var60.getData();
        String var110 = var109.getHost();
        boolean var111 = "com.android.externalstorage.documents".equals(var110);
        if (var111 != null && var111 != 0) {
            // jump to target [offset 46]
        }
        StringBuilder var115 = new StringBuilder("invalid call from ");
        Uri var116 = var60.getData();
        String var117 = var116.getHost();
        StringBuilder var118 = var115.append(var117);
        StringBuilder var119 = var115.append(":");
        Uri var120 = var60.getData();
        // ... (194 additional opcodes)
    }
}
