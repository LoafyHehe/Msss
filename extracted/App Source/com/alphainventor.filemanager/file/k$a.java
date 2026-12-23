// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.k$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

class k$a implements c$a {

    final CountDownLatch X;
    final k Y;
    final AtomicBoolean q;

    public k$a(k p0, AtomicBoolean p1, CountDownLatch p2) {
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        super();
        return;
    }

    public void H() {
        return;
    }

    public void W(boolean p0, Object p1) {
        this.q.set(p0);
        this.X.countDown();
        return;
    }
}
