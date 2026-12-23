# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 2 fields • 3 methods • 0 annotations • max 6 registers

.class public final Lax/bd/b0;
.super Lax/bd/g4;
.source "SourceFile"


# instance fields
.field public Y:J

.field public Z:Ljava/lang/String;


# virtual methods
.method public final j()Z
    .locals 5

    #@0
    .line 1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 2
    .line 3
    #@3
    .line 4
    move-result-object v0

    #@4
    .line 5
    const/16 v1, 0xf

    .line 6
    #@6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/Calendar;->get(I)I

    .line 8
    .line 9
    #@9
    .line 10
    move-result v1

    #@a
    .line 11
    const/16 v2, 0x10

    .line 12
    #@c
    .line 13
    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result v0

    #@10
    .line 17
    add-int/2addr v0, v1

    #@11
    .line 18
    int-to-long v0, v0

    #@12
    .line 19
    const-wide/32 v2, 0xea60

    .line 20
    .line 21
    #@15
    .line 22
    div-long/2addr v0, v2

    #@16
    .line 23
    iput-wide v0, p0, Lax/bd/b0;->Y:J

    .line 24
    #@18
    .line 25
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 26
    .line 27
    #@1b
    .line 28
    move-result-object v0

    #@1c
    .line 29
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 30
    .line 31
    #@1f
    .line 32
    move-result-object v1

    #@20
    .line 33
    sget-object v2, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 34
    #@22
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 36
    .line 37
    #@25
    .line 38
    move-result-object v1

    #@26
    .line 39
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 40
    .line 41
    #@29
    .line 42
    move-result-object v0

    #@2a
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 44
    .line 45
    #@2d
    .line 46
    move-result-object v0

    #@2e
    .line 47
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    #@31
    .line 50
    move-result-object v2

    #@32
    .line 51
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    #@35
    .line 54
    move-result v2

    #@36
    .line 55
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    #@39
    .line 58
    move-result-object v3

    #@3a
    .line 59
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    #@3d
    .line 62
    move-result v3

    #@3e
    .line 63
    new-instance v4, Ljava/lang/StringBuilder;

    .line 64
    #@40
    .line 65
    add-int/lit8 v2, v2, 0x1

    .line 66
    #@42
    .line 67
    add-int/2addr v2, v3

    #@43
    .line 68
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 69
    .line 70
    #@46
    .line 71
    const-string v2, "-"

    .line 72
    #@48
    .line 73
    invoke-static {v4, v1, v2, v0}, Lax/ag/a0;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    #@4b
    .line 76
    move-result-object v0

    #@4c
    .line 77
    iput-object v0, p0, Lax/bd/b0;->Z:Ljava/lang/String;

    .line 78
    #@4e
    .line 79
    const/4 v0, 0x0

    #@4f
    .line 80
    return v0
.end method

.method public final m()J
    .locals 2

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/g4;->k()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-wide v0, p0, Lax/bd/b0;->Y:J

    .line 5
    #@5
    .line 6
    return-wide v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    #@0
    .line 1
    invoke-virtual {p0}, Lax/bd/g4;->k()V

    .line 2
    .line 3
    #@3
    .line 4
    iget-object v0, p0, Lax/bd/b0;->Z:Ljava/lang/String;

    .line 5
    #@5
    .line 6
    return-object v0
.end method
