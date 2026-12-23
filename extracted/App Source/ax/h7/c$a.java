// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h7.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h7;

import android.os.ProxyFileDescriptorCallback;
import ax.u6.k;
import com.alphainventor.filemanager.file.k;

class c$a extends ProxyFileDescriptorCallback {

    private a a;
    private boolean b;
    final k c;
    final k d;
    final int e;
    final c f;

    public c$a(c p0, k p1, k p2, int p3) {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        this.f = p0;
        new ProxyFileDescriptorCallback();
        return;
    }

    private void a() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 29]
        }
        String var4 = this.d.f();
        a var5 = this.c.j0(var4, this.e);
        this.a = var5;
        this.b = 1;
        return;
        ErrnoException var9 = c.a(1, 0);
        throw var9;
        return;
    }

    public void onFsync() {
        this.a();
        this.a.a();
        return;
    }

    public long onGetSize() {
        this.a();
        long var2 = this.a.b();
        return var2;
    }

    public int onRead(long p0, int p1, byte[] p2) {
        this.a();
        int var2 = this.a.c(p0, r2, p2, 0, p1);
        return var2;
    }

    public void onRelease() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 5]
        }
        this.a.d();
        return;
    }

    public int onWrite(long p0, int p1, byte[] p2) {
        this.a();
        long var2 = this.a.e(p0, r2, p2, 0, p1);
        return r8;
    }
}
