// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.shizuku.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.shizuku;

import java.util.concurrent.ThreadFactory;

class b$a implements ThreadFactory {

    public b$a() {
        super();
        return;
    }

    public Thread newThread(Runnable p0) {
        b$a$a var1 = new b$a$a(this, p0);
        Thread var2 = new Thread(null, var1, "Binder TaskExecutor", 32768L, r5);
        return var2;
    }
}
