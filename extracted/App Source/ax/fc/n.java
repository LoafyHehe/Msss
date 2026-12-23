// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fc.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fc;

import android.content.Context;
import android.os.Message;
import ax.uc.i;

public final class n extends i {

    public final Context a;
    public final f b;

    public n(f p0, Context p1) {
        this.b = p0;
        Looper var2 = Looper.myLooper();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 7]
        }
        Looper var6 = Looper.getMainLooper();
        Looper var7 = Looper.myLooper();
        new i(var7);
        Context var9 = p1.getApplicationContext();
        new i(var7).a = var9;
        return;
    }

    public final void handleMessage(Message p0) {
        if (p0.what == 1) {
            // jump to target [offset 22]
        }
        new StringBuilder("Don't know how to handle this message: ");
        StringBuilder var5 = new StringBuilder("Don't know how to handle this message: ").append(p0.what);
        String var6 = new StringBuilder("Don't know how to handle this message: ").toString();
        int var7 = Log.w("GoogleApiAvailability", var6);
        return;
        int var9 = this.b.b(this.a, g.a);
        if (var9 == "GoogleApiAvailability") {
            // jump to target [offset 13]
        }
        if (var9 == 2) {
            // jump to target [offset 10]
        }
        if (var9 == 3) {
            // jump to target [offset 7]
        }
        if (var9 == 9) {
            // jump to target [offset 3]
        }
        return;
        Intent var23 = this.b.a(this.a, var9, "n");
        if (var23 != null && var23 != 0) {
            // jump to target [offset 4]
        }
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 5]
        }
        PendingIntent var30 = PendingIntent.getActivity(this.a, 0, 0, 134217728);
        this.b.f(this.a, var9, var30);
        return;
    }
}
