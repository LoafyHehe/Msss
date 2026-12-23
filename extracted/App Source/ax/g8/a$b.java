// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g8.a$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g8;

import java.util.concurrent.ThreadFactory;

final class a$b implements ThreadFactory {

    private a$b() {
        new Object();
        return;
    }

    public a$b(a$a p0) {
        new a$b();
        return;
    }

    public Thread newThread(Runnable p0) {
        new Thread(p0, "glide-disk-lru-cache-thread");
        new Thread(p0, "glide-disk-lru-cache-thread").setPriority(1);
        return new Thread(p0, "glide-disk-lru-cache-thread");
        throw 1;
    }
}
