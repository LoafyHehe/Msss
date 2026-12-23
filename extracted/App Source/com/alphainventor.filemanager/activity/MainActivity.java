// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
import ax.c7.k;
import ax.i.m;
import ax.q6.d;
import ax.t7.y;
import ax.u6.s;
import ax.x6.o0;
import ax.y6.b1;
import ax.y6.j;
import com.alphainventor.filemanager.bookmark.Bookmark;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Logger;

public class MainActivity extends ax.m6.c implements ax.c7.e, i1$o, a1$c {

    private static final Logger Q1;
    private BroadcastReceiver A1;
    private Boolean B1;
    private CountDownLatch C1;
    private b1 D1;
    private boolean E1;
    private Handler F1;
    private boolean G1;
    private ax.c7.c H1;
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
    ax.c7.b O1;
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
    private ax.q6.f Y0;
    private ax.u6.l Z0;
    private d a1;
    private View b1;
    private Button c1;
    private ViewGroup d1;
    private ViewGroup e1;
    private ax.t7.i f1;
    private j g1;
    private Bookmark h1;
    private ax.u6.f i1;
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
        Object var1 = new Object();
        this.J0 = var1;
        ArrayList var2 = new ArrayList();
        this.j1 = var2;
        this.l1 = false;
        this.s1 = b$b.q;
        CountDownLatch var3 = new CountDownLatch(1);
        this.C1 = var3;
        Handler var4 = new Handler();
        this.F1 = var4;
        MainActivity$e0 var5 = new MainActivity$e0(this, 100L, r3);
        this.H1 = var5;
        MainActivity$f0 var6 = new MainActivity$f0(this);
        this.I1 = var6;
        MainActivity$e var7 = new MainActivity$e(this, true);
        this.J1 = var7;
        MainActivity$f var8 = new MainActivity$f(this);
        this.K1 = var8;
        MainActivity$g var9 = new MainActivity$g(this);
        this.L1 = var9;
        MainActivity$h var10 = new MainActivity$h(this);
        this.M1 = var10;
        MainActivity$i var11 = new MainActivity$i(this);
        this.N1 = var11;
        MainActivity$j var12 = new MainActivity$j(this);
        this.O1 = var12;
        MainActivity$z var13 = new MainActivity$z(this);
        this.P1 = var13;
        return;
    }

    private void A1(boolean p0) {
        if (p0) {
            this.d1.setDescendantFocusability(131072);
            return;
        }
        this.d1.setDescendantFocusability(393216);
        return;
    }

    private String B1(ax.l6.i p0, int p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = p0.A();
        var1.append(var2);
        var1.append(p1);
        String var3 = var1.toString();
        return var3;
    }

    private String C1(Bookmark p0) {
        ax.l6.i var1 = p0.s();
        int var2 = p0.t();
        String var3 = this.B1(var1, var2);
        return var3;
    }

    private void C2(ax.l6.i p0, int p1) {
        String var1 = this.B1(p0, p1);
        this.z2(var1);
        MainActivity$k var2 = new MainActivity$k(this, p0, p1);
        this.runOnUiThread(var2);
        return;
    }

    private void D2(j p0, String p1) {
        if (this.l1) {
        } else {
            j var1 = this.i0();
            if (var1 != p0) {
                FragmentManager var2 = this.getSupportFragmentManager();
                Class var3 = var2.getClass();
                a var4 = new a(var2);
                if (var1 != null) {
                    boolean var5 = var1.U3();
                    if (!var5) {
                        a var6 = var4.k(var1);
                    }
                }
                boolean var7 = p0.Z0();
                if (var7) {
                    a var8 = var4.l(p0);
                } else {
                    var4.e(2131362349, p0, p1, 1);
                }
                int var9 = var4.i(true);
            }
        }
        return;
    }

    private void G2(Bookmark p0, ax.u6.f p1, j p2) {
        Bookmark var1 = Bookmark.f(p0);
        String var2 = p2.G3();
        var1.G(var2);
        int var3 = this.Z0.a(var1, p1);
        this.h1 = var1;
        this.i1 = p1;
        this.g1 = p2;
        this.H2(var1);
        this.q();
        return;
    }

    private void H2(Bookmark p0) {
        a var1 = this.getSupportActionBar();
        if (var1 != null) {
            if (this.f1 != null) {
                o0 var2 = p0.u();
                String var3 = ax.l6.i.z(this, var2);
                o0 var4 = p0.u();
                String var5 = ax.l6.i.y(this, var4);
                ax.l6.i var6 = p0.s();
                if (var6 == ax.l6.i.t0) {
                    this.f1.p(2131951672);
                } else {
                    ax.l6.i var7 = p0.s();
                    if (var7 == ax.l6.i.q1) {
                        int var8 = p0.t();
                        boolean var9 = a.G0(var8);
                        if (var9) {
                            this.f1.q(var3);
                        } else {
                            o0 var10 = a.r(var8);
                            String var11 = ax.l6.i.z(this, var10);
                            this.f1.q(var11);
                            this.f1.q(var3);
                        }
                    }
                }
                if (var5 != null) {
                    this.f1.o(var5);
                    return;
                }
                this.f1.o(null);
            }
        }
        return;
    }

    private o0 K1() {
        j var1 = this.i0();
        if (var1 == null) {
            return null;
        }
        o0 var2 = var1.E3();
        return var2;
    }

    private String L1() {
        j var1 = this.i0();
        if (var1 == null) {
            return null;
        }
        String var2 = var1.G3();
        return var2;
    }

    private void P2(String p0, String p1) {
        this.F1.removeCallbacks(this.I1);
        this.T0 = p1;
        this.R0.removeAllViews();
        LayoutInflater var1 = this.getLayoutInflater();
        View var2 = var1.inflate(2131558723, this.R0, true);
        View var3 = var2.findViewById(2131362593);
        this.S0 = var3;
        View var4 = var3.findViewById(2131362578);
        new Object[1][0] = p0;
        String var5 = this.getString(2131952035, new Object[1]);
        var4.setText(var5);
        Animation var6 = AnimationUtils.loadAnimation(this, 2130772000);
        this.S0.startAnimation(var6);
        this.K0();
        boolean var7 = this.F1.postDelayed(this.I1, 30000L, 0);
        return;
    }

    private void Q2(Bookmark p0, ax.u6.f p1) {
        if (p1 != null) {
            boolean var1 = p1.c();
            if (var1) {
                ax.l6.i var2 = p1.a();
                int var3 = p1.b();
            } else {
                if (p0 != null) {
                    ax.l6.i var4 = p0.s();
                    ax.l6.i var5 = var4.B();
                    if (var5 != null) {
                        ax.l6.i var6 = p0.s();
                        ax.l6.i var7 = var6.B();
                    } else {
                    }
                }
            }
        }
        if (0 != 0) {
            int var8 = this.Z0.c(null, 0);
            if (var8 >= 0) {
                Bookmark var9 = this.Z0.d(var8);
                ax.u6.f var10 = this.Z0.f(var8);
                this.o2(var9, "show_parent", var10, null, null);
            }
        }
        return;
    }

    private boolean R1(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                boolean var3 = "com.alphainventor.filemanager.OPEN_ANALYSIS".equals(var2);
                if (var3) {
                    Uri var4 = p0.getData();
                    if (var4 != null) {
                        Uri var5 = p0.getData();
                        k var6 = k.a(var5);
                        o0 var7 = var6.e();
                    } else {
                    }
                    if (0 != 0) {
                        a var8 = a.i();
                        a$b var9 = var8.m("notification", "storage_full_noti_clicked");
                        ax.l6.i var10 = 0.d();
                        String var11 = var10.A();
                        a$b var12 = var9.c("loc", var11);
                        var12.e();
                        this.W2(null, true, "notification");
                    } else {
                        this.W2(null, false, "notification");
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private boolean S1(Intent p0) {
        if (p0 != null) {
            boolean var1 = p0.getBooleanExtra("com.filemanager.extra.HAS_PENDING_DIALOG", false);
            if (var1) {
            } else {
                return false;
            }
        }
        CommandService var2 = CommandService.q();
        if (var2 != null) {
            var2.G(this);
        }
        ax.o7.f var3 = ax.o7.f.k(this);
        var3.b(102);
        return true;
    }

    private boolean T1(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                boolean var3 = "com.alphainventor.filemanager.OPEN_FILE".equals(var2);
                if (var3) {
                    Uri var4 = p0.getData();
                    if (var4 != null) {
                        Uri var5 = p0.getData();
                        Bookmark var6 = Bookmark.c(this, var5);
                        if (var6 == null) {
                            return false;
                        }
                        Parcelable var7 = p0.getParcelableExtra("open_intent");
                        if (var7 == null) {
                            this.o2(var6, null, null, null, null);
                        } else {
                            MainActivity$c var8 = new MainActivity$c(this, var7);
                            this.o2(var6, null, null, null, var8);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean U1(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                boolean var3 = "com.alphainventor.filemanager.SAVE_FILE".equals(var2);
                if (var3) {
                    this.x0("save_file");
                    j var4 = this.i0();
                    if (var4 != null) {
                        var4.m4(true);
                    }
                }
            }
        }
        return true;
    }

    private void V1(Intent p0) {
        m var1 = this.m0();
        var1.m(false);
        boolean var2 = this.Y1(p0);
        if (var2) {
        } else {
            boolean var3 = this.T1(p0);
            if (var3) {
            } else {
                boolean var4 = this.R1(p0);
                if (var4) {
                } else {
                    boolean var5 = this.U1(p0);
                    if (var5) {
                    } else {
                        boolean var6 = this.W1(p0);
                        if (var6) {
                        } else {
                            boolean var7 = this.b2(p0);
                            if (var7) {
                            } else {
                                boolean var8 = this.S1(p0);
                                if (!var8) { break; }
                                boolean var9 = this.X1(p0);
                                if (!var9) { break; }
                                boolean var10 = this.a2(p0);
                                if (!var10) { break; }
                            }
                        }
                    }
                }
            }
        }
        return;
        boolean var11 = this.Z1(p0);
        return;
    }

    private boolean W1(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                boolean var3 = "android.intent.action.GET_CONTENT".equals(var2);
                if (!var3) {
                    boolean var4 = "android.intent.action.OPEN_DOCUMENT".equals(var2);
                    if (!var4) {
                        boolean var5 = "android.intent.action.PICK".equals(var2);
                        if (!var5) {
                            boolean var6 = "android.intent.action.CREATE_SHORTCUT".equals(var2);
                            if (var6) {
                            } else {
                                return false;
                            }
                        }
                    }
                }
                ax.r6.c var7 = ax.r6.c.r();
                boolean var8 = var7.w();
                if (var8) {
                    ax.r6.c var9 = ax.r6.c.r();
                    var9.m();
                }
                boolean var10 = t.o1();
                if (var10) {
                    boolean var11 = p0.getBooleanExtra("android.intent.extra.ALLOW_MULTIPLE", false);
                }
                m var12 = this.m0();
                String var13 = p0.getStringExtra("com.filemanager.plugin.extra.CALLING_PACKAGE");
                var12.i(var13);
                m var14 = this.m0();
                String var15 = p0.getAction();
                var14.l(var15);
                m var16 = this.m0();
                var16.m(true);
                m var17 = this.m0();
                var17.k(var11);
                m var18 = this.m0();
                String var19 = p0.getType();
                var18.j(var19);
                return true;
            }
        }
        return false;
    }

    public static CountDownLatch X0(MainActivity p0) {
        return p0.C1;
    }

    private boolean X1(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                boolean var3 = "com.filemanager.SET_PERMISSION".equals(var2);
                if (var3) {
                    this.E1 = true;
                    return true;
                }
            }
        }
        return false;
    }

    private void X2(String p0) {
        boolean var1 = "Favorite".equals(p0);
        if (var1) {
        } else {
            boolean var2 = "History".equals(p0);
            if (var2) {
            } else {
                boolean var3 = "LastVisited".equals(p0);
                if (var3) {
                } else {
                    continue;
                }
            }
        }
        if (this.O0 != null) {
            this.O0.setVisibility(0);
        }
        if (this.P0 != null) {
            this.P0.setVisibility(4);
        }
        if (this.b1 != null) {
            this.b1.setVisibility(4);
        }
        return;
    }

    public static DrawerLayout Y0(MainActivity p0) {
        return p0.K0;
    }

    private boolean Y1(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                Class var3 = var2.getClass();
                boolean var4 = var2.equals("com.example.android.uamp.open_ui");
                if (!var4) {
                    return false;
                }
                String var5 = p0.getStringExtra("PLAYLIST_ID");
                boolean var6 = g.d(var5);
                if (var6) {
                    w var7 = w.i(this);
                    String var8 = var7.k(var5);
                } else {
                }
                Intent var9 = new Intent(this, FullScreenPlayerActivity.class);
                Intent var10 = var9.setFlags(603979776);
                Parcelable var11 = p0.getParcelableExtra("com.example.android.uamp.CURRENT_MEDIA_DESCRIPTION");
                Intent var12 = var10.putExtra("com.example.android.uamp.CURRENT_MEDIA_DESCRIPTION", var11);
                if (0 != 0) {
                    boolean var13 = p0.getBooleanExtra("com.example.android.uamp.EXTRA_START_FULLSCREEN", false);
                    if (var13) {
                        MainActivity$d var14 = new MainActivity$d(this, var12);
                        this.q2(null, var14);
                    } else {
                        this.q2(null, null);
                        this.startActivity(var12);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static ax.q6.e Z0(MainActivity p0) {
        Class var1 = p0.getClass();
        return null;
    }

    private boolean Z1(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                boolean var3 = "android.intent.action.VIEW".equals(var2);
                if (var3) {
                    Uri var4 = p0.getData();
                    if (var4 != null) {
                        Uri var5 = p0.getData();
                        String var6 = var5.getScheme();
                        boolean var7 = "content".equals(var6);
                        if (var7) {
                            Toast var8 = Toast.makeText(this, 2131951950, 1);
                            var8.show();
                        }
                    }
                }
            }
        }
        return false;
    }

    private j Z2(ax.l6.i p0, int p1, Bundle p2, ax.u6.f p3) {
        String var1 = this.B1(p0, p1);
        FragmentManager var2 = this.getSupportFragmentManager();
        Fragment var3 = var2.C(var1);
        if (var3 == null) {
            j var4 = this.n2(p0);
            if (p2 == null) {
                Bundle var5 = new Bundle();
            }
            var5.putSerializable("location", p0);
            var5.putInt("location_key", p1);
            var4.x2(var5);
        }
        if ((var4 instanceof a0)) {
            if (p3 != null) {
                boolean var6 = p3.c();
                if (var6) {
                    ax.l6.i var7 = p3.a();
                    var4.pa(var7);
                } else {
                    var4.pa(null);
                }
            }
        }
        this.D2(var4, var1);
        return var4;
    }

    public static b1 a1(MainActivity p0) {
        return p0.D1;
    }

    private boolean a2(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                boolean var3 = "android.intent.action.VIEW_DOWNLOADS".equals(var2);
                if (var3) {
                    String var4 = o0.i.e();
                    Bookmark var5 = Bookmark.i(this, o0.i, var4);
                    this.o2(var5, null, null, null, null);
                    return true;
                }
            }
        }
        return false;
    }

    private void a3() {
        g var1 = g.a();
        var1.h(this.z1);
        g var2 = g.a();
        var2.h(this.A1);
        this.F1.removeCallbacks(this.I1);
        return;
    }

    public static void b1(MainActivity p0) {
        p0.y1();
        return;
    }

    private boolean b2(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            if (var1 == null) {
            } else {
                String var2 = p0.getAction();
                boolean var3 = "android.intent.action.VIEW".equals(var2);
                if (var3) {
                    Uri var4 = p0.getData();
                    if (var4 != null) {
                        Uri var5 = p0.getData();
                        Uri var6 = p0.getData();
                        String var7 = var6.getScheme();
                        boolean var8 = "content".equals(var7);
                        if (var8) {
                            Uri var9 = p0.getData();
                            String var10 = var9.getHost();
                            boolean var11 = "com.android.externalstorage.documents".equals(var10);
                            if (var11) {
                                String var12 = n.r(var5);
                                if (var12 != null) { break; }
                                return false;
                                String var13 = h1.V(var12);
                                Bookmark var14 = Bookmark.g(this, var13);
                                this.o2(var14, null, null, null, null);
                                return true;
                            }
                        }
                        if (var7 != null) {
                            boolean var15 = "file".equals(var7);
                            if (var15) {
                            } else {
                                boolean var16 = "smb".equals(var7);
                                if (var16) { break; }
                                boolean var17 = "ftp".equals(var7);
                                if (var17) { break; }
                                boolean var18 = "sftp".equals(var7);
                                if (!var18) { break; }
                                boolean var19 = "content".equals(var7);
                                if (!var19) { break; }
                                Uri var20 = p0.getData();
                                String var21 = var20.getHost();
                                boolean var22 = "com.android.mtp.documents".equals(var21);
                                if (!var22) { break; }
                                boolean var23 = t.n1();
                                if (!var23) { break; }
                                ContentResolver var24 = this.getContentResolver();
                                List var25 = var24.getPersistedUriPermissions();
                                Uri var26 = p0.getData();
                                Uri var27 = p0.u0(var26);
                                if (var25 == null) { break; }
                                Iterator var28 = var25.iterator();
                                boolean var29 = var28.hasNext();
                                if (!var29) { break; }
                                Object var30 = var28.next();
                                Uri var31 = var30.getUri();
                                if (var31 == null) { continue; }
                                Uri var32 = var30.getUri();
                                boolean var33 = var32.equals(var27);
                                if (!var33) { continue; }
                                continue;
                                if (0 != 0) { break; }
                                j var34 = j.G();
                                Uri var35 = p0.getData();
                                o0 var36 = var34.V0(var35);
                                if (var36 == null) { break; }
                                this.U(0, var36, null, true, true);
                                j var37 = j.G();
                                var37.u();
                                return true;
                                return false;
                                String var38 = var5.getHost();
                                boolean var39 = "smb".equals(var7);
                                if (!var39) { break; }
                                i0$b var40 = i0.y0(this);
                                List var41 = var40.j();
                                boolean var42 = "ftp".equals(var7);
                                if (!var42) { break; }
                                l$g var43 = com.alphainventor.filemanager.file.l.E0(this);
                                List var44 = var43.j();
                                boolean var45 = "sftp".equals(var7);
                                if (!var45) { break; }
                                f0$j var46 = f0.J0(this);
                                List var47 = var46.j();
                                Iterator var48 = var47.iterator();
                                boolean var49 = var48.hasNext();
                                if (!var49) { break; }
                                Object var50 = var48.next();
                                String var51 = var50.d();
                                if (var51 == null) { continue; }
                                String var52 = var50.d();
                                boolean var53 = var52.equals(var38);
                                if (!var53) { continue; }
                                o0 var54 = var50.f();
                                continue;
                                if (0 != 0) { break; }
                                return false;
                                String var55 = var5.getPath();
                                if (var55 != null) { break; }
                                return false;
                                String var56 = h1.V(var55);
                                Bookmark var57 = Bookmark.i(this, null, var56);
                                this.o2(var57, null, null, null, null);
                                return true;
                                return false;
                            }
                        }
                        String var58 = var5.getPath();
                        if (var58 == null) {
                            return false;
                        }
                        String var59 = h1.V(var58);
                        Bookmark var60 = Bookmark.g(this, var59);
                        this.o2(var60, null, null, null, null);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean c1(MainActivity p0, boolean p1) {
        p0.G1 = p1;
        return p1;
    }

    private void c2() {
        if (this.S0 == null) {
            return;
        }
        this.F1.removeCallbacks(this.I1);
        Animation var1 = AnimationUtils.loadAnimation(this, 2130772001);
        MainActivity$g0 var2 = new MainActivity$g0(this, this.S0);
        var1.setAnimationListener(var2);
        this.S0.startAnimation(var1);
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
        if (this.h1 != null) {
            ax.l6.i var1 = this.h1.s();
            if (var1 == ax.l6.i.t0) {
                this.f1.i();
                this.f1.l(false);
            } else {
                this.f1.l(true);
                if (this.h1 != null) {
                    ax.l6.i var2 = this.h1.s();
                    if (var2 == ax.l6.i.C1) {
                        this.f1.m(2131231119);
                    } else {
                        this.f1.m(2131230781);
                    }
                }
            }
        }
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

    public static ax.u6.l f1(MainActivity p0) {
        return p0.Z0;
    }

    public static void g1(MainActivity p0, ax.l6.i p1, int p2) {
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

    public static ax.q6.f k1(MainActivity p0) {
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

    private j n2(ax.l6.i p0) {
        Class var1 = p0.s();
        if (var1 == null) {
            return null;
        }
        Class var2 = p0.s();
        Object var3 = var2.newInstance();
        return var3;
        var4.printStackTrace();
        return null;
        var5.printStackTrace();
        return null;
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
        if (var1 != null) {
            j var2 = this.J1();
            ax.l6.i var3 = var2.D3();
            if (var3 == ax.l6.i.t0) {
            }
        }
        this.J1.j((1 ^ this.G1));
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
        if (this.r1 != null) {
            this.F1.removeCallbacks(this.K1);
            this.r1.cancel();
            this.r1 = null;
        }
        return;
    }

    private void w1(Bundle p0) {
        Object var1 = p0.get("androidx.lifecycle.BundlableSavedStateRegistry.key");
        if (!(var1 instanceof Bundle)) {
        } else {
            Object var2 = var1.get("android:support:fragments");
            if (!(var2 instanceof Bundle)) {
            } else {
                Set var3 = var2.keySet();
                Iterator var4 = var3.iterator();
                boolean var5 = var4.hasNext();
                if (var5) {
                    Object var6 = var4.next();
                    if (var6 == null) { continue; }
                    boolean var7 = var6.startsWith("fragment_");
                    if (!var7) { continue; }
                    Object var8 = var2.get(var6);
                    if (!(var8 instanceof Bundle)) { continue; }
                    Object var9 = var8.get("state");
                    if (!(var9 instanceof Parcelable)) { continue; }
                    int var10 = v.x(var9);
                    if (r6 < 0) { continue; }
                    r.a(var9);
                    continue;
                }
            }
        }
        return;
    }

    private void w2() {
        if (this.h1 != null) {
            ax.l6.i var1 = this.h1.s();
            boolean var2 = ax.l6.i.i(var1);
            if (var2) {
                boolean var3 = this.f2();
                if (!var3) {
                    boolean var4 = this.i2();
                    if (var4) {
                        d var5 = this.O1();
                        int var6 = var5.i();
                        if (var6 > 1) {
                            this.f1.r(true);
                            this.f1.k(true);
                            return;
                        }
                    }
                }
            }
        }
        this.f1.r(false);
        this.f1.k(false);
        return;
    }

    private void x1() {
        if (this.x1 != null) {
            this.x1 = null;
        }
        return;
    }

    private void x2() {
        MainActivity$c0 var1 = new MainActivity$c0(this);
        this.z1 = var1;
        IntentFilter var2 = new IntentFilter();
        var2.addAction("local.intent.action.LICENSE_STATUS_CHANGED");
        var2.addAction("local.intent.action.SETTING_CHANGED");
        g var3 = g.a();
        var3.c(var2, this.z1);
        MainActivity$d0 var4 = new MainActivity$d0(this);
        this.A1 = var4;
        IntentFilter var5 = new IntentFilter();
        var5.addAction("local.intent.action.USB_IS_EJECTING");
        var5.addAction("local.intent.action.USB_IS_EJECTED");
        g var6 = g.a();
        var6.c(var5, this.A1);
        return;
    }

    private void y1() {
        long var1 = System.currentTimeMillis();
        if (r6 > 0) {
            a var2 = a.i();
            a$b var3 = var2.m("general", "double_back_exit");
            a$b var4 = var3.c("from", "Main");
            var4.e();
            this.finish();
            this.u1();
            return;
        }
        boolean var5 = this.g2();
        if (var5) {
            Context var6 = this.a();
            boolean var7 = a.k(var6);
            if (var7) {
                b0 var8 = new b0();
                FragmentManager var9 = this.getSupportFragmentManager();
                v.e0(var9, var8, "exitads", true);
            } else {
                boolean var10 = j.f(this);
                if (!var10) {
                    j.s(this);
                }
                this.G1 = true;
                this.q();
                boolean var11 = this.F1.postDelayed(this.K1, 3500L, r3);
                Toast var12 = Toast.makeText(this, 2131951683, 1);
                this.r1 = var12;
                var12.show();
            }
        }
        long var13 = System.currentTimeMillis();
        this.q1 = var13;
        return;
    }

    private void z1(boolean p0) {
        if (p0) {
            this.e1.setDescendantFocusability(131072);
            return;
        }
        this.e1.setDescendantFocusability(393216);
        return;
    }

    private void z2(String p0) {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C(p0);
        if (var2 != null) {
            if ((var2 instanceof j)) {
                var2.y4();
            }
            FragmentManager var3 = this.getSupportFragmentManager();
            Class var4 = var3.getClass();
            a var5 = new a(var3);
            a var6 = var5.f(var2);
            int var7 = var5.i(true);
        }
        return;
    }

    public void A2() {
        if (this.D1 == null) {
            return;
        }
        FragmentManager var1 = this.getSupportFragmentManager();
        Class var2 = var1.getClass();
        a var3 = new a(var1);
        a var4 = var3.f(this.D1);
        int var5 = var3.i(true);
        this.D1 = null;
        this.K0.setVisibility(0);
        return;
    }

    public void B2(MainActivity$k0 p0) {
        boolean var1 = this.j1.remove(p0);
        return;
    }

    public void C0(ax.l6.i p0, int p1, String p2, boolean p3) {
        if (this.p1 != null) {
            ax.l6.i var1 = this.p1.s();
            if (var1 == p0) {
                int var2 = this.p1.t();
                if (var2 == p1) {
                    String var3 = this.p1.w();
                    boolean var4 = var3.equals(p2);
                    if (var4) {
                        this.o1.run();
                        this.o1 = null;
                        this.p1 = null;
                    }
                }
            }
        }
        return;
    }

    public CoordinatorLayout D1() {
        return this.Q0;
    }

    public View E1() {
        if (this.Q0 != null) {
            View var1 = this.Q0.getChildAt(0);
            if (var1 != null) {
                return var1;
            }
        }
        return null;
    }

    public void E2() {
        int var1 = this.j1.size();
        if (0 < var1) {
            Object var2 = this.j1.get(0);
            var2.I();
            continue;
        }
        return;
    }

    public void F0(ax.l6.i p0, int p1, String p2, boolean p3) {
        if (p3) {
            int var1 = this.Z0.c(p0, p1);
            if (var1 >= 0) {
                this.Z0.k(p0, p1, p2);
                d var2 = this.O1();
                Bookmark var3 = this.Z0.d(var1);
                var2.c(var3);
                this.W0();
                this.w2();
            }
        }
        if (this.n1 != null) {
            ax.l6.i var4 = this.n1.s();
            if (var4 == p0) {
                int var5 = this.n1.t();
                if (var5 == p1) {
                    String var6 = this.n1.w();
                    boolean var7 = var6.equals(p2);
                    if (var7) {
                        this.m1.run();
                        this.m1 = null;
                        this.n1 = null;
                    }
                }
            }
        }
        return;
    }

    public long F1() {
        if (r4 == 0) {
            long var1 = a.a();
            this.u1 = var1;
        }
        return var1;
    }

    public void F2(b$b p0) {
        this.s1 = p0;
        if (p0 == b$b.X) {
            boolean var1 = a.h(this);
            if (var1) {
                boolean var2 = a.b();
                if (!var2) {
                    boolean var3 = u.u(this);
                    if (!var3) {
                        a.a(this);
                    }
                }
            }
            boolean var4 = a.k(this);
            if (var4) {
                boolean var5 = this.g2();
                if (!var5) {
                    boolean var6 = u.u(this);
                    if (!var6) {
                        boolean var7 = a.e();
                        if (var7) {
                            MainActivity$w var8 = new MainActivity$w(this);
                            ax.n6.b.g(this, var8);
                            return;
                        }
                        ax.p7.c var9 = ax.p7.c.n();
                        int var10 = var9.l();
                        ax.n.e var11 = this.u();
                        boolean var12 = g0.l(var11);
                        if (var12) {
                            boolean var13 = b0.q3(var10);
                            if (var13) {
                                int var14 = b0.p3(this);
                            } else {
                            }
                        }
                        MainActivity$x var15 = new MainActivity$x(this);
                        View var16 = ax.n6.b.h(this, 300, var15);
                        this.v1 = var16;
                    }
                }
            }
        }
        return;
        throw var17;
    }

    public void G0() {
        this.c3();
        return;
    }

    public b$b G1() {
        return this.s1;
        throw var1;
    }

    public ax.c7.b H1() {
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
        if (this.h1 == null) {
            return null;
        }
        String var1 = this.C1(this.h1);
        FragmentManager var2 = this.getSupportFragmentManager();
        Fragment var3 = var2.C(var1);
        return var3;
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
        if (var1 != null) {
            if (this.f1 != null) {
                this.f1.q(p0);
                if (p1 != null) {
                    this.f1.o(p1);
                    return;
                }
                this.f1.o(null);
            }
        }
        return;
    }

    public View M1() {
        return this.v1;
    }

    public void M2() {
        boolean var1 = this.m();
        if (var1) {
            return;
        }
        j var2 = j.g3();
        FragmentManager var3 = this.getSupportFragmentManager();
        var2.f3(var3, "add_sublocation");
        return;
    }

    public long N1() {
        return this.t1;
    }

    public void N2() {
        boolean var1 = this.m();
        if (var1) {
            return;
        }
        h var2 = new h();
        FragmentManager var3 = this.getSupportFragmentManager();
        var2.f3(var3, "add_sublocation");
        return;
    }

    public d O1() {
        if (this.a1 == null) {
            d var1 = new d(this);
            this.a1 = var1;
            var1.o();
        }
        return this.a1;
    }

    public void O2() {
        boolean var1 = this.m();
        if (var1) {
            return;
        }
        j var2 = j.h3();
        FragmentManager var3 = this.getSupportFragmentManager();
        var2.f3(var3, "add_sublocation");
        return;
    }

    public k P1() {
        return this.L1;
    }

    public ax.c7.l Q1(String p0) {
        MainActivity$m var1 = new MainActivity$m(this, p0);
        return var1;
    }

    public void R2(boolean p0) {
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("permission_screen");
        FragmentManager var3 = this.getSupportFragmentManager();
        Class var4 = var3.getClass();
        a var5 = new a(var3);
        if (var2 != null) {
            a var6 = var5.f(var2);
        }
        b1 var7 = b1.Y2(p0);
        this.D1 = var7;
        var5.e(2131362811, var7, "permission_screen", 1);
        int var8 = var5.i(true);
        this.K0.setVisibility(4);
        return;
    }

    public void S2(String p0) {
        Bookmark var1 = Bookmark.m(this, ax.l6.i.y1, 0);
        this.o2(var1, p0, null, null, null);
        return;
    }

    public void T2(o0 p0, String p1) {
        Bookmark var1 = Bookmark.m(this, ax.l6.i.y1, 0);
        this.p2(p0, true, var1, p1);
        return;
    }

    public void U2() {
        if (this.y1 == null) {
            ax.q7.b.g("rewarded ads null?");
            return;
        }
        FragmentManager var1 = this.getSupportFragmentManager();
        Fragment var2 = var1.C("progress");
        if (var2 != null) {
            a var3 = new a(var1);
            a var4 = var3.f(var2);
            int var5 = var3.i(true);
        }
        if (this.y1 == MainActivity$l0.X) {
            this.y1 = MainActivity$l0.Y;
            i0 var6 = new i0();
            boolean var7 = this.F(var6, "progress", true);
        } else {
            if (this.y1 == MainActivity$l0.o0) {
                this.t2();
            } else {
                if (this.y1 == MainActivity$l0.p0) {
                    Toast var8 = Toast.makeText(this, 2131951955, 1);
                    var8.show();
                } else {
                    if (this.y1 == MainActivity$l0.Z) {
                        if (this.x1 != null) {
                            ax.n6.b.m(this, this.x1, this.P1);
                        }
                    }
                }
            }
        }
        return;
    }

    public void V0() {
        this.c3();
        this.invalidateOptionsMenu();
        this.A1(true);
        return;
    }

    public void V2(boolean p0, String p1) {
        boolean var1 = this.m();
        if (var1) {
            return;
        }
        a var2 = a.i();
        a$b var3 = var2.m("ads", "rewarded_ads_open");
        a$b var4 = var3.c("from", p1);
        var4.e();
        if (p0) {
        } else {
        }
        p var5 = p.n3(2131952574, 2131952573, 2131952575, 17039360);
        FragmentManager var6 = this.getSupportFragmentManager();
        var5.f3(var6, "rewardads");
        MainActivity$y var7 = new MainActivity$y(this, p1);
        var5.s3(var7);
        return;
    }

    public void W2(o0 p0, boolean p1, String p2) {
        o0 var1 = a.D(p0);
        Bookmark var2 = Bookmark.n(this, var1);
        MainActivity$a var3 = new MainActivity$a(this, p1);
        this.o2(var2, p2, null, var3, null);
        return;
    }

    public void Y2() {
        if (this.V0 == null) {
            MainActivity$t var1 = new MainActivity$t(this);
            View var2 = this.findViewById(2131363068);
            this.V0 = var2;
            View var3 = this.findViewById(2131363073);
            this.W0 = var3;
            var3.setNavigationIcon(2131231119);
            this.W0.setNavigationOnClickListener(var1);
            this.W0.setNavigationContentDescription(2131951770);
            this.V0.setOnClickListener(var1);
            View var4 = this.findViewById(2131363069);
            this.X0 = var4;
            MainActivity$u var5 = new MainActivity$u(this);
            var4.setOnKeyListener(var5);
            d var6 = this.O1();
            ax.q6.f var7 = new ax.q6.f(this, var6);
            this.Y0 = var7;
            this.X0.setAdapter(var7);
            MainActivity$v var8 = new MainActivity$v(this);
            this.X0.setOnItemClickListener(var8);
        }
        this.V0.setVisibility(0);
        View var9 = this.W0.findViewById(2131363071);
        View var10 = this.W0.findViewById(2131363070);
        String var11 = this.f1.h();
        var9.setText(var11);
        String var12 = this.f1.g();
        boolean var13 = TextUtils.isEmpty(var12);
        if (!var13) {
            var10.setText(var12);
            var10.setVisibility(0);
        } else {
            var10.setVisibility(8);
        }
        Animation var14 = AnimationUtils.loadAnimation(this, 2130772024);
        this.X0.startAnimation(var14);
        o0 var15 = this.K1();
        String var16 = this.L1();
        this.Y0.e(var15, var16);
        this.A1(false);
        this.z1(false);
        boolean var17 = this.V0.requestFocus();
        return;
    }

    public void b(String p0) {
        j var1 = this.J1();
        if ((var1 instanceof l0)) {
            String var2 = var1.G3();
            boolean var3 = var2.equals(p0);
            if (var3) {
                var1.T9();
            }
        }
        return;
    }

    public void b3(ax.l6.i p0, int p1) {
        this.Z0.l(p0, p1);
        return;
    }

    public void d2() {
        if (this.V0 == null) {
            return;
        }
        this.V0.setVisibility(8);
        this.A1(true);
        this.z1(true);
        boolean var1 = this.e1.requestFocus();
        this.w2();
        return;
    }

    public void f0(ax.l6.i p0, int p1, String p2) {
        String var1 = this.B1(p0, p1);
        if (this.h1 != null) {
            String var2 = this.C1(this.h1);
            boolean var3 = var2.equals(var1);
            if (var3) {
                this.y2(true, p2);
                return;
            }
        }
        this.z2(var1);
        this.Z0.h(p0, p1);
        return;
    }

    public boolean f2() {
        j var1 = this.J1();
        if (var1 != null) {
            j var2 = this.J1();
            boolean var3 = var2.Q3();
            if (var3) {
                return true;
            }
        }
        return false;
    }

    public boolean g2() {
        if (this.v1 != null) {
            if (this.w1) {
                return true;
            }
        }
        return false;
    }

    public boolean h2() {
        return this.E1;
    }

    public j i0() {
        return this.g1;
    }

    public boolean i2() {
        if (this.a1 != null) {
            return true;
        }
        return false;
    }

    public boolean isContentClipToPadding(boolean p0) {
        boolean var1 = a.i();
        if (!var1) {
            boolean var2 = this.s0();
            if (!var2) {
                if (this.U0 != null) {
                    boolean var3 = this.U0.n();
                    if (var3) { break; }
                }
                if (this.S0 != null) {
                    int var4 = this.S0.getVisibility();
                    if (var4 == 0) {
                    } else {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean j2() {
        if (this.D1 == null) {
            return false;
        }
        boolean var1 = this.D1.Z0();
        return var1;
    }

    public ax.t7.i k0() {
        return this.f1;
    }

    public boolean k2() {
        if (this.y1 == MainActivity$l0.Z) {
            if (this.x1 != null) {
                return true;
            }
        }
        return false;
    }

    public boolean l2() {
        if (this.V0 == null) {
            return false;
        }
        int var1 = this.V0.getVisibility();
        if (var1 == 0) {
            return true;
        }
        return false;
    }

    public y n0() {
        if (this.U0 == null) {
            View var1 = this.findViewById(2131362708);
            View var2 = this.findViewById(2131362709);
            y var3 = new y(this, var1, var2);
            this.U0 = var3;
            var3.F();
            MainActivity$r var4 = new MainActivity$r(this);
            this.U0.x(var4);
        }
        return this.U0;
    }

    public void o(ax.l6.i p0, String p1) {
        if (p0 == ax.l6.i.b1) {
            Context var1 = this.getApplicationContext();
            x$c var2 = x.k1(var1);
            var2.p(this, p1, this.N1);
            return;
        }
        if (p0 == ax.l6.i.c1) {
            Context var3 = this.getApplicationContext();
            b0$a var4 = b0.Z0(var3);
            var4.p(this, p1, this.N1);
            return;
        }
        ax.q7.b.f();
        return;
    }

    public void o2(Bookmark p0, String p1, ax.u6.f p2, MainActivity$i0 p3, MainActivity$h0 p4) {
        if (this.l1) {
            ax.jm.b var1 = ax.jm.c.h();
            ax.jm.b var2 = var1.d("OPEN_BOOKMARK_AFTER_DESTORY");
            ax.jm.b var3 = var2.j();
            StringBuilder var4 = new StringBuilder("from:");
            var4.append(p1);
            String var5 = var4.toString();
            ax.jm.b var6 = var3.g(var5);
            var6.h();
            return;
        }
        ax.l6.i var7 = p0.s();
        int var8 = p0.t();
        if (var7 == ax.l6.i.g1) {
            this.N2();
            return;
        }
        if (var7 == ax.l6.i.h1) {
            Intent var9 = new Intent(this, PaymentActivity.class);
            this.startActivity(var9);
            return;
        }
        if (var7 == ax.l6.i.f1) {
            o0 var10 = p0.u();
            String var11 = p0.w();
            String var12 = e0.Z(var10, var11);
            this.q2(var12, null);
            return;
        }
        if (var7 == ax.l6.i.i1) {
            Intent var13 = new Intent(this, DevSettingsActivity.class);
            this.startActivityForResult(var13, 10004);
            return;
        }
        Bundle var14 = new Bundle();
        if (p2 != null) {
            boolean var15 = p2.c();
            if (var15) {
                ax.l6.i var16 = p2.a();
                var14.putSerializable("parent_location", var16);
            }
        }
        if (p2 != null) {
            if (p2.Y != null) {
                var14.putAll(p2.Y);
            }
        }
        j var17 = this.Z2(var7, var8, var14, p2);
        if (p1 != null) {
            StringBuilder var18 = new StringBuilder("Open location : ");
            String var19 = var7.A();
            var18.append(var19);
            String var20 = var18.toString();
            MainActivity.Q1.fine(var20);
            a var21 = a.i();
            a$b var22 = var21.n("navigation", "open_location");
            String var23 = var7.A();
            a$b var24 = var22.c("loc", var23);
            a$b var25 = var24.c("from", p1);
            var25.e();
        }
        if (var17 != null) {
            if (p3 != null) {
                p3.b(var17);
            }
            if (p4 != null) {
                MainActivity$o var26 = new MainActivity$o(this, p4, var17);
                this.K2(p0, var26);
            }
            String var27 = p0.w();
            if (var27 == null) {
                o0 var28 = p0.u();
                String var29 = var28.e();
                if (var29 != null) {
                    ax.l6.i var30 = p0.s();
                    if (var30 != ax.l6.i.d1) {
                        ax.jm.b var31 = ax.a5.i.g("!!INVLIAD OPEN PATH!!");
                        StringBuilder var32 = new StringBuilder();
                        ax.l6.i var33 = p0.s();
                        String var34 = var33.A();
                        var32.append(var34);
                        var32.append(",");
                        int var35 = p0.z();
                        var32.append(var35);
                        String var36 = var32.toString();
                        ax.jm.b var37 = var31.g(var36);
                        var37.h();
                    }
                    o0 var38 = p0.u();
                    String var39 = var38.e();
                    p0.G(var39);
                }
            }
            boolean var40 = p0.A();
            if (!var40) {
                Bookmark var41 = Bookmark.f(p0);
                String var42 = p0.w();
                String var43 = h1.s(var42);
                var41.G(var43);
                MainActivity$p var44 = new MainActivity$p(this, var17, p0);
                this.J2(var41, var44);
                String var45 = var41.w();
                var17.g4(var45);
            } else {
                String var46 = p0.w();
                var17.g4(var46);
            }
            var17.v4(p2);
            this.G2(p0, p2, var17);
            this.W0();
        }
        this.c3();
        return;
    }

    public void onActivityResult(int p0, int p1, Intent p2) {
        super.onActivityResult(p0, p1, p2);
        if (p0 != 1) {
            if (p0 != 10004) {
                if (p0 != 10006) {
                } else {
                    Context var1 = this.getApplicationContext();
                    c0$d var2 = c0.A0(var1);
                    var2.y(p1, p2);
                    return;
                    int var3 = ax.p7.l.k();
                    if (this.k1 != var3) {
                        this.k1 = var3;
                        this.c3();
                        return;
                        if (p1 == -1) {
                            if (p2 != null) {
                                Bundle var4 = p2.getExtras();
                                if (var4 == null) { break; }
                                String var5 = p2.getStringExtra("authAccount");
                                if (var5 == null) { break; }
                                Context var6 = this.getApplicationContext();
                                m$c var7 = m.I0(var6);
                                var7.p(var5, this.N1);
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public void onApplyWindowsInsets(ax.q0.b p0, boolean p1) {
        if (!p1) {
            this.N0.setPadding(0, 0, 0, p0.d);
            return;
        }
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
        boolean var1 = t.R1();
        if (var1) {
            boolean var2 = u.w(this);
            if (var2) {
                Window var3 = this.getWindow();
                h.r(var3, -16777216);
            }
        }
        FragmentManager var4 = this.getSupportFragmentManager();
        List var5 = var4.c.f();
        if (var5 != null) {
            FragmentManager var6 = this.getSupportFragmentManager();
            Class var7 = var6.getClass();
            a var8 = new a(var6);
            FragmentManager var9 = this.getSupportFragmentManager();
            List var10 = var9.c.f();
            Iterator var11 = var10.iterator();
            boolean var12 = var11.hasNext();
            if (var12) {
                Object var13 = var11.next();
                if ((var13 instanceof j)) {
                    a var14 = var8.k(var13);
                    continue;
                }
                if (!(var13 instanceof b1)) { continue; }
                a var15 = var8.f(var13);
                continue;
            }
            int var16 = var8.i(true);
        }
        View var17 = this.findViewById(2131362176);
        this.K0 = var17;
        ViewTreeObserver var18 = var17.getViewTreeObserver();
        MainActivity$b var19 = new MainActivity$b(this);
        var18.addOnPreDrawListener(var19);
        this.K0.setDrawerLockMode(1);
        View var20 = this.findViewById(2131361866);
        this.Q0 = var20;
        View var21 = this.findViewById(2131361864);
        this.R0 = var21;
        View var22 = this.findViewById(2131363059);
        this.d1 = var22;
        View var23 = this.findViewById(2131362349);
        this.e1 = var23;
        View var24 = this.findViewById(2131362998);
        this.L0 = var24;
        View var25 = this.findViewById(2131362997);
        this.M0 = var25;
        View var26 = this.findViewById(2131362996);
        this.N0 = var26;
        this.M0.Y0.clear();
        MainActivity$l var27 = new MainActivity$l(this);
        this.M0.a(var27);
        ax.t7.i var28 = new ax.t7.i(this, this.d1);
        this.f1 = var28;
        MainActivity$b0 var29 = new MainActivity$b0(this);
        var28.s(var29);
        this.q0();
        int var30 = ax.p7.l.k();
        this.k1 = var30;
        ax.u6.l var31 = new ax.u6.l(this);
        this.Z0 = var31;
        this.e2();
        if (p0 == null) {
            Bookmark var32 = Bookmark.l(this, ax.l6.i.t0);
            this.o2(var32, "on_create", null, null, null);
            FragmentManager var33 = this.getSupportFragmentManager();
            boolean var34 = var33.y(true);
            var33.D();
            Intent var35 = this.getIntent();
            this.V1(var35);
        } else {
            this.c3();
        }
        OnBackPressedDispatcher var36 = this.getOnBackPressedDispatcher();
        var36.a(this, this.J1);
        MainActivity$j0 var37 = new MainActivity$j0(this);
        o var38 = var37.h(new Long[0]);
        this.x2();
        return;
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        return true;
    }

    public boolean onCreatePanelMenu(int p0, Menu p1) {
        if (p0 == 0) {
            Menu var1 = this.f1.f();
            if (p1 != var1) {
                return false;
            }
        }
        boolean var2 = super.onCreatePanelMenu(p0, p1);
        return var2;
    }

    public void onDestroy() {
        this.l1 = true;
        super.onDestroy();
        this.v1();
        this.a3();
        this.x1();
        this.u1();
        View var1 = this.E1();
        if (var1 != null) {
            ax.n6.b.a(var1, this);
            this.Q0.removeAllViews();
        }
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        j var1 = this.J1();
        if (var1 != null) {
            j var2 = this.J1();
            boolean var3 = var2.f4(p0, p1);
            if (var3) {
                return true;
            }
        }
        boolean var4 = super.onKeyDown(p0, p1);
        return var4;
    }

    public boolean onKeyLongPress(int p0, KeyEvent p1) {
        if (p0 == 4) {
            j var1 = this.J1();
            if (var1 != null) {
                this.x0("long_back");
                return true;
            }
        }
        boolean var2 = super.onKeyLongPress(p0, p1);
        return var2;
    }

    public void onNewIntent(Intent p0) {
        super.onNewIntent(p0);
        u.c(this);
        this.V1(p0);
        return;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        switch (var1) { /* cases omitted */ }
        boolean var2 = super.onOptionsItemSelected(p0);
        return var2;
        a var3 = a.i();
        a$b var4 = var3.m("menu_desktop", "general_settings");
        var4.e();
        Intent var5 = new Intent(this, SettingsActivity.class);
        this.startActivity(var5);
        return true;
        a var6 = a.i();
        a$b var7 = var6.m("menu_folder", "refresh");
        ax.l6.i var8 = this.h1.s();
        String var9 = var8.A();
        a$b var10 = var7.c("loc", var9);
        var10.e();
        j var11 = this.J1();
        if (var11 != null) {
            var11.k4(true);
        }
        return true;
    }

    public void onPause() {
        super.onPause();
        if (this.v1 != null) {
            ax.n6.b.c(this.v1, this);
        }
        View var1 = this.E1();
        if (var1 != null) {
            ax.n6.b.c(var1, this);
        }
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
        Serializable var1 = p0.getSerializable("CURRENT_BOOKMARK");
        this.h1 = var1;
        Parcelable var2 = p0.getParcelable("CURRENT_EXTRAINFO");
        this.i1 = var2;
        Serializable var3 = p0.getSerializable("OPEN_BOOKMARK");
        Serializable var4 = p0.getSerializable("OPEN_EXTRAINFOS");
        if (var3 != null) {
            this.Z0.i(var3);
        }
        if (var4 != null) {
            this.Z0.j(var4);
        }
        if (this.h1 != null) {
            this.o2(this.h1, "on_restore_instance", this.i1, null, null);
        }
        return;
    }

    public void onResume() {
        super.onResume();
        Context var1 = this.getApplicationContext();
        g$a var2 = g.A0(var1);
        var2.t(this);
        this.v2();
        HttpServerService.x(this);
        if (this.v1 != null) {
            ax.n6.b.l(this.v1, this);
        }
        View var3 = this.E1();
        if (var3 != null) {
            ax.n6.b.l(var3, this);
        }
        return;
    }

    public void onSaveInstanceState(Bundle p0) {
        super.onSaveInstanceState(p0);
        p0.putSerializable("CURRENT_BOOKMARK", this.h1);
        p0.putParcelable("CURRENT_EXTRAINFO", this.i1);
        ArrayList var1 = this.Z0.e();
        p0.putSerializable("OPEN_BOOKMARK", var1);
        ArrayList var2 = this.Z0.g();
        p0.putSerializable("OPEN_EXTRAINFOS", var2);
        ax.jm.b var4 = ax.jm.c.h();
        ax.jm.b var5 = var4.d("MainActivity onSaveInstanceState Error");
        ax.jm.b var6 = var5.l(var3);
        var6.h();
        this.w1(p0);
        return;
    }

    public void onStart() {
        super.onStart();
        return;
    }

    public void onStop() {
        super.onStop();
        d var1 = this.O1();
        var1.u();
        return;
    }

    public void p2(o0 p0, boolean p1, Bookmark p2, String p3) {
        ax.l6.i var1 = p0.d();
        if (var1 == ax.l6.i.q1) {
            ax.u6.f var2 = new ax.u6.f(p0, p1);
            MainActivity$n var3 = new MainActivity$n(this);
            this.o2(p2, p3, var2, var3, null);
            return;
        }
        ax.u6.f var4 = new ax.u6.f(p0, p1);
        this.o2(p2, p3, var4, null, null);
        return;
    }

    public void q2(String p0, Runnable p1) {
        Uri var1 = Uri.parse(p0);
        boolean var2 = k.i(var1, ax.l6.i.f1);
        if (var2) {
            k var3 = k.a(var1);
            o0 var4 = var3.e();
            k var5 = z.e(var4);
            boolean var6 = var5.a();
            if (!var6) {
                o0 var7 = var3.e();
                Uri var8 = com.alphainventor.filemanager.file.b.V0(var7);
            } else {
                com.alphainventor.filemanager.file.i var9 = var5.u();
                Uri var10 = var9.U0();
            }
            if (var10 == null) {
            } else {
                Intent var11 = new Intent("android.intent.action.VIEW");
                ComponentName var12 = new ComponentName(this, ArchiveActivity.class);
                Intent var13 = var11.setComponent(var12);
                Intent var14 = var11.putExtra("data_uri", var10);
                Intent var15 = var11.putExtra("open_uri", var1);
                if (var6) {
                    var5.n0();
                    Intent var16 = var11.putExtra("open_uri_release", true);
                } else {
                    this.startActivity(var11);
                }
                if (var9 != null) {
                    int var17 = var9.T0();
                    if (var17 == 1) {
                        t var18 = var9.b1();
                        if (var18 != null) {
                            StringBuilder var19 = new StringBuilder("Open local file archive viewer : ");
                            var19.append(var10);
                            String var20 = var19.toString();
                            MainActivity.Q1.fine(var20);
                            t var21 = var9.b1();
                            String var22 = var21.K();
                            boolean var23 = a.q(this, var22);
                            if (!var23) {
                                String var24 = var21.J();
                                Uri var25 = Uri.parse(var24);
                            } else {
                                boolean var26 = w.P(var10);
                                if (!var26) { break; }
                                String var27 = var10.getPath();
                                String var28 = h1.s(var27);
                                boolean var29 = a.q(this, var28);
                                if (var29) { continue; }
                                k var30 = z.g(var28);
                                o0 var31 = var30.T();
                                String var32 = e0.Z(var31, var28);
                                Uri var33 = Uri.parse(var32);
                                boolean var34 = MyFileProvider.B(var10);
                                if (var34) { break; }
                                boolean var35 = MyFileProvider.A(var10);
                                if (!var35) { continue; }
                                StringBuilder var36 = new StringBuilder("Open document file archive viewer : ");
                                var36.append(var10);
                                String var37 = var36.toString();
                                MainActivity.Q1.fine(var37);
                                k var38 = MyFileProvider.e(var10);
                                if (var38 != null) { break; }
                                o0 var39 = var38.e();
                                String var40 = var38.f();
                                String var41 = h1.s(var40);
                                String var42 = e0.Z(var39, var41);
                                Uri var43 = Uri.parse(var42);
                            }
                        }
                    }
                }
                if (var43 != null) { break; }
            }
        }
        return;
        Bookmark var44 = Bookmark.c(this, var43);
        if (var44 != null) {
            if (p1 != null) {
                MainActivity$q var45 = new MainActivity$q(this, p1);
            }
            this.o2(var44, "location_uri", null, null, var45);
            return;
        }
        StringBuilder var46 = new StringBuilder("Illegal location uri : ");
        String var47 = var43.toString();
        var46.append(var47);
        String var48 = var46.toString();
        IllegalArgumentException var49 = new IllegalArgumentException(var48);
        throw var49;
    }

    public void r(o0 p0) {
        ax.l6.i var1 = p0.d();
        if (var1 == ax.l6.i.x0) {
            j var2 = j.G();
            boolean var3 = var2.t0();
            if (!var3) {
                j var4 = j.G();
                boolean var5 = var4.v0();
                if (var5) {
                    this.Q(p0);
                    return;
                }
                Toast var6 = Toast.makeText(this, 2131952673, 1);
                var6.show();
                return;
            }
        }
        Context var7 = this.getApplicationContext();
        Bookmark var8 = Bookmark.n(var7, p0);
        MainActivity$s var9 = new MainActivity$s(this);
        this.o2(var8, "home", null, var9, null);
        return;
    }

    public void r2(o0 p0, Bundle p1) {
        int var1 = p0.hashCode();
        Bookmark var2 = Bookmark.m(this, ax.l6.i.C1, var1);
        ax.u6.f var3 = new ax.u6.f(p0, false, p1);
        this.o2(var2, "search", var3, null, null);
        return;
    }

    public void s2(s p0, o0 p1, String p2) {
        Bookmark var1 = Bookmark.o(p0);
        if (p1 != null) {
            this.p2(p1, false, var1, p2);
            return;
        }
        this.o2(var1, p2, null, null, null);
        return;
    }

    public void t1(MainActivity$k0 p0) {
        boolean var1 = this.j1.add(p0);
        return;
    }

    public void t2() {
        a.f(this);
        Intent var1 = new Intent("local.intent.action.LICENSE_STATUS_CHANGED");
        g var2 = g.a();
        var2.e(var1);
        this.y1 = MainActivity$l0.q;
        this.x1();
        return;
    }

    public void u2(ax.l6.i p0, int p1) {
        this.v2();
        this.b3(p0, p1);
        this.H2(this.h1);
        return;
    }

    public void v1() {
        if (this.v1 != null) {
            ax.n6.b.a(this.v1, this);
            this.v1 = null;
        }
        return;
    }

    public void v2() {
        this.E2();
        return;
    }

    public void w0() {
        this.m2();
        ax.t7.i var1 = this.k0();
        var1.b();
        this.A1(false);
        return;
    }

    public void x0(String p0) {
        Class var1 = this.K0.getClass();
        boolean var2 = DrawerLayout.i(this.L0);
        if (var2) {
            this.K0.b(this.L0);
        }
        Bookmark var3 = Bookmark.l(this, ax.l6.i.t0);
        var3.G("/moveToHome");
        this.o2(var3, p0, null, null, null);
        return;
    }

    public void y0(Bookmark p0) {
        if (this.B1 != null) {
            boolean var1 = this.B1.booleanValue();
            if (var1) {
                a var2 = a.b(this);
                var2.a(p0);
            }
        }
        boolean var3 = p0.A();
        if (var3) {
            d var4 = this.O1();
            var4.a(p0);
        }
        return;
    }

    public void y2(boolean p0, String p1) {
        Class var1 = this.K0.getClass();
        boolean var2 = DrawerLayout.i(this.L0);
        if (var2) {
            this.K0.b(this.L0);
        }
        if (this.h1 != null) {
            String var3 = this.C1(this.h1);
            this.z2(var3);
            ax.l6.i var4 = this.h1.s();
            int var5 = this.h1.t();
            this.Z0.h(var4, var5);
        }
        Bookmark var6 = Bookmark.l(this, ax.l6.i.t0);
        this.o2(var6, p1, null, null, null);
        if (this.h1 != null) {
            if (p0) {
                this.Q2(this.h1, this.i1);
            }
        }
        return;
    }
}
