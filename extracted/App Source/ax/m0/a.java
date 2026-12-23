// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.m0.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.m0;

import android.app.Activity;

public final class a implements Runnable {

    public final Activity X;
    public final int Y;
    public final String[] q;

    public a(Activity p0, String[] p1, int p2) {
        new Object();
        new Object().q = p1;
        new Object().X = p0;
        new Object().Y = p2;
        return;
    }

    public final void run() {
        PackageManager var1 = this.X.getPackageManager();
        String var2 = this.X.getPackageName();
        if (0 >= r5) {
            // jump to target [offset 13]
        }
        int var6 = var1.checkPermission(this.q[idx], var2);
        array[idx] = var6;
        this.X.onRequestPermissionsResult(this.Y, this.q, new int[r1]);
        return;
    }
}
