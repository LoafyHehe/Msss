# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 3 fields • 2 methods • 3 annotations • max 4 registers

.class Lax/b9/e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/b9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TR;>;"
        }
    .end annotation
.end field

.field final c:Lax/i8/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/i8/k<",
            "TT;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/Class;Lax/i8/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TR;>;",
            "Lax/i8/k<",
            "TT;TR;>;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/b9/e$a;->a:Ljava/lang/Class;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/b9/e$a;->b:Ljava/lang/Class;

    .line 7
    #@7
    .line 8
    iput-object p3, p0, Lax/b9/e$a;->c:Lax/i8/k;

    .line 9
    #@9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/b9/e$a;->a:Ljava/lang/Class;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    #@5
    .line 6
    move-result p1

    #@6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    #@8
    .line 9
    iget-object p1, p0, Lax/b9/e$a;->b:Ljava/lang/Class;

    .line 10
    #@a
    .line 11
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 12
    .line 13
    #@d
    .line 14
    move-result p1

    #@e
    .line 15
    if-eqz p1, :cond_0

    .line 16
    #@10
    .line 17
    const/4 p1, 0x1

    #@11
    .line 18
    return p1

    #@12
    .line 19
    :cond_0
    const/4 p1, 0x0

    #@13
    .line 20
    return p1
.end method
