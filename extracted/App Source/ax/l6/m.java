// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.m (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

public class m {

    private boolean a;
    private boolean b;
    private String c;
    private String d;
    private String e;
    private String f;

    public m() {
        new Object();
        return;
    }

    private String c(String p0) {
        boolean var1 = "*/*".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = "image/*".equals(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        return "image/";
        boolean var11 = "audio/*".equals("image/");
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        return "audio/";
        boolean var16 = "video/*".equals("audio/");
        if (var16 == null || var16 == 0) {
            // jump to target [offset 5]
        }
        return "video/";
        boolean var21 = "text/*".equals("video/");
        if (var21 == null || var21 == 0) {
            // jump to target [offset 5]
        }
        return "text/";
        boolean var26 = TextUtils.isEmpty("text/");
        return 0;
    }

    public void a() {
        this.f = 0;
        this.e = 0;
        this.a = 0;
        this.c = 0;
        this.d = 0;
        this.b = 0;
        return;
    }

    public String b() {
        return this.f;
    }

    public boolean d() {
        boolean var1 = "android.intent.action.CREATE_SHORTCUT".equals(this.e);
        return var1;
    }

    public boolean e() {
        return this.b;
    }

    public boolean f() {
        boolean var1 = "android.intent.action.OPEN_DOCUMENT".equals(this.e);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean g() {
        return this.a;
    }

    public boolean h(String p0) {
        if (this.d != null && this.d != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = p0.startsWith(this.d);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        boolean var14 = "image/".equals(this.d);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 11]
        }
        boolean var18 = p0.startsWith("video/");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void i(String p0) {
        this.f = p0;
        return;
    }

    public void j(String p0) {
        this.c = p0;
        String var2 = this.c(p0);
        this.d = var2;
        return;
    }

    public void k(boolean p0) {
        this.b = p0;
        return;
    }

    public void l(String p0) {
        this.e = p0;
        return;
    }

    public void m(boolean p0) {
        this.a = p0;
        return;
    }
}
