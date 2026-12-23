// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.activity.FileProgressActivity$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.activity;

class FileProgressActivity$d implements Runnable {

    final FileProgressActivity q;

    public FileProgressActivity$d(FileProgressActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public void run() {
        r var1 = FileProgressActivity.M(this.q);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        r var5 = FileProgressActivity.M(this.q);
        var5.notifyDataSetChanged();
        return;
    }
}
