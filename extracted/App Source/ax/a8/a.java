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
        new Object();
        new Object().b = "https://api.box.com/2.0";
        new Object().c = "https://upload.box.com/api/2.0";
        new Object().a = p0;
        return;
    }

    public String a() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 39]
        }
        BoxAuthentication$BoxAuthenticationInfo var4 = this.a.p();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 33]
        }
        BoxAuthentication$BoxAuthenticationInfo var8 = this.a.p();
        String var9 = var8.I();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 21]
        }
        BoxAuthentication$BoxAuthenticationInfo var13 = this.a.p();
        String var14 = var13.I();
        String var15 = e.b("https://upload.", var14, "/api/2.0");
        return var15;
        return this.c;
    }

    public String b() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 39]
        }
        BoxAuthentication$BoxAuthenticationInfo var4 = this.a.p();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 33]
        }
        BoxAuthentication$BoxAuthenticationInfo var8 = this.a.p();
        String var9 = var8.I();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 21]
        }
        BoxAuthentication$BoxAuthenticationInfo var13 = this.a.p();
        String var14 = var13.I();
        String var15 = e.b("https://api.", var14, "/2.0");
        return var15;
        return this.b;
    }
}
