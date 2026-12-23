# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 5 registers

.class public final Lax/bd/t8;
.super Lax/bd/y;
.source "SourceFile"


# instance fields
.field public final synthetic e:Lax/bd/b9;


# direct methods
.method public constructor <init>(Lax/bd/b9;Lax/bd/h4;)V
    .locals 0

    #@0
    .line 1
    iput-object p1, p0, Lax/bd/t8;->e:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    invoke-direct {p0, p2}, Lax/bd/y;-><init>(Lax/bd/h4;)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/t8;->e:Lax/bd/b9;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Lax/bd/b9;->c()Lax/bd/z2;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object v1

    #@6
    .line 7
    invoke-virtual {v1}, Lax/bd/z2;->i()V

    .line 8
    .line 9
    #@9
    .line 10
    iget-object v1, v0, Lax/bd/b9;->z0:Ljava/util/LinkedList;

    .line 11
    #@b
    .line 12
    invoke-virtual {v1}, Ljava/util/LinkedList;->pollFirst()Ljava/lang/Object;

    .line 13
    .line 14
    #@e
    .line 15
    move-result-object v1

    #@f
    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    #@11
    .line 18
    if-eqz v1, :cond_0

    .line 19
    #@13
    .line 20
    invoke-virtual {v0}, Lax/bd/b9;->g()Lax/nc/c;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v2

    #@17
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    #@1a
    .line 27
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 28
    .line 29
    #@1d
    .line 30
    move-result-wide v2

    #@1e
    .line 31
    iput-wide v2, v0, Lax/bd/b9;->R0:J

    .line 32
    #@20
    .line 33
    invoke-virtual {v0}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 34
    .line 35
    #@23
    .line 36
    move-result-object v2

    #@24
    .line 37
    iget-object v2, v2, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 38
    #@26
    .line 39
    const-string v3, "Sending trigger URI notification to app"

    .line 40
    #@28
    .line 41
    invoke-virtual {v2, v1, v3}, Lax/bd/u1;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    #@2b
    .line 44
    new-instance v2, Landroid/content/Intent;

    .line 45
    #@2d
    .line 46
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 47
    .line 48
    #@30
    .line 49
    const-string v3, "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"

    .line 50
    #@32
    .line 51
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 52
    .line 53
    #@35
    .line 54
    invoke-virtual {v2, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 55
    .line 56
    #@38
    .line 57
    iget-object v1, v0, Lax/bd/b9;->u0:Lax/bd/d3;

    .line 58
    #@3a
    .line 59
    iget-object v1, v1, Lax/bd/d3;->q:Landroid/content/Context;

    .line 60
    #@3c
    .line 61
    invoke-static {v1, v2}, Lax/bd/b9;->Q(Landroid/content/Context;Landroid/content/Intent;)V

    .line 62
    .line 63
    #@3f
    .line 64
    :cond_0
    invoke-virtual {v0}, Lax/bd/b9;->F()V

    .line 65
    .line 66
    #@42
    .line 67
    return-void
.end method
