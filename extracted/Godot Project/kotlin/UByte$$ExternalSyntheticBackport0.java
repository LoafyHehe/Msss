// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: kotlin.UByte$$ExternalSyntheticBackport0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package kotlin;

public final class UByte$$ExternalSyntheticBackport0 {

    public static int m(int p0, int p1) {
        return ((int) ((((long) p0) & 4294967295L) / (((long) p1) & 4294967295L)));
    }

    public static int m(long p0, long p1) {
        int var1 = Long.compare((p0 ^ -9223372036854775808L), (p1 ^ -9223372036854775808L));
        return var1;
    }

    public static long m(long p0, long p1) {
        if (Long.compare(p1, 0L) < 0) {
            if (Long.compare((p0 ^ -9223372036854775808L), (p1 ^ -9223372036854775808L)) < 0) {
                return p0;
            }
            return (p0 - p1);
        }
        if (Long.compare(p0, 0L) >= 0) {
            return (p0 % p1);
        }
        if (Long.compare(((p0 - ((((p0 >>> 1) / p1) << 1) * p1)) ^ -9223372036854775808L), (p1 ^ -9223372036854775808L)) < 0) {
        }
        return ((p0 - ((((p0 >>> 1) / p1) << 1) * p1)) - 0L);
    }

    public static int m$1(int p0, int p1) {
        return ((int) ((((long) p0) & 4294967295L) % (((long) p1) & 4294967295L)));
    }

    public static long m$1(long p0, long p1) {
        if (Long.compare(p1, 0L) < 0) {
            if (Long.compare((p0 ^ -9223372036854775808L), (p1 ^ -9223372036854775808L)) < 0) {
                return 0L;
            }
            return 1L;
        }
        if (Long.compare(p0, 0L) >= 0) {
            return (p0 / p1);
        }
        if (Long.compare(((p0 - ((((p0 >>> 1) / p1) << 1) * p1)) ^ -9223372036854775808L), (p1 ^ -9223372036854775808L)) < 0) {
        }
        return ((((p0 >>> 1) / p1) << 1) + ((long) 0));
    }

    public static int m$2(int p0, int p1) {
        int var1 = Integer.compare((p0 ^ -2147483648), (p1 ^ -2147483648));
        return var1;
    }
}
