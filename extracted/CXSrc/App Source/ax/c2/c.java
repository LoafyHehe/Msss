# ByteLab SmaliBackend — Dalvik bytecode disassembly (baksmali 3.0.10)
# Source DEX : classes.dex
# Summary    : 0 fields • 2 methods • 0 annotations • max 3 registers

.class public final Lax/c2/c;
.super Lax/c2/a;
.source "SourceFile"


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    #@0
    .line 15
    sget-object p1, Lax/c2/a$a;->b:Lax/c2/a$a;

    #@2
    invoke-direct {p0, p1}, Lax/c2/c;-><init>(Lax/c2/a;)V

    #@5
    return-void
.end method

.method public constructor <init>(Lax/c2/a;)V
    .locals 1

    #@0
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    #@3
    .line 4
    invoke-direct {p0}, Lax/c2/a;-><init>()V

    .line 5
    .line 6
    #@6
    .line 7
    iget-object v0, p0, Lax/c2/a;->a:Ljava/util/LinkedHashMap;

    .line 8
    #@8
    .line 9
    iget-object p1, p1, Lax/c2/a;->a:Ljava/util/LinkedHashMap;

    .line 10
    #@a
    .line 11
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 12
    .line 13
    #@d
    .line 14
    return-void
.end method
