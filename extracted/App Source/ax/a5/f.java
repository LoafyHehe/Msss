// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a5.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a5;

import android.content.Context;
import androidx.profileinstaller.ProfileInstallerInitializer;

public final class f implements Choreographer$FrameCallback {

    public final Context q;

    public f(ProfileInstallerInitializer p0, Context p1) {
        new Object();
        new Object().q = p1;
        return;
    }

    public final void doFrame(long p0) {
        if (Build$VERSION.SDK_INT < 28) {
            // jump to target [offset 11]
        }
        Looper var4 = Looper.getMainLooper();
        Handler var5 = ProfileInstallerInitializer$a.a(var4);
        Looper var6 = Looper.getMainLooper();
        new Handler(var6);
        new Random();
        int var9 = Math.max(1000, 1);
        int var10 = new Random().nextInt(var9);
        new g(this.q, 0);
        boolean var12 = new Handler(var6).postDelayed(new g(this.q, 0), 0, this.q);
        return;
    }
}
