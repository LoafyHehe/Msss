// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.license.datatypes.ProductCategoryPremiumBasic (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.license.datatypes;

import java.io.Serializable;

class ProductCategoryPremiumBasic implements Serializable {

    String onetime;
    String onetime_dc;
    String yearly;
    String yearly_dc;

    public ProductCategoryPremiumBasic() {
        super();
        return;
    }

    public String toString() {
        StringBuilder var1 = y5.n("ProductCategoryPremiumBasic(yearly=", this.yearly, " yearly_dc=", this.yearly_dc, " onetime=");
        var1.append(this.onetime);
        var1.append(" onetime_dc=");
        var1.append(this.onetime_dc);
        var1.append(")");
        String var2 = var1.toString();
        return var2;
    }
}
