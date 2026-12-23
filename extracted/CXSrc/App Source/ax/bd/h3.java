# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 5 fields • 2 methods • 0 annotations • max 8 registers

.class public final Lax/bd/h3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/lang/String;

.field public final synthetic Y:Ljava/lang/String;

.field public final synthetic Z:J

.field public final synthetic n0:Lax/bd/e4;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/e4;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/h3;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-object p3, p0, Lax/bd/h3;->X:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    iput-object p4, p0, Lax/bd/h3;->Y:Ljava/lang/String;

    .line 9
    #@9
    .line 10
    iput-wide p5, p0, Lax/bd/h3;->Z:J

    .line 11
    #@b
    .line 12
    iput-object p1, p0, Lax/bd/h3;->n0:Lax/bd/e4;

    .line 13
    #@d
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/h3;->n0:Lax/bd/e4;

    .line 2
    #@2
    .line 3
    iget-object v0, v0, Lax/bd/e4;->e:Lax/bd/b9;

    .line 4
    #@4
    .line 5
    iget-object v1, p0, Lax/bd/h3;->X:Ljava/lang/String;

    .line 6
    #@6
    .line 7
    iget-object v2, p0, Lax/bd/h3;->q:Ljava/lang/String;

    .line 8
    #@8
    .line 9
    if-nez v2, :cond_1

    .line 10
    #@a
    .line 11
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 12
    .line 13
    #@d
    .line 14
    move-result-object v2

    #@e
    .line 15
    invoke-virtual {v2}, Lax/bd/z2;->i()V

    .line 16
    .line 17
    #@11
    .line 18
    iget-object v2, v0, Lax/bd/b9;->P0:Ljava/lang/String;

    .line 19
    #@13
    .line 20
    if-eqz v2, :cond_0

    .line 21
    #@15
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    #@18
    .line 25
    move-result v2

    #@19
    .line 26
    if-nez v2, :cond_0

    .line 27
    #@1b
    .line 28
    return-void

    #@1c
    .line 29
    :cond_0
    iput-object v1, v0, Lax/bd/b9;->P0:Ljava/lang/String;

    .line 30
    #@1e
    .line 31
    const/4 v1, 0x0

    #@1f
    .line 32
    iput-object v1, v0, Lax/bd/b9;->O0:Lax/bd/j6;

    .line 33
    #@21
    .line 34
    return-void

    #@22
    .line 35
    :cond_1
    new-instance v3, Lax/bd/j6;

    .line 36
    #@24
    .line 37
    iget-wide v4, p0, Lax/bd/h3;->Z:J

    .line 38
    #@26
    .line 39
    iget-object v6, p0, Lax/bd/h3;->Y:Ljava/lang/String;

    .line 40
    #@28
    .line 41
    invoke-direct {v3, v4, v5, v6, v2}, Lax/bd/j6;-><init>(JLjava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    #@2b
    .line 44
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 45
    .line 46
    #@2e
    .line 47
    move-result-object v2

    #@2f
    .line 48
    invoke-virtual {v2}, Lax/bd/z2;->i()V

    .line 49
    .line 50
    #@32
    .line 51
    iget-object v2, v0, Lax/bd/b9;->P0:Ljava/lang/String;

    .line 52
    #@34
    .line 53
    if-eqz v2, :cond_2

    .line 54
    #@36
    .line 55
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    #@39
    .line 58
    :cond_2
    iput-object v1, v0, Lax/bd/b9;->P0:Ljava/lang/String;

    .line 59
    #@3b
    .line 60
    iput-object v3, v0, Lax/bd/b9;->O0:Lax/bd/j6;

    .line 61
    #@3d
    .line 62
    return-void
.end method
