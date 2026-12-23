// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.b$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import ax.q7.o;

class b$d extends o {

    final b h;

    public b$d(b p0) {
        this.h = p0;
        new o(o$e.Z);
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.w(p0);
        return var1;
    }

    public Boolean w(Void[] p0) {
        Context var1 = b.a(this.h);
        a.h(var1);
        Context var3 = b.a(this.h);
        b.b(this.h, var3);
        Context var5 = b.a(this.h);
        StorageCheckReceiver.b(var5, 0);
        MyFileProvider var7 = MyFileProvider.l();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 9]
        }
        MyFileProvider var11 = MyFileProvider.l();
        var11.z();
        return 0;
    }
}
