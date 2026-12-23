# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/n2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lax/bd/d3;


# direct methods
.method public constructor <init>(Lax/bd/b9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object p1, p1, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 5
    #@5
    .line 6
    iput-object p1, p0, Lax/bd/n2;->a:Lax/bd/d3;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 5

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/n2;->a:Lax/bd/d3;

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    :try_start_0
    iget-object v2, v0, Lax/bd/d3;->q:Landroid/content/Context;

    .line 5
    #@5
    .line 6
    invoke-static {v2}, Lax/oc/c;->a(Landroid/content/Context;)Lax/oc/b;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v2

    #@9
    .line 10
    const-string v3, "com.android.vending"

    .line 11
    #@b
    .line 12
    const/16 v4, 0x80

    .line 13
    #@d
    .line 14
    invoke-virtual {v2, v4, v3}, Lax/oc/b;->b(ILjava/lang/String;)Landroid/content/pm/PackageInfo;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v2

    #@11
    .line 18
    iget v0, v2, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    #@13
    .line 20
    const v2, 0x4d17ab4

    .line 21
    .line 22
    #@16
    .line 23
    if-lt v0, v2, :cond_0

    .line 24
    #@18
    .line 25
    const/4 v0, 0x1

    #@19
    .line 26
    return v0

    #@1a
    .line 27
    :cond_0
    return v1

    #@1b
    .line 28
    :catch_0
    move-exception v2

    #@1c
    .line 29
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 30
    #@1e
    .line 31
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 32
    .line 33
    #@21
    .line 34
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 35
    #@23
    .line 36
    const-string v3, "Failed to retrieve Play Store version for Install Referrer"

    .line 37
    #@25
    .line 38
    invoke-virtual {v0, v2, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    return v1
.end method
