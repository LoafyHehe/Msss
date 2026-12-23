// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var3 != null) {
            boolean var4 = w.S(var3);
            if (var4) {
                Intent var5 = y.d(this, var2, false);
            } else {
                if (var3 != null) {
                    boolean var6 = w.T(var3);
                    if (var6) {
                    } else {
                        if (var3 != null) {
                            String var7 = var2.r();
                            boolean var8 = w.R(var7);
                            if (var8) {
                                boolean var9 = w.W(var3);
                                if (!var9) { break; }
                                Uri var10 = var3.getData();
                                if (var10 == null) { break; }
                                Uri var11 = var3.getData();
                                String var12 = var11.getPath();
                                if (var12 == null) { break; }
                                continue;
                            }
                        }
                        if (var3 != null) {
                        } else {
                            boolean var13 = j.D(this);
                            if (var13) {
                                boolean var14 = d0.F(var2, false);
                                if (!var14) { break; }
                                Intent var15 = y.d(this, var2, false);
                            } else {
                                boolean var16 = j.G(this);
                                if (!var16) { break; }
                                boolean var17 = d0.J(var2);
                                if (!var17) { break; }
                                boolean var18 = x0.N3(this, c$a.X, var2, false);
                                if (var18) { break; }
                                Intent var19 = y.i(this, var2, -1, false);
                                boolean var20 = j.E(this);
                                if (!var20) { break; }
                                boolean var21 = d0.G(var2);
                                if (!var21) { break; }
                                boolean var22 = x0.M3(this, var2, false);
                                if (var22) { break; }
                                continue;
                                boolean var23 = j.F(this);
                                if (!var23) { break; }
                                boolean var24 = d0.H(var2);
                                if (!var24) { break; }
                                Intent var25 = y.g(this, null, var2);
                                boolean var26 = a0.A8(this, var2);
                                if (var26) { continue; }
                                this.q.T2(true);
                                String var27 = var2.m();
                                this.q.S2(c$a.X, var2, var27, false, true);
                                return;
                            }
                        }
                    }
                }
            }
        }
        if (var5 != null) {
            boolean var28 = w.a0(var5);
            if (!var28) {
                String var29 = var2.r();
                this.L(var5, 0, var29);
                this.finish();
                return;
            }
        }
        this.J(p0);
        return;
        Toast var31 = Toast.makeText(this, 2131951941, 1);
        var31.show();
        var30.printStackTrace();
        this.finish();
        return;
    }

    private void J(Uri p0) {
        w.f0(this, p0);
        this.finish();
        return;
    }

    private void L(Intent p0, int p1, String p2) {
        boolean var1 = y.m(this, p0, p1, false);
        if (var1) {
        } else {
        }
        if (p2 != null) {
        } else {
            Uri var2 = p0.getData();
            if (var2 != null) {
                Uri var3 = p0.getData();
                String var4 = var3.getPath();
                String var5 = h1.h(var4);
                String var6 = h1.j(var5);
            } else {
                String var7 = p0.getAction();
                boolean var8 = "com.filemanager.plugin.action.LAUNCH_FILE_URI".equals(var7);
                if (var8) {
                    boolean var9 = p0.hasExtra("com.filemanager.plugin.extra.DATA");
                    if (var9) {
                        String var10 = p0.getStringExtra("com.filemanager.plugin.extra.DATA");
                        if (var10 == null) { break; }
                        Uri var11 = Uri.parse(var10);
                        String var12 = var11.getPath();
                        String var13 = h1.h(var12);
                        String var14 = h1.j(var13);
                    } else {
                        b.g("What case is this?");
                    }
                }
            }
        }
        a$b var15 = l.e("command", "file_open", "loc", "ShortCut");
        a$b var16 = var15.c("ext", "");
        a$b var17 = var16.c("result", "failure");
        var17.e();
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, true);
        super.onCreate(p0);
        Intent var1 = this.getIntent();
        String var2 = var1.getAction();
        boolean var3 = "com.alphainventor.filemanager.OPEN_SHORTCUT".equals(var2);
        if (!var3) {
            Toast var4 = Toast.makeText(this, 2131951934, 1);
            var4.show();
            this.finish();
            return;
        }
        FragmentManager var5 = this.getSupportFragmentManager();
        Fragment var6 = var5.C("headless_fragment");
        this.q = var6;
        if (var6 == null) {
            h0 var7 = h0.N2("Shortcut");
            this.q = var7;
            FragmentManager var8 = this.getSupportFragmentManager();
            Class var9 = var8.getClass();
            a var10 = new a(var8);
            var10.e(0, this.q, "headless_fragment", 1);
            int var11 = var10.i(false);
        }
        boolean var12 = var1.hasExtra("IS_DIRECTORY");
        if (var12) {
            boolean var13 = var1.getBooleanExtra("IS_DIRECTORY", false);
            Boolean var14 = Boolean.valueOf(var13);
        } else {
        }
        Uri var15 = var1.getData();
        Bookmark var16 = Bookmark.c(this, var15);
        if (var16 == null) {
            StringBuilder var17 = new StringBuilder("shortcut error:");
            var17.append(var15);
            String var18 = var17.toString();
            Exception var19 = new Exception(var18);
            d.d("shotcuturinull", var19);
            Toast var20 = Toast.makeText(this, 2131951934, 1);
            var20.show();
            this.finish();
            return;
        }
        if (0 != 0) {
            boolean var21 = 0.booleanValue();
            if (!var21) {
                i var22 = var16.s();
                boolean var23 = i.v0(var22);
                if (var23) {
                    Uri var24 = var1.getData();
                    this.I(var24, var16);
                    return;
                }
            }
        }
        Uri var25 = var1.getData();
        this.J(var25);
        return;
    }
}
