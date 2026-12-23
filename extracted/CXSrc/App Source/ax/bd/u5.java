# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 1 fields • 2 methods • 0 annotations • max 5 registers

.class public final synthetic Lax/bd/u5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# static fields
.field public static final synthetic q:Lax/bd/u5;


# direct methods
.method public static synthetic constructor <clinit>()V
    .locals 1

    #@0
    .line 1
    new-instance v0, Lax/bd/u5;

    .line 2
    #@2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    #@5
    .line 6
    sput-object v0, Lax/bd/u5;->q:Lax/bd/u5;

    .line 7
    #@7
    .line 8
    return-void
.end method


# virtual methods
.method public final synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 2

    #@0
    .line 1
    check-cast p2, Ljava/lang/Long;

    .line 2
    #@2
    .line 3
    check-cast p1, Ljava/lang/Long;

    .line 4
    #@4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    #@7
    .line 8
    move-result-wide v0

    #@8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    #@b
    .line 12
    move-result-wide p1

    #@c
    .line 13
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Long;->compare(JJ)I

    .line 14
    .line 15
    #@f
    .line 16
    move-result p1

    #@10
    .line 17
    return p1
.end method
