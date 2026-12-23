// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.j0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import ax.x6.o0;
import java.util.HashMap;

public final class j0$b {

    private final Context a;
    private final HashMap b;

    public j0$b(Context p0) {
        super();
        HashMap var1 = new HashMap();
        this.b = var1;
        this.a = p0;
        return;
    }

    public String a(o0 p0) {
        boolean var1 = this.b.containsKey(p0);
        if (var1) {
            Object var2 = this.b.get(p0);
            return var2;
        }
        String var3 = j0.b(this.a, p0);
        Object var4 = this.b.put(p0, var3);
        return var3;
    }
}
