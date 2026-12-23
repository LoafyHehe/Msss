// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a8.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a8;

import com.box.androidsdk.content.models.BoxSession;

public class a {

    protected BoxSession a;
    protected String b;
    protected String c;

    public a(BoxSession p0) {
        super();
        this.b = "https://api.box.com/2.0";
        this.c = "https://upload.box.com/api/2.0";
        this.a = p0;
        return;
    }

    public String a() {
        if (this.a != null) {
            BoxAuthentication$BoxAuthenticationInfo var1 = this.a.p();
            if (var1 != null) {
                BoxAuthentication$BoxAuthenticationInfo var2 = this.a.p();
                String var3 = var2.I();
                if (var3 != null) {
                    BoxAuthentication$BoxAuthenticationInfo var4 = this.a.p();
                    String var5 = var4.I();
                    String var6 = e.b("https://upload.", var5, "/api/2.0");
                    return var6;
                }
            }
        }
        return this.c;
    }

    public String b() {
        if (this.a != null) {
            BoxAuthentication$BoxAuthenticationInfo var1 = this.a.p();
            if (var1 != null) {
                BoxAuthentication$BoxAuthenticationInfo var2 = this.a.p();
                String var3 = var2.I();
                if (var3 != null) {
                    BoxAuthentication$BoxAuthenticationInfo var4 = this.a.p();
                    String var5 = var4.I();
                    String var6 = e.b("https://api.", var5, "/2.0");
                    return var6;
                }
            }
        }
        return this.b;
    }
}
