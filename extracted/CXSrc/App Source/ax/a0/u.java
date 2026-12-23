# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 0 annotations • max 9 registers

.class public final Lax/a0/u;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/a0/u;->a:Ljava/lang/Object;

    .line 7
    #@7
    .line 8
    return-void
.end method

.method public static final a(Lax/a0/t;I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lax/a0/t<",
            "TE;>;I)TE;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/a0/t;->X:[I

    .line 5
    #@5
    .line 6
    iget v1, p0, Lax/a0/t;->Z:I

    .line 7
    #@7
    .line 8
    invoke-static {v1, p1, v0}, Lax/b0/a;->a(II[I)I

    .line 9
    .line 10
    #@a
    .line 11
    move-result p1

    #@b
    .line 12
    if-ltz p1, :cond_1

    .line 13
    #@d
    .line 14
    iget-object p0, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    aget-object p0, p0, p1

    .line 17
    #@11
    .line 18
    sget-object p1, Lax/a0/u;->a:Ljava/lang/Object;

    .line 19
    #@13
    .line 20
    if-ne p0, p1, :cond_0

    .line 21
    #@15
    .line 22
    goto :goto_0

    #@16
    .line 23
    :cond_0
    return-object p0

    #@17
    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x0

    #@18
    .line 25
    return-object p0
.end method

.method public static final b(Lax/a0/t;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lax/a0/t<",
            "TE;>;)V"
        }
    .end annotation

    #@0
    .line 1
    iget v0, p0, Lax/a0/t;->Z:I

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/a0/t;->X:[I

    .line 4
    #@4
    .line 5
    iget-object v2, p0, Lax/a0/t;->Y:[Ljava/lang/Object;

    .line 6
    #@6
    .line 7
    const/4 v3, 0x0

    #@7
    .line 8
    const/4 v4, 0x0

    #@8
    .line 9
    const/4 v5, 0x0

    #@9
    .line 10
    :goto_0
    if-ge v4, v0, :cond_2

    .line 11
    #@b
    .line 12
    aget-object v6, v2, v4

    .line 13
    #@d
    .line 14
    sget-object v7, Lax/a0/u;->a:Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    if-eq v6, v7, :cond_1

    .line 17
    #@11
    .line 18
    if-eq v4, v5, :cond_0

    .line 19
    #@13
    .line 20
    aget v7, v1, v4

    .line 21
    #@15
    .line 22
    aput v7, v1, v5

    .line 23
    #@17
    .line 24
    aput-object v6, v2, v5

    .line 25
    #@19
    .line 26
    const/4 v6, 0x0

    #@1a
    .line 27
    aput-object v6, v2, v4

    .line 28
    #@1c
    .line 29
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 30
    #@1e
    .line 31
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 32
    #@20
    .line 33
    goto :goto_0

    #@21
    .line 34
    :cond_2
    iput-boolean v3, p0, Lax/a0/t;->q:Z

    .line 35
    #@23
    .line 36
    iput v5, p0, Lax/a0/t;->Z:I

    .line 37
    #@25
    .line 38
    return-void
.end method
