// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        HashMap var2 = new HashMap();
        this.b = var2;
        this.a = p0;
        return;
    }

    public String a(o0 p0) {
        boolean var1 = this.b.containsKey(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        Object var5 = this.b.get(p0);
        return var5;
        String var7 = j0.b(this.a, var5);
        Object var8 = this.b.put(var5, var7);
        return var7;
    }
}
