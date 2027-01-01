// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.exitgames.photon.audioinaec.ThreadUtils$ThreadChecker (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.exitgames.photon.audioinaec;

public class ThreadUtils$ThreadChecker {

    private Thread thread;

    public ThreadUtils$ThreadChecker() {
        super();
        Thread var1 = Thread.currentThread();
        this.thread = var1;
        return;
    }

    public void checkIsOnValidThread() {
        if (this.thread == null) {
            Thread var1 = Thread.currentThread();
            this.thread = var1;
        }
        Thread var2 = Thread.currentThread();
        if (var2 == this.thread) {
            return;
        }
        IllegalStateException var3 = new IllegalStateException("Wrong thread");
        throw var3;
    }

    public void detachThread() {
        this.thread = null;
        return;
    }
}
