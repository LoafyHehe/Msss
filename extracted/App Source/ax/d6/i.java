// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.Context;
import ax.c6.c;
import ax.i6.b;
import java.util.LinkedHashSet;

public abstract class i {

    public final b a;
    public final Context b;
    public final Object c;
    public final LinkedHashSet d;
    public Object e;

    public i(Context p0, b p1) {
        new Object();
        new Object().a = p1;
        Context var3 = p0.getApplicationContext();
        Class var4 = var3.getClass();
        new Object().b = var3;
        new Object();
        new Object().c = new Object();
        new LinkedHashSet();
        new Object().d = new LinkedHashSet();
        return;
    }

    public Object a() {
        new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent var2 = this.b.registerReceiver(0, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (var2 != null && var2 != 0) {
            // jump to target [offset 16]
        }
        g var6 = g.e();
        var6.c(b.a, "getInitialState - null intent received");
        return Boolean.FALSE;
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 18]
        }
        int var12 = Boolean.FALSE.getIntExtra("status", -1);
        if (var12 == 2) {
            // jump to target [offset 16]
        }
        if (var12 != 5) {
            // jump to target [offset 3]
        }
        int var19 = var12.getIntExtra("plugged", 0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset -8]
        }
        Boolean var23 = Boolean.valueOf(0);
        return var23;
    }

    public final void b(c p0) {
        Class var1 = p0.getClass();
        boolean var2 = this.d.remove(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        boolean var6 = this.d.isEmpty();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 8]
        }
        this.e();
        return;
        throw m.a;
    }

    public final void c(Object p0) {
        if (this.e == null || this.e == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = this.e.equals(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 6]
        }
        return;
        this.e = p0;
        List var10 = p.H(this.d);
        new h(var10, this, 0);
        this.a.c.execute(new h(var10, this, 0));
        return;
        throw m.a;
    }

    public abstract void d();

    public abstract void e();
}
