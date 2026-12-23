// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import ax.i6.b;

public abstract class f extends i {

    public final e f;

    public f(Context p0, b p1) {
        super(p0, p1);
        e var2 = new e(this);
        this.f = var2;
        return;
    }

    public final void d() {
        g var1 = g.e();
        Class var2 = this.getClass();
        String var3 = var2.getSimpleName();
        String var4 = var3.concat(": registering receiver");
        var1.a(g.a, var4);
        IntentFilter var6 = this.f();
        Intent var7 = this.b.registerReceiver(this.f, var6);
        return;
    }

    public final void e() {
        g var1 = g.e();
        Class var2 = this.getClass();
        String var3 = var2.getSimpleName();
        String var4 = var3.concat(": unregistering receiver");
        var1.a(g.a, var4);
        this.b.unregisterReceiver(this.f);
        return;
    }

    public IntentFilter f() {
        IntentFilter var1 = new IntentFilter();
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 13]
        }
        var1.addAction("android.os.action.CHARGING");
        var1.addAction("android.os.action.DISCHARGING");
        return var1;
        var1.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        var1.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        return var1;
    }

    public void g(Intent p0) {
        String var1 = p0.getAction();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        g var5 = g.e();
        String var6 = "Received ".concat(var1);
        var5.a(b.a, var6);
        int var8 = var1.hashCode();
        boolean var9 = var1.equals("android.intent.action.ACTION_POWER_CONNECTED");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        this.c(Boolean.TRUE);
        return;
        boolean var15 = Boolean.TRUE.equals("android.os.action.CHARGING");
        if (var15 != null && var15 != 0) {
            // jump to target [offset 3]
        }
        this.c(Boolean.TRUE);
        return;
        boolean var21 = Boolean.TRUE.equals("android.os.action.DISCHARGING");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        this.c(Boolean.FALSE);
        return;
        boolean var27 = Boolean.FALSE.equals("android.intent.action.ACTION_POWER_DISCONNECTED");
        if (var27 != null && var27 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.c(Boolean.FALSE);
        return;
    }
}
