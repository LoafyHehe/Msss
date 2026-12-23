# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 0 annotations • max 9 registers

.class public final Lax/bd/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:J

.field public final synthetic Y:Lax/bd/v0;

.field public final synthetic q:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lax/bd/v0;Ljava/lang/String;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/a;->q:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    iput-wide p3, p0, Lax/bd/a;->X:J

    .line 7
    #@7
    .line 8
    iput-object p1, p0, Lax/bd/a;->Y:Lax/bd/v0;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/a;->Y:Lax/bd/v0;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, p0, Lax/bd/a;->q:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    invoke-static {v1}, Lax/ic/k;->d(Ljava/lang/String;)V

    .line 9
    .line 10
    #@a
    .line 11
    iget-object v2, v0, Lax/bd/v0;->Y:Lax/a0/a;

    .line 12
    #@c
    .line 13
    invoke-virtual {v2}, Lax/a0/s;->isEmpty()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v3

    #@10
    .line 17
    iget-wide v4, p0, Lax/bd/a;->X:J

    .line 18
    #@12
    .line 19
    if-eqz v3, :cond_0

    .line 20
    #@14
    .line 21
    iput-wide v4, v0, Lax/bd/v0;->Z:J

    .line 22
    #@16
    .line 23
    :cond_0
    invoke-virtual {v2, v1}, Lax/a0/s;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    #@19
    .line 26
    move-result-object v3

    #@1a
    .line 27
    check-cast v3, Ljava/lang/Integer;

    .line 28
    #@1c
    .line 29
    const/4 v6, 0x1

    #@1d
    .line 30
    if-eqz v3, :cond_1

    .line 31
    #@1f
    .line 32
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    #@22
    .line 35
    move-result v0

    #@23
    .line 36
    add-int/2addr v0, v6

    #@24
    .line 37
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    invoke-virtual {v2, v1, v0}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    #@2b
    .line 44
    return-void

    #@2c
    .line 45
    :cond_1
    iget v3, v2, Lax/a0/s;->Y:I

    .line 46
    #@2e
    .line 47
    const/16 v7, 0x64

    .line 48
    #@30
    .line 49
    if-lt v3, v7, :cond_2

    .line 50
    #@32
    .line 51
    iget-object v0, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 52
    #@34
    .line 53
    check-cast v0, Lax/bd/d3;

    .line 54
    #@36
    .line 55
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 56
    #@38
    .line 57
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 58
    .line 59
    #@3b
    .line 60
    iget-object v0, v0, Lax/bd/w1;->r0:Lax/bd/u1;

    .line 61
    #@3d
    .line 62
    const-string v1, "Too many ads visible"

    .line 63
    #@3f
    .line 64
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 65
    .line 66
    #@42
    .line 67
    return-void

    #@43
    .line 68
    :cond_2
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v3

    #@47
    .line 72
    invoke-virtual {v2, v1, v3}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    #@4a
    .line 75
    iget-object v0, v0, Lax/bd/v0;->X:Lax/a0/a;

    .line 76
    #@4c
    .line 77
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 78
    .line 79
    #@4f
    .line 80
    move-result-object v2

    #@50
    .line 81
    invoke-virtual {v0, v1, v2}, Lax/a0/s;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    #@53
    .line 84
    return-void
.end method
