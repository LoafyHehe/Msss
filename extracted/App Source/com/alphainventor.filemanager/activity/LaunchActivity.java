// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        b1 var1 = e0.C(this, p0, null);
        ContentResolver var2 = this.getContentResolver();
        AssetFileDescriptor var3 = var2.openAssetFileDescriptor(p0, "r");
        this.L(var3, var1, p1, p2);
        return;
    }

    private void L(AssetFileDescriptor p0, b1 p1, String p2, c0 p3) {
        this.q.setVisibility(0);
        LaunchActivity$a var1 = new LaunchActivity$a(this, p3, p2);
        h var2 = new h(this, p0, p1, p3, var1);
        o var3 = var2.i(new Void[0]);
        return;
    }

    private void M(String p0) {
        w.b0(this, p0);
        return;
    }

    private void N() {
        this.setContentView(2131558439);
        View var1 = this.findViewById(2131362773);
        this.q = var1;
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
        b.f(this, true);
        super.onCreate(p0);
        Intent var1 = this.getIntent();
        String var2 = var1.getAction();
        boolean var3 = "android.intent.action.VIEW".equals(var2);
        if (var3) {
            Uri var4 = var1.getData();
            if (var4 != null) {
                Uri var5 = var1.getData();
                String var6 = var5.getHost();
                boolean var7 = "com.android.mtp.documents".equals(var6);
                if (var7) {
                    boolean var8 = t.n1();
                    if (var8) {
                        Uri var9 = var1.getData();
                        Intent var10 = w.E(this, var2, var9);
                        Intent var11 = var10.putExtras(var1);
                        this.startActivity(var10);
                    } else {
                        Toast var12 = Toast.makeText(this, 2131951934, 1);
                        var12.show();
                        boolean var13 = "android.intent.action.VIEW".equals(var2);
                        if (var13) {
                            Uri var14 = var1.getData();
                            if (var14 != null) {
                                Uri var15 = var1.getData();
                                String var16 = var15.getHost();
                                boolean var17 = "media".equals(var16);
                                if (!var17) { break; }
                                Uri var18 = var1.getData();
                                String var19 = t0.a(this, var18);
                                if (var19 == null) { break; }
                                String var20 = o0.i.e();
                                if (var20 == null) { break; }
                                boolean var21 = h1.I(var20, var19);
                                if (!var21) { break; }
                                String var22 = e0.Z(o0.i, var19);
                                Uri var23 = Uri.parse(var22);
                                w.f0(this, var23);
                                this.M(var19);
                                Toast var24 = Toast.makeText(this, 2131951942, 1);
                                var24.show();
                            } else {
                                boolean var25 = "android.intent.action.VIEW".equals(var2);
                                if (!var25) { break; }
                                String var26 = var1.getType();
                                boolean var27 = "resource/folder".equals(var26);
                                if (!var27) { break; }
                                Uri var28 = var1.getData();
                                if (var28 == null) { break; }
                                Uri var29 = var1.getData();
                                String var30 = var29.getScheme();
                                boolean var31 = "content".equals(var30);
                                if (!var31) { break; }
                                Uri var32 = var1.getData();
                                String var33 = var32.getPath();
                                if (var33 == null) { break; }
                                boolean var34 = var33.startsWith("/external_files/");
                                if (!var34) { break; }
                                String var35 = var33.substring(15);
                                String var36 = "/storage/emulated/0".concat(var35);
                                File var37 = new File(var36);
                                boolean var38 = var37.exists();
                                if (!var38) { break; }
                                this.M(var36);
                                if (0 != 0) { break; }
                                boolean var39 = t.S0();
                                if (!var39) { break; }
                                ComponentCaller var40 = this.getCaller();
                                if (var40 == null) { break; }
                                Uri var41 = var1.getData();
                                String var42 = var41.getHost();
                                boolean var43 = "com.android.externalstorage.documents".equals(var42);
                                if (var43) { break; }
                                StringBuilder var44 = new StringBuilder("invalid call from ");
                                Uri var45 = var1.getData();
                                String var46 = var45.getHost();
                                var44.append(var46);
                                var44.append(":");
                                Uri var47 = var1.getData();
                                String var48 = var47.getPath();
                                var44.append(var48);
                                String var49 = var44.toString();
                                Exception var50 = new Exception(var49);
                                d.d("resource/folder content", var50);
                                if (0 != 0) { break; }
                                this.P(var1);
                                boolean var51 = "android.intent.action.VIEW".equals(var2);
                                if (!var51) { break; }
                                Uri var52 = var1.getData();
                                if (var52 == null) { break; }
                                Uri var53 = var1.getData();
                                String var54 = var53.getScheme();
                                boolean var55 = "content".equals(var54);
                                if (!var55) { break; }
                                String var56 = w.o(this, var1);
                                boolean var57 = d0.t(var56);
                                if (!var57) { break; }
                                Uri var58 = var1.getData();
                                this.J(var58, var56, c0.X);
                                return;
                                boolean var61 = d0.M(var56);
                                if (!var61) { break; }
                                Uri var62 = var1.getData();
                                this.J(var62, var56, c0.n0);
                                return;
                                ContentResolver var63 = this.getContentResolver();
                                Uri var64 = var1.getData();
                                AssetFileDescriptor var65 = var63.openAssetFileDescriptor(var64, "r");
                                if (var65 == null) { break; }
                                String var66 = e0.D(var65);
                                if (var66 == null) { break; }
                                boolean var67 = var66.startsWith("/storage/");
                                if (!var67) { break; }
                                this.M(var66);
                                if (var65 == null) { break; }
                                if (var65 == null) { break; }
                                j0.a(var65);
                                throw var68;
                                if (var65 == null) { break; }
                                j0.a(var65);
                                if (1 != 0) { break; }
                                Uri var69 = var68.getData();
                                String var70 = var69.getPath();
                                if (var70 == null) { break; }
                                File var71 = new File(var70);
                                boolean var72 = var71.exists();
                                if (!var72) { break; }
                                this.M(var70);
                                boolean var73 = d0.a0(var56);
                                if (!var73) { break; }
                                Uri var74 = var68.getData();
                                this.J(var74, var56, c0.q0);
                                return;
                                Uri var75 = var68.getData();
                                if (var75 == null) { break; }
                                boolean var76 = t.S0();
                                if (!var76) { break; }
                                ComponentCaller var77 = this.getCaller();
                                if (var77 == null) { break; }
                                StringBuilder var78 = new StringBuilder("invalid call from ");
                                ComponentCaller var79 = this.getCaller();
                                String var80 = var79.getPackage();
                                var78.append(var80);
                                var78.append(":Invalid launch mime type 1 : ");
                                String var81 = var68.getType();
                                var78.append(var81);
                                var78.append(":");
                                Uri var82 = var68.getData();
                                String var83 = var82.getHost();
                                var78.append(var83);
                                var78.append(":");
                                var78.append(var56);
                                var78.append(":");
                                Uri var84 = var68.getData();
                                String var85 = var84.getPath();
                                var78.append(var85);
                                String var86 = var78.toString();
                                Exception var87 = new Exception(var86);
                                d.d("invalid launch intent", var87);
                                boolean var88 = t.S0();
                                if (!var88) { break; }
                                ComponentCaller var89 = this.getCaller();
                                if (var89 == null) { break; }
                                StringBuilder var90 = new StringBuilder("invalid call from ");
                                ComponentCaller var91 = this.getCaller();
                                String var92 = var91.getPackage();
                                var90.append(var92);
                                var90.append(":Invalid launch mime type 2 : ");
                                String var93 = var68.getType();
                                var90.append(var93);
                                var90.append(":");
                                var90.append(var56);
                                String var94 = var90.toString();
                                Exception var95 = new Exception(var94);
                                d.d("invalid launch intent 2", var95);
                                this.P(var68);
                                var59.printStackTrace();
                                Toast var96 = Toast.makeText(this, 2131951941, 1);
                                var96.show();
                                var60.printStackTrace();
                                Toast var97 = Toast.makeText(this, 2131951942, 1);
                                var97.show();
                                boolean var98 = "com.example.android.uamp.open_ui".equals(var2);
                                if (var98) { break; }
                                boolean var99 = "android.intent.action.VIEW".equals(var2);
                                if (var99) { break; }
                                boolean var100 = "android.intent.action.VIEW_DOWNLOADS".equals(var2);
                                if (!var100) { break; }
                                this.P(var1);
                            }
                        }
                    }
                }
            }
        }
        this.finish();
        return;
    }
}
