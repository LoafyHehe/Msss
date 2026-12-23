// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d8.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d8;

import java.text.DateFormat;

class a$a extends ThreadLocal {

    public a$a() {
        new ThreadLocal();
        return;
    }

    public DateFormat a() {
        new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz");
        return new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz");
    }

    public Object initialValue() {
        DateFormat var1 = this.a();
        return var1;
    }
}
