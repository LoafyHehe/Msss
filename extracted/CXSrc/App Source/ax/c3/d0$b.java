# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 9 methods • 2 annotations • max 13 registers

.class public final Lax/c3/d0$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:I

.field public final c:I

.field public final d:J

.field public final e:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 2

    #@0
    const-wide/16 v0, -0x1

    #@2
    .line 18
    invoke-direct {p0, p1, v0, v1}, Lax/c3/d0$b;-><init>(Ljava/lang/Object;J)V

    #@5
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;IIJ)V
    .locals 7

    #@0
    const/4 v6, -0x1

    #@1
    move-object v0, p0

    #@2
    move-object v1, p1

    #@3
    move v2, p2

    #@4
    move v3, p3

    #@5
    move-wide v4, p4

    #@6
    .line 17
    invoke-direct/range {v0 .. v6}, Lax/c3/d0$b;-><init>(Ljava/lang/Object;IIJI)V

    #@9
    return-void
.end method

.method private constructor <init>(Ljava/lang/Object;IIJI)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    iput p2, p0, Lax/c3/d0$b;->b:I

    .line 7
    #@7
    .line 8
    iput p3, p0, Lax/c3/d0$b;->c:I

    .line 9
    #@9
    .line 10
    iput-wide p4, p0, Lax/c3/d0$b;->d:J

    .line 11
    #@b
    .line 12
    iput p6, p0, Lax/c3/d0$b;->e:I

    .line 13
    #@d
    .line 14
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;J)V
    .locals 7

    #@0
    const/4 v3, -0x1

    #@1
    const/4 v6, -0x1

    #@2
    const/4 v2, -0x1

    #@3
    move-object v0, p0

    #@4
    move-object v1, p1

    #@5
    move-wide v4, p2

    #@6
    .line 15
    invoke-direct/range {v0 .. v6}, Lax/c3/d0$b;-><init>(Ljava/lang/Object;IIJI)V

    #@9
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;JI)V
    .locals 7

    #@0
    const/4 v2, -0x1

    #@1
    const/4 v3, -0x1

    #@2
    move-object v0, p0

    #@3
    move-object v1, p1

    #@4
    move-wide v4, p2

    #@5
    move v6, p4

    #@6
    .line 16
    invoke-direct/range {v0 .. v6}, Lax/c3/d0$b;-><init>(Ljava/lang/Object;IIJI)V

    #@9
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Lax/c3/d0$b;
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    #@8
    .line 9
    return-object p0

    #@9
    .line 10
    :cond_0
    new-instance v1, Lax/c3/d0$b;

    .line 11
    #@b
    .line 12
    iget v3, p0, Lax/c3/d0$b;->b:I

    .line 13
    #@d
    .line 14
    iget v4, p0, Lax/c3/d0$b;->c:I

    .line 15
    #@f
    .line 16
    iget-wide v5, p0, Lax/c3/d0$b;->d:J

    .line 17
    #@11
    .line 18
    iget v7, p0, Lax/c3/d0$b;->e:I

    .line 19
    #@13
    .line 20
    move-object v2, p1

    #@14
    .line 21
    invoke-direct/range {v1 .. v7}, Lax/c3/d0$b;-><init>(Ljava/lang/Object;IIJI)V

    .line 22
    .line 23
    #@17
    .line 24
    return-object v1
.end method

.method public b()Z
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/c3/d0$b;->b:I

    .line 2
    #@2
    .line 3
    const/4 v1, -0x1

    #@3
    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    #@5
    .line 6
    const/4 v0, 0x1

    #@6
    .line 7
    return v0

    #@7
    .line 8
    :cond_0
    const/4 v0, 0x0

    #@8
    .line 9
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    #@3
    .line 4
    return v0

    #@4
    .line 5
    :cond_0
    instance-of v1, p1, Lax/c3/d0$b;

    .line 6
    #@6
    .line 7
    const/4 v2, 0x0

    #@7
    .line 8
    if-nez v1, :cond_1

    .line 9
    #@9
    .line 10
    return v2

    #@a
    .line 11
    :cond_1
    check-cast p1, Lax/c3/d0$b;

    .line 12
    #@c
    .line 13
    iget-object v1, p0, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    iget-object v3, p1, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 16
    #@10
    .line 17
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    #@13
    .line 20
    move-result v1

    #@14
    .line 21
    if-eqz v1, :cond_2

    .line 22
    #@16
    .line 23
    iget v1, p0, Lax/c3/d0$b;->b:I

    .line 24
    #@18
    .line 25
    iget v3, p1, Lax/c3/d0$b;->b:I

    .line 26
    #@1a
    .line 27
    if-ne v1, v3, :cond_2

    .line 28
    #@1c
    .line 29
    iget v1, p0, Lax/c3/d0$b;->c:I

    .line 30
    #@1e
    .line 31
    iget v3, p1, Lax/c3/d0$b;->c:I

    .line 32
    #@20
    .line 33
    if-ne v1, v3, :cond_2

    .line 34
    #@22
    .line 35
    iget-wide v3, p0, Lax/c3/d0$b;->d:J

    .line 36
    #@24
    .line 37
    iget-wide v5, p1, Lax/c3/d0$b;->d:J

    .line 38
    #@26
    .line 39
    cmp-long v1, v3, v5

    .line 40
    #@28
    .line 41
    if-nez v1, :cond_2

    .line 42
    #@2a
    .line 43
    iget v1, p0, Lax/c3/d0$b;->e:I

    .line 44
    #@2c
    .line 45
    iget p1, p1, Lax/c3/d0$b;->e:I

    .line 46
    #@2e
    .line 47
    if-ne v1, p1, :cond_2

    .line 48
    #@30
    .line 49
    return v0

    #@31
    .line 50
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/d0$b;->a:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    add-int/lit16 v0, v0, 0x20f

    .line 8
    #@8
    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    #@a
    .line 11
    iget v1, p0, Lax/c3/d0$b;->b:I

    .line 12
    #@c
    .line 13
    add-int/2addr v0, v1

    #@d
    .line 14
    mul-int/lit8 v0, v0, 0x1f

    .line 15
    #@f
    .line 16
    iget v1, p0, Lax/c3/d0$b;->c:I

    .line 17
    #@11
    .line 18
    add-int/2addr v0, v1

    #@12
    .line 19
    mul-int/lit8 v0, v0, 0x1f

    .line 20
    #@14
    .line 21
    iget-wide v1, p0, Lax/c3/d0$b;->d:J

    .line 22
    #@16
    .line 23
    long-to-int v2, v1

    #@17
    .line 24
    add-int/2addr v0, v2

    #@18
    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    #@1a
    .line 27
    iget v1, p0, Lax/c3/d0$b;->e:I

    .line 28
    #@1c
    .line 29
    add-int/2addr v0, v1

    #@1d
    .line 30
    return v0
.end method
