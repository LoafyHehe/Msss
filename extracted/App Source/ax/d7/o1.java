// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.o1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.service.b;
import java.util.concurrent.Callable;

public final class o1 implements Callable {

    public final b a;
    public final j b;

    public o1(b p0, j p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public final Object call() {
        Uri var1 = q1.l(this.a, this.b);
        return var1;
    }
}
