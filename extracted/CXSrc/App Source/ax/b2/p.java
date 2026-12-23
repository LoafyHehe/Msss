# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 8 registers

.class public final Lax/b2/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field

.field public static final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    #@0
    .line 1
    const/4 v0, 0x2

    #@1
    .line 2
    new-array v0, v0, [Ljava/lang/Class;

    .line 3
    #@3
    .line 4
    const-class v1, Landroid/app/Application;

    .line 5
    #@5
    .line 6
    const/4 v2, 0x0

    #@6
    .line 7
    aput-object v1, v0, v2

    .line 8
    #@8
    .line 9
    const/4 v1, 0x1

    #@9
    .line 10
    const-class v2, Landroidx/lifecycle/m;

    .line 11
    #@b
    .line 12
    aput-object v2, v0, v1

    .line 13
    #@d
    .line 14
    invoke-static {v0}, Lax/kp/j;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v0

    #@11
    .line 18
    sput-object v0, Lax/b2/p;->a:Ljava/util/List;

    .line 19
    #@13
    .line 20
    invoke-static {v2}, Lax/a0/c;->j(Ljava/lang/Object;)Ljava/util/List;

    .line 21
    .line 22
    #@16
    .line 23
    move-result-object v0

    #@17
    .line 24
    sput-object v0, Lax/b2/p;->b:Ljava/util/List;

    .line 25
    #@19
    .line 26
    return-void
.end method

.method public static final a(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Class<",
            "*>;>;)",
            "Ljava/lang/reflect/Constructor<",
            "TT;>;"
        }
    .end annotation

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Class;->getConstructors()[Ljava/lang/reflect/Constructor;

    .line 5
    .line 6
    #@6
    .line 7
    move-result-object v0

    #@7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    #@a
    .line 11
    array-length v1, v0

    #@b
    .line 12
    const/4 v2, 0x0

    #@c
    .line 13
    :goto_0
    if-ge v2, v1, :cond_3

    .line 14
    #@e
    .line 15
    aget-object v3, v0, v2

    .line 16
    #@10
    .line 17
    invoke-virtual {v3}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 18
    .line 19
    #@13
    .line 20
    move-result-object v4

    #@14
    .line 21
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    #@17
    .line 24
    invoke-static {v4}, Lax/kp/i;->o([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    #@1a
    .line 27
    move-result-object v4

    #@1b
    .line 28
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    #@1e
    .line 31
    move-result v5

    #@1f
    .line 32
    if-eqz v5, :cond_0

    .line 33
    #@21
    .line 34
    return-object v3

    #@22
    .line 35
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 36
    .line 37
    #@25
    .line 38
    move-result v3

    #@26
    .line 39
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 40
    .line 41
    #@29
    .line 42
    move-result v5

    #@2a
    .line 43
    if-ne v3, v5, :cond_2

    .line 44
    #@2c
    .line 45
    invoke-interface {v4, p1}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 46
    .line 47
    #@2f
    .line 48
    move-result v3

    #@30
    .line 49
    if-nez v3, :cond_1

    .line 50
    #@32
    .line 51
    goto :goto_1

    #@33
    .line 52
    :cond_1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 53
    #@35
    .line 54
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 55
    .line 56
    #@38
    .line 57
    move-result-object p0

    #@39
    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    #@3b
    .line 60
    const-string v2, "Class "

    .line 61
    #@3d
    .line 62
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    #@40
    .line 65
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    #@43
    .line 68
    const-string p0, " must have parameters in the proper order: "

    .line 69
    #@45
    .line 70
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    #@48
    .line 73
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    #@4b
    .line 76
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    #@4e
    .line 79
    move-result-object p0

    #@4f
    .line 80
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    #@52
    .line 83
    throw v0

    #@53
    .line 84
    :cond_2
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 85
    #@55
    .line 86
    goto :goto_0

    #@56
    .line 87
    :cond_3
    const/4 p0, 0x0

    #@57
    .line 88
    return-object p0
.end method

.method public static final varargs b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lax/b2/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lax/b2/q;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/reflect/Constructor<",
            "TT;>;[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    #@0
    .line 1
    const/4 v0, 0x0

    #@1
    .line 2
    :try_start_0
    array-length v1, p2

    #@2
    .line 3
    invoke-static {p2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 4
    .line 5
    #@5
    .line 6
    move-result-object p2

    #@6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    #@9
    .line 10
    move-result-object p1

    #@a
    .line 11
    check-cast p1, Lax/b2/q;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    #@c
    .line 13
    return-object p1

    #@d
    .line 14
    :catch_0
    move-exception p1

    #@e
    .line 15
    goto :goto_0

    #@f
    .line 16
    :catch_1
    move-exception p1

    #@10
    .line 17
    goto :goto_1

    #@11
    .line 18
    :catch_2
    move-exception p1

    #@12
    .line 19
    goto :goto_2

    #@13
    .line 20
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 21
    #@15
    .line 22
    const-string v1, "An exception happened in constructor of "

    .line 23
    #@17
    .line 24
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    #@1a
    .line 27
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    #@1d
    .line 30
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    #@20
    .line 33
    move-result-object p0

    #@21
    .line 34
    invoke-virtual {p1}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    .line 35
    .line 36
    #@24
    .line 37
    move-result-object p1

    #@25
    .line 38
    invoke-static {p0, p1}, Lax/au/b;->s(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    #@28
    .line 41
    return-object v0

    #@29
    .line 42
    :goto_1
    new-instance p2, Ljava/lang/RuntimeException;

    .line 43
    #@2b
    .line 44
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    #@2d
    .line 46
    const-string v1, "A "

    .line 47
    #@2f
    .line 48
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    #@32
    .line 51
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    #@35
    .line 54
    const-string p0, " cannot be instantiated."

    .line 55
    #@37
    .line 56
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    #@3a
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    #@3d
    .line 62
    move-result-object p0

    #@3e
    .line 63
    invoke-direct {p2, p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    #@41
    .line 66
    throw p2

    #@42
    .line 67
    :goto_2
    const-string p2, "Failed to access "

    .line 68
    #@44
    .line 69
    invoke-static {p2, p0, p1}, Lax/a9/d;->h(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    #@47
    .line 72
    return-object v0
.end method
