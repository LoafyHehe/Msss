// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.b2.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.b2;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.lifecycle.e;
import androidx.lifecycle.p;

public class h extends Service implements f {

    public final p q;

    public h() {
        new Service();
        new p(new Service());
        new Service().q = new p(new Service());
        return;
    }

    public final e getLifecycle() {
        return this.q.a;
    }

    public final IBinder onBind(Intent p0) {
        Class var1 = p0.getClass();
        this.q.a(e$a.ON_START);
        return 0;
    }

    public void onCreate() {
        this.q.a(e$a.ON_CREATE);
        super.onCreate();
        return;
    }

    public void onDestroy() {
        this.q.a(e$a.ON_STOP);
        this.q.a(e$a.ON_DESTROY);
        super.onDestroy();
        return;
    }

    public final void onStart(Intent p0, int p1) {
        this.q.a(e$a.ON_START);
        super.onStart(p0, p1);
        return;
    }
}
