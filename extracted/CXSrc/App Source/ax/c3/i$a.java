# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 7 methods • 2 annotations • max 4 registers

.class final Lax/c3/i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/c3/c1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final X:Lax/nf/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/nf/x<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final q:Lax/c3/c1;


# direct methods
.method public constructor <init>(Lax/c3/c1;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/c3/c1;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c3/i$a;->q:Lax/c3/c1;

    .line 5
    #@5
    .line 6
    invoke-static {p2}, Lax/nf/x;->t(Ljava/util/Collection;)Lax/nf/x;

    .line 7
    .line 8
    #@8
    .line 9
    move-result-object p1

    #@9
    .line 10
    iput-object p1, p0, Lax/c3/i$a;->X:Lax/nf/x;

    .line 11
    #@b
    .line 12
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/d1;)Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i$a;->q:Lax/c3/c1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1}, Lax/c3/c1;->a(Landroidx/media3/exoplayer/d1;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    return p1
.end method

.method public b()J
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i$a;->q:Lax/c3/c1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c1;->b()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v0

    #@6
    .line 7
    return-wide v0
.end method

.method public c()Z
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i$a;->q:Lax/c3/c1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c1;->c()Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    return v0
.end method

.method public d()J
    .locals 2

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i$a;->q:Lax/c3/c1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0}, Lax/c3/c1;->d()J

    .line 4
    .line 5
    #@5
    .line 6
    move-result-wide v0

    #@6
    .line 7
    return-wide v0
.end method

.method public e(J)V
    .locals 1

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i$a;->q:Lax/c3/c1;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1, p2}, Lax/c3/c1;->e(J)V

    .line 4
    .line 5
    #@5
    .line 6
    return-void
.end method

.method public f()Lax/nf/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lax/nf/x<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/c3/i$a;->X:Lax/nf/x;

    .line 2
    #@2
    .line 3
    return-object v0
.end method
