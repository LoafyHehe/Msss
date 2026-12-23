// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a8.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a8;

import com.box.androidsdk.content.models.BoxSession;

public class d extends a {

    public d(BoxSession p0) {
        super(p0);
        return;
    }

    public BoxRequestsSearch$Search c(String p0) {
        String var1 = this.d();
        BoxRequestsSearch$Search var2 = new BoxRequestsSearch$Search(p0, var1, this.a);
        return var2;
    }

    public String d() {
        String var1 = this.b();
        String var2 = l.l(var1, "/search");
        return var2;
    }
}
