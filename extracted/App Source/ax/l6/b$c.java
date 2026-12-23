// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.b$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class b$c extends BroadcastReceiver {

    final b a;

    public b$c(b p0) {
        this.a = p0;
        new BroadcastReceiver();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        String var1 = p1.getAction();
        boolean var2 = var1.equals("android.intent.action.PACKAGE_ADDED");
        if (var2 != null && var2 != 0) {
            // jump to target [offset 18]
        }
        boolean var6 = var1.equals("android.intent.action.PACKAGE_REPLACED");
        if (var6 != null && var6 != 0) {
            // jump to target [offset 10]
        }
        boolean var10 = var1.equals("android.intent.action.PACKAGE_REMOVED");
        if (var10 == null || var10 == 0) {
            // jump to target [offset 66]
        }
        Context var14 = b.a(this.a);
        b var15 = b.F(var14);
        var15.b0(p1);
        w.a();
        List var18 = b.d(this.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 42]
        }
        List var22 = b.d(this.a);
        int var23 = var22.size();
        if (var23 <= 0) {
            // jump to target [offset 30]
        }
        List var27 = b.d(this.a);
        Iterator var28 = var27.iterator();
        boolean var29 = var28.hasNext();
        if (var29 == null || var29 == 0) {
            // jump to target [offset 14]
        }
        Object var33 = var28.next();
        if (var33 == null || var33 == 0) {
            // jump to target [offset -12]
        }
        var33.G(p1);
        return;
    }
}
