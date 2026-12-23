// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.CommandService (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import ax.m6.a;
import ax.q7.x;
import ax.r6.g;
import ax.v6.k;
import ax.x6.o0;
import com.alphainventor.filemanager.activity.FileProgressActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Logger;

public class CommandService extends Service {

    private static final Logger B0;
    private static long C0;
    private static long D0;
    private static CommandService E0;
    private Handler A0;
    private FileProgressActivity X;
    private ArrayList Y;
    private ArrayList Z;
    private final IBinder n0;
    private int o0;
    private long p0;
    private HashMap q;
    private final Object q0;
    private Thread r0;
    private x s0;
    private boolean t0;
    private boolean u0;
    private boolean v0;
    private long w0;
    private boolean x0;
    private Runnable y0;
    private long z0;

    static {
        Logger var1 = j.a(CommandService.class);
        CommandService.B0 = var1;
        return;
    }

    public CommandService() {
        super();
        CommandService$d var1 = new CommandService$d(this);
        this.n0 = var1;
        Object var2 = new Object();
        this.q0 = var2;
        Looper var3 = Looper.getMainLooper();
        Handler var4 = new Handler(var3);
        this.A0 = var4;
        return;
    }

    private void L(a p0, ax.r6.i p1, k p2) {
        Object var1 = this.q.get(p1);
        if (var1 == null) {
        } else {
            if (p0 != null) {
            } else {
                if (this.X != null) {
                } else {
                    a var2 = var1.a();
                    if (var2 != null) {
                        a var3 = var1.a();
                    } else {
                    }
                }
            }
            if (0 != 0) {
                boolean var4 = 0.m();
                if (!var4) {
                    e var5 = 0.u();
                    FragmentManager var6 = var5.getSupportFragmentManager();
                    if (!var6.H) {
                        v.e0(var6, p2, "CommandDialog", true);
                        return;
                    } else {
                        if (0 == 0) { break; }
                        boolean var8 = 0.m();
                        if (!var8) { break; }
                        e var9 = 0.u();
                        if (!(var9 instanceof MainActivity)) { break; }
                        e var10 = 0.u();
                        FragmentManager var11 = var10.getSupportFragmentManager();
                        if (var11.H) { break; }
                        var1.e(p2);
                        boolean var12 = this.Z.add(p1);
                        Intent var13 = w.D(this, true);
                        this.startActivity(var13);
                        boolean var14 = t.L();
                        if (!var14) { break; }
                        f var15 = f.k(this);
                        CharSequence var16 = p2.m3(this);
                        CharSequence var17 = p2.l3(this);
                        Notification var18 = var15.c(this, var16, var17, true);
                        f var19 = f.k(this);
                        var19.m(102, var18);
                        return;
                    }
                }
            }
            b var20 = c.h();
            b var21 = var20.f();
            b var22 = var21.d("STARTOP2");
            b var23 = var22.l(var7);
            var23.h();
            var1.e(p2);
            boolean var24 = this.Z.add(p1);
            Intent var25 = w.t(this);
            this.startActivity(var25);
            b var27 = c.h();
            b var28 = var27.f();
            b var29 = var28.b("COMMAND SERVICE FILE PROGRESS");
            b var30 = var29.l(var26);
            var30.h();
            boolean var31 = t.L();
            if (var31) {
                f var32 = f.k(this);
                CharSequence var33 = p2.m3(this);
                CharSequence var34 = p2.l3(this);
                Notification var35 = var32.c(this, var33, var34, false);
                f var36 = f.k(this);
                var36.m(102, var35);
            }
        }
        return;
    }

    public static void M(n p0, Fragment p1, g p2, boolean p3, boolean p4) {
        g$c var1 = p2.g();
        if (var1 == g$c.X) {
            ax.r6.i var2 = p2.a();
            Intent var3 = CommandService.l(p0, p2);
            v.g0(p0, var3, true, p4);
            CommandService var4 = CommandService.q();
            if (var4 != null) {
                long var5 = var2.p();
                var4.F(var5, r4);
            } else {
                CommandService$a var8 = new CommandService$a(var2, p0, p1, p3);
                Intent var9 = CommandService.j(p0, true);
                boolean var10 = p0.bindService(var9, var8, 1);
                return;
            }
            if (!(p2 instanceof c0)) {
                b var11 = c.i(p0);
                b var12 = var11.f();
                b var13 = var12.b("START COMMAND SERVICE FOREGROUND");
                b var14 = var13.l(var6);
                Class var15 = p2.getClass();
                String var16 = var15.getName();
                String var17 = "command:".concat(var16);
                b var18 = var14.g(var17);
                var18.h();
            }
            c var19 = new c(var6);
            throw var19;
        }
        b var20 = c.h();
        b var21 = var20.b("INFO NOT FILLED!!!");
        b var22 = var21.j();
        Class var23 = p2.getClass();
        String var24 = var23.getName();
        StringBuilder var25 = new StringBuilder(var24);
        var25.append(" : ");
        g$c var26 = p2.g();
        String var27 = var26.name();
        var25.append(var27);
        String var28 = var25.toString();
        b var29 = var22.g(var28);
        var29.h();
        c var30 = new c("Command is not filled");
        throw var30;
    }

    private void O() {
        if (this.Y != null) {
            int var1 = this.Y.size();
            if (var1 > 0) {
                Resources var2 = this.getResources();
                int var3 = this.Y.size();
                Integer var4 = Integer.valueOf(var3);
                new Object[1][0] = var4;
                String var5 = var2.getString(2131952578, new Object[1]);
                int var6 = this.Y.size();
                if (0 < var6) {
                    Object var7 = this.Y.get(0);
                    u var8 = var7.w();
                    int var9 = var8.u();
                    u var10 = var7.w();
                    int var11 = var10.t();
                    continue;
                } else {
                    if (this.q0 == null) {
                    } else {
                    }
                    Notification var13 = this.k(var5, 0, true);
                    Context var14 = this.getApplicationContext();
                    f var15 = f.k(var14);
                    var15.m(100, var13);
                    return;
                    d.d("update_service_noti", var16);
                    return;
                }
                throw var12;
            }
        }
        return;
    }

    public static boolean a(CommandService p0) {
        return p0.t0;
    }

    public static CommandService b() {
        return CommandService.E0;
    }

    public static boolean c(CommandService p0) {
        return p0.u0;
    }

    public static long d() {
        return CommandService.C0;
    }

    public static long e(CommandService p0) {
        return p0.w0;
    }

    public static long f(CommandService p0, long p1) {
        p0.w0 = p1;
        return p1;
    }

    private void g() {
        Context var1 = this.getApplicationContext();
        f var2 = f.k(var1);
        var2.b(100);
        this.p0 = 0L;
        return;
    }

    public static Intent j(Context p0, boolean p1) {
        Intent var1 = new Intent(p0, CommandService.class);
        if (p1) {
            Intent var2 = var1.setAction("action.start_command");
        }
        return var1;
    }

    private Notification k(String p0, int p1, boolean p2) {
        Context var1 = this.getApplicationContext();
        f var2 = f.k(var1);
        Notification var3 = var2.d(this, p0, p1, p2);
        return var3;
    }

    public static Intent l(Context p0, g p1) {
        Intent var1 = new Intent(p0, CommandService.class);
        if (p1 != null) {
            Class var2 = p1.getClass();
            String var3 = var2.getName();
            Intent var4 = var1.putExtra("extra_command_class", var3);
            long var5 = p1.e();
            Intent var6 = var1.putExtra("extra_command_id", var5, r2);
        }
        return var1;
    }

    private void m() {
        if (!this.v0) {
            String var1 = this.getString(2131952486);
            Notification var2 = this.k(var1, 0, false);
            this.startForeground(100, var2);
            this.v0 = true;
            return;
            if (!this.x0) {
                int var3 = v.r(this);
                b var4 = c.i(this);
                b var5 = var4.f();
                b var6 = var5.b("Foreground not allowed : commandservice onbind");
                StringBuilder var7 = d.i("importance:", var3, ",started;");
                var7.append(this.t0);
                String var8 = var7.toString();
                b var9 = var6.g(var8);
                var9.h();
            }
        }
        return;
    }

    public static CommandService q() {
        return CommandService.E0;
    }

    private int r(ax.r6.i p0) {
        int var1 = this.Y.indexOf(p0);
        return var1;
        throw var2;
    }

    public static boolean x(ax.l6.i p0) {
        CommandService var1 = CommandService.q();
        if (var1 != null) {
            boolean var2 = var1.u(p0);
            return var2;
        }
        return false;
    }

    public static boolean y(o0 p0) {
        CommandService var1 = CommandService.q();
        if (var1 != null) {
            boolean var2 = var1.v(p0);
            return var2;
        }
        return false;
    }

    private void z(ax.r6.i p0, boolean p1) {
        Object var1 = this.q.get(p0);
        if (var1 != null) {
            d0 var2 = var1.c(true);
            d0 var3 = var1.c(false);
        } else {
            b var4 = c.h();
            b var5 = var4.d("COMS4");
            b var6 = var5.j();
            int var7 = p0.B();
            Integer var8 = Integer.valueOf(var7);
            b var9 = var6.g(var8);
            var9.h();
        }
        boolean var10 = this.Y.remove(p0);
        Object var11 = this.q.remove(p0);
        if (p1) {
            if (0 != 0) {
                0.B3(p0);
            }
            if (0 == 0) { break; }
            0.B3(p0);
        } else {
            if (0 != 0) {
                boolean var12 = 0.g1();
                if (var12) {
                    0.Q2();
                } else {
                    0.G3(true);
                }
            }
            if (0 != 0) {
                boolean var13 = 0.g1();
                if (var13) {
                    0.Q2();
                } else {
                    0.G3(true);
                }
            }
        }
        if (this.X != null) {
            this.X.X();
        }
        return;
        throw var14;
    }

    public void A(ax.r6.i p0) {
        this.z(p0, false);
        return;
    }

    public void B(ax.r6.i p0) {
        this.z(p0, true);
        return;
    }

    public void C(ax.r6.i p0) {
        Object var1 = this.q.get(p0);
        if (var1 != null) {
            d0 var2 = var1.c(true);
            d0 var3 = var1.c(false);
        } else {
            b var4 = c.h();
            b var5 = var4.d("COMS1:");
            b var6 = var5.j();
            int var7 = p0.B();
            Integer var8 = Integer.valueOf(var7);
            b var9 = var6.g(var8);
            var9.h();
        }
        if (0 != 0) {
            0.C3(p0);
        }
        if (0 != 0) {
            0.C3(p0);
        }
        return;
    }

    public void D(ax.r6.i p0) {
        Object var1 = this.q.get(p0);
        if (var1 != null) {
            d0 var2 = var1.c(true);
            d0 var3 = var1.c(false);
        } else {
            b var4 = c.h();
            b var5 = var4.d("COMS2:");
            b var6 = var5.j();
            int var7 = p0.B();
            Integer var8 = Integer.valueOf(var7);
            b var9 = var6.g(var8);
            var9.h();
        }
        if (0 != 0) {
            0.D3(p0);
        }
        if (0 != 0) {
            0.D3(p0);
        }
        if (this.X != null) {
            this.X.X();
        }
        this.O();
        return;
    }

    public void E(ax.r6.i p0, boolean p1) {
        Object var1 = this.q.get(p0);
        if (var1 != null) {
            d0 var2 = var1.c(true);
            d0 var3 = var1.c(false);
        } else {
            b var4 = c.h();
            b var5 = var4.d("COMS3");
            b var6 = var5.j();
            int var7 = p0.B();
            Integer var8 = Integer.valueOf(var7);
            b var9 = var6.g(var8);
            var9.h();
        }
        if (0 != 0) {
            0.E3(p0, p1);
        }
        if (0 != 0) {
            0.E3(p0, p1);
        }
        if (this.X != null) {
            int var10 = this.r(p0);
            this.X.Y(p0, var10, p1);
        }
        long var11 = SystemClock.uptimeMillis();
        if (!p1) {
            if (r4 > 0) {
            } else {
                return;
            }
        }
        this.p0 = var11;
        this.O();
        return;
    }

    public void F(long p0) {
        this.w0 = p0;
        if (this.y0 != null) {
            this.A0.removeCallbacks(this.y0);
        }
        CommandService$b var1 = new CommandService$b(this, p0, r5);
        this.y0 = var1;
        boolean var2 = this.A0.postDelayed(var1, 30000L, r2);
        return;
    }

    public void G(a p0) {
        ArrayList var1 = new ArrayList(this.Z);
        this.Z.clear();
        int var2 = var1.size();
        if (0 < var2) {
            Object var3 = var1.get(0);
            Object var4 = this.q.get(var3);
            if (var4 != null) {
                k var5 = var4.b();
                if (var5 != null) {
                    k var6 = var4.b();
                    this.L(p0, var3, var6);
                    var4.e(null);
                    continue;
                }
                b var7 = l.d("NULL PENDING DIALOG");
                Class var8 = var3.getClass();
                String var9 = var8.getName();
                String var10 = "command op:".concat(var9);
                b var11 = var7.g(var10);
                var11.h();
                continue;
            }
            if (var3 != null) {
                StringBuilder var12 = new StringBuilder("op:");
                int var13 = var3.B();
                var12.append(var13);
                String var14 = var12.toString();
            } else {
            }
            b var15 = c.h();
            b var16 = var15.f();
            b var17 = var16.b("NULL PENDING OPERATOR");
            b var18 = var17.g("null op");
            var18.h();
            continue;
        }
        int var19 = this.Z.size();
        if (var19 > 0) {
            StringBuilder var20 = new StringBuilder("statesaved:");
            boolean var21 = p0.m();
            var20.append(var21);
            String var22 = var20.toString();
            b var23 = c.h();
            b var24 = var23.b("Command Operator repended!?");
            b var25 = var24.j();
            b var26 = var25.g(var22);
            var26.h();
        }
        return;
    }

    public void H(FileProgressActivity p0) {
        if (this.X == p0) {
            this.X = null;
        }
        return;
    }

    public void I(a p0, ax.r6.i p1, boolean p2) {
        Object var1 = this.q.get(p1);
        e var2 = p0.u();
        FragmentManager var3 = var2.getSupportFragmentManager();
        if (!var3.H) {
            boolean var4 = p0.m();
            if (!var4) {
                i$d var5 = p1.z();
                if (var5 == i$d.Y) {
                    d0 var6 = d0.A3();
                    v.e0(var3, var6, "fileProgress", true);
                    var6.C3(p1);
                    var6.D3(p1);
                    if (p2) {
                        var1.f(true, var6);
                        return;
                    }
                    var1.f(false, var6);
                }
            }
        }
        return;
    }

    public void J(FileProgressActivity p0) {
        this.X = p0;
        return;
    }

    public void K(ax.r6.i p0, k p1) {
        this.L(null, p0, p1);
        return;
    }

    public void N(n p0, Fragment p1, ax.r6.i p2, boolean p3) {
        boolean var1 = p2.T();
        if (var1) {
            b var2 = c.h();
            b var3 = var2.d("COMMAND SERVICE OPERATOR START TWICE!!!!");
            Class var4 = p2.getClass();
            String var5 = var4.getSimpleName();
            b var6 = var3.g(var5);
            var6.h();
            return;
        }
        long var7 = p2.p();
        if (r4 >= 0) {
            this.i();
        }
        CommandService.C0 = var7;
        if ((p0 instanceof a)) {
        } else {
            if (p0 != null) {
                b var8 = c.h();
                b var9 = var8.d("START OPERATOR FROM UNKNOWN ACTIVITY");
                Class var10 = p0.getClass();
                String var11 = var10.getName();
                b var12 = var9.g(var11);
                var12.h();
            }
        }
        if (0 != 0) {
            if (p3) {
            } else {
            }
        }
        if (0 != 0) {
            d0 var13 = d0.A3();
        }
        boolean var14 = this.Y.add(p2);
        CommandService$c var15 = new CommandService$c(null, var13);
        Object var16 = this.q.put(p2, var15);
        boolean var17 = this.s0.b();
        if (!var17) {
            List var18 = p2.y();
            Iterator var19 = var18.iterator();
            boolean var20 = var19.hasNext();
            if (var20) {
                Object var21 = var19.next();
                ax.l6.i var22 = var21.d();
                boolean var23 = ax.l6.i.h0(var22);
                if (!var23) { continue; }
                this.s0.a();
            }
        }
        p2.p0(this);
        p2.v0(this.r0);
        if (0 != 0) {
            e var24 = 0.u();
            FragmentManager var25 = var24.getSupportFragmentManager();
            if (!var25.H) {
                boolean var26 = 0.m();
                if (var26) { break; }
                v.e0(var25, var13, "fileProgress", true);
            } else {
                var15.d(var13);
            }
            var15.d(var13);
            if (p1 != null) {
                if ((p1 instanceof j)) {
                    StringBuilder var28 = new StringBuilder("ActiveState :");
                    boolean var29 = p1.R3();
                    var28.append(var29);
                    String var30 = var28.toString();
                }
            }
            b var31 = c.h();
            b var32 = var31.d("STARTOP");
            b var33 = var32.l(var27);
            b var34 = var33.g(var30);
            var34.h();
        }
        if (this.X != null) {
            this.X.X();
        }
        return;
        throw var35;
    }

    public void h() {
        int var1 = this.Y.size();
        if (var1 == 0) {
            if (r5 == 0) {
                if (this.X != null) {
                    boolean var2 = this.X.isFinishing();
                    if (!var2) {
                        this.X.finish();
                    } else {
                        this.stopForeground(true);
                        this.v0 = false;
                        this.g();
                        this.stopSelf();
                        this.t0 = false;
                        this.O();
                        return;
                    }
                }
            }
        }
        throw var3;
    }

    public void i() {
        this.w0 = 0L;
        this.A0.removeCallbacks(this.y0);
        return;
    }

    public List n() {
        return this.Y;
    }

    public List o(o0 p0) {
        List var1 = this.p(p0, -1);
        return var1;
    }

    public IBinder onBind(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            boolean var2 = "action.start_command".equals(var1);
            if (var2) {
                this.m();
            }
        }
        return this.n0;
    }

    public void onCreate() {
        ArrayList var1 = new ArrayList();
        this.Y = var1;
        HashMap var2 = new HashMap();
        this.q = var2;
        ArrayList var3 = new ArrayList();
        this.Z = var3;
        int var4 = w.a(this, 0L, r1, "CommandService");
        this.o0 = var4;
        CommandService.E0 = this;
        Thread var5 = Thread.currentThread();
        this.r0 = var5;
        x var6 = new x(this, 3, "COMMAND_SERVICE");
        this.s0 = var6;
        long var7 = System.currentTimeMillis();
        this.z0 = var7;
        return;
    }

    public void onDestroy() {
        boolean var1 = w.d(this.o0);
        this.s0.c();
        super.onDestroy();
        CommandService.E0 = null;
        this.u0 = true;
        return;
    }

    public void onRebind(Intent p0) {
        if (p0 != null) {
            String var1 = p0.getAction();
            boolean var2 = "action.start_command".equals(var1);
            if (var2) {
                this.m();
            }
        }
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        if (p0 != null) {
            long var1 = p0.getLongExtra("extra_command_id", -1L, r3);
            if (r5 <= 0) {
                String var2 = p0.getStringExtra("extra_command_class");
                StringBuilder var3 = new StringBuilder("command cls:");
                var3.append(var2);
                var3.append(",id:");
                var3.append(var1, -1L);
                var3.append(",lastop:");
                var3.append(CommandService.C0, r8);
                var3.append(",lastsvc:");
                var3.append(CommandService.D0, r8);
                String var4 = var3.toString();
                Exception var5 = new Exception(var4);
                d.d("CommandServiceStartLater", var5);
            } else {
                CommandService.D0 = var1;
                this.x0 = false;
                this.t0 = true;
                String var6 = this.getString(2131952486);
                Notification var7 = this.k(var6, 0, false);
                this.startForeground(100, var7);
                this.v0 = true;
            }
        }
        String var8 = p0.getStringExtra("extra_command_class");
        if (var8 != null) {
            String var9 = c0.class.getName();
            boolean var10 = var8.equals(var9);
            if (var10) {
                this.x0 = true;
            } else {
                b var11 = c.i(this);
                b var12 = var11.f();
                b var13 = var12.b("Foreground not allowed : command service");
                StringBuilder var14 = new StringBuilder("command class:");
                var14.append(var8);
                String var15 = var14.toString();
                b var16 = var13.g(var15);
                var16.h();
            }
        }
        return 2;
    }

    public void onTimeout(int p0, int p1) {
        super.onTimeout(p0, p1);
        this.stopForeground(1);
        if (this.Y != null) {
            StringBuilder var1 = new StringBuilder();
            int var2 = this.Y.size();
            if (0 < var2) {
                Object var3 = this.Y.get(0);
                if (1 != 0) {
                } else {
                    var1.append(",");
                }
                int var4 = var3.B();
                var1.append(var4);
                continue;
            } else {
                String var6 = var1.toString();
            }
            throw var5;
        }
        StringBuilder var7 = l.m("CommandServiceTimeout : ", "null", ":");
        long var8 = System.currentTimeMillis();
        var7.append((var8 - this.z0), ":");
        String var9 = var7.toString();
        Exception var10 = new Exception(var9);
        d.d("Command service timeout", var10);
        return;
    }

    public boolean onUnbind(Intent p0) {
        return true;
    }

    public List p(o0 p0, int p1) {
        ArrayList var1 = new ArrayList();
        int var2 = this.Y.size();
        if (0 < var2) {
            Object var3 = this.Y.get(0);
            if (p1 != -1) {
                int var4 = var3.B();
                if (var4 != p1) { continue; }
            } else {
                List var6 = var3.y();
                boolean var7 = var6.contains(p0);
                if (!var7) { continue; }
                boolean var8 = var1.add(var3);
                continue;
                return var1;
            }
        }
        throw var5;
    }

    public long s() {
        return this.w0;
    }

    public boolean t() {
        return this.v0;
    }

    public boolean u(ax.l6.i p0) {
        int var1 = this.Y.size();
        if (0 < var1) {
            Object var2 = this.Y.get(0);
            List var3 = var2.y();
            Iterator var4 = var3.iterator();
            boolean var5 = var4.hasNext();
            if (!var5) { continue; }
            Object var6 = var4.next();
            ax.l6.i var7 = var6.d();
            if (var7 != p0) { continue; }
            return true;
        } else {
            return false;
        }
        throw var8;
    }

    public boolean v(o0 p0) {
        int var1 = this.Y.size();
        if (0 < var1) {
            Object var2 = this.Y.get(0);
            List var3 = var2.y();
            boolean var4 = var3.contains(p0);
            if (!var4) { continue; }
            return true;
        } else {
            return false;
        }
        throw var5;
    }

    public boolean w() {
        return this.t0;
    }
}
