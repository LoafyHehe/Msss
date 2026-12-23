# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 8 methods • 0 annotations • max 8 registers

.class public final Lax/bd/q4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/sg/a;
.implements Lax/wc/q0;


# instance fields
.field public final q:Ljava/lang/Object;


# direct methods
.method public constructor <init>(B)V
    .locals 1

    #@0
    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    new-instance p1, Lax/jq/y;

    .line 8
    #@8
    .line 9
    sget-object v0, Lax/i1/d1;->b:Lax/i1/d1;

    .line 10
    #@a
    .line 11
    invoke-direct {p1, v0}, Lax/jq/y;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    #@d
    .line 14
    iput-object p1, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    .line 15
    #@f
    .line 16
    return-void

    #@10
    .line 17
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    #@13
    .line 20
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 21
    #@15
    .line 22
    const/4 v0, 0x0

    #@16
    .line 23
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 24
    .line 25
    #@19
    .line 26
    iput-object p1, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    .line 27
    #@1b
    .line 28
    return-void

    #@1c
    .line 29
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Lax/bd/r4;Lax/bd/d3;)V
    .locals 0

    #@0
    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@3
    iput-object p2, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    #@5
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    #@0
    .line 30
    iput-object p1, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    #@2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    #@5
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/wc/q0;

    .line 4
    #@4
    .line 5
    invoke-interface {v0}, Lax/wc/q0;->a()Ljava/lang/Object;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    check-cast v0, Landroid/app/Application;

    .line 10
    #@a
    .line 11
    new-instance v1, Lax/wc/s;

    .line 12
    #@c
    .line 13
    invoke-direct {v1, v0}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    #@f
    .line 16
    return-object v1
.end method

.method public b(Ljava/lang/Object;)Ljava/lang/String;
    .locals 6

    #@0
    .line 1
    new-instance v1, Ljava/io/StringWriter;

    .line 2
    #@2
    .line 3
    invoke-direct {v1}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    :try_start_0
    new-instance v0, Lax/ug/e;

    .line 7
    #@7
    .line 8
    iget-object v2, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    .line 9
    #@9
    .line 10
    check-cast v2, Lax/ug/d;

    .line 11
    #@b
    .line 12
    move-object v3, v2

    #@c
    .line 13
    iget-object v2, v3, Lax/ug/d;->a:Ljava/util/HashMap;

    .line 14
    #@e
    .line 15
    move-object v4, v3

    #@f
    .line 16
    iget-object v3, v4, Lax/ug/d;->b:Ljava/util/HashMap;

    .line 17
    #@11
    .line 18
    move-object v5, v4

    #@12
    .line 19
    iget-object v4, v5, Lax/ug/d;->c:Lax/ug/a;

    .line 20
    #@14
    .line 21
    iget-boolean v5, v5, Lax/ug/d;->d:Z

    .line 22
    #@16
    .line 23
    invoke-direct/range {v0 .. v5}, Lax/ug/e;-><init>(Ljava/io/Writer;Ljava/util/HashMap;Ljava/util/HashMap;Lax/ug/a;Z)V

    .line 24
    .line 25
    #@19
    .line 26
    invoke-virtual {v0, p1}, Lax/ug/e;->h(Ljava/lang/Object;)Lax/ug/e;

    .line 27
    .line 28
    #@1c
    .line 29
    invoke-virtual {v0}, Lax/ug/e;->j()V

    .line 30
    .line 31
    #@1f
    .line 32
    iget-object p1, v0, Lax/ug/e;->b:Landroid/util/JsonWriter;

    .line 33
    #@21
    .line 34
    invoke-virtual {p1}, Landroid/util/JsonWriter;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    #@24
    .line 37
    :catch_0
    invoke-virtual {v1}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object p1

    #@28
    .line 41
    return-object p1
.end method

.method public c()Lax/i1/a1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/jq/y;

    .line 4
    #@4
    .line 5
    invoke-virtual {v0}, Lax/jq/y;->b()Ljava/lang/Object;

    .line 6
    .line 7
    #@7
    .line 8
    move-result-object v0

    #@8
    .line 9
    check-cast v0, Lax/i1/a1;

    .line 10
    #@a
    .line 11
    return-object v0
.end method

.method public d(Lax/i1/a1;)V
    .locals 5

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    .line 5
    #@5
    .line 6
    check-cast v0, Lax/jq/y;

    .line 7
    #@7
    .line 8
    :cond_0
    invoke-virtual {v0}, Lax/jq/y;->b()Ljava/lang/Object;

    .line 9
    .line 10
    #@a
    .line 11
    move-result-object v1

    #@b
    .line 12
    move-object v2, v1

    #@c
    .line 13
    check-cast v2, Lax/i1/a1;

    .line 14
    #@e
    .line 15
    instance-of v3, v2, Lax/i1/q0;

    .line 16
    #@10
    .line 17
    if-eqz v3, :cond_1

    .line 18
    #@12
    .line 19
    const/4 v3, 0x1

    #@13
    .line 20
    goto :goto_0

    #@14
    .line 21
    :cond_1
    sget-object v3, Lax/i1/d1;->b:Lax/i1/d1;

    .line 22
    #@16
    .line 23
    invoke-static {v2, v3}, Lax/xp/j;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    #@19
    .line 26
    move-result v3

    #@1a
    .line 27
    :goto_0
    if-eqz v3, :cond_2

    .line 28
    #@1c
    .line 29
    goto :goto_1

    #@1d
    .line 30
    :cond_2
    instance-of v3, v2, Lax/i1/c;

    .line 31
    #@1f
    .line 32
    if-eqz v3, :cond_3

    .line 33
    #@21
    .line 34
    iget v3, p1, Lax/i1/a1;->a:I

    .line 35
    #@23
    .line 36
    iget v4, v2, Lax/i1/a1;->a:I

    .line 37
    #@25
    .line 38
    if-le v3, v4, :cond_4

    .line 39
    #@27
    .line 40
    :goto_1
    move-object v2, p1

    #@28
    .line 41
    goto :goto_2

    #@29
    .line 42
    :cond_3
    instance-of v3, v2, Lax/i1/m0;

    .line 43
    #@2b
    .line 44
    if-eqz v3, :cond_7

    .line 45
    #@2d
    .line 46
    :cond_4
    :goto_2
    sget-object v3, Lax/kq/m;->a:Lax/kc/b;

    .line 47
    #@2f
    .line 48
    if-nez v1, :cond_5

    .line 49
    #@31
    .line 50
    move-object v1, v3

    #@32
    .line 51
    :cond_5
    if-nez v2, :cond_6

    .line 52
    #@34
    .line 53
    move-object v2, v3

    #@35
    .line 54
    :cond_6
    invoke-virtual {v0, v1, v2}, Lax/jq/y;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    #@38
    .line 57
    move-result v1

    #@39
    .line 58
    if-eqz v1, :cond_0

    .line 59
    #@3b
    .line 60
    return-void

    #@3c
    .line 61
    :cond_7
    new-instance p1, Lax/jp/f;

    .line 62
    #@3e
    .line 63
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 64
    .line 65
    #@41
    .line 66
    throw p1
.end method

.method public e()Z
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/bd/q4;->q:Ljava/lang/Object;

    .line 2
    #@2
    .line 3
    check-cast v0, Lax/bd/d3;

    .line 4
    #@4
    .line 5
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 6
    #@6
    .line 7
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 8
    .line 9
    #@9
    .line 10
    invoke-virtual {v0}, Lax/bd/w1;->o()Ljava/lang/String;

    .line 11
    .line 12
    #@c
    .line 13
    move-result-object v0

    #@d
    .line 14
    const/4 v1, 0x3

    #@e
    .line 15
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 16
    .line 17
    #@11
    .line 18
    move-result v0

    #@12
    .line 19
    return v0
.end method
