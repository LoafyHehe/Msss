// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.os.Handler;
import java.util.concurrent.Executor;

public final class m implements Executor {

    public final Handler a;

    public m(Handler p0) {
        super();
        this.a = p0;
        return;
    }

    public final void execute(Runnable p0) {
        boolean var1 = this.a.post(p0);
        if (var1) {
            return;
        }
        StringBuilder var2 = new StringBuilder();
        var2.append(this.a);
        var2.append(" is shutting down");
        String var3 = var2.toString();
        RejectedExecutionException var4 = new RejectedExecutionException(var3);
        throw var4;
    }
}
