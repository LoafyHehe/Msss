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
        e var1 = new e(this);
        this.f = var1;
        return;
    }

    public final void d() {
        g var1 = g.e();
        Class var2 = this.getClass();
        String var3 = var2.getSimpleName();
        String var4 = var3.concat(": registering receiver");
        var1.a(g.a, var4);
        IntentFilter var5 = this.f();
        Intent var6 = this.b.registerReceiver(this.f, var5);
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
        if (Build$VERSION.SDK_INT >= 23) {
            var1.addAction("android.os.action.CHARGING");
            var1.addAction("android.os.action.DISCHARGING");
            return var1;
        }
        var1.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        var1.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        return var1;
    }

    public void g(Intent p0) {
        String var1 = p0.getAction();
        if (var1 == null) {
        } else {
            g var2 = g.e();
            String var3 = "Received ".concat(var1);
            var2.a(b.a, var3);
            int var4 = var1.hashCode();
            switch (var4) { /* cases omitted */ }
            boolean var5 = var1.equals("android.intent.action.ACTION_POWER_CONNECTED");
            if (!var5) {
            } else {
                this.c(Boolean.TRUE);
                return;
                boolean var6 = Boolean.TRUE.equals("android.os.action.CHARGING");
                if (!var6) {
                } else {
                    this.c(Boolean.TRUE);
                    return;
                    boolean var7 = Boolean.TRUE.equals("android.os.action.DISCHARGING");
                    if (!var7) {
                    } else {
                        this.c(Boolean.FALSE);
                        return;
                        boolean var8 = Boolean.FALSE.equals("android.intent.action.ACTION_POWER_DISCONNECTED");
                        if (var8) { break; }
                    }
                }
            }
        }
        return;
        this.c(Boolean.FALSE);
        return;
    }
}
