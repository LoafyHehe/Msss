// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a8.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a8;

import com.box.androidsdk.content.models.BoxSession;
import java.io.File;

public class e extends a {

    public e(BoxSession p0) {
        super(p0);
        return;
    }

    public String c(String p0) {
        StringBuilder var1 = new StringBuilder();
        String var2 = this.f(p0);
        StringBuilder var3 = var1.append(var2);
        StringBuilder var4 = var1.append("/avatar");
        String var5 = var1.toString();
        return var5;
    }

    public BoxRequestsUser$GetUserInfo d() {
        String var1 = this.f("me");
        BoxRequestsUser$GetUserInfo var2 = new BoxRequestsUser$GetUserInfo(var1, this.a);
        return var2;
    }

    public BoxRequestsFile$DownloadAvatar e(File p0, String p1) {
        boolean var1 = p0.exists();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 20]
        }
        String var5 = this.c(p1);
        BoxRequestsFile$DownloadAvatar var6 = new BoxRequestsFile$DownloadAvatar(p1, p0, var5, this.a);
        BoxRequestsFile$DownloadAvatar var7 = var6.I("large");
        return var7;
        FileNotFoundException var9 = new FileNotFoundException();
        throw var9;
    }

    public String f(String p0) {
        String var1 = this.g();
        String var2 = d.s(var1, "/", p0);
        return var2;
    }

    public String g() {
        String var1 = this.b();
        String var2 = l.l(var1, "/users");
        return var2;
    }
}
