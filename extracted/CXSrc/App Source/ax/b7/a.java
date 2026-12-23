# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 7 methods • 0 annotations • max 2 registers

.class public Lax/b7/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final b:Ljava/util/logging/Logger;

.field public static final c:Ljava/lang/String;

.field private static d:Lax/b7/a;


# instance fields
.field private a:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    const-class v0, Lax/b7/a;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/l6/j;->a(Ljava/lang/Class;)Ljava/util/logging/Logger;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    sput-object v0, Lax/b7/a;->b:Ljava/util/logging/Logger;

    .line 8
    #@8
    .line 9
    sget-object v0, Lcom/alphainventor/filemanager/license/datatypes/ProductCatalogImpl;->CATEGORY_PREMIUM_BASIC:Ljava/lang/String;

    .line 10
    #@a
    .line 11
    sput-object v0, Lax/b7/a;->c:Ljava/lang/String;

    .line 12
    #@c
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/b7/a;->a:Landroid/content/Context;

    .line 5
    #@5
    .line 6
    return-void
.end method

.method public static b()Lax/b7/a;
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/b7/a;->d:Lax/b7/a;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public static d(Landroid/content/Context;)V
    .locals 1

    #@0
    .line 1
    sget-object v0, Lax/b7/a;->d:Lax/b7/a;

    .line 2
    #@2
    .line 3
    if-nez v0, :cond_0

    .line 4
    #@4
    .line 5
    new-instance v0, Lax/b7/a;

    .line 6
    #@6
    .line 7
    invoke-direct {v0, p0}, Lax/b7/a;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    #@9
    .line 10
    sput-object v0, Lax/b7/a;->d:Lax/b7/a;

    .line 11
    #@b
    .line 12
    :cond_0
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    #@0
    .line 1
    const-string p1, ""

    .line 2
    #@2
    .line 3
    return-object p1
.end method

.method public c(Ljava/lang/String;)Z
    .locals 0

    #@0
    .line 1
    const/4 p1, 0x0

    #@1
    .line 2
    return p1
.end method

.method public e(Ljava/lang/String;)Z
    .locals 0

    #@0
    .line 1
    const/4 p1, 0x0

    #@1
    .line 2
    return p1
.end method
