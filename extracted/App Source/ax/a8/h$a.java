// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a8.h$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a8;

import com.box.androidsdk.content.requests.BoxRequest;
import com.box.androidsdk.content.requests.BoxResponse;
import java.util.concurrent.Callable;

class h$a implements Callable {

    final BoxRequest a;

    public h$a(BoxRequest p0) {
        this.a = p0;
        new Object();
        return;
    }

    public BoxResponse a() {
        BoxObject var1 = this.a.x();
        new BoxResponse(var1, 0, this.a);
        return new BoxResponse(var1, 0, this.a);
    }

    public Object call() {
        BoxResponse var1 = this.a();
        return var1;
    }
}
