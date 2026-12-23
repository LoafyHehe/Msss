# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 6 fields • 3 methods • 2 annotations • max 15 registers

.class public final Lax/c3/g1$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lax/c3/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Lax/o2/f$a;

.field private b:Lax/g3/k;

.field private c:Z

.field private d:Ljava/lang/Object;

.field private e:Ljava/lang/String;

.field private f:Lax/mf/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lax/mf/u<",
            "Lax/h3/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lax/o2/f$a;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    invoke-static {p1}, Lax/m2/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object p1

    #@7
    .line 8
    check-cast p1, Lax/o2/f$a;

    .line 9
    #@9
    .line 10
    iput-object p1, p0, Lax/c3/g1$b;->a:Lax/o2/f$a;

    .line 11
    #@b
    .line 12
    new-instance p1, Lax/g3/j;

    .line 13
    #@d
    .line 14
    invoke-direct {p1}, Lax/g3/j;-><init>()V

    .line 15
    .line 16
    #@10
    .line 17
    iput-object p1, p0, Lax/c3/g1$b;->b:Lax/g3/k;

    .line 18
    #@12
    .line 19
    const/4 p1, 0x1

    #@13
    .line 20
    iput-boolean p1, p0, Lax/c3/g1$b;->c:Z

    .line 21
    #@15
    .line 22
    return-void
.end method


# virtual methods
.method public a(Lax/j2/v$k;J)Lax/c3/g1;
    .locals 11

    #@0
    .line 1
    new-instance v0, Lax/c3/g1;

    .line 2
    #@2
    .line 3
    iget-object v1, p0, Lax/c3/g1$b;->e:Ljava/lang/String;

    .line 4
    #@4
    .line 5
    iget-object v3, p0, Lax/c3/g1$b;->a:Lax/o2/f$a;

    .line 6
    #@6
    .line 7
    iget-object v6, p0, Lax/c3/g1$b;->b:Lax/g3/k;

    .line 8
    #@8
    .line 9
    iget-boolean v7, p0, Lax/c3/g1$b;->c:Z

    .line 10
    #@a
    .line 11
    iget-object v8, p0, Lax/c3/g1$b;->d:Ljava/lang/Object;

    .line 12
    #@c
    .line 13
    iget-object v9, p0, Lax/c3/g1$b;->f:Lax/mf/u;

    .line 14
    #@e
    .line 15
    const/4 v10, 0x0

    #@f
    .line 16
    move-object v2, p1

    #@10
    .line 17
    move-wide v4, p2

    #@11
    .line 18
    invoke-direct/range {v0 .. v10}, Lax/c3/g1;-><init>(Ljava/lang/String;Lax/j2/v$k;Lax/o2/f$a;JLax/g3/k;ZLjava/lang/Object;Lax/mf/u;Lax/c3/g1$a;)V

    .line 19
    .line 20
    #@14
    .line 21
    return-object v0
.end method

.method public b(Lax/g3/k;)Lax/c3/g1$b;
    .locals 0

    #@0
    .line 1
    if-eqz p1, :cond_0

    .line 2
    #@2
    .line 3
    goto :goto_0

    #@3
    .line 4
    :cond_0
    new-instance p1, Lax/g3/j;

    .line 5
    #@5
    .line 6
    invoke-direct {p1}, Lax/g3/j;-><init>()V

    .line 7
    .line 8
    #@8
    .line 9
    :goto_0
    iput-object p1, p0, Lax/c3/g1$b;->b:Lax/g3/k;

    .line 10
    #@a
    .line 11
    return-object p0
.end method
