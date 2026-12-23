// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.license.datatypes.LicenseByCoupon (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.license.datatypes;

import ax.fm.a;
import ax.fm.b;
import ax.fm.c;
import java.io.Serializable;
import java.util.Date;

public class LicenseByCoupon implements Serializable {

    private String couponCode;
    private String deviceId;
    private Date expiryTimeDate;
    private long expiryTimeMillis;
    private String productId;

    public LicenseByCoupon() {
        super();
        return;
    }

    private String getProductIdPrivate() {
        if (this.productId == null || this.productId == 0) {
            // jump to target [offset 3]
        }
        return this.productId;
        d.u("Unexpected null productId");
        return 0;
    }

    public String getCouponCode() {
        if (this.couponCode == null || this.couponCode == 0) {
            // jump to target [offset 3]
        }
        return this.couponCode;
        d.u("Unexpected null couponCode");
        return 0;
    }

    public Date getExpiryTime() {
        if (this.expiryTimeDate != null && this.expiryTimeDate != 0) {
            // jump to target [offset 11]
        }
        Date var4 = new Date(this.expiryTimeMillis, r2);
        this.expiryTimeDate = var4;
        return var4;
    }

    public a getLicenseState() {
        return a.n0;
    }

    public String getLicenseeId() {
        if (this.deviceId == null || this.deviceId == 0) {
            // jump to target [offset 3]
        }
        return this.deviceId;
        d.u("Unexpected null deviceId");
        return 0;
    }

    public String getProductCategory() {
        String var1 = this.getProductIdPrivate();
        String var2 = ProductCatalogImpl.getProductCategoryStatic(var1);
        return var2;
        a.l(var2);
        return 0;
    }

    public b getProductId() {
        String var1 = this.getProductIdPrivate();
        c var2 = this.getProductType();
        b var3 = new b(var2, var1);
        return var3;
    }

    public c getProductType() {
        String var1 = this.getProductIdPrivate();
        c var2 = ProductCatalogImpl.getProductTypeStatic(var1);
        return var2;
    }

    public String getProductVariation() {
        String var1 = this.getProductIdPrivate();
        String var2 = ProductCatalogImpl.getProductVariationStatic(var1);
        return var2;
        a.l(var2);
        return 0;
    }

    public String toString() {
        StringBuilder var1 = y5.n("LicenseByCoupon(productId=", this.productId, " deviceId=", this.deviceId, " expiryTimeMillis=");
        StringBuilder var2 = var1.append(this.expiryTimeMillis, r3);
        StringBuilder var3 = var1.append(" couponCode=");
        StringBuilder var4 = var1.append(this.couponCode);
        StringBuilder var5 = var1.append(")");
        String var6 = var1.toString();
        return var6;
    }
}
