# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 5 methods • 2 annotations • max 6 registers

.class public Lax/an/a$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/an/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/an/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field private a:J

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lax/an/a$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    #@5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    #@b
    .line 12
    move-result-object v0

    #@c
    .line 13
    iput-object v0, p0, Lax/an/a$f;->b:Ljava/util/List;

    .line 14
    #@e
    .line 15
    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    #@0
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/an/a$f;->b:Ljava/util/List;

    .line 4
    #@4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    .line 7
    #@7
    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    #@a
    .line 11
    move-result v1

    #@b
    .line 12
    const/4 v2, 0x0

    #@c
    .line 13
    :goto_0
    if-ge v2, v1, :cond_0

    .line 14
    #@e
    .line 15
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    #@11
    .line 18
    move-result-object v3

    #@12
    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    #@14
    .line 21
    check-cast v3, Lax/an/a$b;

    .line 22
    #@16
    .line 23
    invoke-virtual {v3}, Lax/an/a$b;->a()V

    .line 24
    .line 25
    #@19
    .line 26
    goto :goto_0

    #@1a
    .line 27
    :cond_0
    return-void
.end method

.method public b(Lax/an/a$b;)V
    .locals 4

    #@0
    .line 1
    iget-wide v0, p0, Lax/an/a$f;->a:J

    .line 2
    #@2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    #@4
    .line 5
    add-long/2addr v0, v2

    #@5
    .line 6
    iput-wide v0, p0, Lax/an/a$f;->a:J

    .line 7
    #@7
    .line 8
    new-instance v0, Ljava/lang/Thread;

    .line 9
    #@9
    .line 10
    invoke-direct {v0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    #@c
    .line 13
    const/4 v1, 0x1

    #@d
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 15
    .line 16
    #@10
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    #@12
    .line 19
    const-string v2, "NanoHttpd Request Processor (#"

    .line 20
    #@14
    .line 21
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    #@17
    .line 24
    iget-wide v2, p0, Lax/an/a$f;->a:J

    .line 25
    #@19
    .line 26
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    #@1c
    .line 29
    const-string v2, ")"

    .line 30
    #@1e
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    #@21
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object v1

    #@25
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 39
    .line 40
    #@28
    .line 41
    iget-object v1, p0, Lax/an/a$f;->b:Ljava/util/List;

    .line 42
    #@2a
    .line 43
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    #@2d
    .line 46
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 47
    .line 48
    #@30
    .line 49
    return-void
.end method

.method public c(Lax/an/a$b;)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/an/a$f;->b:Ljava/util/List;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public d()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lax/an/a$b;",
            ">;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/an/a$f;->b:Ljava/util/List;

    .line 2
    #@2
    .line 3
    return-object v0
.end method
