# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 9 registers

.class public final synthetic Lax/bd/v5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# instance fields
.field public final synthetic q:Lax/bd/z5;


# direct methods
.method public synthetic constructor <init>(Lax/bd/z5;)V
    .locals 0

    #@0
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    #@3
    .line 4
    iput-object p1, p0, Lax/bd/v5;->q:Lax/bd/z5;

    .line 5
    #@5
    .line 6
    return-void
.end method


# virtual methods
.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 6

    #@0
    .line 1
    iget-object p1, p0, Lax/bd/v5;->q:Lax/bd/z5;

    .line 2
    #@2
    .line 3
    iget-object v0, p1, Lax/bd/f4;->q:Ljava/lang/Object;

    .line 4
    #@4
    .line 5
    check-cast v0, Lax/bd/d3;

    .line 6
    #@6
    .line 7
    iget-object v1, v0, Lax/bd/d3;->Z:Lax/bd/l;

    .line 8
    #@8
    .line 9
    iget-object v0, v0, Lax/bd/d3;->o0:Lax/bd/w1;

    .line 10
    #@a
    .line 11
    const/4 v2, 0x0

    #@b
    .line 12
    sget-object v3, Lax/bd/a1;->a1:Lax/bd/z0;

    .line 13
    #@d
    .line 14
    invoke-virtual {v1, v2, v3}, Lax/bd/l;->s(Ljava/lang/String;Lax/bd/z0;)Z

    .line 15
    .line 16
    #@10
    .line 17
    move-result v1

    #@11
    .line 18
    const-wide/16 v2, 0x1f4

    .line 19
    #@13
    .line 20
    const-string v4, "IABTCF_TCString change picked up in listener."

    .line 21
    #@15
    .line 22
    const-string v5, "IABTCF_TCString"

    .line 23
    #@17
    .line 24
    if-nez v1, :cond_0

    .line 25
    #@19
    .line 26
    invoke-static {p2, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    #@1c
    .line 29
    move-result p2

    #@1d
    .line 30
    if-eqz p2, :cond_1

    .line 31
    #@1f
    .line 32
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 33
    .line 34
    #@22
    .line 35
    iget-object p2, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 36
    #@24
    .line 37
    invoke-virtual {p2, v4}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 38
    .line 39
    #@27
    .line 40
    iget-object p1, p1, Lax/bd/z5;->E0:Lax/bd/b5;

    .line 41
    #@29
    .line 42
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 43
    .line 44
    #@2c
    .line 45
    invoke-virtual {p1, v2, v3}, Lax/bd/y;->b(J)V

    .line 46
    .line 47
    #@2f
    .line 48
    return-void

    #@30
    .line 49
    :cond_0
    invoke-static {p2, v5}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    #@33
    .line 52
    move-result v1

    #@34
    .line 53
    if-nez v1, :cond_2

    .line 54
    #@36
    .line 55
    const-string v1, "IABTCF_gdprApplies"

    .line 56
    #@38
    .line 57
    invoke-static {p2, v1}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    #@3b
    .line 60
    move-result v1

    #@3c
    .line 61
    if-nez v1, :cond_2

    .line 62
    #@3e
    .line 63
    const-string v1, "IABTCF_EnableAdvertiserConsentMode"

    .line 64
    #@40
    .line 65
    invoke-static {p2, v1}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    #@43
    .line 68
    move-result p2

    #@44
    .line 69
    if-eqz p2, :cond_1

    .line 70
    #@46
    .line 71
    goto :goto_0

    #@47
    .line 72
    :cond_1
    return-void

    #@48
    .line 73
    :cond_2
    :goto_0
    invoke-static {v0}, Lax/bd/d3;->m(Lax/bd/g4;)V

    .line 74
    .line 75
    #@4b
    .line 76
    iget-object p2, v0, Lax/bd/w1;->w0:Lax/bd/u1;

    .line 77
    #@4d
    .line 78
    invoke-virtual {p2, v4}, Lax/bd/u1;->a(Ljava/lang/String;)V

    .line 79
    .line 80
    #@50
    .line 81
    iget-object p1, p1, Lax/bd/z5;->E0:Lax/bd/b5;

    .line 82
    #@52
    .line 83
    invoke-static {p1}, Lax/ic/k;->g(Ljava/lang/Object;)V

    .line 84
    .line 85
    #@55
    .line 86
    invoke-virtual {p1, v2, v3}, Lax/bd/y;->b(J)V

    .line 87
    .line 88
    #@58
    .line 89
    return-void
.end method
