// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.Intent;
import android.content.IntentFilter;

public final class c extends f {

    public final Object a() {
        IntentFilter var1 = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent var2 = this.b.registerReceiver(null, var1);
        if (var2 == null) {
            g var3 = g.e();
            var3.c(d.a, "getInitialState - null intent received");
            return Boolean.FALSE;
        }
        int var4 = var2.getIntExtra("status", -1);
        int var5 = var2.getIntExtra("level", -1);
        int var6 = var2.getIntExtra("scale", -1);
        if (var4 != 1) {
            if (1041865114 > 0) {
            } else {
            }
        }
        Boolean var7 = Boolean.valueOf(false);
        return var7;
    }

    public final IntentFilter f() {
        IntentFilter var1 = new IntentFilter();
        var1.addAction("android.intent.action.BATTERY_OKAY");
        var1.addAction("android.intent.action.BATTERY_LOW");
        return var1;
    }

    public final void g(Intent p0) {
        String var1 = p0.getAction();
        if (var1 == null) {
        } else {
            g var2 = g.e();
            StringBuilder var3 = new StringBuilder("Received ");
            String var4 = p0.getAction();
            var3.append(var4);
            String var5 = var3.toString();
            var2.a(d.a, var5);
            String var6 = p0.getAction();
            if (var6 != null) {
                int var7 = var6.hashCode();
                if (var7 != -1980154005) {
                    if (var7 != 490310653) {
                    } else {
                        boolean var8 = var6.equals("android.intent.action.BATTERY_LOW");
                        if (!var8) {
                        } else {
                            this.c(Boolean.FALSE);
                            return;
                            boolean var9 = var6.equals("android.intent.action.BATTERY_OKAY");
                            if (!var9) {
                            } else {
                                this.c(Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        return;
    }
}
