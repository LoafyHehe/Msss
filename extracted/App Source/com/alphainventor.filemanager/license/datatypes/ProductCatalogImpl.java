// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.license.datatypes.ProductCatalogImpl (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.license.datatypes;

import ax.a7.a;
import ax.fm.b;
import ax.fm.c;
import ax.hm.d;
import java.io.Serializable;

public class ProductCatalogImpl implements d, Serializable {

    public static String CATEGORY_PREMIUM_BASIC = "premium_basic";
    private static a sProductIdParser;
    @c(value = "premium_basic")
    private ProductCategoryPremiumBasic premiumBasic;

    static {
        a var1 = new a("com.cxinventor.file.explorer");
        ProductCatalogImpl.sProductIdParser = var1;
        return;
    }

    public ProductCatalogImpl() {
        super();
        return;
    }

    public static String getProductCategoryStatic(String p0) {
        Map var1 = ProductCatalogImpl.sProductIdParser.b(p0);
        Object var2 = var1.get("category");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        a var7 = new a("category is null");
        throw var7;
    }

    public static c getProductTypeStatic(String p0) {
        boolean var1 = p0.contains(".onetime");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        return c.X;
        return c.Y;
    }

    public static String getProductVariationStatic(String p0) {
        Map var1 = ProductCatalogImpl.sProductIdParser.b(p0);
        Object var2 = var1.get("variation");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        a var7 = new a("variation is null");
        throw var7;
    }

    public b getPremiumBasicOnetime() {
        if (this.premiumBasic != null && this.premiumBasic != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.premiumBasic.onetime != null && this.premiumBasic.onetime != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var9 = ProductCatalogImpl.sProductIdParser.a(ProductCatalogImpl.CATEGORY_PREMIUM_BASIC, "onetime", this.premiumBasic.onetime);
        b var10 = new b(c.X, var9);
        return var10;
    }

    public b getPremiumBasicOnetimeDiscount() {
        if (this.premiumBasic != null && this.premiumBasic != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.premiumBasic.onetime_dc != null && this.premiumBasic.onetime_dc != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var9 = ProductCatalogImpl.sProductIdParser.a(ProductCatalogImpl.CATEGORY_PREMIUM_BASIC, "onetime_dc", this.premiumBasic.onetime_dc);
        b var10 = new b(c.X, var9);
        return var10;
    }

    public b getPremiumBasicYearly() {
        if (this.premiumBasic != null && this.premiumBasic != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.premiumBasic.yearly != null && this.premiumBasic.yearly != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var9 = ProductCatalogImpl.sProductIdParser.a(ProductCatalogImpl.CATEGORY_PREMIUM_BASIC, "yearly", this.premiumBasic.yearly);
        b var10 = new b(c.Y, var9);
        return var10;
    }

    public b getPremiumBasicYearlyDiscount() {
        if (this.premiumBasic != null && this.premiumBasic != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (this.premiumBasic.yearly_dc != null && this.premiumBasic.yearly_dc != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var9 = ProductCatalogImpl.sProductIdParser.a(ProductCatalogImpl.CATEGORY_PREMIUM_BASIC, "yearly_dc", this.premiumBasic.yearly_dc);
        b var10 = new b(c.Y, var9);
        return var10;
    }

    public String getProductCategory(b p0) {
        String var1 = ProductCatalogImpl.getProductCategoryStatic(p0.X);
        return var1;
        b var3 = new b(var1);
        throw var3;
    }

    public String getProductVariation(b p0) {
        String var1 = ProductCatalogImpl.getProductVariationStatic(p0.X);
        return var1;
        b var3 = new b(var1);
        throw var3;
    }

    public String toString() {
        new Object[1][0] = this.premiumBasic;
        String var2 = String.format("ProductCatalogImpl(premiumBasic=%s)", new Object[1]);
        return var2;
    }
}
