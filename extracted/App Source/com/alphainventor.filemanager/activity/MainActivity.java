// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.MainActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import ax.c7.b;
import ax.c7.c;
import ax.c7.e;
import ax.c7.k;
import ax.c7.l;
import ax.i.m;
import ax.l6.i;
import ax.m6.c;
import ax.q0.b;
import ax.q6.d;
import ax.q6.e;
import ax.q6.f;
import ax.t7.i;
import ax.t7.y;
import ax.u6.f;
import ax.u6.l;
import ax.u6.s;
import ax.x6.o0;
import ax.y6.b1;
import ax.y6.j;
import com.alphainventor.filemanager.bookmark.Bookmark;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Logger;

public class MainActivity extends c implements e, i1$o, a1$c {

    private static final Logger Q1;
    private BroadcastReceiver A1;
    private Boolean B1;
    private CountDownLatch C1;
    private b1 D1;
    private boolean E1;
    private Handler F1;
    private boolean G1;
    private c H1;
    Runnable I1;
    private final Object J0;
    m J1;
    private DrawerLayout K0;
    private Runnable K1;
    private View L0;
    k L1;
    private TabLayout M0;
    i$c M1;
    private FrameLayout N0;
    k N1;
    private View O0;
    b O1;
    private View P0;
    b$d P1;
    private CoordinatorLayout Q0;
    private CoordinatorLayout R0;
    private View S0;
    private String T0;
    private y U0;
    private ViewGroup V0;
    private Toolbar W0;
    private ListView X0;
    private f Y0;
    private l Z0;
    private d a1;
    private View b1;
    private Button c1;
    private ViewGroup d1;
    private ViewGroup e1;
    private i f1;
    private j g1;
    private Bookmark h1;
    private f i1;
    private ArrayList j1;
    private int k1;
    private boolean l1;
    private Runnable m1;
    private Bookmark n1;
    private Runnable o1;
    private Bookmark p1;
    private long q1;
    private Toast r1;
    private b$b s1;
    private long t1;
    private long u1;
    private View v1;
    private boolean w1;
    private Object x1;
    private MainActivity$l0 y1;
    private BroadcastReceiver z1;

    static {
        Logger var1 = j.a(MainActivity.class);
        MainActivity.Q1 = var1;
        return;
    }

    public MainActivity() {
        super();
        Object var2 = new Object();
        this.J0 = var2;
        ArrayList var4 = new ArrayList();
        this.j1 = var4;
        this.l1 = 0;
        this.s1 = b$b.q;
        CountDownLatch var8 = new CountDownLatch(1);
        this.C1 = var8;
        Handler var10 = new Handler();
        this.F1 = var10;
        MainActivity$e0 var12 = new MainActivity$e0(this, 100L, r3);
        this.H1 = var12;
        MainActivity$f0 var14 = new MainActivity$f0(this);
        this.I1 = var14;
        MainActivity$e var16 = new MainActivity$e(this, 1);
        this.J1 = var16;
        MainActivity$f var18 = new MainActivity$f(this);
        this.K1 = var18;
        MainActivity$g var20 = new MainActivity$g(this);
        this.L1 = var20;
        MainActivity$h var22 = new MainActivity$h(this);
        this.M1 = var22;
        MainActivity$i var24 = new MainActivity$i(this);
        this.N1 = var24;
        MainActivity$j var26 = new MainActivity$j(this);
        this.O1 = var26;
        MainActivity$z var28 = new MainActivity$z(this);
        this.P1 = var28;
        return;
    }

    private void A1(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        this.d1.setDescendantFocusability(131072);
        return;
        this.d1.setDescendantFocusability(393216);
        return;
    }

    private String B1(i p0, int p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = p0.A();
        StringBuilder var3 = var1.append(var2);
        StringBuilder var4 = var1.append(p1);
        String var5 = var1.toString();
        return var5;
    }

    private String C1(Bookmark p0) {
        i var1 = p0.s();
        int var2 = p0.t();
        String var3 = this.B1(var1, var2);
        return var3;
    }

    private void C2(i p0, int p1) {
        String var1 = this.B1(p0, p1);
        this.z2(var1);
        MainActivity$k var3 = new MainActivity$k(this, p0, p1);
        this.runOnUiThread(var3);
        return;
    }

    private void D2(j p0, String p1) {
        if (this.l1 == null || this.l1 == 0) {
            // jump to target [offset 3]
        }
        j var4 = this.i0();
        if (var4 == p0) {
            // jump to target [offset 45]
        }
        FragmentManager var8 = this.getSupportFragmentManager();
        Class var9 = var8.getClass();
        a var10 = new a(var8);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 11]
        }
        boolean var14 = var4.U3();
        if (var14 != null && var14 != 0) {
            // jump to target [offset 5]
        }
        a var18 = var10.k(var4);
        boolean var19 = p0.Z0();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 6]
        }
        a var23 = var10.l(p0);
        var10.e(2131362349, p0, p1, 1);
        int var25 = var10.i(1);
        return;
    }

    private void G2(Bookmark p0, f p1, j p2) {
        Bookmark var1 = Bookmark.f(p0);
        String var2 = p2.G3();
        var1.G(var2);
        int var4 = this.Z0.a(var1, p1);
        this.h1 = var1;
        this.i1 = p1;
        this.g1 = p2;
        this.H2(var1);
        this.q();
        return;
    }

    private void H2(Bookmark p0) {
        a var1 = this.getSupportActionBar();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 94]
        }
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 90]
        }
        o0 var8 = p0.u();
        String var9 = i.z(this, var8);
        o0 var10 = p0.u();
        String var11 = i.y(this, var10);
        i var12 = p0.s();
        if (var12 != i.t0) {
            // jump to target [offset 11]
        }
        this.f1.p(2131951672);
        i var17 = this.f1.s();
        if (var17 != i.q1) {
            // jump to target [offset 32]
        }
        int var21 = this.f1.t();
        boolean var22 = a.G0(var21);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 8]
        }
        this.f1.q(2131951672);
        o0 var27 = a.r(this.f1);
        String var28 = i.z(this, var27);
        this.f1.q(var28);
        this.f1.q(this.f1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 6]
        }
        this.f1.o(var11);
        return;
        this.f1.o(0);
        return;
    }

    private o0 K1() {
        j var1 = this.i0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        o0 var6 = 0.E3();
        return var6;
    }

    private String L1() {
        j var1 = this.i0();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var6 = 0.G3();
        return var6;
    }

    private void P2(String p0, String p1) {
        this.F1.removeCallbacks(this.I1);
        this.T0 = p1;
        this.R0.removeAllViews();
        LayoutInflater var4 = this.getLayoutInflater();
        View var5 = var4.inflate(2131558723, this.R0, 1);
        View var6 = var5.findViewById(2131362593);
        this.S0 = var6;
        View var8 = var6.findViewById(2131362578);
        new Object[1][0] = p0;
        String var10 = this.getString(2131952035, new Object[1]);
        var8.setText(var10);
        Animation var12 = AnimationUtils.loadAnimation(this, 2130772000);
        this.S0.startAnimation(var12);
        this.K0();
        boolean var15 = this.F1.postDelayed(this.I1, 30000L, 0);
        return;
    }

    private void Q2(Bookmark p0, f p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 17]
        }
        boolean var4 = p1.c();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 11]
        }
        i var8 = p1.a();
        int var9 = p1.b();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 21]
        }
        i var13 = var8.s();
        i var14 = var13.B();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 11]
        }
        i var18 = var8.s();
        i var19 = var18.B();
        if (0 == null || 0 == 0) {
            // jump to target [offset 30]
        }
        int var23 = this.Z0.c(0, 0);
        if (var23 < 0) {
            // jump to target [offset 22]
        }
        Bookmark var27 = this.Z0.d(var23);
        f var28 = this.Z0.f(var23);
        this.o2(var27, "show_parent", var28, 0, 0);
        return;
    }

    private boolean R1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 82]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p0.getAction();
        boolean var9 = "com.alphainventor.filemanager.OPEN_ANALYSIS".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 63]
        }
        Uri var13 = p0.getData();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 15]
        }
        Uri var17 = p0.getData();
        k var18 = k.a(var17);
        o0 var19 = var18.e();
        if (0 == null || 0 == 0) {
            // jump to target [offset 33]
        }
        a var23 = a.i();
        a$b var24 = var23.m("notification", "storage_full_noti_clicked");
        i var25 = 0.d();
        String var26 = var25.A();
        a$b var27 = var24.c("loc", var26);
        var27.e();
        this.W2(0, 1, "notification");
        this.W2(var26, var27, "notification");
        return 1;
        return var27;
    }

    private boolean S1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 13]
        }
        boolean var4 = p0.getBooleanExtra("com.filemanager.extra.HAS_PENDING_DIALOG", 0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        CommandService var9 = CommandService.q();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        var9.G(this);
        f var14 = f.k(this);
        var14.b(102);
        return 1;
    }

    private boolean T1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 71]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p0.getAction();
        boolean var9 = "com.alphainventor.filemanager.OPEN_FILE".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 52]
        }
        Uri var13 = p0.getData();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 46]
        }
        Uri var17 = p0.getData();
        Bookmark var18 = Bookmark.c(this, var17);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Parcelable var23 = p0.getParcelableExtra("open_intent");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 11]
        }
        this.o2(var18, 0, 0, 0, 0);
        MainActivity$c var28 = new MainActivity$c(this, var23);
        this.o2(var18, 0, 0, 0, var28);
        return 1;
        return "open_intent";
    }

    private boolean U1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 36]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p0.getAction();
        boolean var9 = "com.alphainventor.filemanager.SAVE_FILE".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 17]
        }
        this.x0("save_file");
        j var14 = this.i0();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        var14.m4(1);
        return 1;
    }

    private void V1(Intent p0) {
        m var1 = this.m0();
        var1.m(0);
        boolean var3 = this.Y1(p0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        boolean var7 = this.T1(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        boolean var11 = this.R1(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        boolean var15 = this.U1(p0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        boolean var19 = this.W1(p0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        boolean var23 = this.b2(p0);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        boolean var27 = this.S1(p0);
        if (var27 == null || var27 == 0) {
            // jump to target [offset 3]
        }
        boolean var31 = this.X1(p0);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 3]
        }
        boolean var35 = this.a2(p0);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var40 = this.Z1(p0);
        return;
    }

    private boolean W1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 128]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        String var8 = p0.getAction();
        boolean var9 = "android.intent.action.GET_CONTENT".equals(var8);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 28]
        }
        boolean var13 = "android.intent.action.OPEN_DOCUMENT".equals(var8);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 20]
        }
        boolean var17 = "android.intent.action.PICK".equals(var8);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 12]
        }
        boolean var21 = "android.intent.action.CREATE_SHORTCUT".equals(var8);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        c var26 = c.r();
        boolean var27 = var26.w();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 9]
        }
        c var31 = c.r();
        var31.m();
        boolean var33 = t.o1();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 8]
        }
        boolean var37 = p0.getBooleanExtra("android.intent.extra.ALLOW_MULTIPLE", 0);
        m var38 = this.m0();
        String var39 = p0.getStringExtra("com.filemanager.plugin.extra.CALLING_PACKAGE");
        var38.i(var39);
        m var41 = this.m0();
        String var42 = p0.getAction();
        var41.l(var42);
        m var44 = this.m0();
        var44.m(1);
        m var46 = this.m0();
        var46.k(var37);
        m var48 = this.m0();
        String var49 = p0.getType();
        var48.j(var49);
        return 1;
        return var48;
    }

    public static CountDownLatch X0(MainActivity p0) {
        return p0.C1;
    }

    private boolean X1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 25]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p0.getAction();
        boolean var9 = "com.filemanager.SET_PERMISSION".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 6]
        }
        this.E1 = 1;
        return 1;
        return 0;
    }

    private void X2(String p0) {
        boolean var1 = "Favorite".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        boolean var5 = "History".equals(4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 6]
        }
        boolean var9 = "LastVisited".equals(4);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 5]
        }
        if (this.O0 == null || this.O0 == 0) {
            // jump to target [offset 5]
        }
        this.O0.setVisibility(4);
        if (this.P0 == null || this.P0 == 0) {
            // jump to target [offset 5]
        }
        this.P0.setVisibility(0);
        if (this.b1 == null || this.b1 == 0) {
            // jump to target [offset 5]
        }
        this.b1.setVisibility(4);
        return;
    }

    public static DrawerLayout Y0(MainActivity p0) {
        return p0.K0;
    }

    private boolean Y1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 99]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p0.getAction();
        Class var9 = var8.getClass();
        boolean var10 = var8.equals("com.example.android.uamp.open_ui");
        if (var10 != null && var10 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var15 = p0.getStringExtra("PLAYLIST_ID");
        boolean var16 = g.d(var15);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 11]
        }
        w var20 = w.i(this);
        String var21 = var20.k(var15);
        Intent var22 = new Intent(this, FullScreenPlayerActivity.class);
        Intent var23 = var22.setFlags(603979776);
        Parcelable var24 = p0.getParcelableExtra("com.example.android.uamp.CURRENT_MEDIA_DESCRIPTION");
        Intent var25 = var23.putExtra("com.example.android.uamp.CURRENT_MEDIA_DESCRIPTION", var24);
        if (0 == null || 0 == 0) {
            // jump to target [offset 23]
        }
        boolean var29 = p0.getBooleanExtra("com.example.android.uamp.EXTRA_START_FULLSCREEN", 0);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 11]
        }
        MainActivity$d var33 = new MainActivity$d(this, var25);
        this.q2(0, var33);
        this.q2(0, 0);
        this.startActivity(var25);
        return 1;
        return 0;
    }

    public static e Z0(MainActivity p0) {
        Class var1 = p0.getClass();
        return 0;
    }

    private boolean Z1(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 54]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p0.getAction();
        boolean var9 = "android.intent.action.VIEW".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 35]
        }
        Uri var13 = p0.getData();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 29]
        }
        Uri var17 = p0.getData();
        String var18 = var17.getScheme();
        boolean var19 = "content".equals(var18);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 13]
        }
        Toast var23 = Toast.makeText(this, 2131951950, 1);
        var23.show();
        return 0;
    }

    private j Z2(i p0, int p1, Bundle p2, f p3) {
        String var1 = this.B1(p0, p1);
        FragmentManager var2 = this.getSupportFragmentManager();
        Fragment var3 = var2.C(var1);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 26]
        }
        j var7 = this.n2(p0);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 7]
        }
        Bundle var11 = new Bundle();
        var11.putSerializable("location", p0);
        var11.putInt("location_key", p1);
        var7.x2(var11);
        if ((var7 instanceof a0) == null || (var7 instanceof a0) == 0) {
            // jump to target [offset 25]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 16]
        }
        boolean var21 = p3.c();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 10]
        }
        i var25 = p3.a();
        var7.pa(var25);
        var7.pa(0);
        this.D2(var7, var1);
        return var7;
    }

    public static b1 a1(MainActivity p0) {
        return p0.D1;
    }

    private boolean a2(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 41]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p0.getAction();
        boolean var9 = "android.intent.action.VIEW_DOWNLOADS".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 22]
        }
        String var13 = o0.i.e();
        Bookmark var14 = Bookmark.i(this, o0.i, var13);
        this.o2(var14, 0, 0, 0, 0);
        return 1;
        return var13;
    }

    private void a3() {
        g var1 = g.a();
        var1.h(this.z1);
        g var3 = g.a();
        var3.h(this.A1);
        this.F1.removeCallbacks(this.I1);
        return;
    }

    public static void b1(MainActivity p0) {
        p0.y1();
        return;
    }

    private boolean b2(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 381]
        }
        String var4 = p0.getAction();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 4]
        }
        String var8 = p0.getAction();
        boolean var9 = "android.intent.action.VIEW".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 361]
        }
        Uri var13 = p0.getData();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 355]
        }
        Uri var17 = p0.getData();
        Uri var18 = p0.getData();
        String var19 = var18.getScheme();
        boolean var20 = "content".equals(var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 42]
        }
        Uri var24 = p0.getData();
        String var25 = var24.getHost();
        boolean var26 = "com.android.externalstorage.documents".equals(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 26]
        }
        String var30 = n.r(var17);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var35 = h1.V(var30);
        Bookmark var36 = Bookmark.g(this, var35);
        this.o2(var36, 0, 0, 0, 0);
        return 1;
        if (0 == null || 0 == 0) {
            // jump to target [offset 268]
        }
        boolean var42 = "file".equals(0);
        if (var42 == null || var42 == 0) {
            // jump to target [offset 4]
        }
        boolean var46 = "smb".equals(0);
        if (var46 != null && var46 != 0) {
            // jump to target [offset 132]
        }
        boolean var50 = "ftp".equals(0);
        if (var50 != null && var50 != 0) {
            // jump to target [offset 126]
        }
        boolean var54 = "sftp".equals(0);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 4]
        }
        boolean var58 = 0.equals(0);
        if (var58 == null || var58 == 0) {
            // jump to target [offset 250]
        }
        Uri var62 = p0.getData();
        String var63 = var62.getHost();
        boolean var64 = "com.android.mtp.documents".equals(var63);
        if (var64 == null || var64 == 0) {
            // jump to target [offset 234]
        }
        boolean var68 = t.n1();
        if (var68 == null || var68 == 0) {
            // jump to target [offset 228]
        }
        ContentResolver var72 = this.getContentResolver();
        List var73 = var72.getPersistedUriPermissions();
        Uri var74 = p0.getData();
        Uri var75 = p0.u0(var74);
        if (var73 == null || var73 == 0) {
            // jump to target [offset 38]
        }
        Iterator var79 = var73.iterator();
        boolean var80 = var79.hasNext();
        if (var80 == null || var80 == 0) {
            // jump to target [offset 26]
        }
        Object var84 = var79.next();
        Uri var85 = var84.getUri();
        if (var85 == null || var85 == 0) {
            // jump to target [offset -16]
        }
        Uri var89 = var84.getUri();
        boolean var90 = var89.equals(var75);
        if (var90 == null || var90 == 0) {
            // jump to target [offset -26]
        }
        if (1 != null && 1 != 0) {
            // jump to target [offset 25]
        }
        j var97 = j.G();
        Uri var98 = p0.getData();
        o0 var99 = var97.V0(var98);
        if (var99 == null || var99 == 0) {
            // jump to target [offset 18]
        }
        this.U(0, var99, 0, 1, 1);
        j var104 = j.G();
        var104.u();
        return 1;
        return 0;
        String var108 = var99.getHost();
        boolean var109 = var104.equals(0);
        if (var109 == null || var109 == 0) {
            // jump to target [offset 11]
        }
        i0$b var113 = i0.y0(this);
        List var114 = var113.j();
        boolean var115 = "ftp".equals(0);
        if (var115 == null || var115 == 0) {
            // jump to target [offset 11]
        }
        l$g var119 = l.E0(this);
        List var120 = var119.j();
        // ... (63 additional opcodes)
    }

    public static boolean c1(MainActivity p0, boolean p1) {
        p0.G1 = p1;
        return p1;
    }

    private void c2() {
        if (this.S0 != null && this.S0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.F1.removeCallbacks(this.I1);
        Animation var6 = AnimationUtils.loadAnimation(this, 2130772001);
        MainActivity$g0 var7 = new MainActivity$g0(this, this.S0);
        var6.setAnimationListener(var7);
        this.S0.startAnimation(var6);
        return;
    }

    private void c3() {
        this.d3();
        return;
    }

    public static void d1(MainActivity p0, String p1) {
        p0.X2(p1);
        return;
    }

    private void d3() {
        if (this.h1 == null || this.h1 == 0) {
            // jump to target [offset 22]
        }
        i var4 = this.h1.s();
        if (var4 != i.t0) {
            // jump to target [offset 14]
        }
        this.f1.i();
        this.f1.l(0);
        this.f1.l(1);
        if (this.h1 == null || this.h1 == 0) {
            // jump to target [offset 19]
        }
        i var14 = this.h1.s();
        if (var14 != i.C1) {
            // jump to target [offset 11]
        }
        this.f1.m(2131231119);
        this.f1.m(2131230781);
        this.w2();
        return;
    }

    public static void e1(MainActivity p0) {
        p0.q();
        return;
    }

    private void e2() {
        this.f1.n(this.H1);
        return;
    }

    public static l f1(MainActivity p0) {
        return p0.Z0;
    }

    public static void g1(MainActivity p0, i p1, int p2) {
        p0.C2(p1, p2);
        return;
    }

    public static ListView h1(MainActivity p0) {
        return p0.X0;
    }

    public static o0 i1(MainActivity p0) {
        o0 var1 = p0.K1();
        return var1;
    }

    public static String j1(MainActivity p0) {
        String var1 = p0.L1();
        return var1;
    }

    public static f k1(MainActivity p0) {
        return p0.Y0;
    }

    public static View l1(MainActivity p0) {
        return p0.L0;
    }

    public static Button m1(MainActivity p0) {
        return p0.c1;
    }

    private void m2() {
        this.w2();
        return;
    }

    public static void n1(MainActivity p0, String p1, String p2) {
        p0.P2(p1, p2);
        return;
    }

    private j n2(i p0) {
        Class var1 = p0.s();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var6 = p0.s();
        Object var7 = var6.newInstance();
        return var7;
        var7.printStackTrace();
        return 0;
        var7.printStackTrace();
        return 0;
    }

    public static String o1(MainActivity p0) {
        return p0.T0;
    }

    public static String p1(MainActivity p0, String p1) {
        p0.T0 = p1;
        return p1;
    }

    private void q() {
        j var1 = this.J1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 17]
        }
        j var5 = this.J1();
        i var6 = var5.D3();
        if (var6 != i.t0) {
            // jump to target [offset 5]
        }
        this.J1.j(1);
        return;
    }

    public static void q1(MainActivity p0) {
        p0.c2();
        return;
    }

    public static View r1(MainActivity p0) {
        return p0.S0;
    }

    public static View s1(MainActivity p0, View p1) {
        p0.S0 = p1;
        return p1;
    }

    private void u1() {
        if (this.r1 == null || this.r1 == 0) {
            // jump to target [offset 17]
        }
        this.F1.removeCallbacks(this.K1);
        this.r1.cancel();
        this.r1 = 0;
        return;
    }

    private void w1(Bundle p0) {
        Object var1 = p0.get("androidx.lifecycle.BundlableSavedStateRegistry.key");
        if ((var1 instanceof Bundle) != null && (var1 instanceof Bundle) != 0) {
            // jump to target [offset 3]
        }
        Object var5 = var1.get("android:support:fragments");
        if ((var5 instanceof Bundle) != null && (var5 instanceof Bundle) != 0) {
            // jump to target [offset 3]
        }
        Set var9 = var5.keySet();
        Iterator var10 = var9.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 57]
        }
        Object var15 = var10.next();
        if (var15 == null || var15 == 0) {
            // jump to target [offset -12]
        }
        boolean var19 = var15.startsWith("fragment_");
        if (var19 == null || var19 == 0) {
            // jump to target [offset -20]
        }
        Object var23 = var5.get(var15);
        if ((var23 instanceof Bundle) == null || (var23 instanceof Bundle) == 0) {
            // jump to target [offset -28]
        }
        Object var27 = var23.get("state");
        if ((var27 instanceof Parcelable) == null || (var27 instanceof Parcelable) == 0) {
            // jump to target [offset -40]
        }
        int var31 = v.x(var27);
        if (r6 < 0) {
            // jump to target [offset -55]
        }
        r.a(var27);
        return;
    }

    private void w2() {
        if (this.h1 == null || this.h1 == 0) {
            // jump to target [offset 46]
        }
        i var4 = this.h1.s();
        boolean var5 = i.i(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 36]
        }
        boolean var9 = this.f2();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 30]
        }
        boolean var13 = this.i2();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 24]
        }
        d var17 = this.O1();
        int var18 = var17.i();
        if (var18 <= 1) {
            // jump to target [offset 13]
        }
        this.f1.r(1);
        this.f1.k(1);
        return;
        this.f1.r(0);
        this.f1.k(0);
        return;
    }

    private void x1() {
        if (this.x1 == null || this.x1 == 0) {
            // jump to target [offset 5]
        }
        this.x1 = 0;
        return;
    }

    private void x2() {
        MainActivity$c0 var1 = new MainActivity$c0(this);
        this.z1 = var1;
        IntentFilter var3 = new IntentFilter();
        var3.addAction("local.intent.action.LICENSE_STATUS_CHANGED");
        var3.addAction("local.intent.action.SETTING_CHANGED");
        g var6 = g.a();
        var6.c(var3, this.z1);
        MainActivity$d0 var8 = new MainActivity$d0(this);
        this.A1 = var8;
        IntentFilter var10 = new IntentFilter();
        var10.addAction("local.intent.action.USB_IS_EJECTING");
        var10.addAction("local.intent.action.USB_IS_EJECTED");
        g var13 = g.a();
        var13.c(var10, this.A1);
        return;
    }

    private void y1() {
        long var1 = System.currentTimeMillis();
        if (r6 <= 0) {
            // jump to target [offset 32]
        }
        a var5 = a.i();
        a$b var6 = var5.m("general", "double_back_exit");
        a$b var7 = var6.c("from", "Main");
        var7.e();
        this.finish();
        this.u1();
        return;
        boolean var12 = this.g2();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 27]
        }
        Context var16 = this.a();
        boolean var17 = a.k(var16);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 17]
        }
        b0 var21 = new b0();
        FragmentManager var22 = this.getSupportFragmentManager();
        v.e0(var22, var21, "exitads", 1);
        boolean var24 = j.f(this);
        if (var24 != null && var24 != 0) {
            // jump to target [offset 5]
        }
        j.s(this);
        this.G1 = 1;
        this.q();
        boolean var31 = this.F1.postDelayed(this.K1, var22, "exitads");
        Toast var32 = Toast.makeText(this, 2131951683, 1);
        this.r1 = var32;
        var32.show();
        long var35 = System.currentTimeMillis();
        this.q1 = var35;
        return;
    }

    private void z1(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        this.e1.setDescendantFocusability(131072);
        return;
        this.e1.setDescendantFocusability(393216);
        return;
    }

    private void z2(String p0) {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 31]
        }
        if ((var2 instanceof j) == null || (var2 instanceof j) == 0) {
            // jump to target [offset 8]
        }
        var2.y4();
        FragmentManager var10 = this.getSupportFragmentManager();
        Class var11 = var10.getClass();
        a var12 = new a(var10);
        a var13 = var12.f(var2);
        int var14 = var12.i(1);
        return;
    }

    public void A2() {
        if (this.D1 != null && this.D1 != 0) {
            // jump to target [offset 3]
        }
        return;
        FragmentManager var5 = this.getSupportFragmentManager();
        Class var6 = var5.getClass();
        a var7 = new a(var5);
        a var8 = var7.f(this.D1);
        int var9 = var7.i(1);
        this.D1 = 0;
        this.K0.setVisibility(0);
        return;
    }

    public void B2(MainActivity$k0 p0) {
        boolean var1 = this.j1.remove(p0);
        return;
    }

    public void C0(i p0, int p1, String p2, boolean p3) {
        if (this.p1 == null || this.p1 == 0) {
            // jump to target [offset 38]
        }
        i var4 = this.p1.s();
        if (var4 != p0) {
            // jump to target [offset 32]
        }
        int var8 = this.p1.t();
        if (var8 != p1) {
            // jump to target [offset 24]
        }
        String var12 = this.p1.w();
        boolean var13 = var12.equals(p2);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 12]
        }
        this.o1.run();
        this.o1 = 0;
        this.p1 = 0;
        return;
    }

    public CoordinatorLayout D1() {
        return this.Q0;
    }

    public View E1() {
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 10]
        }
        View var4 = this.Q0.getChildAt(0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        return var4;
        return 0;
    }

    public void E2() {
        int var1 = this.j1.size();
        if (0 >= var1) {
            // jump to target [offset 14]
        }
        Object var5 = this.j1.get(0);
        var5.I();
        return;
    }

    public void F0(i p0, int p1, String p2, boolean p3) {
        if (p3 == null || p3 == 0) {
            // jump to target [offset 34]
        }
        int var4 = this.Z0.c(p0, p1);
        if (var4 < 0) {
            // jump to target [offset 26]
        }
        this.Z0.k(p0, p1, p2);
        d var9 = this.O1();
        Bookmark var10 = this.Z0.d(var4);
        var9.c(var10);
        this.W0();
        this.w2();
        if (this.n1 == null || this.n1 == 0) {
            // jump to target [offset 38]
        }
        i var17 = this.n1.s();
        if (var17 != p0) {
            // jump to target [offset 32]
        }
        int var21 = this.n1.t();
        if (var21 != p1) {
            // jump to target [offset 24]
        }
        String var25 = this.n1.w();
        boolean var26 = var25.equals(p2);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 12]
        }
        this.m1.run();
        this.m1 = 0;
        this.n1 = 0;
        return;
    }

    public long F1() {
        if (r4 != null && r4 != 0) {
            // jump to target [offset 8]
        }
        long var4 = a.a();
        this.u1 = var4;
        return var4;
    }

    public void F2(b$b p0) {
        this.s1 = p0;
        if (p0 != b$b.X) {
            // jump to target [offset 98]
        }
        boolean var5 = a.h(this);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 17]
        }
        boolean var9 = a.b();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 11]
        }
        boolean var13 = u.u(this);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 5]
        }
        a.a(this);
        boolean var18 = a.k(this);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 71]
        }
        boolean var22 = this.g2();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 65]
        }
        boolean var26 = u.u(this);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 59]
        }
        boolean var30 = a.e();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 11]
        }
        MainActivity$w var34 = new MainActivity$w(this);
        b.g(this, var34);
        return;
        c var37 = c.n();
        int var38 = var37.l();
        e var39 = this.u();
        boolean var40 = g0.l(var39);
        if (var40 == null || var40 == 0) {
            // jump to target [offset 13]
        }
        boolean var44 = b0.q3(var38);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 7]
        }
        int var48 = b0.p3(this);
        MainActivity$x var49 = new MainActivity$x(this);
        View var50 = b.h(this, 300, var49);
        this.v1 = var50;
        return;
        throw var50;
    }

    public void G0() {
        this.c3();
        return;
    }

    public b$b G1() {
        return this.s1;
        throw this.s1;
    }

    public b H1() {
        return this.O1;
    }

    public i$c I1() {
        return this.M1;
    }

    public void I2(long p0) {
        this.t1 = p0;
        return;
    }

    public j J1() {
        if (this.h1 != null && this.h1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        String var5 = this.C1(0);
        FragmentManager var6 = this.getSupportFragmentManager();
        Fragment var7 = var6.C(var5);
        return var7;
    }

    public void J2(Bookmark p0, Runnable p1) {
        this.p1 = p0;
        this.o1 = p1;
        return;
    }

    public void K2(Bookmark p0, Runnable p1) {
        this.n1 = p0;
        this.m1 = p1;
        return;
    }

    public void L2(String p0, String p1) {
        a var1 = this.getSupportActionBar();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 21]
        }
        if (this.f1 == null || this.f1 == 0) {
            // jump to target [offset 17]
        }
        this.f1.q(p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        this.f1.o(p1);
        return;
        this.f1.o(0);
        return;
    }

    public View M1() {
        return this.v1;
    }

    public void M2() {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        j var6 = j.g3();
        FragmentManager var7 = this.getSupportFragmentManager();
        var6.f3(var7, "add_sublocation");
        return;
    }

    public long N1() {
        return this.t1;
    }

    public void N2() {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        h var6 = new h();
        FragmentManager var7 = this.getSupportFragmentManager();
        var6.f3(var7, "add_sublocation");
        return;
    }

    public d O1() {
        if (this.a1 != null && this.a1 != 0) {
            // jump to target [offset 12]
        }
        d var4 = new d(this);
        this.a1 = var4;
        var4.o();
        return this.a1;
    }

    public void O2() {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        j var6 = j.h3();
        FragmentManager var7 = this.getSupportFragmentManager();
        var6.f3(var7, "add_sublocation");
        return;
    }

    public k P1() {
        return this.L1;
    }

    public l Q1(String p0) {
        MainActivity$m var1 = new MainActivity$m(this, p0);
        return var1;
    }

    public void R2(boolean p0) {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("permission_screen");
        FragmentManager var3 = this.getSupportFragmentManager();
        Class var4 = var3.getClass();
        a var5 = new a(var3);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        a var9 = var5.f(var2);
        b1 var10 = b1.Y2(p0);
        this.D1 = var10;
        var5.e(2131362811, var10, "permission_screen", 1);
        int var13 = var5.i(1);
        this.K0.setVisibility(4);
        return;
    }

    public void S2(String p0) {
        Bookmark var1 = Bookmark.m(this, i.y1, 0);
        this.o2(var1, p0, 0, 0, 0);
        return;
    }

    public void T2(o0 p0, String p1) {
        Bookmark var1 = Bookmark.m(this, i.y1, 0);
        this.p2(p0, 1, var1, p1);
        return;
    }

    public void U2() {
        if (this.y1 != null && this.y1 != 0) {
            // jump to target [offset 8]
        }
        b.g("rewarded ads null?");
        return;
        FragmentManager var6 = this.getSupportFragmentManager();
        Fragment var7 = var6.C("rewarded ads null?");
        if (var7 == null || var7 == 0) {
            // jump to target [offset 15]
        }
        a var11 = new a(var6);
        a var12 = var11.f(var7);
        int var13 = var11.i(1);
        if (this.y1 != MainActivity$l0.X) {
            // jump to target [offset 15]
        }
        this.y1 = MainActivity$l0.Y;
        i0 var18 = new i0();
        boolean var19 = this.F(var18, "rewarded ads null?", 1);
        if (var18 != MainActivity$l0.o0) {
            // jump to target [offset 6]
        }
        this.t2();
        if (var18 != MainActivity$l0.p0) {
            // jump to target [offset 13]
        }
        Toast var27 = Toast.makeText(this, 2131951955, 1);
        var27.show();
        if (var18 != MainActivity$l0.Z) {
            // jump to target [offset 11]
        }
        if (this.x1 == null || this.x1 == 0) {
            // jump to target [offset 7]
        }
        b.m(this, this.x1, this.P1);
        return;
    }

    public void V0() {
        this.c3();
        this.invalidateOptionsMenu();
        this.A1(1);
        return;
    }

    public void V2(boolean p0, String p1) {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        a var6 = a.i();
        a$b var7 = var6.m("ads", "rewarded_ads_open");
        a$b var8 = var7.c("from", p1);
        var8.e();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        p var13 = p.n3(2131952574, 2131952573, 2131952575, 17039360);
        FragmentManager var14 = this.getSupportFragmentManager();
        var13.f3(var14, "rewardads");
        MainActivity$y var16 = new MainActivity$y(this, p1);
        var13.s3(var16);
        return;
    }

    public void W2(o0 p0, boolean p1, String p2) {
        o0 var1 = a.D(p0);
        Bookmark var2 = Bookmark.n(this, var1);
        MainActivity$a var3 = new MainActivity$a(this, p1);
        this.o2(var2, p2, 0, var3, 0);
        return;
    }

    public void Y2() {
        if (this.V0 != null && this.V0 != 0) {
            // jump to target [offset 98]
        }
        MainActivity$t var4 = new MainActivity$t(this);
        View var5 = this.findViewById(2131363068);
        this.V0 = var5;
        View var7 = this.findViewById(2131363073);
        this.W0 = var7;
        var7.setNavigationIcon(2131231119);
        this.W0.setNavigationOnClickListener(var4);
        this.W0.setNavigationContentDescription(2131951770);
        this.V0.setOnClickListener(var4);
        View var13 = this.findViewById(2131363069);
        this.X0 = var13;
        MainActivity$u var15 = new MainActivity$u(this);
        var13.setOnKeyListener(var15);
        d var17 = this.O1();
        f var18 = new f(this, var17);
        this.Y0 = var18;
        this.X0.setAdapter(var18);
        MainActivity$v var21 = new MainActivity$v(this);
        this.X0.setOnItemClickListener(var21);
        this.V0.setVisibility(0);
        View var24 = this.W0.findViewById(2131363071);
        View var25 = this.W0.findViewById(2131363070);
        String var26 = this.f1.h();
        var24.setText(var26);
        String var28 = this.f1.g();
        boolean var29 = TextUtils.isEmpty(var28);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 9]
        }
        var25.setText(var28);
        var25.setVisibility(0);
        var25.setVisibility(8);
        Animation var36 = AnimationUtils.loadAnimation(this, 2130772024);
        this.X0.startAnimation(var36);
        o0 var38 = this.K1();
        String var39 = this.L1();
        this.Y0.e(var38, var39);
        this.A1(0);
        this.z1(0);
        boolean var43 = this.V0.requestFocus();
        return;
    }

    public void b(String p0) {
        j var1 = this.J1();
        if ((var1 instanceof l0) == null || (var1 instanceof l0) == 0) {
            // jump to target [offset 17]
        }
        String var5 = var1.G3();
        boolean var6 = var5.equals(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        var1.T9();
        return;
    }

    public void b3(i p0, int p1) {
        this.Z0.l(p0, p1);
        return;
    }

    public void d2() {
        if (this.V0 != null && this.V0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.V0.setVisibility(8);
        this.A1(1);
        this.z1(1);
        boolean var8 = this.e1.requestFocus();
        this.w2();
        return;
    }

    public void f0(i p0, int p1, String p2) {
        String var1 = this.B1(p0, p1);
        if (this.h1 == null || this.h1 == 0) {
            // jump to target [offset 17]
        }
        String var5 = this.C1(this.h1);
        boolean var6 = var5.equals(var1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        this.y2(1, p2);
        return;
        this.z2(var1);
        this.Z0.h(1, p1);
        return;
    }

    public boolean f2() {
        j var1 = this.J1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        j var5 = this.J1();
        boolean var6 = var5.Q3();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean g2() {
        if (this.v1 == null || this.v1 == 0) {
            // jump to target [offset 8]
        }
        if (this.w1 == null || this.w1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean h2() {
        return this.E1;
    }

    public j i0() {
        return this.g1;
    }

    public boolean i2() {
        if (this.a1 == null || this.a1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean isContentClipToPadding(boolean p0) {
        boolean var1 = a.i();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 31]
        }
        boolean var5 = this.s0();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 25]
        }
        if (this.U0 == null || this.U0 == 0) {
            // jump to target [offset 8]
        }
        boolean var12 = this.U0.n();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 15]
        }
        if (this.S0 == null || this.S0 == 0) {
            // jump to target [offset 9]
        }
        int var19 = this.S0.getVisibility();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public boolean j2() {
        if (this.D1 != null && this.D1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var5 = 0.Z0();
        return var5;
    }

    public i k0() {
        return this.f1;
    }

    public boolean k2() {
        if (this.y1 != MainActivity$l0.Z) {
            // jump to target [offset 8]
        }
        if (this.x1 == null || this.x1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean l2() {
        if (this.V0 != null && this.V0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = this.V0.getVisibility();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public y n0() {
        if (this.U0 != null && this.U0 != 0) {
            // jump to target [offset 36]
        }
        View var4 = this.findViewById(2131362708);
        View var5 = this.findViewById(2131362709);
        y var6 = new y(this, var4, var5);
        this.U0 = var6;
        var6.F();
        MainActivity$r var9 = new MainActivity$r(this);
        this.U0.x(var9);
        return this.U0;
    }

    public void o(i p0, String p1) {
        if (p0 != i.b1) {
            // jump to target [offset 16]
        }
        Context var4 = this.getApplicationContext();
        x$c var5 = x.k1(var4);
        var5.p(this, p1, this.N1);
        return;
        if (var5 != i.c1) {
            // jump to target [offset 16]
        }
        Context var11 = this.getApplicationContext();
        b0$a var12 = b0.Z0(var11);
        var12.p(this, p1, this.N1);
        return;
        b.f();
        return;
    }

    public void o2(Bookmark p0, String p1, f p2, MainActivity$i0 p3, MainActivity$h0 p4) {
        if (this.l1 == null || this.l1 == 0) {
            // jump to target [offset 38]
        }
        b var4 = c.h();
        b var5 = var4.d("OPEN_BOOKMARK_AFTER_DESTORY");
        b var6 = var5.j();
        StringBuilder var7 = new StringBuilder("from:");
        StringBuilder var8 = var7.append(p1);
        String var9 = var7.toString();
        b var10 = var6.g(var9);
        var10.h();
        return;
        i var13 = var10.s();
        int var14 = var10.t();
        if (var13 != i.g1) {
            // jump to target [offset 6]
        }
        this.N2();
        return;
        if (var13 != i.h1) {
            // jump to target [offset 13]
        }
        Intent var23 = new Intent(this, PaymentActivity.class);
        this.startActivity(var23);
        return;
        if (var13 != i.f1) {
            // jump to target [offset 19]
        }
        o0 var29 = var23.u();
        String var30 = var23.w();
        String var31 = e0.Z(var29, var30);
        this.q2(var31, 0);
        return;
        if (var13 != i.i1) {
            // jump to target [offset 15]
        }
        Intent var37 = new Intent(this, DevSettingsActivity.class);
        this.startActivityForResult(var37, 10004);
        return;
        Bundle var40 = new Bundle();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 17]
        }
        boolean var44 = var7.c();
        if (var44 == null || var44 == 0) {
            // jump to target [offset 11]
        }
        i var48 = var7.a();
        var40.putSerializable("parent_location", var48);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        if (var7.Y == null || var7.Y == 0) {
            // jump to target [offset 5]
        }
        var40.putAll(var7.Y);
        j var57 = this.Z2(var13, var14, var40, var7);
        if (10004 == null || 10004 == 0) {
            // jump to target [offset 56]
        }
        StringBuilder var61 = new StringBuilder("Open location : ");
        String var62 = var13.A();
        StringBuilder var63 = var61.append(var62);
        String var64 = var61.toString();
        MainActivity.Q1.fine(var64);
        a var66 = a.i();
        a$b var67 = var66.n("navigation", "open_location");
        String var68 = var13.A();
        a$b var69 = var67.c("loc", var68);
        a$b var70 = var69.c("from", 10004);
        var70.e();
        if (var57 == null || var57 == 0) {
            // jump to target [offset 150]
        }
        if ("from:" == null || "from:" == 0) {
            // jump to target [offset 5]
        }
        "from:".b(var57);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 10]
        }
        MainActivity$o var82 = new MainActivity$o(this, p4, var57);
        this.K2(var37, var82);
        String var84 = var37.w();
        if (var84 != null && var84 != 0) {
            // jump to target [offset 76]
        }
        o0 var88 = var37.u();
        String var89 = var88.e();
        if (var89 == null || var89 == 0) {
            // jump to target [offset 66]
        }
        i var93 = var37.s();
        if (var93 == i.d1) {
            // jump to target [offset 47]
        }
        b var97 = i.g("!!INVLIAD OPEN PATH!!");
        StringBuilder var98 = new StringBuilder();
        i var99 = var37.s();
        String var100 = var99.A();
        StringBuilder var101 = var98.append(var100);
        StringBuilder var102 = var98.append(",");
        int var103 = var37.z();
        StringBuilder var104 = var98.append(var103);
        String var105 = var98.toString();
        b var106 = var97.g(var105);
        var106.h();
        o0 var108 = var37.u();
        String var109 = var108.e();
        var37.G(var109);
        boolean var111 = var37.A();
        if (var111 != null && var111 != 0) {
            // jump to target [offset 33]
        }
        Bookmark var115 = Bookmark.f(var37);
        String var116 = var37.w();
        String var117 = h1.s(var116);
        var115.G(var117);
        MainActivity$p var119 = new MainActivity$p(this, var57, var37);
        this.J2(var115, var119);
        // ... (12 additional opcodes)
    }

    public void onActivityResult(int p0, int p1, Intent p2) {
        super.onActivityResult(p0, p1, p2);
        if (p0 == 1) {
            // jump to target [offset 37]
        }
        if (p0 == 10004) {
            // jump to target [offset 19]
        }
        if (p0 == 10006) {
            // jump to target [offset 3]
        }
        Context var11 = this.getApplicationContext();
        c0$d var12 = c0.A0(var11);
        var12.y(p1, p2);
        return;
        int var15 = l.k();
        if (this.k1 == var15) {
            // jump to target [offset 40]
        }
        this.k1 = var15;
        this.c3();
        return;
        if (this.k1 != -1) {
            // jump to target [offset 31]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 29]
        }
        Bundle var28 = p2.getExtras();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 23]
        }
        String var32 = p2.getStringExtra("authAccount");
        if (var32 == null || var32 == 0) {
            // jump to target [offset 15]
        }
        Context var36 = this.getApplicationContext();
        m$c var37 = m.I0(var36);
        var37.p(var32, this.N1);
        return;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 8]
        }
        this.N0.setPadding(0, 0, 0, p0.d);
        return;
        this.N0.setPadding(0, 0, 0, 0);
        return;
    }

    public void onAttachFragment(Fragment p0) {
        super.onAttachFragment(p0);
        return;
    }

    public void onConfigurationChanged(Configuration p0) {
        super.onConfigurationChanged(p0);
        u.c(this);
        this.M();
        return;
    }

    public void onCreate(Bundle p0) {
        super.onCreate(p0);
        this.setContentView(2131558432);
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
        FragmentManager var13 = this.getSupportFragmentManager();
        List var14 = var13.c.f();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 59]
        }
        FragmentManager var18 = this.getSupportFragmentManager();
        Class var19 = var18.getClass();
        a var20 = new a(var18);
        FragmentManager var21 = this.getSupportFragmentManager();
        List var22 = var21.c.f();
        Iterator var23 = var22.iterator();
        boolean var24 = var23.hasNext();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 24]
        }
        Object var28 = var23.next();
        if ((var28 instanceof j) == null || (var28 instanceof j) == 0) {
            // jump to target [offset 6]
        }
        a var32 = var20.k(var28);
        if ((var28 instanceof b1) == null || (var28 instanceof b1) == 0) {
            // jump to target [offset -22]
        }
        a var36 = var20.f(var28);
        int var37 = var20.i(1);
        View var38 = this.findViewById(2131362176);
        this.K0 = var38;
        ViewTreeObserver var40 = var38.getViewTreeObserver();
        MainActivity$b var41 = new MainActivity$b(this);
        var40.addOnPreDrawListener(var41);
        this.K0.setDrawerLockMode(1);
        View var44 = this.findViewById(2131361866);
        this.Q0 = var44;
        View var46 = this.findViewById(2131361864);
        this.R0 = var46;
        View var48 = this.findViewById(2131363059);
        this.d1 = var48;
        View var50 = this.findViewById(2131362349);
        this.e1 = var50;
        View var52 = this.findViewById(2131362998);
        this.L0 = var52;
        View var54 = this.findViewById(2131362997);
        this.M0 = var54;
        View var56 = this.findViewById(2131362996);
        this.N0 = var56;
        this.M0.Y0.clear();
        MainActivity$l var59 = new MainActivity$l(this);
        this.M0.a(var59);
        i var61 = new i(this, this.d1);
        this.f1 = var61;
        MainActivity$b0 var63 = new MainActivity$b0(this);
        var61.s(var63);
        this.q0();
        int var66 = l.k();
        this.k1 = var66;
        l var68 = new l(this);
        this.Z0 = var68;
        this.e2();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 35]
        }
        Bookmark var74 = Bookmark.l(this, i.t0);
        this.o2(var74, "on_create", 0, 0, 0);
        FragmentManager var76 = this.getSupportFragmentManager();
        boolean var77 = var76.y(1);
        var76.D();
        Intent var79 = this.getIntent();
        this.V1(var79);
        this.c3();
        OnBackPressedDispatcher var82 = this.getOnBackPressedDispatcher();
        var82.a(this, this.J1);
        MainActivity$j0 var84 = new MainActivity$j0(this);
        o var85 = var84.h(new Long[0]);
        this.x2();
        return;
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        return 1;
    }

    public boolean onCreatePanelMenu(int p0, Menu p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 12]
        }
        Menu var4 = this.f1.f();
        if (p1 == var4) {
            // jump to target [offset 4]
        }
        return 0;
        boolean var9 = super.onCreatePanelMenu(0, p1);
        return var9;
    }

    public void onDestroy() {
        this.l1 = 1;
        super.onDestroy();
        this.v1();
        this.a3();
        this.x1();
        this.u1();
        View var7 = this.E1();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 10]
        }
        b.a(var7, this);
        this.Q0.removeAllViews();
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        j var1 = this.J1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        j var5 = this.J1();
        boolean var6 = var5.f4(p0, p1);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        boolean var11 = super.onKeyDown(1, p1);
        return var11;
    }

    public boolean onKeyLongPress(int p0, KeyEvent p1) {
        if (p0 != 4) {
            // jump to target [offset 15]
        }
        j var4 = this.J1();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 9]
        }
        this.x0("long_back");
        return 1;
        boolean var10 = super.onKeyLongPress(1, p1);
        return var10;
    }

    public void onNewIntent(Intent p0) {
        super.onNewIntent(p0);
        u.c(this);
        this.V1(p0);
        return;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        boolean var2 = super.onOptionsItemSelected(p0);
        return var2;
        a var4 = a.i();
        a$b var5 = var4.m("menu_desktop", "general_settings");
        var5.e();
        Intent var7 = new Intent(this, SettingsActivity.class);
        this.startActivity(var7);
        return 1;
        a var10 = a.i();
        a$b var11 = var10.m("menu_folder", "refresh");
        i var12 = this.h1.s();
        String var13 = var12.A();
        a$b var14 = var11.c("loc", var13);
        var14.e();
        j var16 = this.J1();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        var16.k4(1);
        return 1;
    }

    public void onPause() {
        super.onPause();
        if (this.v1 == null || this.v1 == 0) {
            // jump to target [offset 5]
        }
        b.c(this.v1, this);
        View var6 = this.E1();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        b.c(var6, this);
        return;
    }

    public void onPostCreate(Bundle p0) {
        super.onPostCreate(p0);
        return;
    }

    public boolean onPrepareOptionsMenu(Menu p0) {
        boolean var1 = super.onPrepareOptionsMenu(p0);
        return var1;
    }

    public void onRestoreInstanceState(Bundle p0) {
        super.onRestoreInstanceState(p0);
        Serializable var2 = p0.getSerializable("CURRENT_BOOKMARK");
        this.h1 = var2;
        Parcelable var4 = p0.getParcelable("CURRENT_EXTRAINFO");
        this.i1 = var4;
        Serializable var6 = p0.getSerializable("OPEN_BOOKMARK");
        Serializable var7 = p0.getSerializable("OPEN_EXTRAINFOS");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        this.Z0.i(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 7]
        }
        this.Z0.j(var7);
        if (this.h1 == null || this.h1 == 0) {
            // jump to target [offset 12]
        }
        this.o2(this.h1, "on_restore_instance", this.i1, 0, 0);
        return;
    }

    public void onResume() {
        super.onResume();
        Context var2 = this.getApplicationContext();
        g$a var3 = g.A0(var2);
        var3.t(this);
        this.v2();
        HttpServerService.x(this);
        if (this.v1 == null || this.v1 == 0) {
            // jump to target [offset 5]
        }
        b.l(this.v1, this);
        View var11 = this.E1();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        b.l(var11, this);
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        super.onSaveInstanceState(p0);
        p0.putSerializable("CURRENT_BOOKMARK", this.h1);
        p0.putParcelable("CURRENT_EXTRAINFO", this.i1);
        ArrayList var4 = this.Z0.e();
        p0.putSerializable("OPEN_BOOKMARK", var4);
        ArrayList var6 = this.Z0.g();
        p0.putSerializable("OPEN_EXTRAINFOS", var6);
        b var8 = c.h();
        b var9 = var8.d("MainActivity onSaveInstanceState Error");
        b var10 = var9.l("OPEN_EXTRAINFOS");
        var10.h();
        this.w1(p0);
        return;
    }

    public void onStart() {
        super.onStart();
        return;
    }

    public void onStop() {
        super.onStop();
        d var2 = this.O1();
        var2.u();
        return;
    }

    public void p2(o0 p0, boolean p1, Bookmark p2, String p3) {
        i var1 = p0.d();
        if (var1 != i.q1) {
            // jump to target [offset 20]
        }
        f var5 = new f(p0, p1);
        MainActivity$n var6 = new MainActivity$n(this);
        this.o2(p2, p3, var5, var6, 0);
        return;
        f var9 = new f(p0, p1);
        this.o2(p2, p3, var9, 0, 0);
        return;
    }

    public void q2(String p0, Runnable p1) {
        Uri var1 = Uri.parse(p0);
        boolean var2 = k.i(var1, i.f1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 244]
        }
        k var6 = k.a(var1);
        o0 var7 = var6.e();
        k var8 = z.e(var7);
        boolean var9 = var8.a();
        if (var9 != null && var9 != 0) {
            // jump to target [offset 12]
        }
        o0 var13 = var6.e();
        Uri var14 = b.V0(var13);
        i var15 = var8.u();
        Uri var16 = var15.U0();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 4]
        }
        Intent var20 = new Intent("android.intent.action.VIEW");
        ComponentName var21 = new ComponentName(this, ArchiveActivity.class);
        Intent var22 = var20.setComponent(var21);
        Intent var23 = var20.putExtra("data_uri", var16);
        Intent var24 = var20.putExtra("open_uri", var1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        var8.n0();
        Intent var29 = var20.putExtra("open_uri_release", 1);
        this.startActivity(var20);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 58]
        }
        int var34 = var15.T0();
        if (var34 != 1) {
            // jump to target [offset 52]
        }
        t var38 = var15.b1();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 46]
        }
        StringBuilder var42 = new StringBuilder("Open local file archive viewer : ");
        StringBuilder var43 = var42.append(var16);
        String var44 = var42.toString();
        MainActivity.Q1.fine(var44);
        t var46 = var15.b1();
        String var47 = var46.K();
        boolean var48 = a.q(this, var47);
        if (var48 != null && var48 != 0) {
            // jump to target [offset 11]
        }
        String var52 = var46.J();
        Uri var53 = Uri.parse(var52);
        boolean var54 = w.P(var48);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 33]
        }
        String var58 = var48.getPath();
        String var59 = h1.s(var58);
        boolean var60 = a.q(this, var59);
        if (var60 != null && var60 != 0) {
            // jump to target [offset -20]
        }
        k var64 = z.g(var59);
        o0 var65 = var64.T();
        String var66 = e0.Z(var65, var59);
        Uri var67 = Uri.parse(var66);
        boolean var68 = MyFileProvider.B(var65);
        if (var68 != null && var68 != 0) {
            // jump to target [offset 8]
        }
        boolean var72 = MyFileProvider.A(var65);
        if (var72 == null || var72 == 0) {
            // jump to target [offset -49]
        }
        StringBuilder var76 = new StringBuilder("Open document file archive viewer : ");
        StringBuilder var77 = var76.append(var65);
        String var78 = var76.toString();
        MainActivity.Q1.fine(var78);
        k var80 = MyFileProvider.e(var65);
        if (var80 != null && var80 != 0) {
            // jump to target [offset 3]
        }
        o0 var84 = var80.e();
        String var85 = var80.f();
        String var86 = h1.s(var85);
        String var87 = e0.Z(var84, var86);
        Uri var88 = Uri.parse(var87);
        if (var88 != null && var88 != 0) {
            // jump to target [offset 3]
        }
        return;
        Bookmark var93 = Bookmark.c(this, var88);
        if (var93 == null || var93 == 0) {
            // jump to target [offset 19]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        MainActivity$q var100 = new MainActivity$q(this, p1);
        this.o2(var93, "location_uri", 0, 0, var100);
        return;
        StringBuilder var103 = new StringBuilder("Illegal location uri : ");
        String var104 = var88.toString();
        StringBuilder var105 = var103.append(var104);
        String var106 = var103.toString();
        IllegalArgumentException var107 = new IllegalArgumentException(var106);
        throw var107;
    }

    public void r(o0 p0) {
        i var1 = p0.d();
        if (var1 != i.x0) {
            // jump to target [offset 38]
        }
        j var5 = j.G();
        boolean var6 = var5.t0();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 28]
        }
        j var10 = j.G();
        boolean var11 = var10.v0();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 6]
        }
        this.Q(p0);
        return;
        Toast var17 = Toast.makeText(this, 2131952673, 1);
        var17.show();
        return;
        Context var20 = this.getApplicationContext();
        Bookmark var21 = Bookmark.n(var20, var17);
        MainActivity$s var22 = new MainActivity$s(this);
        this.o2(var21, "home", 0, var22, 0);
        return;
    }

    public void r2(o0 p0, Bundle p1) {
        int var1 = p0.hashCode();
        Bookmark var2 = Bookmark.m(this, i.C1, var1);
        f var3 = new f(p0, 0, p1);
        this.o2(var2, "search", var3, 0, 0);
        return;
    }

    public void s2(s p0, o0 p1, String p2) {
        Bookmark var1 = Bookmark.o(p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        this.p2(p1, 0, var1, p2);
        return;
        this.o2(var1, p2, 0, 0, 0);
        return;
    }

    public void t1(MainActivity$k0 p0) {
        boolean var1 = this.j1.add(p0);
        return;
    }

    public void t2() {
        a.f(this);
        Intent var2 = new Intent("local.intent.action.LICENSE_STATUS_CHANGED");
        g var3 = g.a();
        var3.e(var2);
        this.y1 = MainActivity$l0.q;
        this.x1();
        return;
    }

    public void u2(i p0, int p1) {
        this.v2();
        this.b3(p0, p1);
        this.H2(this.h1);
        return;
    }

    public void v1() {
        if (this.v1 == null || this.v1 == 0) {
            // jump to target [offset 8]
        }
        b.a(this.v1, this);
        this.v1 = 0;
        return;
    }

    public void v2() {
        this.E2();
        return;
    }

    public void w0() {
        this.m2();
        i var2 = this.k0();
        var2.b();
        this.A1(0);
        return;
    }

    public void x0(String p0) {
        Class var1 = this.K0.getClass();
        boolean var2 = DrawerLayout.i(this.L0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        this.K0.b(this.L0);
        Bookmark var7 = Bookmark.l(this, i.t0);
        var7.G("/moveToHome");
        this.o2(var7, p0, 0, 0, 0);
        return;
    }

    public void y0(Bookmark p0) {
        if (this.B1 == null || this.B1 == 0) {
            // jump to target [offset 15]
        }
        boolean var4 = this.B1.booleanValue();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 9]
        }
        a var8 = a.b(this);
        var8.a(p0);
        boolean var10 = p0.A();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 9]
        }
        d var14 = this.O1();
        var14.a(p0);
        return;
    }

    public void y2(boolean p0, String p1) {
        Class var1 = this.K0.getClass();
        boolean var2 = DrawerLayout.i(this.L0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 9]
        }
        this.K0.b(this.L0);
        if (this.h1 == null || this.h1 == 0) {
            // jump to target [offset 22]
        }
        String var10 = this.C1(this.h1);
        this.z2(var10);
        i var12 = this.h1.s();
        int var13 = this.h1.t();
        this.Z0.h(var12, var13);
        Bookmark var15 = Bookmark.l(this, i.t0);
        this.o2(var15, p1, 0, 0, 0);
        if (this.h1 == null || this.h1 == 0) {
            // jump to target [offset 7]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.Q2(this.h1, this.i1);
        return;
    }
}
