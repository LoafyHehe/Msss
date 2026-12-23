// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (this.productId != null) {
            return this.productId;
        }
        d.u("Unexpected null productId");
        return null;
    }

    public String getCouponCode() {
        if (this.couponCode != null) {
            return this.couponCode;
        }
        d.u("Unexpected null couponCode");
        return null;
    }

    public Date getExpiryTime() {
        if (this.expiryTimeDate == null) {
            Date var1 = new Date(this.expiryTimeMillis, r2);
            this.expiryTimeDate = var1;
        }
        return var1;
    }

    public a getLicenseState() {
        return a.n0;
    }

    public String getLicenseeId() {
        if (this.deviceId != null) {
            return this.deviceId;
        }
        d.u("Unexpected null deviceId");
        return null;
    }

    public String getProductCategory() {
        String var1 = this.getProductIdPrivate();
        String var2 = ProductCatalogImpl.getProductCategoryStatic(var1);
        return var2;
        a.l(var3);
        return null;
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
        a.l(var3);
        return null;
    }

    public String toString() {
        StringBuilder var1 = y5.n("LicenseByCoupon(productId=", this.productId, " deviceId=", this.deviceId, " expiryTimeMillis=");
        var1.append(this.expiryTimeMillis, r3);
        var1.append(" couponCode=");
        var1.append(this.couponCode);
        var1.append(")");
        String var2 = var1.toString();
        return var2;
    }
}
