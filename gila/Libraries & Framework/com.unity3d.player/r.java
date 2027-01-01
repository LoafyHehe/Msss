// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

public final class r implements OnCompleteListener {

    public r() {
        super();
        return;
    }

    public final void onComplete(Task p0) {
        boolean var1 = p0.isSuccessful();
        if (var1) {
            Object var2 = p0.getResult();
            FirebaseIdentifiersHelper.-$$Nest$smnativeOnFirebaseAppInstanceIdResult(var2);
            return;
        }
        FirebaseIdentifiersHelper.-$$Nest$smnativeOnFirebaseAppInstanceIdResult(null);
        return;
    }
}
