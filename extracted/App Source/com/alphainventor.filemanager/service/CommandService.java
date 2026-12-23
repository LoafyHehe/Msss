// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
import ax.l6.i;
import ax.m6.a;
import ax.q7.x;
import ax.r6.g;
import ax.r6.i;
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
        CommandService$d var2 = new CommandService$d(this);
        this.n0 = var2;
        Object var4 = new Object();
        this.q0 = var4;
        Looper var6 = Looper.getMainLooper();
        Handler var7 = new Handler(var6);
        this.A0 = var7;
        return;
    }

    private void L(a p0, i p1, k p2) {
        Object var1 = this.q.get(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        if (this.X == null || this.X == 0) {
            // jump to target [offset 3]
        }
        a var11 = var1.a();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 7]
        }
        a var15 = var1.a();
        if (0 == null || 0 == 0) {
            // jump to target [offset 28]
        }
        boolean var19 = 0.m();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 22]
        }
        e var23 = 0.u();
        FragmentManager var24 = var23.getSupportFragmentManager();
        if (var24.H != null && var24.H != 0) {
            // jump to target [offset 10]
        }
        v.e0(var24, p2, "CommandDialog", 1);
        return;
        if ("CommandDialog" == null || "CommandDialog" == 0) {
            // jump to target [offset 94]
        }
        boolean var33 = "CommandDialog".m();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 88]
        }
        e var37 = "CommandDialog".u();
        if ((var37 instanceof MainActivity) == null || (var37 instanceof MainActivity) == 0) {
            // jump to target [offset 80]
        }
        e var41 = "CommandDialog".u();
        FragmentManager var42 = var41.getSupportFragmentManager();
        if (var42.H != null && var42.H != 0) {
            // jump to target [offset 68]
        }
        var1.e(p2);
        boolean var47 = this.Z.add(p1);
        Intent var48 = w.D(this, 1);
        this.startActivity(var48);
        boolean var50 = t.L();
        if (var50 == null || var50 == 0) {
            // jump to target [offset 115]
        }
        f var54 = f.k(this);
        CharSequence var55 = p2.m3(this);
        CharSequence var56 = p2.l3(this);
        Notification var57 = var54.c(this, var55, var56, 1);
        f var58 = f.k(this);
        var58.m(102, var57);
        return;
        b var61 = c.h();
        b var62 = var61.f();
        b var63 = var62.d("STARTOP2");
        b var64 = var63.l(var57);
        var64.h();
        var1.e(p2);
        boolean var67 = this.Z.add(p1);
        Intent var68 = w.t(this);
        this.startActivity(var68);
        b var70 = c.h();
        b var71 = var70.f();
        b var72 = var71.b("COMMAND SERVICE FILE PROGRESS");
        b var73 = var72.l(var68);
        var73.h();
        boolean var75 = t.L();
        if (var75 == null || var75 == 0) {
            // jump to target [offset 26]
        }
        f var79 = f.k(this);
        CharSequence var80 = p2.m3(this);
        CharSequence var81 = p2.l3(this);
        Notification var82 = var79.c(this, var80, var81, 0);
        f var83 = f.k(this);
        var83.m(102, var82);
        return;
    }

    public static void M(n p0, Fragment p1, g p2, boolean p3, boolean p4) {
        g$c var1 = p2.g();
        if (var1 != g$c.X) {
            // jump to target [offset 94]
        }
        i var5 = p2.a();
        Intent var6 = CommandService.l(p0, p2);
        v.g0(p0, var6, 1, p4);
        CommandService var8 = CommandService.q();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        long var12 = var5.p();
        var8.F(var12, r4);
        CommandService$a var14 = new CommandService$a(var5, p0, p1, p3);
        Intent var15 = CommandService.j(p0, 1);
        boolean var16 = p0.bindService(var15, var14, 1);
        return;
        if ((p2 instanceof c0) != null && (p2 instanceof c0) != 0) {
            // jump to target [offset 41]
        }
        b var21 = c.i(p0);
        b var22 = var21.f();
        b var23 = var22.b("START COMMAND SERVICE FOREGROUND");
        b var24 = var23.l(var15);
        Class var25 = p2.getClass();
        String var26 = var25.getName();
        String var27 = "command:".concat(var26);
        b var28 = var24.g(var27);
        var28.h();
        c var30 = new c(var15);
        throw var30;
        b var32 = c.h();
        b var33 = var32.b("INFO NOT FILLED!!!");
        b var34 = var33.j();
        Class var35 = var27.getClass();
        String var36 = var35.getName();
        StringBuilder var37 = new StringBuilder(var36);
        StringBuilder var38 = var37.append(" : ");
        g$c var39 = var27.g();
        String var40 = var39.name();
        StringBuilder var41 = var37.append(var40);
        String var42 = var37.toString();
        b var43 = var34.g(var42);
        var43.h();
        c var45 = new c("Command is not filled");
        throw var45;
    }

    private void O() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 127]
        }
        int var4 = this.Y.size();
        if (var4 <= 0) {
            // jump to target [offset 121]
        }
        Resources var8 = this.getResources();
        int var9 = this.Y.size();
        Integer var10 = Integer.valueOf(var9);
        new Object[1][0] = var10;
        String var12 = var8.getString(2131952578, new Object[1]);
        int var13 = this.Y.size();
        if (0 >= var13) {
            // jump to target [offset 38]
        }
        Object var17 = this.Y.get(0);
        u var18 = var17.w();
        int var19 = var18.u();
        u var20 = var17.w();
        int var21 = var20.t();
        if (this.q0 != null && this.q0 != 0) {
            // jump to target [offset 4]
        }
        Notification var25 = this.k(var12, 0, 1);
        Context var26 = this.getApplicationContext();
        f var27 = f.k(var26);
        var27.m(100, var25);
        return;
        d.d("update_service_noti", var25);
        return;
        throw var25;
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
        if (p1 == null || p1 == 0) {
            // jump to target [offset 7]
        }
        Intent var5 = var1.setAction("action.start_command");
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
        if (p1 == null || p1 == 0) {
            // jump to target [offset 24]
        }
        Class var5 = p1.getClass();
        String var6 = var5.getName();
        Intent var7 = var1.putExtra("extra_command_class", var6);
        long var8 = p1.e();
        Intent var9 = var1.putExtra("extra_command_id", var8, r2);
        return var1;
    }

    private void m() {
        if (this.v0 != null && this.v0 != 0) {
            // jump to target [offset 70]
        }
        String var4 = this.getString(2131952486);
        Notification var5 = this.k(var4, 0, 0);
        this.startForeground(100, var5);
        this.v0 = 1;
        return;
        if (this.x0 != null && this.x0 != 0) {
            // jump to target [offset 44]
        }
        int var12 = v.r(this);
        b var13 = c.i(this);
        b var14 = var13.f();
        b var15 = var14.b("Foreground not allowed : commandservice onbind");
        StringBuilder var16 = d.i("importance:", var12, ",started;");
        StringBuilder var17 = var16.append(this.t0);
        String var18 = var16.toString();
        b var19 = var15.g(var18);
        var19.h();
        return;
    }

    public static CommandService q() {
        return CommandService.E0;
    }

    private int r(i p0) {
        int var1 = this.Y.indexOf(p0);
        return var1;
        throw var1;
    }

    public static boolean x(i p0) {
        CommandService var1 = CommandService.q();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        boolean var5 = var1.u(p0);
        return var5;
        return 0;
    }

    public static boolean y(o0 p0) {
        CommandService var1 = CommandService.q();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        boolean var5 = var1.v(p0);
        return var5;
        return 0;
    }

    private void z(i p0, boolean p1) {
        Object var1 = this.q.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        d0 var5 = var1.c(1);
        d0 var6 = var1.c(0);
        b var7 = c.h();
        b var8 = var7.d("COMS4");
        b var9 = var8.j();
        int var10 = p0.B();
        Integer var11 = Integer.valueOf(var10);
        b var12 = var9.g(var11);
        var12.h();
        boolean var14 = this.Y.remove(p0);
        Object var15 = this.q.remove(p0);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 13]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.B3(p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 36]
        }
        0.B3(p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 15]
        }
        boolean var30 = 0.g1();
        if (var30 == null || var30 == 0) {
            // jump to target [offset 6]
        }
        0.Q2();
        0.G3(1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 15]
        }
        boolean var39 = 0.g1();
        if (var39 == null || var39 == 0) {
            // jump to target [offset 6]
        }
        0.Q2();
        0.G3(1);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        this.X.X();
        return;
        throw this.X;
    }

    public void A(i p0) {
        this.z(p0, 0);
        return;
    }

    public void B(i p0) {
        this.z(p0, 1);
        return;
    }

    public void C(i p0) {
        Object var1 = this.q.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        d0 var5 = var1.c(1);
        d0 var6 = var1.c(0);
        b var7 = c.h();
        b var8 = var7.d("COMS1:");
        b var9 = var8.j();
        int var10 = p0.B();
        Integer var11 = Integer.valueOf(var10);
        b var12 = var9.g(var11);
        var12.h();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.C3(p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.C3(p0);
        return;
    }

    public void D(i p0) {
        Object var1 = this.q.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        d0 var5 = var1.c(1);
        d0 var6 = var1.c(0);
        b var7 = c.h();
        b var8 = var7.d("COMS2:");
        b var9 = var8.j();
        int var10 = p0.B();
        Integer var11 = Integer.valueOf(var10);
        b var12 = var9.g(var11);
        var12.h();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.D3(p0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.D3(p0);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        this.X.X();
        this.O();
        return;
    }

    public void E(i p0, boolean p1) {
        Object var1 = this.q.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        d0 var5 = var1.c(1);
        d0 var6 = var1.c(0);
        b var7 = c.h();
        b var8 = var7.d("COMS3");
        b var9 = var8.j();
        int var10 = p0.B();
        Integer var11 = Integer.valueOf(var10);
        b var12 = var9.g(var11);
        var12.h();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.E3(p0, p1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.E3(p0, p1);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 9]
        }
        int var25 = this.r(p0);
        this.X.Y(p0, var25, p1);
        long var27 = SystemClock.uptimeMillis();
        if (p1 != null && p1 != 0) {
            // jump to target [offset 14]
        }
        if (r4 <= 0) {
            // jump to target [offset 3]
        }
        return;
        this.p0 = var27;
        this.O();
        return;
    }

    public void F(long p0) {
        this.w0 = p0;
        if (this.y0 == null || this.y0 == 0) {
            // jump to target [offset 7]
        }
        this.A0.removeCallbacks(this.y0);
        CommandService$b var6 = new CommandService$b(this, p0, r5);
        this.y0 = var6;
        boolean var8 = this.A0.postDelayed(var6, 30000L, r2);
        return;
    }

    public void G(a p0) {
        ArrayList var1 = new ArrayList(this.Z);
        this.Z.clear();
        int var3 = var1.size();
        if (0 >= var3) {
            // jump to target [offset 111]
        }
        Object var7 = var1.get(0);
        Object var8 = this.q.get(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 48]
        }
        k var12 = var8.b();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 14]
        }
        k var16 = var8.b();
        this.L(p0, var7, var16);
        var8.e(0);
        b var19 = l.d("NULL PENDING DIALOG");
        Class var20 = 0.getClass();
        String var21 = var20.getName();
        String var22 = "command op:".concat(var21);
        b var23 = var19.g(var22);
        var23.h();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 21]
        }
        StringBuilder var28 = new StringBuilder("op:");
        int var29 = var23.B();
        StringBuilder var30 = var28.append(var29);
        String var31 = var28.toString();
        b var32 = c.h();
        b var33 = var32.f();
        b var34 = var33.b("NULL PENDING OPERATOR");
        b var35 = var34.g("null op");
        var35.h();
        int var37 = this.Z.size();
        if (var37 <= 0) {
            // jump to target [offset 41]
        }
        StringBuilder var41 = new StringBuilder("statesaved:");
        boolean var42 = p0.m();
        StringBuilder var43 = var41.append(var42);
        String var44 = var41.toString();
        b var45 = c.h();
        b var46 = var45.b("Command Operator repended!?");
        b var47 = var46.j();
        b var48 = var47.g(var44);
        var48.h();
        return;
    }

    public void H(FileProgressActivity p0) {
        if (this.X != p0) {
            // jump to target [offset 5]
        }
        this.X = 0;
        return;
    }

    public void I(a p0, i p1, boolean p2) {
        Object var1 = this.q.get(p1);
        e var2 = p0.u();
        FragmentManager var3 = var2.getSupportFragmentManager();
        if (var3.H != null && var3.H != 0) {
            // jump to target [offset 42]
        }
        boolean var7 = p0.m();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 36]
        }
        i$d var11 = p1.z();
        if (var11 != i$d.Y) {
            // jump to target [offset 28]
        }
        d0 var15 = d0.A3();
        v.e0(var3, var15, "fileProgress", 1);
        var15.C3(p1);
        var15.D3(p1);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 6]
        }
        var1.f(1, var15);
        return;
        var1.f(0, var15);
        return;
    }

    public void J(FileProgressActivity p0) {
        this.X = p0;
        return;
    }

    public void K(i p0, k p1) {
        this.L(0, p0, p1);
        return;
    }

    public void N(n p0, Fragment p1, i p2, boolean p3) {
        boolean var1 = p2.T();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 28]
        }
        b var5 = c.h();
        b var6 = var5.d("COMMAND SERVICE OPERATOR START TWICE!!!!");
        Class var7 = p2.getClass();
        String var8 = var7.getSimpleName();
        b var9 = var6.g(var8);
        var9.h();
        return;
        long var12 = p2.p();
        if (r4 < 0) {
            // jump to target [offset 5]
        }
        this.i();
        CommandService.C0 = var12;
        if ((var9 instanceof a) == null || (var9 instanceof a) == 0) {
            // jump to target [offset 5]
        }
        if (var9 == null || var9 == 0) {
            // jump to target [offset 27]
        }
        b var24 = c.h();
        b var25 = var24.d("START OPERATOR FROM UNKNOWN ACTIVITY");
        Class var26 = var9.getClass();
        String var27 = var26.getName();
        b var28 = var25.g(var27);
        var28.h();
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        if (p3 == null || p3 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        d0 var39 = d0.A3();
        boolean var40 = this.Y.add(p2);
        CommandService$c var41 = new CommandService$c(0, var39);
        Object var42 = this.q.put(p2, var41);
        boolean var43 = this.s0.b();
        if (var43 != null && var43 != 0) {
            // jump to target [offset 37]
        }
        List var47 = p2.y();
        Iterator var48 = var47.iterator();
        boolean var49 = var48.hasNext();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 23]
        }
        Object var53 = var48.next();
        i var54 = var53.d();
        boolean var55 = i.h0(var54);
        if (var55 == null || var55 == 0) {
            // jump to target [offset -20]
        }
        this.s0.a();
        p2.p0(this);
        p2.v0(this.r0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 84]
        }
        e var65 = 0.u();
        FragmentManager var66 = var65.getSupportFragmentManager();
        if (var66.H != null && var66.H != 0) {
            // jump to target [offset 16]
        }
        boolean var70 = 0.m();
        if (var70 != null && var70 != 0) {
            // jump to target [offset 66]
        }
        v.e0(var66, var39, "fileProgress", 1);
        var41.d(var39);
        var41.d(var39);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 26]
        }
        if ((var8 instanceof j) == null || (var8 instanceof j) == 0) {
            // jump to target [offset 22]
        }
        StringBuilder var83 = new StringBuilder("ActiveState :");
        boolean var84 = var8.R3();
        StringBuilder var85 = var83.append(var84);
        String var86 = var83.toString();
        b var87 = c.h();
        b var88 = var87.d("STARTOP");
        b var89 = var88.l("fileProgress");
        b var90 = var89.g(var86);
        var90.h();
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        this.X.X();
        return;
        throw this.X;
    }

    public void h() {
        int var1 = this.Y.size();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 44]
        }
        if (r5 != null && r5 != 0) {
            // jump to target [offset 36]
        }
        if (this.X == null || this.X == 0) {
            // jump to target [offset 16]
        }
        boolean var11 = this.X.isFinishing();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 10]
        }
        this.X.finish();
        this.stopForeground(1);
        this.v0 = 0;
        this.g();
        this.stopSelf();
        this.t0 = 0;
        this.O();
        return;
        throw 0;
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
        if (p0 == null || p0 == 0) {
            // jump to target [offset 17]
        }
        String var4 = p0.getAction();
        boolean var5 = "action.start_command".equals(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        this.m();
        return this.n0;
    }

    public void onCreate() {
        ArrayList var1 = new ArrayList();
        this.Y = var1;
        HashMap var3 = new HashMap();
        this.q = var3;
        ArrayList var5 = new ArrayList();
        this.Z = var5;
        int var7 = w.a(this, 0L, r1, "CommandService");
        this.o0 = var7;
        CommandService.E0 = this;
        Thread var10 = Thread.currentThread();
        this.r0 = var10;
        x var12 = new x(this, 3, "COMMAND_SERVICE");
        this.s0 = var12;
        long var14 = System.currentTimeMillis();
        this.z0 = var14;
        return;
    }

    public void onDestroy() {
        boolean var1 = w.d(this.o0);
        this.s0.c();
        super.onDestroy();
        CommandService.E0 = 0;
        this.u0 = 1;
        return;
    }

    public void onRebind(Intent p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 17]
        }
        String var4 = p0.getAction();
        boolean var5 = "action.start_command".equals(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        this.m();
        return;
    }

    public int onStartCommand(Intent p0, int p1, int p2) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 75]
        }
        long var4 = p0.getLongExtra("extra_command_id", -1L, r3);
        if (r5 > 0) {
            // jump to target [offset 59]
        }
        String var8 = p0.getStringExtra("extra_command_class");
        StringBuilder var9 = new StringBuilder("command cls:");
        StringBuilder var10 = var9.append(var8);
        StringBuilder var11 = var9.append(",id:");
        StringBuilder var12 = var9.append(var4, -1L);
        StringBuilder var13 = var9.append(",lastop:");
        StringBuilder var14 = var9.append(CommandService.C0, r8);
        StringBuilder var15 = var9.append(",lastsvc:");
        StringBuilder var16 = var9.append(CommandService.D0, r8);
        String var17 = var9.toString();
        Exception var18 = new Exception(var17);
        d.d("CommandServiceStartLater", var18);
        CommandService.D0 = var4;
        this.x0 = 0;
        this.t0 = 1;
        String var23 = this.getString(2131952486);
        Notification var24 = this.k(var23, 0, 0);
        this.startForeground(100, var24);
        this.v0 = 1;
        String var27 = p0.getStringExtra("extra_command_class");
        if (var27 == null || var27 == 0) {
            // jump to target [offset 17]
        }
        String var31 = c0.class.getName();
        boolean var32 = var27.equals(var31);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 5]
        }
        this.x0 = 1;
        b var37 = c.i(this);
        b var38 = var37.f();
        b var39 = var38.b("Foreground not allowed : command service");
        StringBuilder var40 = new StringBuilder("command class:");
        StringBuilder var41 = var40.append(var27);
        String var42 = var40.toString();
        b var43 = var39.g(var42);
        var43.h();
        return 2;
    }

    public void onTimeout(int p0, int p1) {
        super.onTimeout(p0, p1);
        this.stopForeground(1);
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 55]
        }
        StringBuilder var6 = new StringBuilder();
        int var7 = this.Y.size();
        if (0 >= var7) {
            // jump to target [offset 29]
        }
        Object var11 = this.Y.get(0);
        if (1 == null || 1 == 0) {
            // jump to target [offset 4]
        }
        StringBuilder var15 = var6.append(",");
        int var16 = var11.B();
        StringBuilder var17 = var6.append(var16);
        String var18 = var6.toString();
        throw var18;
        StringBuilder var20 = l.m("CommandServiceTimeout : ", "null", ":");
        long var21 = System.currentTimeMillis();
        StringBuilder var22 = var20.append(var21, ":");
        String var23 = var20.toString();
        Exception var24 = new Exception(var23);
        d.d("Command service timeout", var24);
        return;
    }

    public boolean onUnbind(Intent p0) {
        return 1;
    }

    public List p(o0 p0, int p1) {
        ArrayList var1 = new ArrayList();
        int var2 = this.Y.size();
        if (0 >= var2) {
            // jump to target [offset 36]
        }
        Object var6 = this.Y.get(0);
        if (p1 == -1) {
            // jump to target [offset 11]
        }
        int var10 = var6.B();
        if (var10 != p1) {
            // jump to target [offset -17]
        }
        List var14 = var6.y();
        boolean var15 = var14.contains(p0);
        if (var15 == null || var15 == 0) {
            // jump to target [offset -30]
        }
        boolean var19 = var1.add(var6);
        return var1;
        throw p0;
    }

    public long s() {
        return this.w0;
    }

    public boolean t() {
        return this.v0;
    }

    public boolean u(i p0) {
        int var1 = this.Y.size();
        if (0 >= var1) {
            // jump to target [offset 41]
        }
        Object var5 = this.Y.get(0);
        List var6 = var5.y();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset -22]
        }
        Object var12 = var7.next();
        i var13 = var12.d();
        if (var13 != p0) {
            // jump to target [offset -16]
        }
        return 1;
        return 0;
        throw 1;
    }

    public boolean v(o0 p0) {
        int var1 = this.Y.size();
        if (0 >= var1) {
            // jump to target [offset 25]
        }
        Object var5 = this.Y.get(0);
        List var6 = var5.y();
        boolean var7 = var6.contains(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -18]
        }
        return 1;
        return 0;
        throw 1;
    }

    public boolean w() {
        return this.t0;
    }
}
