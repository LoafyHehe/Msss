#!/usr/bin/env python3
# Resolve a VEH-logged module RVA to the nearest function using the linker .map.
#
# The VEH in main.cpp logs:  [veh] AV in module rva=0x1234AB write addr=...
# Feed that rva here together with the build's .map:
#
#   python resolve_rva.py "Velocity Internal V3.map" 0x1234AB
#   python resolve_rva.py "Velocity Internal V3.map" 0x1234AB 0x22EF01 ...
#
# The .map lists public symbols as:
#   0001:000abc12  ?funcName@ns@@YAXXZ  0000000180xxxxxx f   Object.obj
# where the 3rd column is Rva+Base. RVA = (Rva+Base) - preferred image base,
# and the VEH's runtime rva equals that static rva (the loader relocates the
# whole image uniformly). So the answer is the symbol with the greatest
# (Rva+Base - imagebase) that is <= the queried rva.

import re
import sys


def load_map(path):
    syms = []          # (rva, name)
    imagebase = None
    line_re = re.compile(
        r'^\s*[0-9A-Fa-f]{4}:[0-9A-Fa-f]{8}\s+(\S+)\s+([0-9A-Fa-f]{8,16})\s')
    with open(path, 'r', errors='replace') as f:
        for line in f:
            m = re.search(r'Preferred load address is\s+([0-9A-Fa-f]+)', line)
            if m:
                imagebase = int(m.group(1), 16)
                continue
            m = line_re.match(line)
            if m:
                name = m.group(1)
                addr = int(m.group(2), 16)
                syms.append((addr, name))
    if imagebase is None:
        imagebase = 0x180000000  # x64 DLL default
    syms = sorted((a - imagebase, n) for a, n in syms if a >= imagebase)
    return imagebase, syms


def resolve(syms, rva):
    lo, hi, best = 0, len(syms) - 1, None
    while lo <= hi:
        mid = (lo + hi) // 2
        if syms[mid][0] <= rva:
            best = syms[mid]
            lo = mid + 1
        else:
            hi = mid - 1
    return best


def main():
    if len(sys.argv) < 3:
        print("usage: resolve_rva.py <map> <rva> [rva ...]")
        sys.exit(1)
    imagebase, syms = load_map(sys.argv[1])
    if not syms:
        print("no symbols parsed - is this a /MAP file?")
        sys.exit(2)
    print(f"imagebase=0x{imagebase:X}  symbols={len(syms)}\n")
    for arg in sys.argv[2:]:
        rva = int(arg, 16) if arg.lower().startswith('0x') else int(arg, 16)
        hit = resolve(syms, rva)
        if hit:
            print(f"rva=0x{rva:X}  ->  {hit[1]}  (+0x{rva - hit[0]:X})")
        else:
            print(f"rva=0x{rva:X}  ->  <below first symbol>")


if __name__ == '__main__':
    main()
