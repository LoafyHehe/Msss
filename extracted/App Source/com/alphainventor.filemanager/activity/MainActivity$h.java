// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        x var6 = new x();
        Bundle var7 = new Bundle();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 24]
        }
        if (p0.b != null && p0.b != 0) {
            // jump to target [offset 8]
        }
        var7.putString("host", p0.a);
        var7.putString("host", p0.b);
        var7.putString("display_name", p0.a.a);
        var7.putInt("action", 1);
        var7.putInt("port", 0);
        var7.putSerializable("location", i.R0);
        var6.x2(var7);
        FragmentManager var21 = this.a.getSupportFragmentManager();
        var6.f3(var21, "smb");
        return;
    }
}
