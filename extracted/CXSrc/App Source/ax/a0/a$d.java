# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 10 methods • 3 annotations • max 6 registers

.class public final Lax/a0/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Ljava/util/Map$Entry;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/a0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public X:I

.field public Y:Z

.field public final synthetic Z:Lax/a0/a;

.field public q:I


# direct methods
.method public constructor <init>(Lax/a0/a;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/a0/a$d;->Z:Lax/a0/a;

    .line 5
    #@5
    .line 6
    iget p1, p1, Lax/a0/s;->Y:I

    .line 7
    #@7
    .line 8
    add-int/lit8 p1, p1, -0x1

    .line 9
    #@9
    .line 10
    iput p1, p0, Lax/a0/a$d;->q:I

    .line 11
    #@b
    .line 12
    const/4 p1, -0x1

    #@c
    .line 13
    iput p1, p0, Lax/a0/a$d;->X:I

    .line 14
    #@e
    .line 15
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/a$d;->Y:Z

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-eqz v0, :cond_2

    .line 5
    #@5
    .line 6
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 7
    #@7
    .line 8
    if-nez v0, :cond_0

    .line 9
    #@9
    .line 10
    goto :goto_0

    #@a
    .line 11
    :cond_0
    check-cast p1, Ljava/util/Map$Entry;

    .line 12
    #@c
    .line 13
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 14
    .line 15
    #@f
    .line 16
    move-result-object v0

    #@10
    .line 17
    iget v2, p0, Lax/a0/a$d;->X:I

    .line 18
    #@12
    .line 19
    iget-object v3, p0, Lax/a0/a$d;->Z:Lax/a0/a;

    .line 20
    #@14
    .line 21
    invoke-virtual {v3, v2}, Lax/a0/s;->g(I)Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v2

    #@18
    .line 25
    invoke-static {v0, v2}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    #@1b
    .line 28
    move-result v0

    #@1c
    .line 29
    if-eqz v0, :cond_1

    .line 30
    #@1e
    .line 31
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object p1

    #@22
    .line 35
    iget v0, p0, Lax/a0/a$d;->X:I

    .line 36
    #@24
    .line 37
    invoke-virtual {v3, v0}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    invoke-static {p1, v0}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    #@2b
    .line 44
    move-result p1

    #@2c
    .line 45
    if-eqz p1, :cond_1

    .line 46
    #@2e
    .line 47
    const/4 p1, 0x1

    #@2f
    .line 48
    return p1

    #@30
    .line 49
    :cond_1
    :goto_0
    return v1

    #@31
    .line 50
    :cond_2
    const-string p1, "This container does not support retaining Map.Entry objects"

    .line 51
    #@33
    .line 52
    invoke-static {p1}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 53
    .line 54
    #@36
    .line 55
    return v1
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TK;"
        }
    .end annotation

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/a$d;->Y:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/a0/a$d;->Z:Lax/a0/a;

    .line 6
    #@6
    .line 7
    iget v1, p0, Lax/a0/a$d;->X:I

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1}, Lax/a0/s;->g(I)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    return-object v0

    #@d
    .line 14
    :cond_0
    const-string v0, "This container does not support retaining Map.Entry objects"

    .line 15
    #@f
    .line 16
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    const/4 v0, 0x0

    #@13
    .line 20
    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/a$d;->Y:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/a0/a$d;->Z:Lax/a0/a;

    .line 6
    #@6
    .line 7
    iget v1, p0, Lax/a0/a$d;->X:I

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    return-object v0

    #@d
    .line 14
    :cond_0
    const-string v0, "This container does not support retaining Map.Entry objects"

    .line 15
    #@f
    .line 16
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    const/4 v0, 0x0

    #@13
    .line 20
    return-object v0
.end method

.method public final hasNext()Z
    .locals 2

    #@0
    .line 1
    iget v0, p0, Lax/a0/a$d;->X:I

    .line 2
    #@2
    .line 3
    iget v1, p0, Lax/a0/a$d;->q:I

    .line 4
    #@4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    #@6
    .line 7
    const/4 v0, 0x1

    #@7
    .line 8
    return v0

    #@8
    .line 9
    :cond_0
    const/4 v0, 0x0

    #@9
    .line 10
    return v0
.end method

.method public final hashCode()I
    .locals 4

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/a$d;->Y:Z

    .line 2
    #@2
    .line 3
    const/4 v1, 0x0

    #@3
    .line 4
    if-eqz v0, :cond_2

    .line 5
    #@5
    .line 6
    iget v0, p0, Lax/a0/a$d;->X:I

    .line 7
    #@7
    .line 8
    iget-object v2, p0, Lax/a0/a$d;->Z:Lax/a0/a;

    .line 9
    #@9
    .line 10
    invoke-virtual {v2, v0}, Lax/a0/s;->g(I)Ljava/lang/Object;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    iget v3, p0, Lax/a0/a$d;->X:I

    .line 15
    #@f
    .line 16
    invoke-virtual {v2, v3}, Lax/a0/s;->k(I)Ljava/lang/Object;

    .line 17
    .line 18
    #@12
    .line 19
    move-result-object v2

    #@13
    .line 20
    if-nez v0, :cond_0

    .line 21
    #@15
    .line 22
    const/4 v0, 0x0

    #@16
    .line 23
    goto :goto_0

    #@17
    .line 24
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 25
    .line 26
    #@1a
    .line 27
    move-result v0

    #@1b
    .line 28
    :goto_0
    if-nez v2, :cond_1

    .line 29
    #@1d
    .line 30
    goto :goto_1

    #@1e
    .line 31
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 32
    .line 33
    #@21
    .line 34
    move-result v1

    #@22
    .line 35
    :goto_1
    xor-int/2addr v0, v1

    #@23
    .line 36
    return v0

    #@24
    .line 37
    :cond_2
    const-string v0, "This container does not support retaining Map.Entry objects"

    .line 38
    #@26
    .line 39
    invoke-static {v0}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 40
    .line 41
    #@29
    .line 42
    return v1
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/a0/a$d;->hasNext()Z

    .line 2
    .line 3
    #@3
    .line 4
    move-result v0

    #@4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    #@6
    .line 7
    iget v0, p0, Lax/a0/a$d;->X:I

    .line 8
    #@8
    .line 9
    const/4 v1, 0x1

    #@9
    .line 10
    add-int/2addr v0, v1

    #@a
    .line 11
    iput v0, p0, Lax/a0/a$d;->X:I

    .line 12
    #@c
    .line 13
    iput-boolean v1, p0, Lax/a0/a$d;->Y:Z

    .line 14
    #@e
    .line 15
    return-object p0

    #@f
    .line 16
    :cond_0
    invoke-static {}, Lax/bg/u;->q()V

    .line 17
    .line 18
    #@12
    .line 19
    const/4 v0, 0x0

    #@13
    .line 20
    return-object v0
.end method

.method public final remove()V
    .locals 2

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/a$d;->Y:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/a0/a$d;->Z:Lax/a0/a;

    .line 6
    #@6
    .line 7
    iget v1, p0, Lax/a0/a$d;->X:I

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1}, Lax/a0/s;->i(I)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    iget v0, p0, Lax/a0/a$d;->X:I

    .line 13
    #@d
    .line 14
    add-int/lit8 v0, v0, -0x1

    .line 15
    #@f
    .line 16
    iput v0, p0, Lax/a0/a$d;->X:I

    .line 17
    #@11
    .line 18
    iget v0, p0, Lax/a0/a$d;->q:I

    .line 19
    #@13
    .line 20
    add-int/lit8 v0, v0, -0x1

    .line 21
    #@15
    .line 22
    iput v0, p0, Lax/a0/a$d;->q:I

    .line 23
    #@17
    .line 24
    const/4 v0, 0x0

    #@18
    .line 25
    iput-boolean v0, p0, Lax/a0/a$d;->Y:Z

    .line 26
    #@1a
    .line 27
    return-void

    #@1b
    .line 28
    :cond_0
    invoke-static {}, Lax/bg/u;->k()V

    .line 29
    .line 30
    #@1e
    .line 31
    return-void
.end method

.method public final setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)TV;"
        }
    .end annotation

    #@0
    .line 1
    iget-boolean v0, p0, Lax/a0/a$d;->Y:Z

    .line 2
    #@2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    #@4
    .line 5
    iget-object v0, p0, Lax/a0/a$d;->Z:Lax/a0/a;

    .line 6
    #@6
    .line 7
    iget v1, p0, Lax/a0/a$d;->X:I

    .line 8
    #@8
    .line 9
    invoke-virtual {v0, v1, p1}, Lax/a0/s;->j(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object p1

    #@c
    .line 13
    return-object p1

    #@d
    .line 14
    :cond_0
    const-string p1, "This container does not support retaining Map.Entry objects"

    .line 15
    #@f
    .line 16
    invoke-static {p1}, Lax/c4/d;->u(Ljava/lang/String;)V

    .line 17
    .line 18
    #@12
    .line 19
    const/4 p1, 0x0

    #@13
    .line 20
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    invoke-virtual {p0}, Lax/a0/a$d;->getKey()Ljava/lang/Object;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object v1

    #@9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    #@c
    .line 13
    const-string v1, "="

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    #@11
    .line 18
    invoke-virtual {p0}, Lax/a0/a$d;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    #@14
    .line 21
    move-result-object v1

    #@15
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    #@18
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    return-object v0
.end method
