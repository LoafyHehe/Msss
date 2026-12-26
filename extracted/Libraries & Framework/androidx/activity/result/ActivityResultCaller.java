// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: androidx.activity.result.ActivityResultCaller (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;

public interface ActivityResultCaller {

    public abstract ActivityResultLauncher registerForActivityResult(ActivityResultContract p0, ActivityResultCallback p1);

    public abstract ActivityResultLauncher registerForActivityResult(ActivityResultContract p0, ActivityResultRegistry p1, ActivityResultCallback p2);
}
