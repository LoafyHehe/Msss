// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.license.datatypes.LicensePurchasedImpl (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.license.datatypes;

import ax.fm.a;
import ax.fm.b;
import ax.fm.c;
import ax.hm.c;
import com.socialnmobile.commons.inapppurchase.billing.datatypes.InAppPurchaseData;
import java.io.Serializable;
import java.util.Date;

public class LicensePurchasedImpl implements c, Serializable {

    private Integer consumptionStateCode;
    private String deviceId;
    private Date expiryTimeDate;
    private long expiryTimeMillis;
    private InAppPurchaseData inAppPurchaseDataVerified;
    private Integer licenseStateCode;
    private Integer paymentStateCode;
    private String productId;
    private Integer purchaseStateCode;
    private Integer purchaseTypeCode;

    public LicensePurchasedImpl() {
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

    public Integer getConsumptionStateCode() {
        return this.consumptionStateCode;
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
        if (this.licenseStateCode == null || this.licenseStateCode == 0) {
            // jump to target [offset 17]
        }
        int var4 = this.licenseStateCode.intValue();
        a var5 = a.f(var4);
        return var5;
        a.l(var5);
        return 0;
        d.u("Unexpected null licenseStateCode");
    }

    public String getLicenseeId() {
        if (this.deviceId == null || this.deviceId == 0) {
            // jump to target [offset 3]
        }
        return this.deviceId;
        d.u("Unexpected null deviceId");
        return 0;
    }

    public Integer getPaymentStateCode() {
        return this.paymentStateCode;
    }

    public String getProductCategory() {
        String var1 = this.getProductIdPrivate();
        String var2 = ProductCatalogImpl.getProductCategoryStatic(var1);
        return var2;
        a.l(var2);
        return 0;
    }

    public b getProductId() {
        c var1 = this.getProductType();
        String var2 = this.getProductIdPrivate();
        b var3 = new b(var1, var2);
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

    public Integer getPurchaseStateCode() {
        return this.purchaseStateCode;
    }

    public Integer getPurchaseTypeCode() {
        return this.purchaseTypeCode;
    }

    public InAppPurchaseData getVerifiedPurchaseData() {
        if (this.inAppPurchaseDataVerified == null || this.inAppPurchaseDataVerified == 0) {
            // jump to target [offset 3]
        }
        return this.inAppPurchaseDataVerified;
        d.u("Unexpected null inAppPurchaseDataVerified");
        return 0;
    }

    public String toString() {
        Long var1 = Long.valueOf(this.expiryTimeMillis, r1);
        new Object[9][0] = var1;
        new Object[9][1] = this.productId;
        new Object[9][2] = this.deviceId;
        new Object[9][3] = this.inAppPurchaseDataVerified;
        new Object[9][4] = this.licenseStateCode;
        new Object[9][5] = this.purchaseStateCode;
        new Object[9][6] = this.purchaseTypeCode;
        new Object[9][7] = this.paymentStateCode;
        new Object[9][8] = this.consumptionStateCode;
        String var11 = String.format("LicensePurchasedImpl(expiryTimeMillis=%s productId=%s deviceId=%s inAppPurchaseDataVerified=%s licenseStateCode=%s purchaseTypeCode=%s purchaseStateCode=%s paymentStateCode=%s cons", new Object[9]);
        return var11;
    }
}
