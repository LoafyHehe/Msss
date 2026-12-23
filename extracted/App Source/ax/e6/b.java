// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e6.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e6;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.foreground.SystemForegroundService;
import ax.b6.c;
import ax.b6.d;
import ax.f6.p;
import ax.i6.a;
import ax.w5.e;
import ax.x5.c;
import ax.x5.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

public final class b implements c, c {

    public static final String s0;
    public final a X;
    public final Object Y;
    public p Z;
    public final LinkedHashMap n0;
    public final HashMap o0;
    public final HashSet p0;
    public final y q;
    public final d q0;
    public SystemForegroundService r0;

    static {
        String var1 = g.g("SystemFgDispatcher");
        b.s0 = var1;
        return;
    }

    public b(Context p0) {
        new Object();
        new Object();
        new Object().Y = new Object();
        y var4 = y.c(p0);
        new Object().q = var4;
        new Object().X = var4.d;
        new Object().Z = 0;
        new LinkedHashMap();
        new Object().n0 = new LinkedHashMap();
        new HashSet();
        new Object().p0 = new HashSet();
        new HashMap();
        new Object().o0 = new HashMap();
        new d(var4.j, new Object());
        new Object().q0 = new d(var4.j, new Object());
        var4.f.b(new Object());
        return;
    }

    public static Intent b(Context p0, p p1, e p2) {
        new Intent(p0, SystemForegroundService.class);
        Intent var2 = new Intent(p0, SystemForegroundService.class).setAction("ACTION_NOTIFY");
        Intent var3 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_NOTIFICATION_ID", p2.a);
        Intent var4 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_FOREGROUND_SERVICE_TYPE", p2.b);
        Intent var5 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_NOTIFICATION", p2.c);
        Intent var6 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_WORKSPEC_ID", p1.a);
        Intent var7 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_GENERATION", p1.b);
        return new Intent(p0, SystemForegroundService.class);
    }

    public static Intent c(Context p0, p p1, e p2) {
        new Intent(p0, SystemForegroundService.class);
        Intent var2 = new Intent(p0, SystemForegroundService.class).setAction("ACTION_START_FOREGROUND");
        Intent var3 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_WORKSPEC_ID", p1.a);
        Intent var4 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_GENERATION", p1.b);
        Intent var5 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_NOTIFICATION_ID", p2.a);
        Intent var6 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_FOREGROUND_SERVICE_TYPE", p2.b);
        Intent var7 = new Intent(p0, SystemForegroundService.class).putExtra("KEY_NOTIFICATION", p2.c);
        return new Intent(p0, SystemForegroundService.class);
    }

    public final void a(p p0, boolean p1) {
        Object var1 = this.o0.remove(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        boolean var5 = this.p0.remove(var1);
        if (0 == null || 0 == 0) {
            // jump to target [offset 9]
        }
        this.q0.d(this.p0);
        Object var10 = this.n0.remove(p0);
        boolean var11 = p0.equals(this.Z);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 89]
        }
        int var15 = this.n0.size();
        if (var15 <= 0) {
            // jump to target [offset 81]
        }
        Set var19 = this.n0.entrySet();
        Iterator var20 = var19.iterator();
        Object var21 = var20.next();
        boolean var22 = var20.hasNext();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 9]
        }
        Object var26 = var20.next();
        Object var27 = var26.getKey();
        this.Z = var27;
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 40]
        }
        Object var32 = var26.getValue();
        new a(this.r0, var32.a, var32.c, var32.b);
        boolean var34 = this.r0.X.post(new a(this.r0, var32.a, var32.c, var32.b));
        new d(this.r0, var32.a, 0);
        boolean var36 = this.r0.X.post(new d(this.r0, var32.a, 0));
        if (var10 == null || var10 == 0) {
            // jump to target [offset 59]
        }
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 57]
        }
        g var43 = g.e();
        new StringBuilder("Removing Notification (id: ");
        StringBuilder var45 = new StringBuilder("Removing Notification (id: ").append(var10.a);
        StringBuilder var46 = new StringBuilder("Removing Notification (id: ").append(", workSpecId: ");
        StringBuilder var47 = new StringBuilder("Removing Notification (id: ").append(p0);
        StringBuilder var48 = new StringBuilder("Removing Notification (id: ").append(", notificationType: ");
        StringBuilder var49 = new StringBuilder("Removing Notification (id: ").append(var10.b);
        String var50 = new StringBuilder("Removing Notification (id: ").toString();
        var43.a(b.s0, var50);
        new d(this.r0, var10.a, 0);
        boolean var53 = this.r0.X.post(new d(this.r0, var10.a, 0));
        return;
        throw var10.a;
    }

    public final void d(Intent p0) {
        int var1 = p0.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int var2 = p0.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String var3 = p0.getStringExtra("KEY_WORKSPEC_ID");
        int var4 = p0.getIntExtra("KEY_GENERATION", 0);
        new p(var3, var4);
        Parcelable var6 = p0.getParcelableExtra("KEY_NOTIFICATION");
        g var7 = g.e();
        new StringBuilder("Notifying with (id:");
        StringBuilder var9 = new StringBuilder("Notifying with (id:").append(var1);
        StringBuilder var10 = new StringBuilder("Notifying with (id:").append(", workSpecId: ");
        StringBuilder var11 = new StringBuilder("Notifying with (id:").append(var3);
        StringBuilder var12 = new StringBuilder("Notifying with (id:").append(", notificationType :");
        StringBuilder var13 = new StringBuilder("Notifying with (id:").append(var2);
        StringBuilder var14 = new StringBuilder("Notifying with (id:").append(")");
        String var15 = new StringBuilder("Notifying with (id:").toString();
        var7.a(b.s0, var15);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 111]
        }
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 107]
        }
        new e(var1, var6, var2);
        Object var24 = this.n0.put(new p(var3, var4), new e(var1, var6, var2));
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 17]
        }
        this.Z = new p(var3, var4);
        new a(this.r0, var1, var6, var2);
        boolean var30 = this.r0.X.post(new a(this.r0, var1, var6, var2));
        return;
        new c(this.r0, var1, var6);
        boolean var33 = this.r0.X.post(new c(this.r0, var1, var6));
        if (var2 == null || var2 == 0) {
            // jump to target [offset 64]
        }
        if (Build$VERSION.SDK_INT < 29) {
            // jump to target [offset 58]
        }
        Set var40 = new a(this.r0, var1, var6, var2).entrySet();
        Iterator var41 = var40.iterator();
        boolean var42 = var41.hasNext();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 18]
        }
        Object var46 = var41.next();
        Object var47 = var46.getValue();
        Object var48 = new a(this.r0, var1, var6, var2).get(this.Z);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 18]
        }
        new a(this.r0, var48.a, var48.c, this.r0);
        boolean var53 = this.r0.X.post(new a(this.r0, var48.a, var48.c, this.r0));
        return;
    }

    public final void e(ArrayList p0) {
        boolean var1 = p0.isEmpty();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 65]
        }
        int var5 = p0.size();
        if (0 >= var5) {
            // jump to target [offset 58]
        }
        Object var9 = p0.get(0);
        g var10 = g.e();
        new StringBuilder("Constraints unmet for WorkSpec ");
        StringBuilder var12 = new StringBuilder("Constraints unmet for WorkSpec ").append(var9.a);
        String var13 = new StringBuilder("Constraints unmet for WorkSpec ").toString();
        var10.a(b.s0, var13);
        p var15 = b.c(var9);
        new s(var15);
        new q(this.q, new s(var15), 1);
        this.q.d.a(new q(this.q, new s(var15), 1));
        return;
    }

    public final void f(List p0) {
        return;
    }

    public final void g() {
        this.r0 = 0;
        this.q0.e();
        this.q.f.g(this);
        return;
        throw this.q0;
    }
}
