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
        super();
        this.q = p1;
        return;
    }

    public final void doFrame(long p0) {
        if (Build$VERSION.SDK_INT >= 28) {
            Looper var1 = Looper.getMainLooper();
            Handler var2 = ProfileInstallerInitializer$a.a(var1);
        } else {
            Looper var3 = Looper.getMainLooper();
            Handler var4 = new Handler(var3);
        }
        Random var5 = new Random();
        int var6 = Math.max(1000, 1);
        int var7 = var5.nextInt(var6);
        g var8 = new g(this.q, 0);
        boolean var9 = var4.postDelayed(var8, ((long) (var7 + 5000)));
        return;
    }
}
