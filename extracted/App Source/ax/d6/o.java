// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.Intent;
import android.content.IntentFilter;

public final class o extends f {

    public final Object a() {
        IntentFilter var1 = this.f();
        Intent var2 = this.b.registerReceiver(0, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 47]
        }
        String var6 = var2.getAction();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        String var10 = var2.getAction();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 32]
        }
        int var14 = var10.hashCode();
        if (var14 == -1181163412) {
            // jump to target [offset 17]
        }
        if (var14 == -730838620) {
            // jump to target [offset 3]
        }
        boolean var21 = var10.equals("android.intent.action.DEVICE_STORAGE_OK");
        if (var21 != null && var21 != 0) {
            // jump to target [offset 10]
        }
        boolean var25 = var21.equals("android.intent.action.DEVICE_STORAGE_LOW");
        Boolean var26 = Boolean.valueOf(0);
        return var26;
    }

    public final IntentFilter f() {
        new IntentFilter();
        new IntentFilter().addAction("android.intent.action.DEVICE_STORAGE_OK");
        new IntentFilter().addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return new IntentFilter();
    }

    public final void g(Intent p0) {
        String var1 = p0.getAction();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        g var5 = g.e();
        new StringBuilder("Received ");
        String var7 = p0.getAction();
        StringBuilder var8 = new StringBuilder("Received ").append(var7);
        String var9 = new StringBuilder("Received ").toString();
        var5.a(p.a, var9);
        String var11 = p0.getAction();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 46]
        }
        int var15 = var11.hashCode();
        if (var15 == -1181163412) {
            // jump to target [offset 23]
        }
        if (var15 == -730838620) {
            // jump to target [offset 3]
        }
        boolean var22 = var11.equals("android.intent.action.DEVICE_STORAGE_OK");
        if (var22 != null && var22 != 0) {
            // jump to target [offset 3]
        }
        this.c(Boolean.TRUE);
        return;
        boolean var28 = Boolean.TRUE.equals("android.intent.action.DEVICE_STORAGE_LOW");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        this.c(Boolean.FALSE);
        return;
    }
}
