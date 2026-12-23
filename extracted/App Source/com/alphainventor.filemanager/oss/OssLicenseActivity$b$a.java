// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.oss.OssLicenseActivity$b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.oss;

import android.view.View;

class OssLicenseActivity$b$a implements View$OnClickListener {

    final OssLicenseActivity$b q;

    public OssLicenseActivity$b$a(OssLicenseActivity$b p0) {
        this.q = p0;
        super();
        return;
    }

    public void onClick(View p0) {
        Context var1 = this.q.a();
        if (var1 == null) {
            return;
        }
        Intent var2 = new Intent("android.intent.action.VIEW");
        String var3 = OssLicenseActivity$b.l3(this.q);
        Uri var4 = Uri.parse(var3);
        Intent var5 = var2.setData(var4);
        w.s0(this.q, var2);
        return;
        Context var6 = this.q.a();
        Toast var7 = Toast.makeText(var6, 2131951934, 1);
        var7.show();
        return;
    }
}
