// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        Intent var6 = new Intent("android.intent.action.VIEW");
        String var7 = OssLicenseActivity$b.l3(this.q);
        Uri var8 = Uri.parse(var7);
        Intent var9 = var6.setData(var8);
        w.s0(this.q, var6);
        return;
        Context var12 = this.q.a();
        Toast var13 = Toast.makeText(var12, 2131951934, 1);
        var13.show();
        return;
    }
}
