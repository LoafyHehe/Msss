# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/bd/a9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lax/bd/b9;

.field public b:I

.field public c:J


# direct methods
.method public constructor <init>(Lax/bd/b9;)V
    .locals 2

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/a9;->a:Lax/bd/b9;

    .line 5
    #@5
    .line 6
    const/4 p1, 0x1

    #@6
    .line 7
    iput p1, p0, Lax/bd/a9;->b:I

    .line 8
    #@8
    .line 9
    invoke-virtual {p0}, Lax/bd/a9;->a()J

    .line 10
    .line 11
    #@b
    .line 12
    move-result-wide v0

    #@c
    .line 13
    iput-wide v0, p0, Lax/bd/a9;->c:J

    .line 14
    #@e
    .line 15
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/a9;->a:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    invoke-static {v0}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 4
    .line 5
    #@5
    .line 6
    sget-object v1, Lax/bd/a1;->v:Lax/bd/z0;

    .line 7
    #@7
    .line 8
    const/4 v2, 0x0

    #@8
    .line 9
    invoke-virtual {v1, v2}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v1

    #@c
    .line 13
    check-cast v1, Ljava/lang/Long;

    .line 14
    #@e
    .line 15
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 16
    .line 17
    #@11
    .line 18
    move-result-wide v3

    #@12
    .line 19
    sget-object v1, Lax/bd/a1;->w:Lax/bd/z0;

    .line 20
    #@14
    .line 21
    invoke-virtual {v1, v2}, Lax/bd/z0;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v1

    #@18
    .line 25
    check-cast v1, Ljava/lang/Long;

    .line 26
    #@1a
    .line 27
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-wide v1

    #@1e
    .line 31
    const/4 v5, 0x1

    #@1f
    .line 32
    :goto_0
    iget v6, p0, Lax/bd/a9;->b:I

    .line 33
    #@21
    .line 34
    if-ge v5, v6, :cond_1

    .line 35
    #@23
    .line 36
    add-long/2addr v3, v3

    #@24
    .line 37
    cmp-long v6, v3, v1

    .line 38
    #@26
    .line 39
    if-ltz v6, :cond_0

    .line 40
    #@28
    .line 41
    goto :goto_1

    #@29
    .line 42
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 43
    #@2b
    .line 44
    goto :goto_0

    #@2c
    .line 45
    :cond_1
    :goto_1
    invoke-virtual {v0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object v0

    #@30
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    #@33
    .line 52
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 53
    .line 54
    #@36
    .line 55
    move-result-wide v5

    #@37
    .line 56
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 57
    .line 58
    #@3a
    .line 59
    move-result-wide v0

    #@3b
    .line 60
    add-long/2addr v0, v5

    #@3c
    .line 61
    return-wide v0
.end method
