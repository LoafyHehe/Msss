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
        super();
        this.a = p1;
        Context var1 = p0.getApplicationContext();
        Class var2 = var1.getClass();
        this.b = var1;
        Object var3 = new Object();
        this.c = var3;
        LinkedHashSet var4 = new LinkedHashSet();
        this.d = var4;
        return;
    }

    public Object a() {
        IntentFilter var1 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent var2 = this.b.registerReceiver(null, var1);
        if (var2 == null) {
            g var3 = g.e();
            var3.c(b.a, "getInitialState - null intent received");
            return Boolean.FALSE;
        }
        if (Build$VERSION.SDK_INT >= 23) {
            int var4 = var2.getIntExtra("status", -1);
            if (var4 == 2) { break; }
            if (var4 == 5) {
            } else {
                int var5 = var2.getIntExtra("plugged", 0);
                if (var5 == 0) { continue; }
            }
        }
        Boolean var6 = Boolean.valueOf(true);
        return var6;
    }

    public final void b(c p0) {
        Class var1 = p0.getClass();
        boolean var2 = this.d.remove(p0);
        if (var2) {
            boolean var3 = this.d.isEmpty();
            if (var3) {
                this.e();
            } else {
                return;
            }
        }
        throw var4;
    }

    public final void c(Object p0) {
        if (this.e != null) {
            boolean var1 = this.e.equals(p0);
            if (var1) {
                return;
            } else {
                this.e = p0;
                List var3 = p.H(this.d);
                h var4 = new h(var3, this, 0);
                this.a.c.execute(var4);
                return;
            }
        }
        throw var2;
    }

    public abstract void d();

    public abstract void e();
}
