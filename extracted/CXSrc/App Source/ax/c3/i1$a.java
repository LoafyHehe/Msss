# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 6 methods • 2 annotations • max 8 registers

.class final Lax/c3/i1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/b1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Lax/c3/b1;

.field private final b:J


# direct methods
.method public constructor <init>(Lax/c3/b1;J)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/i1$a;->a:Lax/c3/b1;

    .line 5
    #@5
    .line 6
    iput-wide p2, p0, Lax/c3/i1$a;->b:J

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1$a;->a:Lax/c3/b1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/b1;->a()V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public b(J)I
    .locals 3

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1$a;->a:Lax/c3/b1;

    .line 2
    #@2
    .line 3
    iget-wide v1, p0, Lax/c3/i1$a;->b:J

    .line 4
    #@4
    .line 5
    sub-long/2addr p1, v1

    #@5
    .line 6
    invoke-interface {v0, p1, p2}, Lax/c3/b1;->b(J)I

    .line 7
    .line 8
    #@8
    .line 9
    move-result p1

    #@9
    .line 10
    return p1
.end method

.method public c(Lax/s2/p;Lax/p2/g;I)I
    .locals 4

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1$a;->a:Lax/c3/b1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lax/c3/b1;->c(Lax/s2/p;Lax/p2/g;I)I

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    const/4 p3, -0x4

    #@7
    .line 8
    if-ne p1, p3, :cond_0

    .line 9
    #@9
    .line 10
    iget-wide v0, p2, Lax/p2/g;->o0:J

    .line 11
    #@b
    .line 12
    iget-wide v2, p0, Lax/c3/i1$a;->b:J

    .line 13
    #@d
    .line 14
    add-long/2addr v0, v2

    #@e
    .line 15
    iput-wide v0, p2, Lax/p2/g;->o0:J

    .line 16
    #@10
    .line 17
    :cond_0
    return p1
.end method

.method public d()Lax/c3/b1;
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1$a;->a:Lax/c3/b1;

    .line 2
    #@2
    .line 3
    return-object v0
.end method

.method public isReady()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i1$a;->a:Lax/c3/b1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/b1;->isReady()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method
