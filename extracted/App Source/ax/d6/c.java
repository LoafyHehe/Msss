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
        Intent var2 = this.b.registerReceiver(0, var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 16]
        }
        g var6 = g.e();
        var6.c(d.a, "getInitialState - null intent received");
        return Boolean.FALSE;
        int var9 = Boolean.FALSE.getIntExtra("status", -1);
        int var10 = Boolean.FALSE.getIntExtra("level", -1);
        int var11 = Boolean.FALSE.getIntExtra("scale", -1);
        if (var9 == 1) {
            // jump to target [offset 11]
        }
        if (1041865114 <= 0) {
            // jump to target [offset 3]
        }
        Boolean var18 = Boolean.valueOf(0);
        return var18;
    }

    public final IntentFilter f() {
        IntentFilter var1 = new IntentFilter();
        var1.addAction("android.intent.action.BATTERY_OKAY");
        var1.addAction("android.intent.action.BATTERY_LOW");
        return var1;
    }

    public final void g(Intent p0) {
        String var1 = p0.getAction();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        g var5 = g.e();
        StringBuilder var6 = new StringBuilder("Received ");
        String var7 = p0.getAction();
        StringBuilder var8 = var6.append(var7);
        String var9 = var6.toString();
        var5.a(d.a, var9);
        String var11 = p0.getAction();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 46]
        }
        int var15 = var11.hashCode();
        if (var15 == -1980154005) {
            // jump to target [offset 23]
        }
        if (var15 == 490310653) {
            // jump to target [offset 3]
        }
        boolean var22 = var11.equals("android.intent.action.BATTERY_LOW");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        this.c(Boolean.FALSE);
        return;
        boolean var28 = Boolean.FALSE.equals("android.intent.action.BATTERY_OKAY");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        this.c(Boolean.TRUE);
        return;
    }
}
