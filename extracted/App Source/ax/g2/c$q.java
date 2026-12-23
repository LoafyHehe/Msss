// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.os.Handler;
import android.os.Message;

public final class c$q extends Handler {

    public c a;

    public final void a(Runnable p0) {
        Thread var1 = Thread.currentThread();
        Looper var2 = this.getLooper();
        Thread var3 = var2.getThread();
        if (var1 != var3) {
            // jump to target [offset 6]
        }
        p0.run();
        return;
        boolean var9 = this.post(p0);
        return;
    }

    public final void handleMessage(Message p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 6]
        }
        this.a.j(p0);
        return;
        this.removeCallbacksAndMessages(0);
        return;
    }

    public final boolean sendMessageAtTime(Message p0, long p1) {
        Bundle var1 = p0.getData();
        ClassLoader var2 = MediaBrowserCompat.class.getClassLoader();
        var1.setClassLoader(var2);
        int var4 = Binder.getCallingUid();
        var1.putInt("data_calling_uid", var4);
        int var6 = Binder.getCallingPid();
        if (var6 <= 0) {
            // jump to target [offset 6]
        }
        var1.putInt("data_calling_pid", var6);
        boolean var11 = var1.containsKey("data_calling_pid");
        if (var11 != null && var11 != 0) {
            // jump to target [offset 6]
        }
        var1.putInt("data_calling_pid", -1);
        boolean var16 = super.sendMessageAtTime(p0, p1, r6);
        return var16;
    }
}
