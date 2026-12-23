// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.activity.MainActivity$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

class MainActivity$h implements i$c {

    final MainActivity a;

    public MainActivity$h(MainActivity p0) {
        this.a = p0;
        super();
        return;
    }

    public void a(i$d p0) {
        boolean var1 = this.a.m();
        if (var1) {
            return;
        }
        x var2 = new x();
        Bundle var3 = new Bundle();
        if (p0 != null) {
            if (p0.b == null) {
                var3.putString("host", p0.a);
            } else {
                var3.putString("host", p0.b);
                var3.putString("display_name", p0.a);
            }
        }
        var3.putInt("action", 1);
        var3.putInt("port", 0);
        var3.putSerializable("location", i.R0);
        var2.x2(var3);
        FragmentManager var4 = this.a.getSupportFragmentManager();
        var2.f3(var4, "smb");
        return;
    }
}
