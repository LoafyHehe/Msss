# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 2 methods • 0 annotations • max 6 registers

.class public final Lax/bd/u8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lax/bd/l9;

.field public final synthetic b:Lax/bd/b9;


# direct methods
.method public constructor <init>(Lax/bd/b9;Lax/bd/l9;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p2, p0, Lax/bd/u8;->a:Lax/bd/l9;

    .line 5
    #@5
    .line 6
    invoke-static {p1}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    #@8
    .line 9
    iput-object p1, p0, Lax/bd/u8;->b:Lax/bd/b9;

    .line 10
    #@a
    .line 11
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/u8;->a:Lax/bd/l9;

    .line 2
    #@2
    .line 3
    iget-object v1, v0, Lax/bd/l9;->q:Ljava/lang/String;

    .line 4
    #@4
    .line 5
    invoke-static {v1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 6
    .line 7
    #@7
    .line 8
    iget-object v2, p0, Lax/bd/u8;->b:Lax/bd/b9;

    .line 9
    #@9
    .line 10
    invoke-virtual {v2, v1}, Lax/bd/b9;->a(Ljava/lang/String;)Lax/bd/l4;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v1

    #@d
    .line 14
    sget-object v3, Lax/bd/k4;->Y:Lax/bd/k4;

    .line 15
    #@f
    .line 16
    invoke-virtual {v1, v3}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 17
    .line 18
    #@12
    .line 19
    move-result v1

    #@13
    .line 20
    if-eqz v1, :cond_1

    .line 21
    #@15
    .line 22
    iget-object v1, v0, Lax/bd/l9;->B0:Ljava/lang/String;

    .line 23
    #@17
    .line 24
    const/16 v4, 0x64

    .line 25
    #@19
    .line 26
    invoke-static {v4, v1}, Lax/bd/l4;->c(ILjava/lang/String;)Lax/bd/l4;

    .line 27
    .line 28
    #@1c
    .line 29
    move-result-object v1

    #@1d
    .line 30
    invoke-virtual {v1, v3}, Lax/bd/l4;->i(Lax/bd/k4;)Z

    .line 31
    .line 32
    #@20
    .line 33
    move-result v1

    #@21
    .line 34
    if-nez v1, :cond_0

    .line 35
    #@23
    .line 36
    goto :goto_0

    #@24
    .line 37
    :cond_0
    invoke-virtual {v2, v0}, Lax/bd/b9;->b0(Lax/bd/l9;)Lax/bd/d2;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    invoke-virtual {v0}, Lax/bd/d2;->E()Ljava/lang/String;

    .line 42
    .line 43
    #@2b
    .line 44
    move-result-object v0

    #@2c
    .line 45
    return-object v0

    #@2d
    .line 46
    :cond_1
    :goto_0
    invoke-virtual {v2}, Lax/bd/b9;->b()Lax/bd/w1;

    .line 47
    .line 48
    #@30
    .line 49
    move-result-object v0

    #@31
    .line 50
    iget-object v0, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 51
    #@33
    .line 52
    const-string v1, "Analytics storage consent denied. Returning null app instance id"

    .line 53
    #@35
    .line 54
    invoke-virtual {v0, v1}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 55
    .line 56
    #@38
    .line 57
    const/4 v0, 0x0

    #@39
    .line 58
    return-object v0
.end method
