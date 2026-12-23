# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 4 fields • 4 methods • 0 annotations • max 7 registers

.class public final Lax/bd/x1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:J

.field public final d:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p4, p0, Lax/bd/x1;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p5, p0, Lax/bd/x1;->b:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/bd/x1;->d:Landroid/os/Bundle;

    .line 9
    #@9
    .line 10
    iput-wide p1, p0, Lax/bd/x1;->c:J

    .line 11
    #@b
    .line 12
    return-void
.end method

.method public static a(Lax/bd/h0;)Lax/bd/x1;
    .locals 6

    #@0
    .line 1
    new-instance v0, Lax/bd/x1;

    .line 2
    #@2
    .line 3
    iget-object v4, p0, Lax/bd/h0;->q:Ljava/lang/String;

    .line 4
    #@4
    .line 5
    iget-object v5, p0, Lax/bd/h0;->Y:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    iget-object v1, p0, Lax/bd/h0;->X:Lax/bd/f0;

    .line 8
    #@8
    .line 9
    invoke-virtual {v1}, Lax/bd/f0;->u()Landroid/os/Bundle;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v3

    #@c
    .line 13
    iget-wide v1, p0, Lax/bd/h0;->Z:J

    .line 14
    #@e
    .line 15
    invoke-direct/range {v0 .. v5}, Lax/bd/x1;-><init>(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    #@11
    .line 18
    return-object v0
.end method


# virtual methods
.method public final b()Lax/bd/h0;
    .locals 6

    #@0
    .line 1
    new-instance v0, Lax/bd/h0;

    .line 2
    #@2
    .line 3
    new-instance v2, Lax/bd/f0;

    .line 4
    #@4
    .line 5
    new-instance v1, Landroid/os/Bundle;

    .line 6
    #@6
    .line 7
    iget-object v3, p0, Lax/bd/x1;->d:Landroid/os/Bundle;

    .line 8
    #@8
    .line 9
    invoke-direct {v1, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 10
    .line 11
    #@b
    .line 12
    invoke-direct {v2, v1}, Lax/bd/f0;-><init>(Landroid/os/Bundle;)V

    .line 13
    .line 14
    #@e
    .line 15
    iget-object v1, p0, Lax/bd/x1;->a:Ljava/lang/String;

    .line 16
    #@10
    .line 17
    iget-wide v4, p0, Lax/bd/x1;->c:J

    .line 18
    #@12
    .line 19
    iget-object v3, p0, Lax/bd/x1;->b:Ljava/lang/String;

    .line 20
    #@14
    .line 21
    invoke-direct/range {v0 .. v5}, Lax/bd/h0;-><init>(Ljava/lang/String;Lax/bd/f0;Ljava/lang/String;J)V

    .line 22
    .line 23
    #@17
    .line 24
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/x1;->d:Landroid/os/Bundle;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v0

    #@6
    .line 7
    iget-object v1, p0, Lax/bd/x1;->b:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v2

    #@c
    .line 13
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v2

    #@10
    .line 17
    iget-object v3, p0, Lax/bd/x1;->a:Ljava/lang/String;

    .line 18
    #@12
    .line 19
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    #@15
    .line 22
    move-result-object v4

    #@16
    .line 23
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    #@19
    .line 26
    move-result v4

    #@1a
    .line 27
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    #@1d
    .line 30
    move-result v5

    #@1e
    .line 31
    add-int/lit8 v2, v2, 0xd

    .line 32
    #@20
    .line 33
    add-int/2addr v2, v4

    #@21
    .line 34
    new-instance v4, Ljava/lang/StringBuilder;

    .line 35
    #@23
    .line 36
    add-int/lit8 v2, v2, 0x8

    .line 37
    #@25
    .line 38
    add-int/2addr v2, v5

    #@26
    .line 39
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 40
    .line 41
    #@29
    .line 42
    const-string v2, "origin="

    .line 43
    #@2b
    .line 44
    const-string v5, ",name="

    .line 45
    #@2d
    .line 46
    invoke-static {v4, v2, v1, v5, v3}, Lax/ag/a0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    #@30
    .line 49
    const-string v1, ",params="

    .line 50
    #@32
    .line 51
    invoke-static {v4, v1, v0}, Lax/a9/d;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    #@35
    .line 54
    move-result-object v0

    #@36
    .line 55
    return-object v0
.end method
