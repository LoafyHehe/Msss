// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k5.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k5;

import java.io.File;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;

public final class a {

    public static final HashMap e;
    public final boolean a;
    public final File b;
    public final Lock c;
    public FileChannel d;

    static {
        new HashMap();
        a.e = new HashMap();
        return;
    }

    public a(File p0, String p1, boolean p2) {
        new Object();
        new Object().a = p2;
        String var3 = p1.concat(".lck");
        new File(p0, var3);
        new Object().b = new File(p0, var3);
        String var6 = new File(p0, var3).getAbsolutePath();
        Class var7 = var6.getClass();
        Object var8 = a.e.get(var6);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 13]
        }
        new ReentrantLock();
        Object var13 = a.e.put(var6, new ReentrantLock());
        new Object().c = new ReentrantLock();
        return;
        throw var6;
    }

    public final void a(boolean p0) {
        this.c.lock();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 39]
        }
        File var5 = this.b.getParentFile();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 8]
        }
        boolean var9 = var5.mkdirs();
        new FileOutputStream(this.b);
        FileChannel var11 = e.l(new FileOutputStream(this.b));
        FileLock var12 = var11.lock();
        this.d = var11;
        return;
        this.d = 0;
        int var16 = Log.w("SupportSQLiteLock", "Unable to grab file lock.", var11);
        return;
    }

    public final void b() {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 5]
        }
        this.d.close();
        this.c.unlock();
        return;
    }
}
