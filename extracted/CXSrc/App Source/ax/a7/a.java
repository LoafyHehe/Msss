# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 3 methods • 0 annotations • max 6 registers

.class public Lax/a7/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/a7/a;->a:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    #@0
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    iget-object v1, p0, Lax/a7/a;->a:Ljava/lang/String;

    .line 7
    #@7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    #@a
    .line 11
    const/16 v1, 0x2e

    .line 12
    #@c
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    #@f
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    #@12
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    #@15
    .line 22
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    #@18
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    #@1b
    .line 28
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    #@1e
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    #@21
    .line 34
    move-result-object p1

    #@22
    .line 35
    return-object p1
.end method

.method public b(Ljava/lang/String;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lax/gm/a;
        }
    .end annotation

    #@0
    .line 1
    iget-object v0, p0, Lax/a7/a;->a:Ljava/lang/String;

    .line 2
    #@2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    #@5
    .line 6
    move-result v0

    #@6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    if-gt v0, v1, :cond_3

    .line 12
    #@c
    .line 13
    const/4 v1, 0x0

    #@d
    .line 14
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 15
    .line 16
    #@10
    .line 17
    move-result-object v1

    #@11
    .line 18
    iget-object v2, p0, Lax/a7/a;->a:Ljava/lang/String;

    .line 19
    #@13
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    #@16
    .line 23
    move-result v1

    #@17
    .line 24
    if-eqz v1, :cond_2

    .line 25
    #@19
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    #@1b
    .line 28
    const/16 v1, 0x2e

    .line 29
    #@1d
    .line 30
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->indexOf(II)I

    .line 31
    .line 32
    #@20
    .line 33
    move-result v2

    #@21
    .line 34
    const/4 v3, -0x1

    #@22
    .line 35
    if-eq v2, v3, :cond_1

    .line 36
    #@24
    .line 37
    invoke-virtual {p1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 38
    .line 39
    #@27
    .line 40
    move-result-object v0

    #@28
    .line 41
    add-int/lit8 v2, v2, 0x1

    .line 42
    #@2a
    .line 43
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->indexOf(II)I

    .line 44
    .line 45
    #@2d
    .line 46
    move-result v1

    #@2e
    .line 47
    if-eq v1, v3, :cond_0

    .line 48
    #@30
    .line 49
    invoke-virtual {p1, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 50
    .line 51
    #@33
    .line 52
    move-result-object v2

    #@34
    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 54
    #@36
    .line 55
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object p1

    #@3a
    .line 59
    new-instance v1, Ljava/util/HashMap;

    .line 60
    #@3c
    .line 61
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 62
    .line 63
    #@3f
    .line 64
    const-string v3, "category"

    .line 65
    #@41
    .line 66
    invoke-virtual {v1, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    #@44
    .line 69
    const-string v0, "variation"

    .line 70
    #@46
    .line 71
    invoke-virtual {v1, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    #@49
    .line 74
    const-string v0, "seqNo"

    .line 75
    #@4b
    .line 76
    invoke-virtual {v1, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    #@4e
    .line 79
    return-object v1

    #@4f
    .line 80
    :cond_0
    new-instance v0, Lax/gm/a;

    .line 81
    #@51
    .line 82
    invoke-direct {v0, p1}, Lax/gm/a;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    #@54
    .line 85
    throw v0

    #@55
    .line 86
    :cond_1
    new-instance v0, Lax/gm/a;

    .line 87
    #@57
    .line 88
    invoke-direct {v0, p1}, Lax/gm/a;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    #@5a
    .line 91
    throw v0

    #@5b
    .line 92
    :cond_2
    new-instance v0, Lax/gm/a;

    .line 93
    #@5d
    .line 94
    invoke-direct {v0, p1}, Lax/gm/a;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    #@60
    .line 97
    throw v0

    #@61
    .line 98
    :cond_3
    new-instance v0, Lax/gm/a;

    .line 99
    #@63
    .line 100
    invoke-direct {v0, p1}, Lax/gm/a;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    #@66
    .line 103
    throw v0
.end method
