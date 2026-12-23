# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 4 methods • 0 annotations • max 6 registers

.class public final Lax/b6/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Z

.field public final d:Z


# direct methods
.method public constructor <init>(ZZZZ)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-boolean p1, p0, Lax/b6/b;->a:Z

    .line 5
    #@5
    .line 6
    iput-boolean p2, p0, Lax/b6/b;->b:Z

    .line 7
    #@7
    .line 8
    iput-boolean p3, p0, Lax/b6/b;->c:Z

    .line 9
    #@9
    .line 10
    iput-boolean p4, p0, Lax/b6/b;->d:Z

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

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
    instance-of v1, p1, Lax/b6/b;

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
    check-cast p1, Lax/b6/b;

    .line 12
    #@c
    .line 13
    iget-boolean v1, p0, Lax/b6/b;->a:Z

    .line 14
    #@e
    .line 15
    iget-boolean v3, p1, Lax/b6/b;->a:Z

    .line 16
    #@10
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    #@12
    .line 19
    return v2

    #@13
    .line 20
    :cond_2
    iget-boolean v1, p0, Lax/b6/b;->b:Z

    .line 21
    #@15
    .line 22
    iget-boolean v3, p1, Lax/b6/b;->b:Z

    .line 23
    #@17
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    #@19
    .line 26
    return v2

    #@1a
    .line 27
    :cond_3
    iget-boolean v1, p0, Lax/b6/b;->c:Z

    .line 28
    #@1c
    .line 29
    iget-boolean v3, p1, Lax/b6/b;->c:Z

    .line 30
    #@1e
    .line 31
    if-eq v1, v3, :cond_4

    .line 32
    #@20
    .line 33
    return v2

    #@21
    .line 34
    :cond_4
    iget-boolean v1, p0, Lax/b6/b;->d:Z

    .line 35
    #@23
    .line 36
    iget-boolean p1, p1, Lax/b6/b;->d:Z

    .line 37
    #@25
    .line 38
    if-eq v1, p1, :cond_5

    .line 39
    #@27
    .line 40
    return v2

    #@28
    .line 41
    :cond_5
    return v0
.end method

.method public final hashCode()I
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x1

    #@1
    .line 2
    iget-boolean v1, p0, Lax/b6/b;->a:Z

    .line 3
    #@3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    #@5
    .line 6
    const/4 v1, 0x1

    #@6
    .line 7
    :cond_0
    mul-int/lit8 v1, v1, 0x1f

    .line 8
    #@8
    .line 9
    iget-boolean v2, p0, Lax/b6/b;->b:Z

    .line 10
    #@a
    .line 11
    if-eqz v2, :cond_1

    .line 12
    #@c
    .line 13
    const/4 v2, 0x1

    #@d
    .line 14
    :cond_1
    add-int/2addr v1, v2

    #@e
    .line 15
    mul-int/lit8 v1, v1, 0x1f

    .line 16
    #@10
    .line 17
    iget-boolean v2, p0, Lax/b6/b;->c:Z

    .line 18
    #@12
    .line 19
    if-eqz v2, :cond_2

    .line 20
    #@14
    .line 21
    const/4 v2, 0x1

    #@15
    .line 22
    :cond_2
    add-int/2addr v1, v2

    #@16
    .line 23
    mul-int/lit8 v1, v1, 0x1f

    .line 24
    #@18
    .line 25
    iget-boolean v2, p0, Lax/b6/b;->d:Z

    .line 26
    #@1a
    .line 27
    if-eqz v2, :cond_3

    .line 28
    #@1c
    .line 29
    goto :goto_0

    #@1d
    .line 30
    :cond_3
    move v0, v2

    #@1e
    .line 31
    :goto_0
    add-int/2addr v1, v0

    #@1f
    .line 32
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    const-string v1, "NetworkState(isConnected="

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    iget-boolean v1, p0, Lax/b6/b;->a:Z

    .line 9
    #@9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    #@c
    .line 13
    const-string v1, ", isValidated="

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    #@11
    .line 18
    iget-boolean v1, p0, Lax/b6/b;->b:Z

    .line 19
    #@13
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    #@16
    .line 23
    const-string v1, ", isMetered="

    .line 24
    #@18
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    #@1b
    .line 28
    iget-boolean v1, p0, Lax/b6/b;->c:Z

    .line 29
    #@1d
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    #@20
    .line 33
    const-string v1, ", isNotRoaming="

    .line 34
    #@22
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    #@25
    .line 38
    iget-boolean v1, p0, Lax/b6/b;->d:Z

    .line 39
    #@27
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    #@2a
    .line 43
    const/16 v1, 0x29

    .line 44
    #@2c
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    #@2f
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    #@32
    .line 51
    move-result-object v0

    #@33
    .line 52
    return-object v0
.end method
