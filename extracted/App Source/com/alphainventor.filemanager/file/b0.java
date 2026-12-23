// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.b0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.content.Context;
import java.io.InputStream;

public class b0 extends l0 {

    static b0$a w;

    public b0() {
        super();
        return;
    }

    public static a1$d Y0(String p0, boolean p1) {
        return a1$d.Y;
    }

    public static b0$a Z0(Context p0) {
        if (b0.w != null && b0.w != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        b0$a var5 = new b0$a(var4);
        b0.w = var5;
        return var5;
    }

    public InputStream B(String p0, String p1, String p2) {
        InputStream var1 = super.B(p0, p1, p2);
        return var1;
    }
}
