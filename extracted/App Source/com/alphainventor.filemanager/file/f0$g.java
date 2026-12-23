// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        return (var1 ^ var1);
    }

    public String b() {
        return this.b;
    }

    public boolean c(String p0) {
        Logger var1 = f0.s0();
        StringBuilder var2 = new StringBuilder("sftp prompt : ");
        var2.append(p0);
        String var3 = var2.toString();
        var1.fine(var3);
        boolean var4 = TextUtils.isEmpty(this.a);
        return (var4 ^ var4);
    }

    public void d(String p0) {
        Logger var1 = f0.s0();
        StringBuilder var2 = new StringBuilder("sftp prompt : ");
        var2.append(p0);
        String var3 = var2.toString();
        var1.fine(var3);
        return;
    }

    public String[] e(String p0, String p1, String p2, String[] p3, boolean[] p4) {
        if (p3 != null) {
            if (0 < p3.length) {
                Logger var1 = f0.s0();
                StringBuilder var2 = new StringBuilder("sftp prompt KI : ");
                var2.append(p3[0]);
                String var3 = var2.toString();
                var1.fine(var3);
                continue;
            }
        }
        if (p3 != null) {
            if (p3.length == 1) {
                return void;
            }
        }
        return null;
    }

    public String f() {
        return this.a;
    }

    public boolean g(String p0) {
        Logger var1 = f0.s0();
        StringBuilder var2 = new StringBuilder("sftp prompt : ");
        var2.append(p0);
        String var3 = var2.toString();
        var1.fine(var3);
        return true;
    }
}
