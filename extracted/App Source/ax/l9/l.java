// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import java.security.SecureRandom;

public class l {

    private static final SecureRandom c;
    private String a;
    private String b;

    static {
        new SecureRandom();
        l.c = new SecureRandom();
        return;
    }

    public l() {
        new Object();
        String var2 = new Object().b();
        new Object().a = var2;
        String var4 = l.a(var2);
        new Object().b = var4;
        return;
    }

    public static String a(String p0) {
        MessageDigest var1 = MessageDigest.getInstance("SHA-256");
        byte[] var2 = p0.getBytes("US-ASCII");
        byte[] var3 = var1.digest(var2);
        String var4 = f.h(var3);
        String var5 = var4.replaceAll("=+$", "");
        return var5;
        RuntimeException var7 = d.a("Impossible", var5);
        throw var7;
        RuntimeException var9 = d.a("Impossible", var7);
        throw var9;
    }

    public String b() {
        new StringBuilder();
        if (0 >= 128) {
            // jump to target [offset 22]
        }
        int var5 = l.c.nextInt(66);
        char var6 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-._~".charAt(var5);
        StringBuilder var7 = new StringBuilder().append(var6);
        String var8 = new StringBuilder().toString();
        return var8;
    }

    public String c() {
        return this.b;
    }

    public h d(m p0, String p1, String p2, String p3, k p4) {
        new HashMap();
        Object var2 = new HashMap().put("grant_type", "authorization_code");
        Object var3 = new HashMap().put("code", p1);
        String var4 = p0.d();
        Object var5 = new HashMap().put("locale", var4);
        Object var6 = new HashMap().put("client_id", p2);
        Object var7 = new HashMap().put("code_verifier", this.a);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 7]
        }
        Object var11 = new HashMap().put("redirect_uri", p3);
        String var12 = p4.h();
        String[] var13 = n.z(new HashMap());
        new l$a(this);
        Object var15 = n.j(p0, "OfficialDropboxJavaSDKv2", var12, "oauth2/token", var13, 0, new l$a(this));
        return var15;
    }
}
