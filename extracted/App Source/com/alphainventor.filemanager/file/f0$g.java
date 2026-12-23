// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0$g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import com.jcraft.jsch.UIKeyboardInteractive;
import com.jcraft.jsch.UserInfo;

class f0$g implements UserInfo, UIKeyboardInteractive {

    private String a;
    private String b;

    public f0$g(String p0, String p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public boolean a(String p0) {
        boolean var1 = TextUtils.isEmpty(this.b);
        return var1;
    }

    public String b() {
        return this.b;
    }

    public boolean c(String p0) {
        Logger var1 = f0.s0();
        StringBuilder var2 = new StringBuilder("sftp prompt : ");
        StringBuilder var3 = var2.append(p0);
        String var4 = var2.toString();
        var1.fine(var4);
        boolean var6 = TextUtils.isEmpty(this.a);
        return var6;
    }

    public void d(String p0) {
        Logger var1 = f0.s0();
        StringBuilder var2 = new StringBuilder("sftp prompt : ");
        StringBuilder var3 = var2.append(p0);
        String var4 = var2.toString();
        var1.fine(var4);
        return;
    }

    public String[] e(String p0, String p1, String p2, String[] p3, boolean[] p4) {
        if (p3 == null || p3 == 0) {
            // jump to target [offset 32]
        }
        if (0 >= p0) {
            // jump to target [offset 28]
        }
        Logger var7 = f0.s0();
        StringBuilder var8 = new StringBuilder("sftp prompt KI : ");
        StringBuilder var9 = var8.append(p3[0]);
        String var10 = var8.toString();
        var7.fine(var10);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 13]
        }
        if (p0 != 1) {
            // jump to target [offset 9]
        }
        return void;
        return 0;
    }

    public String f() {
        return this.a;
    }

    public boolean g(String p0) {
        Logger var1 = f0.s0();
        StringBuilder var2 = new StringBuilder("sftp prompt : ");
        StringBuilder var3 = var2.append(p0);
        String var4 = var2.toString();
        var1.fine(var4);
        return 1;
    }
}
