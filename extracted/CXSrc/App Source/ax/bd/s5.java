# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 10 registers

.class public final synthetic Lax/bd/s5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic X:Ljava/util/List;

.field public final synthetic q:Lax/bd/z5;


# direct methods
.method public synthetic constructor <init>(Lax/bd/z5;Ljava/util/List;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/s5;->q:Lax/bd/z5;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/bd/s5;->X:Ljava/util/List;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/s5;->q:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/x0;->i()V

    .line 4
    .line 5
    #@5
    .line 6
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    #@7
    .line 8
    const/16 v2, 0x1e

    .line 9
    #@9
    .line 10
    if-ge v1, v2, :cond_0

    .line 11
    #@b
    .line 12
    return-void

    #@c
    .line 13
    :cond_0
    iget-object v1, v0, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 14
    #@e
    .line 15
    check-cast v1, Lax/bd/d3;

    .line 16
    #@10
    .line 17
    iget-object v1, v1, Lax/bd/d3;->n0:Lax/bd/k2;

    .line 18
    #@12
    .line 19
    invoke-static {v1}, Lax/bd/d3;->k(Lax/bd/f4;)V

    .line 20
    .line 21
    #@15
    .line 22
    invoke-virtual {v1}, Lax/bd/k2;->o()Landroid/util/SparseArray;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object v1

    #@19
    .line 26
    iget-object v2, p0, Lax/bd/s5;->X:Ljava/util/List;

    .line 27
    #@1b
    .line 28
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    #@1e
    .line 31
    move-result-object v2

    #@1f
    .line 32
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    #@22
    .line 35
    move-result v3

    #@23
    .line 36
    if-eqz v3, :cond_3

    .line 37
    #@25
    .line 38
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    #@28
    .line 41
    move-result-object v3

    #@29
    .line 42
    check-cast v3, Lax/bd/c8;

    .line 43
    #@2b
    .line 44
    iget v4, v3, Lax/bd/c8;->Y:I

    .line 45
    #@2d
    .line 46
    invoke-virtual {v1, v4}, Landroid/util/SparseArray;->contains(I)Z

    .line 47
    .line 48
    #@30
    .line 49
    move-result v5

    #@31
    .line 50
    if-eqz v5, :cond_2

    .line 51
    #@33
    .line 52
    invoke-virtual {v1, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    #@36
    .line 55
    move-result-object v4

    #@37
    .line 56
    check-cast v4, Ljava/lang/Long;

    .line 57
    #@39
    .line 58
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 59
    .line 60
    #@3c
    .line 61
    move-result-wide v4

    #@3d
    .line 62
    iget-wide v6, v3, Lax/bd/c8;->X:J

    .line 63
    #@3f
    .line 64
    cmp-long v8, v4, v6

    .line 65
    #@41
    .line 66
    if-gez v8, :cond_1

    .line 67
    #@43
    .line 68
    :cond_2
    invoke-virtual {v0}, Lax/bd/z5;->F()Ljava/util/PriorityQueue;

    .line 69
    .line 70
    #@46
    .line 71
    move-result-object v4

    #@47
    .line 72
    invoke-virtual {v4, v3}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    #@4a
    .line 75
    goto :goto_0

    #@4b
    .line 76
    :cond_3
    invoke-virtual {v0}, Lax/bd/z5;->G()V

    .line 77
    .line 78
    #@4e
    .line 79
    return-void
.end method
