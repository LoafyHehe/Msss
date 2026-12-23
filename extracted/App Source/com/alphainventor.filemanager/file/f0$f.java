// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.f0$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import com.jcraft.jsch.HostKey;
import com.jcraft.jsch.HostKeyConf;

public class f0$f implements HostKeyConf {

    private String a;
    private boolean b;
    private String c;
    private String d;
    private HostKey e;

    public f0$f(boolean p0, boolean p1) {
        super();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.a = "no";
        this.b = p1;
        return;
    }

    public static HostKey d(f0$f p0) {
        return p0.e;
    }

    public void a(HostKey p0, String p1, String p2) {
        this.e = p0;
        this.c = p1;
        this.d = p2;
        return;
    }

    public boolean b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public String e() {
        String var1 = n1.f(this.e);
        return var1;
    }

    public String f() {
        return this.d;
    }

    public String g() {
        return this.c;
    }
}
