// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.content.DialogInterface;

public abstract class u implements DialogInterface$OnClickListener {

    public abstract void a();

    public final void onClick(DialogInterface p0, int p1) {
        this.a();
        boolean var2 = Build.FINGERPRINT.contains("generic");
        if (1 != var2) {
            // jump to target [offset 3]
        }
        int var6 = Log.e("DialogRedirect", "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.", p1);
        p0.dismiss();
        return;
        p0.dismiss();
        throw p1;
    }
}
