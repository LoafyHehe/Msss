// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.m;
import ax.l6.i;
import ax.m6.a;
import ax.n.e;
import ax.r6.g;
import ax.x6.o0;
import ax.y6.o;
import java.util.logging.Logger;

public abstract class a extends e implements a, o {

    private static final Logger q0;
    private static boolean r0;
    private int X;
    private String Y;
    private boolean Z;
    private long n0;
    private boolean o0;
    private BroadcastReceiver p0;
    private i q;

    static {
        Logger var1 = j.a(a.class);
        a.q0 = var1;
        return;
    }

    public a() {
        super();
        this.Z = true;
        a$a var1 = new a$a(this);
        this.p0 = var1;
        return;
    }

    public static void I(a p0, View p1) {
        p0.L(p1);
        return;
    }

    public static boolean J(boolean p0) {
        a.r0 = p0;
        return p0;
    }

    private void L(View p0) {
        d1 var1 = l0.j(p0);
        if (var1 == null) {
        } else {
            b var2 = var1.a.f(7);
            int var3 = v.f(this, var2.d);
            if (var3 > 10) {
                if (var3 < 25) {
                    l$a var4 = j.d(this);
                    if (var4 != l$a.q) {
                        j.r(this, l$a.q);
                    }
                }
            }
        }
        return;
    }

    private void R(int p0, Intent p1) {
        if (this.q != null) {
            o0 var1 = o0.a(this.q, this.X);
        } else {
        }
        this.N();
        if (0 == 0) {
            o0 var2 = this.T(p1);
            if (var2 != null) {
                i var3 = var2.d();
                int var4 = var2.b();
            }
            if (var2 == null) {
            } else {
                if (0 == o0.e) {
                    if (this.Y == null) {
                        if (p1 != null) {
                            Uri var5 = p1.getData();
                            if (var5 != null) {
                                Uri var6 = p1.getData();
                                String var7 = h.h(var6);
                                String var8 = n.z(var7);
                                if (var8 == null) { break; }
                            }
                        }
                    }
                }
                if (p1 != null) {
                    Uri var9 = p1.getData();
                    if (var9 != null) {
                        Uri var10 = p1.getData();
                        String var11 = var10.getAuthority();
                        if (var11 != null) {
                            Uri var12 = p1.getData();
                            String var13 = var12.getAuthority();
                            boolean var14 = "com.android.externalstorage.documents".equals(var13);
                            if (!var14) {
                                boolean var15 = "com.android.mtp.documents".equals(var13);
                                if (var15) { break; }
                                boolean var16 = m.l();
                                if (var16) { break; }
                                boolean var17 = "com.android.providers.downloads.documents".equals(var13);
                                if (var17) { break; }
                                b var18 = l.d("Unknown external storage authority");
                                StringBuilder var19 = new StringBuilder("authority:");
                                var19.append(var13);
                                String var20 = var19.toString();
                                b var21 = var18.g(var20);
                                var21.h();
                            }
                        }
                    }
                }
                if (p0 == -1) {
                    if (p1 != null) {
                        Uri var22 = p1.getData();
                        if (var22 != null) {
                            Uri var23 = p1.getData();
                            boolean var24 = n.H(this, null, var8, var23);
                            if (var24) {
                                h.t(this, p1);
                                j var25 = j.G();
                                boolean var26 = var25.E0(null);
                                if (!var26) { break; }
                                if (var8 == null) { break; }
                                n var27 = n.b(this);
                                Uri var28 = p1.getData();
                                var27.a(var28);
                                Uri var30 = p1.getData();
                                n.O(this, null, var8, var30);
                                this.V();
                                return;
                                var29.printStackTrace();
                                b var31 = c.h();
                                b var32 = var31.d("TAKE PERSITABLE PERMISSION ERROR!");
                                b var33 = var32.l(var29);
                                var33.h();
                                return;
                            }
                        }
                    }
                }
                if (p0 == -1) {
                    if (p1 != null) {
                        Uri var34 = p1.getData();
                        if (var34 != null) {
                            boolean var35 = t.V1();
                            if (var35) {
                                i var36 = 0.d();
                                if (var36 == i.C0) { break; }
                                Uri var37 = p1.getData();
                                boolean var38 = n.I(null, var37);
                                if (!var38) { break; }
                            } else {
                                Uri var39 = p1.getData();
                                boolean var40 = s.s1(this, null, var39);
                                if (!var40) { break; }
                                continue;
                                if (p0 != 0) { break; }
                                if (this.q != i.x0) { break; }
                                boolean var41 = t.P1();
                                if (!var41) { break; }
                                l.s(this);
                            }
                        }
                    }
                }
                if (p0 != 0) { break; }
                if (this.Z) {
                } else {
                    return;
                }
            }
        }
        boolean var42 = t.P1();
        if (var42) {
            long var43 = System.currentTimeMillis();
            if (var42 < 0) {
            } else {
                if (p0 == -1) {
                    if (p1 != null) {
                        Uri var44 = p1.getData();
                        if (var44 == null) {
                            String var45 = p1.toString();
                            b var46 = c.h();
                            b var47 = var46.f();
                            b var48 = var47.c("7.0 DOCUMENT TREE OK BUT FAIL");
                            b var49 = var48.g(var45);
                            var49.h();
                            continue;
                        }
                    }
                }
                if (p0 == -1) {
                    continue;
                }
            }
        }
        this.U(0, null, var8, false, true);
        return;
    }

    private void V() {
        if ((this instanceof c)) {
            j var1 = this.i0();
            if ((var1 instanceof a0)) {
                var1.E9();
            }
        }
        return;
    }

    public boolean F(m p0, String p1, boolean p2) {
        boolean var1 = this.m();
        if (var1) {
            return false;
        }
        FragmentManager var2 = this.getSupportFragmentManager();
        v.e0(var2, p0, p1, p2);
        return true;
    }

    public void M() {
        boolean var1 = u.w(this);
        if (var1 != this.o0) {
            int var2 = j.j(this);
            if (var2 != 0) {
                if (var2 != -1) { break; }
            }
            b.g(this);
        }
        return;
    }

    public void N() {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("guide_document_tree");
        if ((var2 instanceof m)) {
            var2.R2();
        }
        return;
    }

    public boolean P() {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("guide_document_tree");
        if (var2 != null) {
            return true;
        }
        return false;
    }

    public void Q(o0 p0) {
        boolean var1 = CommandService.y(p0);
        if (var1) {
            Toast var2 = Toast.makeText(this, 2131951939, 1);
            var2.show();
            return;
        }
        boolean var3 = t.V1();
        if (var3) {
            i var4 = p0.d();
            if (var4 != i.C0) {
                t.l(37);
                Intent var5 = new Intent("android.provider.action.DOCUMENT_ROOT_SETTINGS");
                j var6 = j.G();
                String var7 = var6.a0(p0);
                if (var7 != null) {
                    String var8 = "content://com.android.externalstorage.documents/root/".concat(var7);
                    Uri var9 = Uri.parse(var8);
                    Intent var10 = var5.setDataAndType(var9, "vnd.android.document/root");
                    boolean var11 = v.L(this, var5);
                    if (var11) {
                        w.t0(this, var5, 50201);
                        return;
                    }
                }
            }
        }
        Intent var12 = new Intent("android.settings.MEMORY_CARD_SETTINGS");
        w.t0(this, var12, 50201);
        Toast var13 = Toast.makeText(this, 2131951934, 1);
        var13.show();
        Toast var14 = Toast.makeText(this, 2131952469, 1);
        var14.show();
        return;
    }

    public o0 T(Intent p0) {
        boolean var1 = t.Z1();
        if (!var1) {
            return null;
        }
        if (p0 != null) {
            Uri var2 = p0.getData();
            if (var2 != null) {
                Uri var3 = p0.getData();
                o0 var4 = n.h(this, var3);
                if (var4 != null) {
                    return var4;
                }
            }
        }
        if ((this instanceof c)) {
            j var5 = this.i0();
            if (var5 != null) {
                o0 var6 = var5.E3();
                o0 var7 = i.D(var6);
                if (var7 != null) {
                    String var8 = var7.e();
                    if (var8 != null) {
                        return var7;
                    }
                }
            }
        }
        return null;
    }

    public void U(int p0, o0 p1, String p2, boolean p3, boolean p4) {
        o0 var1 = i.D(p1);
        if (var1 == null) {
            b var2 = c.h();
            b var3 = var2.b("ILLEGAL LOCATION FOR TREEDOCUMENT");
            StringBuilder var4 = new StringBuilder("loc:");
            String var5 = p1.toString();
            var4.append(var5);
            String var6 = var4.toString();
            b var7 = var3.g(var6);
            b var8 = var7.j();
            var8.h();
            return;
        }
        if (!p3) {
            boolean var9 = t.P1();
            if (var9) {
                if (p2 == null) {
                    i var10 = var1.d();
                    boolean var11 = i.V(var10);
                    if (var11) {
                        j var12 = j.G();
                        String var13 = var12.a0(var1);
                        if (var13 != null) {
                            e var14 = this.u();
                            Intent var15 = j.c(var14, var13);
                        } else {
                        }
                        if (0 == 0) {
                            i var16 = var1.d();
                            boolean var17 = i.c0(var16);
                            if (var17) {
                                String var18 = var1.e();
                                if (var18 == null) { break; }
                                e var19 = this.u();
                                String var20 = var1.e();
                                Intent var21 = j.b(var19, var20);
                            }
                        }
                        if (var21 != null) {
                            i var22 = var1.d();
                            this.q = var22;
                            int var23 = var1.b();
                            this.X = var23;
                            this.Y = p2;
                            if (p0 == 0) {
                                this.Z = false;
                            } else {
                                this.Z = true;
                                w.t0(this, var21, 50101);
                                return;
                                var24.printStackTrace();
                                var25.printStackTrace();
                            }
                            var26.printStackTrace();
                        }
                    }
                }
            }
        }
        k0 var27 = new k0();
        Bundle var28 = new Bundle();
        if (p0 != 0) {
            var28.putInt("ERROR_CAUSE", p0);
        }
        var28.putBoolean("SHOW_CANCEL", p4);
        i var29 = var1.d();
        var28.putSerializable("LOCATION", var29);
        int var30 = var1.b();
        var28.putInt("LOCATION_KEY", var30);
        var28.putString("TREE_PATH", p2);
        var27.x2(var28);
        boolean var31 = this.F(var27, "guide_document_tree", true);
        return;
    }

    public void W(int p0) {
        a var1 = this.getSupportActionBar();
        if (var1 != null) {
            a var2 = this.getSupportActionBar();
            ColorDrawable var3 = new ColorDrawable(p0);
            var2.p(var3);
        }
        return;
    }

    public boolean X(o0 p0, String p1) {
        if (p0 == null) {
            Toast var1 = Toast.makeText(this, 2131951934, 1);
            var1.show();
            return false;
        }
        if (p0 == o0.e) {
            boolean var2 = h1.C(p1);
            if (!var2) {
                Toast var3 = Toast.makeText(this, 2131951934, 1);
                var3.show();
                return false;
            }
        }
        Intent var4 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        boolean var5 = t.I0();
        if (var5) {
            i var6 = p0.d();
            boolean var7 = i.U(var6);
            if (!var7) {
                boolean var8 = i.I(p0);
                if (var8) {
                } else {
                    i var9 = p0.d();
                    if (i.p1 != var9) { break; }
                    j var10 = j.G();
                    Uri var11 = var10.O(p0);
                    if (var11 == null) { break; }
                    Intent var12 = var4.putExtra("android.provider.extra.INITIAL_URI", var11);
                }
            }
            Uri var13 = n.m(p0, p1);
            if (var13 != null) {
                Intent var14 = var4.putExtra("android.provider.extra.INITIAL_URI", var13);
            } else {
                Intent var15 = var4.putExtra("android.content.extra.SHOW_ADVANCED", true);
                Intent var16 = var4.putExtra("android.provider.extra.SHOW_ADVANCED", true);
            }
        }
        PackageManager var17 = this.getPackageManager();
        List var18 = var17.queryIntentActivities(var4, 65536);
        if (var18 != null) {
            Iterator var19 = var18.iterator();
            boolean var20 = var19.hasNext();
            if (var20) {
                Object var21 = var19.next();
                if (var21.activityInfo != null) {
                    if (var21.activityInfo.applicationInfo != null) {
                        if ((var21.activityInfo.applicationInfo.flags & 1) == 1) {
                            continue;
                        }
                    }
                }
                if (var21.priority >= 0) { continue; }
                var19.remove();
                continue;
            }
        }
        if (var18 != null) {
            int var22 = var18.size();
            if (var22 > 1) {
                Iterator var23 = var18.iterator();
                boolean var24 = var23.hasNext();
                if (var24) {
                    Object var25 = var23.next();
                    boolean var26 = t.K0();
                    if (var26) {
                        if (var25.activityInfo != null) {
                            boolean var27 = "com.google.android.documentsui".equals(var25.activityInfo.packageName);
                            if (var27) {
                                Intent var28 = var4.setPackage("com.google.android.documentsui");
                                continue;
                            }
                        }
                    }
                    if (var25.activityInfo == null) { continue; }
                    boolean var29 = "com.android.documentsui".equals(var25.activityInfo.packageName);
                    if (!var29) { continue; }
                    Intent var30 = var4.setPackage("com.android.documentsui");
                    continue;
                }
            }
        }
        i var31 = p0.d();
        this.q = var31;
        int var32 = p0.b();
        this.X = var32;
        this.Z = true;
        this.Y = p1;
        w.t0(this, var4, 50101);
        return true;
        Toast var33 = Toast.makeText(this, 2131952469, 1);
        var33.show();
        return false;
        Toast var34 = Toast.makeText(this, 2131951934, 1);
        var34.show();
        return false;
    }

    public Context a() {
        return this;
    }

    public void g(g p0, boolean p1) {
        CommandService.M(this, null, p0, p1, true);
        return;
    }

    public boolean m() {
        FragmentManager var1 = this.getSupportFragmentManager();
        boolean var2 = var1.M();
        return var2;
    }

    public void onActivityResult(int p0, int p1, Intent p2) {
        super.onActivityResult(p0, p1, p2);
        if (p0 != 50101) {
            if (p0 != 50201) {
                return;
            }
            j var1 = j.G();
            var1.K0();
            return;
        }
        this.R(p1, p2);
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, true);
        super.onCreate(p0);
        boolean var1 = t.R1();
        if (var1) {
            Window var2 = this.getWindow();
            int var3 = b.b(this, 2131100851);
            h.s(var2, var3);
        }
        g var4 = g.a();
        var4.d("local.intent.action.THEME_CHANGED", this.p0);
        boolean var5 = u.w(this);
        this.o0 = var5;
        return;
    }

    public void onDestroy() {
        g var1 = g.a();
        var1.h(this.p0);
        super.onDestroy();
        return;
    }

    public void onPause() {
        super.onPause();
        long var1 = System.currentTimeMillis();
        this.n0 = var1;
        return;
    }

    public void onPostCreate(Bundle p0) {
        super.onPostCreate(p0);
        boolean var1 = t.Q0();
        if (var1) {
            boolean var2 = l.v();
            if (var2) {
                if (!a.r0) {
                    View var3 = this.findViewById(16908290);
                    a$b var4 = new a$b(this, var3);
                    var3.addOnAttachStateChangeListener(var4);
                }
            }
        }
        return;
    }

    public void onRestoreInstanceState(Bundle p0) {
        super.onRestoreInstanceState(p0);
        Serializable var1 = p0.getSerializable("DOCUMENT_TREE_REQUEST_LOCATION");
        this.q = var1;
        int var2 = p0.getInt("DOCUMENT_TREE_REQUEST_LOCATION_KEY");
        this.X = var2;
        String var3 = p0.getString("DOCUMENT_TREE_REQUEST_ROOT_TREE_PATH");
        this.Y = var3;
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        super.onSaveInstanceState(p0);
        p0.putSerializable("DOCUMENT_TREE_REQUEST_LOCATION", this.q);
        p0.putInt("DOCUMENT_TREE_REQUEST_LOCATION_KEY", this.X);
        p0.putString("DOCUMENT_TREE_REQUEST_ROOT_TREE_PATH", this.Y);
        return;
        b var2 = c.h();
        b var3 = var2.d("BaseAppCompatActivity onSaveInstanceState Error");
        b var4 = var3.l(var1);
        var4.h();
        return;
    }

    public void onStart() {
        super.onStart();
        return;
    }

    public e u() {
        return this;
    }
}
