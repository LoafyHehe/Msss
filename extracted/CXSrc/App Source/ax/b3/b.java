# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 1 annotations • max 4 registers

.class public final Lax/b3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lax/g3/n$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Lax/b3/a<",
        "TT;>;>",
        "Ljava/lang/Object;",
        "Lax/g3/n$a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lax/g3/n$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/g3/n$a<",
            "+TT;>;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lax/j2/g0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/g3/n$a;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lax/g3/n$a<",
            "+TT;>;",
            "Ljava/util/List<",
            "Lax/j2/g0;",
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
    iput-object p1, p0, Lax/b3/b;->a:Lax/g3/n$a;

    .line 5
    #@5
    .line 6
    iput-object p2, p0, Lax/b3/b;->b:Ljava/util/List;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroid/net/Uri;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p0, p1, p2}, Lax/b3/b;->b(Landroid/net/Uri;Ljava/io/InputStream;)Lax/b3/a;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object p1

    #@4
    .line 5
    return-object p1
.end method

.method public b(Landroid/net/Uri;Ljava/io/InputStream;)Lax/b3/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/io/InputStream;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/b3/b;->a:Lax/g3/n$a;

    .line 2
    #@2
    .line 3
    invoke-interface {v0, p1, p2}, Lax/g3/n$a;->a(Landroid/net/Uri;Ljava/io/InputStream;)Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p1

    #@6
    .line 7
    check-cast p1, Lax/b3/a;

    .line 8
    #@8
    .line 9
    iget-object p2, p0, Lax/b3/b;->b:Ljava/util/List;

    .line 10
    #@a
    .line 11
    if-eqz p2, :cond_1

    .line 12
    #@c
    .line 13
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result p2

    #@10
    .line 17
    if-eqz p2, :cond_0

    .line 18
    #@12
    .line 19
    goto :goto_0

    #@13
    .line 20
    :cond_0
    iget-object p2, p0, Lax/b3/b;->b:Ljava/util/List;

    .line 21
    #@15
    .line 22
    invoke-interface {p1, p2}, Lax/b3/a;->a(Ljava/util/List;)Ljava/lang/Object;

    .line 23
    .line 24
    #@18
    .line 25
    move-result-object p1

    #@19
    .line 26
    check-cast p1, Lax/b3/a;

    .line 27
    #@1b
    .line 28
    :cond_1
    :goto_0
    return-object p1
.end method
