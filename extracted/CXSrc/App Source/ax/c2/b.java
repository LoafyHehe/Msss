# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 0 annotations • max 10 registers

.class public final Lax/c2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/r$b;


# instance fields
.field public final a:[Lax/c2/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lax/c2/d<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public varargs constructor <init>([Lax/c2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lax/c2/d<",
            "*>;)V"
        }
    .end annotation

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/c2/b;->a:[Lax/c2/d;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Lax/b2/q;
    .locals 1

    #@0
    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    #@2
    .line 3
    const-string v0, "Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method."

    .line 4
    #@4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    #@7
    .line 8
    throw p1
.end method

.method public final b(Ljava/lang/Class;Lax/c2/c;)Lax/b2/q;
    .locals 7

    #@0
    .line 1
    iget-object v0, p0, Lax/c2/b;->a:[Lax/c2/d;

    .line 2
    #@2
    .line 3
    array-length v1, v0

    #@3
    .line 4
    const/4 v2, 0x0

    #@4
    .line 5
    const/4 v3, 0x0

    #@5
    .line 6
    move-object v4, v2

    #@6
    .line 7
    :goto_0
    if-ge v3, v1, :cond_2

    .line 8
    #@8
    .line 9
    aget-object v5, v0, v3

    .line 10
    #@a
    .line 11
    iget-object v6, v5, Lax/c2/d;->a:Ljava/lang/Class;

    .line 12
    #@c
    .line 13
    invoke-virtual {v6, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    #@f
    .line 16
    move-result v6

    #@10
    .line 17
    if-eqz v6, :cond_1

    .line 18
    #@12
    .line 19
    iget-object v4, v5, Lax/c2/d;->b:Lax/wp/l;

    .line 20
    #@14
    .line 21
    invoke-interface {v4, p2}, Lax/wp/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    #@17
    .line 24
    move-result-object v4

    #@18
    .line 25
    instance-of v5, v4, Lax/b2/q;

    .line 26
    #@1a
    .line 27
    if-eqz v5, :cond_0

    .line 28
    #@1c
    .line 29
    check-cast v4, Lax/b2/q;

    .line 30
    #@1e
    .line 31
    goto :goto_1

    #@1f
    .line 32
    :cond_0
    move-object v4, v2

    #@20
    .line 33
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 34
    #@22
    .line 35
    goto :goto_0

    #@23
    .line 36
    :cond_2
    if-eqz v4, :cond_3

    .line 37
    #@25
    .line 38
    return-object v4

    #@26
    .line 39
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object p1

    #@2a
    .line 43
    const-string p2, "No initializer set for given class "

    .line 44
    #@2c
    .line 45
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    #@2f
    .line 48
    move-result-object p1

    #@30
    .line 49
    invoke-static {p1}, Lax/d0/g;->l(Ljava/lang/String;)V

    .line 50
    .line 51
    #@33
    .line 52
    return-object v2
.end method
