// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.license.datatypes.LicensePurchasedImpl (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.license.datatypes;

import ax.fm.a;
import ax.fm.b;
import com.socialnmobile.commons.inapppurchase.billing.datatypes.InAppPurchaseData;
import java.io.Serializable;
import java.util.Date;

public class LicensePurchasedImpl implements ax.hm.c, Serializable {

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
        if (this.productId != null) {
            return this.productId;
        }
        d.u("Unexpected null productId");
        return null;
    }

    public Integer getConsumptionStateCode() {
        return this.consumptionStateCode;
    }

    public Date getExpiryTime() {
        if (this.expiryTimeDate == null) {
            Date var1 = new Date(this.expiryTimeMillis, r2);
            this.expiryTimeDate = var1;
        }
        return var1;
    }

    public a getLicenseState() {
        if (this.licenseStateCode != null) {
            int var1 = this.licenseStateCode.intValue();
            a var2 = a.f(var1);
            return var2;
            a.l(var3);
            return null;
        }
        d.u("Unexpected null licenseStateCode");
        continue;
    }

    public String getLicenseeId() {
        if (this.deviceId != null) {
            return this.deviceId;
        }
        d.u("Unexpected null deviceId");
        return null;
    }

    public Integer getPaymentStateCode() {
        return this.paymentStateCode;
    }

    public String getProductCategory() {
        String var1 = this.getProductIdPrivate();
        String var2 = ProductCatalogImpl.getProductCategoryStatic(var1);
        return var2;
        a.l(var3);
        return null;
    }

    public b getProductId() {
        ax.fm.c var1 = this.getProductType();
        String var2 = this.getProductIdPrivate();
        b var3 = new b(var1, var2);
        return var3;
    }

    public ax.fm.c getProductType() {
        String var1 = this.getProductIdPrivate();
        ax.fm.c var2 = ProductCatalogImpl.getProductTypeStatic(var1);
        return var2;
    }

    public String getProductVariation() {
        String var1 = this.getProductIdPrivate();
        String var2 = ProductCatalogImpl.getProductVariationStatic(var1);
        return var2;
        a.l(var3);
        return null;
    }

    public Integer getPurchaseStateCode() {
        return this.purchaseStateCode;
    }

    public Integer getPurchaseTypeCode() {
        return this.purchaseTypeCode;
    }

    public InAppPurchaseData getVerifiedPurchaseData() {
        if (this.inAppPurchaseDataVerified != null) {
            return this.inAppPurchaseDataVerified;
        }
        d.u("Unexpected null inAppPurchaseDataVerified");
        return null;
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
        String var2 = String.format("LicensePurchasedImpl(expiryTimeMillis=%s productId=%s deviceId=%s inAppPurchaseDataVerified=%s licenseStateCode=%s purchaseTypeCode=%s purchaseStateCode=%s paymentStateCode=%s cons", new Object[9]);
        return var2;
    }
}
