# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/a0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:[I

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 3

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    const/16 v0, 0x8

    .line 5
    #@5
    .line 6
    invoke-static {v0}, Ljava/lang/Integer;->bitCount(I)I

    .line 7
    .line 8
    #@8
    .line 9
    move-result v1

    #@9
    .line 10
    const/4 v2, 0x1

    #@a
    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    #@c
    .line 13
    const/4 v0, 0x7

    #@d
    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 15
    .line 16
    #@10
    .line 17
    move-result v0

    #@11
    .line 18
    shl-int/2addr v0, v2

    #@12
    .line 19
    :cond_0
    add-int/lit8 v1, v0, -0x1

    .line 20
    #@14
    .line 21
    iput v1, p0, Lax/a0/d;->d:I

    .line 22
    #@16
    .line 23
    new-array v0, v0, [I

    .line 24
    #@18
    .line 25
    iput-object v0, p0, Lax/a0/d;->a:[I

    .line 26
    #@1a
    .line 27
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/a0/d;->a:[I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/a0/d;->c:I

    .line 4
    #@4
    .line 5
    aput p1, v0, v1

    .line 6
    #@6
    .line 7
    add-int/lit8 v1, v1, 0x1

    .line 8
    #@8
    .line 9
    iget p1, p0, Lax/a0/d;->d:I

    .line 10
    #@a
    .line 11
    and-int/2addr p1, v1

    #@b
    .line 12
    iput p1, p0, Lax/a0/d;->c:I

    .line 13
    #@d
    .line 14
    iget v1, p0, Lax/a0/d;->b:I

    .line 15
    #@f
    .line 16
    if-ne p1, v1, :cond_1

    .line 17
    #@11
    .line 18
    array-length p1, v0

    #@12
    .line 19
    sub-int v2, p1, v1

    .line 20
    #@14
    .line 21
    shl-int/lit8 v3, p1, 0x1

    .line 22
    #@16
    .line 23
    if-ltz v3, :cond_0

    .line 24
    #@18
    .line 25
    new-array v4, v3, [I

    .line 26
    #@1a
    .line 27
    const/4 v5, 0x0

    #@1b
    .line 28
    invoke-static {v5, v1, p1, v0, v4}, Lax/bd/o0;->b(III[I[I)V

    .line 29
    .line 30
    #@1e
    .line 31
    iget-object v0, p0, Lax/a0/d;->a:[I

    .line 32
    #@20
    .line 33
    iget v1, p0, Lax/a0/d;->b:I

    .line 34
    #@22
    .line 35
    invoke-static {v2, v5, v1, v0, v4}, Lax/bd/o0;->b(III[I[I)V

    .line 36
    .line 37
    #@25
    .line 38
    iput-object v4, p0, Lax/a0/d;->a:[I

    .line 39
    #@27
    .line 40
    iput v5, p0, Lax/a0/d;->b:I

    .line 41
    #@29
    .line 42
    iput p1, p0, Lax/a0/d;->c:I

    .line 43
    #@2b
    .line 44
    add-int/lit8 v3, v3, -0x1

    .line 45
    #@2d
    .line 46
    iput v3, p0, Lax/a0/d;->d:I

    .line 47
    #@2f
    .line 48
    return-void

    #@30
    .line 49
    :cond_0
    const-string p1, "Max array capacity exceeded"

    .line 50
    #@32
    .line 51
    invoke-static {p1}, Lax/bg/u;->p(Ljava/lang/String;)V

    .line 52
    .line 53
    #@35
    .line 54
    :cond_1
    return-void
.end method
