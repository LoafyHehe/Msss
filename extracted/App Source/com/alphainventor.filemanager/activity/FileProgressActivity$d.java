// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (var1 != null) {
            r var2 = FileProgressActivity.M(this.q);
            var2.notifyDataSetChanged();
        }
        return;
    }
}
