// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.result.ActivityResultLauncher (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;

public abstract class ActivityResultLauncher {

    public ActivityResultLauncher() {
        super();
        return;
    }

    public abstract ActivityResultContract getContract();

    public void launch(Object p0) {
        this.launch(p0, null);
        return;
    }

    public abstract void launch(Object p0, ActivityOptionsCompat p1);

    public abstract void unregister();
}
