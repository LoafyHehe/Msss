// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a8.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a8;

import com.box.androidsdk.content.models.BoxSession;

public class c extends a {

    public c(BoxSession p0) {
        new a(p0);
        return;
    }

    public BoxRequestsFolder$CreateFolder c(String p0, String p1) {
        String var1 = this.g();
        new BoxRequestsFolder$CreateFolder(p0, p1, var1, this.a);
        return new BoxRequestsFolder$CreateFolder(p0, p1, var1, this.a);
    }

    public BoxRequestsFolder$DeleteFolder d(String p0) {
        String var1 = this.e(p0);
        new BoxRequestsFolder$DeleteFolder(p0, var1, this.a);
        return new BoxRequestsFolder$DeleteFolder(p0, var1, this.a);
    }

    public String e(String p0) {
        String var1 = this.g();
        String var2 = d.s(var1, "/", p0);
        return var2;
    }

    public String f(String p0) {
        new StringBuilder();
        String var2 = this.e(p0);
        StringBuilder var3 = new StringBuilder().append(var2);
        StringBuilder var4 = new StringBuilder().append("/items");
        String var5 = new StringBuilder().toString();
        return var5;
    }

    public String g() {
        String var1 = this.b();
        String var2 = l.l(var1, "/folders");
        return var2;
    }

    public BoxRequestsFolder$GetFolderItems h(String p0) {
        String var1 = this.f(p0);
        new BoxRequestsFolder$GetFolderItems(p0, var1, this.a);
        return new BoxRequestsFolder$GetFolderItems(p0, var1, this.a);
    }

    public BoxRequestsFolder$UpdateFolder i(String p0) {
        String var1 = this.e(p0);
        new BoxRequestsFolder$UpdateFolder(p0, var1, this.a);
        return new BoxRequestsFolder$UpdateFolder(p0, var1, this.a);
    }
}
