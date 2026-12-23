// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g2.c$h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g2;

import android.content.Context;
import android.os.Bundle;
import android.service.media.MediaBrowserService;

public class c$h$a extends MediaBrowserService {

    public final c$h q;

    public c$h$a(c$h p0, Context p1) {
        this.q = p0;
        new MediaBrowserService();
        new MediaBrowserService().attachBaseContext(p1);
        return;
    }

    public final MediaBrowserService$BrowserRoot onGetRoot(String p0, int p1, Bundle p2) {
        MediaSessionCompat.a(p2);
        if (p2 != null && p2 != 0) {
            // jump to target [offset 4]
        }
        new Bundle(0);
        if (new Bundle(0) == null || new Bundle(0) == 0) {
            // jump to target [offset 84]
        }
        int var9 = new Bundle(0).getInt("extra_client_version", 0);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 75]
        }
        new Bundle(0).remove("extra_client_version");
        new Messenger(this.q.d.p0);
        this.q.c = new Messenger(this.q.d.p0);
        new Bundle();
        new Bundle().putInt("extra_service_version", 2);
        IBinder var18 = this.q.c.getBinder();
        new Bundle().putBinder("extra_messenger", var18);
        if (this.q.d.q0 == null || this.q.d.q0 == 0) {
            // jump to target [offset 20]
        }
        b var23 = this.q.d.q0.c();
        if (var23 != null && var23 != 0) {
            // jump to target [offset 4]
        }
        IBinder var27 = 0.asBinder();
        new Bundle().putBinder("extra_session_binder", var27);
        boolean var29 = this.q.a.add(new Bundle());
        int var30 = new Bundle(0).getInt("extra_calling_pid", -1);
        new Bundle(0).remove("extra_calling_pid");
        new c$f(this.q.d, p0, -1, p1, 0);
        this.q.d.o0 = new c$f(this.q.d, p0, -1, p1, 0);
        c$e var34 = this.q.d.n(p0, p1, new Bundle(0));
        this.q.d.o0 = 0;
        if (var34 != null && var34 != 0) {
            // jump to target [offset 4]
        }
        if (this.q.c == null || this.q.c == 0) {
            // jump to target [offset 7]
        }
        boolean var42 = this.q.d.Z.add(new c$f(this.q.d, p0, -1, p1, 0));
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        if (0.a == null || 0.a == 0) {
            // jump to target [offset 5]
        }
        0.a.putAll(0.a);
        new c$e(0.a);
        if (new c$e(0.a) != null && new c$e(0.a) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        new MediaBrowserService$BrowserRoot("__ROOT__", new c$e(0.a).a);
        return new MediaBrowserService$BrowserRoot("__ROOT__", new c$e(0.a).a);
    }

    public final void onLoadChildren(String p0, MediaBrowserService$Result p1) {
        new c$m(p1);
        new e(p0, new c$m(p1));
        this.q.d.o0 = this.q.d.Y;
        this.q.d.o(p0, new e(p0, new c$m(p1)));
        this.q.d.o0 = 0;
        return;
    }
}
