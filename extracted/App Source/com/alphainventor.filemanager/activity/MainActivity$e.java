// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import ax.i.m;

class MainActivity$e extends m {

    final MainActivity d;

    public MainActivity$e(MainActivity p0, boolean p1) {
        this.d = p0;
        super(p1);
        return;
    }

    public void d() {
        b1 var1 = MainActivity.a1(this.d);
        if (var1 != null) {
            b1 var2 = MainActivity.a1(this.d);
            boolean var3 = var2.Z0();
            if (var3) {
                b1 var4 = MainActivity.a1(this.d);
                boolean var5 = var4.i3();
                if (var5) {
                } else {
                    DrawerLayout var6 = MainActivity.Y0(this.d);
                    View var7 = MainActivity.l1(this.d);
                    Class var8 = var6.getClass();
                    boolean var9 = DrawerLayout.i(var7);
                    if (var9) {
                        DrawerLayout var10 = MainActivity.Y0(this.d);
                        View var11 = MainActivity.l1(this.d);
                        var10.b(var11);
                        return;
                    }
                    boolean var12 = this.d.l2();
                    if (var12) {
                        this.d.d2();
                        return;
                    }
                    j var13 = this.d.J1();
                    if (var13 != null) {
                        j var14 = this.d.J1();
                        boolean var15 = var14.Z2();
                        if (!var15) {
                            j var16 = this.d.J1();
                            i var17 = var16.D3();
                            if (var17 == i.t0) {
                                boolean var18 = g.c();
                                if (var18) { break; }
                                boolean var19 = a.c(this.d);
                                if (var19) { break; }
                                MainActivity.b1(this.d);
                                return;
                            }
                            this.d.y2(true, "hw_back");
                        }
                    }
                }
            }
        }
        return;
    }
}
