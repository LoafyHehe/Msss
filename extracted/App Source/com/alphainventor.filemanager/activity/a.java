// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        this.Z = 1;
        a$a var3 = new a$a(this);
        this.p0 = var3;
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        b var5 = var1.a.f(7);
        int var6 = v.f(this, var5.d);
        if (var6 <= 10) {
            // jump to target [offset 17]
        }
        if (var6 >= 25) {
            // jump to target [offset 13]
        }
        l$a var13 = j.d(this);
        if (var13 == l$a.q) {
            // jump to target [offset 5]
        }
        j.r(this, l$a.q);
        return;
    }

    private void R(int p0, Intent p1) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 7]
        }
        o0 var4 = o0.a(this.q, this.X);
        this.N();
        if (0 != null && 0 != 0) {
            // jump to target [offset 19]
        }
        o0 var9 = this.T(p1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        i var13 = var9.d();
        int var14 = var9.b();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 4]
        }
        if (var9 != o0.e) {
            // jump to target [offset 26]
        }
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 24]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 22]
        }
        Uri var27 = p1.getData();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 16]
        }
        Uri var31 = p1.getData();
        String var32 = h.h(var31);
        String var33 = n.z(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset 242]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 83]
        }
        Uri var40 = p1.getData();
        if (var40 == null || var40 == 0) {
            // jump to target [offset 77]
        }
        Uri var44 = p1.getData();
        String var45 = var44.getAuthority();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 67]
        }
        Uri var49 = p1.getData();
        String var50 = var49.getAuthority();
        boolean var51 = "com.android.externalstorage.documents".equals(var50);
        if (var51 != null && var51 != 0) {
            // jump to target [offset 51]
        }
        boolean var55 = "com.android.mtp.documents".equals(var50);
        if (var55 != null && var55 != 0) {
            // jump to target [offset 43]
        }
        boolean var59 = m.l();
        if (var59 != null && var59 != 0) {
            // jump to target [offset 37]
        }
        boolean var63 = "com.android.providers.downloads.documents".equals(var50);
        if (var63 != null && var63 != 0) {
            // jump to target [offset 29]
        }
        b var67 = l.d("Unknown external storage authority");
        StringBuilder var68 = new StringBuilder("authority:");
        StringBuilder var69 = var68.append(var50);
        String var70 = var68.toString();
        b var71 = var67.g(var70);
        var71.h();
        if (p0 != -1) {
            // jump to target [offset 82]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 80]
        }
        Uri var79 = p1.getData();
        if (var79 == null || var79 == 0) {
            // jump to target [offset 74]
        }
        Uri var83 = p1.getData();
        boolean var84 = n.H(this, var9, var33, var83);
        if (var84 == null || var84 == 0) {
            // jump to target [offset 64]
        }
        h.t(this, p1);
        j var89 = j.G();
        boolean var90 = var89.E0(var9);
        if (var90 == null || var90 == 0) {
            // jump to target [offset 19]
        }
        if (var33 == null || var33 == 0) {
            // jump to target [offset 17]
        }
        n var97 = n.b(this);
        Uri var98 = p1.getData();
        var97.a(var98);
        Uri var100 = var98.getData();
        n.O(this, var9, var33, var100);
        this.V();
        return;
        var100.printStackTrace();
        b var105 = c.h();
        b var106 = var105.d("TAKE PERSITABLE PERMISSION ERROR!");
        b var107 = var106.l(var100);
        var107.h();
        return;
        if (var107 != -1) {
            // jump to target [offset 48]
        }
        if (var106 == null || var106 == 0) {
            // jump to target [offset 46]
        }
        Uri var116 = var106.getData();
        if (var116 == null || var116 == 0) {
            // jump to target [offset 40]
        }
        boolean var120 = t.V1();
        // ... (70 additional opcodes)
    }

    private void V() {
        if ((this instanceof c) == null || (this instanceof c) == 0) {
            // jump to target [offset 18]
        }
        j var4 = this.i0();
        if ((var4 instanceof a0) == null || (var4 instanceof a0) == 0) {
            // jump to target [offset 7]
        }
        var4.E9();
        return;
    }

    public boolean F(m p0, String p1, boolean p2) {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        FragmentManager var6 = this.getSupportFragmentManager();
        v.e0(var6, 0, p1, p2);
        return 1;
    }

    public void M() {
        boolean var1 = u.w(this);
        if (var1 == this.o0) {
            // jump to target [offset 14]
        }
        int var5 = j.j(this);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        if (var5 != -1) {
            // jump to target [offset 5]
        }
        b.g(this);
        return;
    }

    public void N() {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("guide_document_tree");
        if ((var2 instanceof m) == null || (var2 instanceof m) == 0) {
            // jump to target [offset 7]
        }
        var2.R2();
        return;
    }

    public boolean P() {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("guide_document_tree");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void Q(o0 p0) {
        boolean var1 = CommandService.y(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        Toast var5 = Toast.makeText(this, 2131951939, 1);
        var5.show();
        return;
        boolean var8 = t.V1();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 57]
        }
        i var12 = var5.d();
        if (var12 == i.C0) {
            // jump to target [offset 49]
        }
        t.l(37);
        Intent var17 = new Intent("android.provider.action.DOCUMENT_ROOT_SETTINGS");
        j var18 = j.G();
        String var19 = var18.a0(var5);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 27]
        }
        String var23 = "content://com.android.externalstorage.documents/root/".concat(var19);
        Uri var24 = Uri.parse(var23);
        Intent var25 = var17.setDataAndType(var24, "vnd.android.document/root");
        boolean var26 = v.L(this, var17);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 6]
        }
        w.t0(this, var17, 50201);
        return;
        Intent var32 = new Intent("android.settings.MEMORY_CARD_SETTINGS");
        w.t0(this, var32, 50201);
        Toast var34 = Toast.makeText(this, 2131951934, 1);
        var34.show();
        Toast var36 = Toast.makeText(this, 2131952469, 1);
        var36.show();
        return;
    }

    public o0 T(Intent p0) {
        boolean var1 = t.Z1();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 19]
        }
        Uri var9 = p0.getData();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        Uri var13 = p0.getData();
        o0 var14 = n.h(this, var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        return var14;
        if ((this instanceof c) == null || (this instanceof c) == 0) {
            // jump to target [offset 28]
        }
        j var22 = this.i0();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 19]
        }
        o0 var26 = var22.E3();
        o0 var27 = i.D(var26);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        String var31 = var27.e();
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        return var27;
        return 0;
    }

    public void U(int p0, o0 p1, String p2, boolean p3, boolean p4) {
        o0 var1 = i.D(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 42]
        }
        b var5 = c.h();
        b var6 = var5.b("ILLEGAL LOCATION FOR TREEDOCUMENT");
        StringBuilder var7 = new StringBuilder("loc:");
        String var8 = p1.toString();
        StringBuilder var9 = var7.append(var8);
        String var10 = var7.toString();
        b var11 = var6.g(var10);
        b var12 = var11.j();
        var12.h();
        return;
        if ("loc:" != null && "loc:" != 0) {
            // jump to target [offset 118]
        }
        boolean var18 = t.P1();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 112]
        }
        if (var7 != null && var7 != 0) {
            // jump to target [offset 110]
        }
        i var25 = var1.d();
        boolean var26 = i.V(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 100]
        }
        j var30 = j.G();
        String var31 = var30.a0(var1);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 11]
        }
        e var35 = this.u();
        Intent var36 = j.c(var35, var31);
        if (0 != null && 0 != 0) {
            // jump to target [offset 30]
        }
        i var40 = var1.d();
        boolean var41 = i.c0(var40);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 20]
        }
        String var45 = var1.e();
        if (var45 == null || var45 == 0) {
            // jump to target [offset 14]
        }
        e var49 = this.u();
        String var50 = var1.e();
        Intent var51 = j.b(var49, var50);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 48]
        }
        i var55 = var1.d();
        this.q = var55;
        int var57 = var1.b();
        this.X = var57;
        this.Y = var7;
        if (var12 != null && var12 != 0) {
            // jump to target [offset 12]
        }
        this.Z = 0;
        this.Z = 1;
        w.t0(this, var51, 50101);
        return;
        var51.printStackTrace();
        var51.printStackTrace();
        var51.printStackTrace();
        k0 var70 = new k0();
        Bundle var71 = new Bundle();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 7]
        }
        var71.putInt("ERROR_CAUSE", var12);
        var71.putBoolean("SHOW_CANCEL", p4);
        i var77 = var1.d();
        var71.putSerializable("LOCATION", var77);
        int var79 = var1.b();
        var71.putInt("LOCATION_KEY", var79);
        var71.putString("TREE_PATH", var7);
        var70.x2(var71);
        boolean var83 = this.F(var70, "guide_document_tree", 1);
        return;
    }

    public void W(int p0) {
        a var1 = this.getSupportActionBar();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        a var5 = this.getSupportActionBar();
        ColorDrawable var6 = new ColorDrawable(p0);
        var5.p(var6);
        return;
    }

    public boolean X(o0 p0, String p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 10]
        }
        Toast var4 = Toast.makeText(this, 2131951934, 1);
        var4.show();
        return 0;
        if (var4 != o0.e) {
            // jump to target [offset 16]
        }
        boolean var10 = h1.C(p1);
        if (var10 != null && var10 != 0) {
            // jump to target [offset 10]
        }
        Toast var14 = Toast.makeText(this, 2131951934, 1);
        var14.show();
        return 0;
        Intent var17 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        boolean var18 = t.I0();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 53]
        }
        i var22 = var14.d();
        boolean var23 = i.U(var22);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 31]
        }
        boolean var27 = i.I(var14);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        i var31 = var14.d();
        if (i.p1 != var31) {
            // jump to target [offset 26]
        }
        j var35 = j.G();
        Uri var36 = var35.O(var14);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 16]
        }
        Intent var40 = var17.putExtra("android.provider.extra.INITIAL_URI", var36);
        Uri var41 = n.m(var14, p1);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 6]
        }
        Intent var45 = var17.putExtra("android.provider.extra.INITIAL_URI", var41);
        Intent var46 = var17.putExtra("android.content.extra.SHOW_ADVANCED", 1);
        Intent var47 = var17.putExtra("android.provider.extra.SHOW_ADVANCED", 1);
        PackageManager var48 = this.getPackageManager();
        List var49 = var48.queryIntentActivities(var17, 65536);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 40]
        }
        Iterator var53 = var49.iterator();
        boolean var54 = var53.hasNext();
        if (var54 == null || var54 == 0) {
            // jump to target [offset 30]
        }
        Object var58 = var53.next();
        if (var58.activityInfo == null || var58.activityInfo == 0) {
            // jump to target [offset 12]
        }
        if (var58.activityInfo.applicationInfo == null || var58.activityInfo.applicationInfo == 0) {
            // jump to target [offset 8]
        }
        if (var58.activityInfo.applicationInfo.flags != 1) {
            // jump to target [offset 3]
        }
        if (var58.priority >= 0) {
            // jump to target [offset -28]
        }
        var53.remove();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 66]
        }
        int var75 = var49.size();
        if (var75 <= 1) {
            // jump to target [offset 60]
        }
        Iterator var79 = var49.iterator();
        boolean var80 = var79.hasNext();
        if (var80 == null || var80 == 0) {
            // jump to target [offset 50]
        }
        Object var84 = var79.next();
        boolean var85 = t.K0();
        if (var85 == null || var85 == 0) {
            // jump to target [offset 20]
        }
        if (var84.activityInfo == null || var84.activityInfo == 0) {
            // jump to target [offset 16]
        }
        boolean var92 = "com.google.android.documentsui".equals(var84.activityInfo.packageName);
        if (var92 == null || var92 == 0) {
            // jump to target [offset 6]
        }
        Intent var96 = var17.setPackage("com.google.android.documentsui");
        if (var84.activityInfo == null || var84.activityInfo == 0) {
            // jump to target [offset -38]
        }
        boolean var100 = "com.android.documentsui".equals(var84.activityInfo.packageName);
        if (var100 == null || var100 == 0) {
            // jump to target [offset -48]
        }
        Intent var104 = var17.setPackage("com.android.documentsui");
        i var105 = var14.d();
        this.q = var105;
        int var107 = var14.b();
        this.X = var107;
        this.Z = 1;
        this.Y = p1;
        w.t0(this, var17, 50101);
        return 1;
        Toast var113 = Toast.makeText(this, 2131952469, 1);
        var113.show();
        return 0;
        Toast var116 = Toast.makeText(this, 2131951934, 1);
        var116.show();
        return 0;
    }

    public Context a() {
        return this;
    }

    public void g(g p0, boolean p1) {
        CommandService.M(this, 0, p0, p1, 1);
        return;
    }

    public boolean m() {
        FragmentManager var1 = this.getSupportFragmentManager();
        boolean var2 = var1.M();
        return var2;
    }

    public void onActivityResult(int p0, int p1, Intent p2) {
        super.onActivityResult(p0, p1, p2);
        if (p0 == 50101) {
            // jump to target [offset 16]
        }
        if (p0 == 50201) {
            // jump to target [offset 3]
        }
        return;
        j var9 = j.G();
        var9.K0();
        return;
        this.R(50201, p2);
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, 1);
        super.onCreate(p0);
        boolean var3 = t.R1();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 16]
        }
        Window var7 = this.getWindow();
        int var8 = b.b(this, 2131100851);
        h.s(var7, var8);
        g var10 = g.a();
        var10.d("local.intent.action.THEME_CHANGED", this.p0);
        boolean var12 = u.w(this);
        this.o0 = var12;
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
        long var2 = System.currentTimeMillis();
        this.n0 = var2;
        return;
    }

    public void onPostCreate(Bundle p0) {
        super.onPostCreate(p0);
        boolean var2 = t.Q0();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 27]
        }
        boolean var6 = l.v();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 21]
        }
        if (a.r0 != null && a.r0 != 0) {
            // jump to target [offset 17]
        }
        View var13 = this.findViewById(16908290);
        a$b var14 = new a$b(this, var13);
        var13.addOnAttachStateChangeListener(var14);
        return;
    }

    public void onRestoreInstanceState(Bundle p0) {
        super.onRestoreInstanceState(p0);
        Serializable var2 = p0.getSerializable("DOCUMENT_TREE_REQUEST_LOCATION");
        this.q = var2;
        int var4 = p0.getInt("DOCUMENT_TREE_REQUEST_LOCATION_KEY");
        this.X = var4;
        String var6 = p0.getString("DOCUMENT_TREE_REQUEST_ROOT_TREE_PATH");
        this.Y = var6;
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        super.onSaveInstanceState(p0);
        p0.putSerializable("DOCUMENT_TREE_REQUEST_LOCATION", this.q);
        p0.putInt("DOCUMENT_TREE_REQUEST_LOCATION_KEY", this.X);
        p0.putString("DOCUMENT_TREE_REQUEST_ROOT_TREE_PATH", this.Y);
        return;
        b var6 = c.h();
        b var7 = var6.d("BaseAppCompatActivity onSaveInstanceState Error");
        b var8 = var7.l(p0);
        var8.h();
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
