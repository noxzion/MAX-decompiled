package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class dd6 implements tld {
    public final CRC32 X;
    public byte a;
    public final v0c b;
    public final Inflater c;
    public final yv6 o;

    public dd6(tld tldVar) {
        v0c v0cVar = new v0c(tldVar);
        this.b = v0cVar;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.o = new yv6(v0cVar, inflater);
        this.X = new CRC32();
    }

    public static void a(int i, int i2, String str) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // defpackage.tld
    public final long c(wr0 wr0Var, long j) throws DataFormatException, IOException {
        v0c v0cVar;
        wr0 wr0Var2;
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b = this.a;
        CRC32 crc32 = this.X;
        v0c v0cVar2 = this.b;
        if (b == 0) {
            v0cVar2.h0(10L);
            wr0 wr0Var3 = v0cVar2.a;
            byte bS = wr0Var3.S(3L);
            boolean z = ((bS >> 1) & 1) == 1;
            if (z) {
                d(v0cVar2.a, 0L, 10L);
            }
            a(8075, v0cVar2.readShort(), "ID1ID2");
            v0cVar2.R(8L);
            if (((bS >> 2) & 1) == 1) {
                v0cVar2.h0(2L);
                if (z) {
                    d(v0cVar2.a, 0L, 2L);
                }
                short s = wr0Var3.readShort();
                long j3 = (short) (((s & 255) << 8) | ((s & 65280) >>> 8));
                v0cVar2.h0(j3);
                if (z) {
                    d(v0cVar2.a, 0L, j3);
                    j2 = j3;
                } else {
                    j2 = j3;
                }
                v0cVar2.R(j2);
            }
            if (((bS >> 3) & 1) == 1) {
                wr0Var2 = wr0Var3;
                long jA = v0cVar2.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA == -1) {
                    throw new EOFException();
                }
                if (z) {
                    v0cVar = v0cVar2;
                    d(v0cVar2.a, 0L, jA + 1);
                } else {
                    v0cVar = v0cVar2;
                }
                v0cVar.R(jA + 1);
            } else {
                wr0Var2 = wr0Var3;
                v0cVar = v0cVar2;
            }
            if (((bS >> 4) & 1) == 1) {
                long jA2 = v0cVar.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    d(v0cVar.a, 0L, jA2 + 1);
                }
                v0cVar.R(jA2 + 1);
            }
            if (z) {
                v0cVar.h0(2L);
                short s2 = wr0Var2.readShort();
                a((short) (((s2 & 255) << 8) | ((s2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            this.a = (byte) 1;
        } else {
            v0cVar = v0cVar2;
        }
        if (this.a == 1) {
            long j4 = wr0Var.b;
            long jC = this.o.c(wr0Var, j);
            if (jC != -1) {
                d(wr0Var, j4, jC);
                return jC;
            }
            this.a = (byte) 2;
        }
        if (this.a != 2) {
            return -1L;
        }
        a(v0cVar.m(), (int) crc32.getValue(), "CRC");
        a(v0cVar.m(), (int) this.c.getBytesWritten(), "ISIZE");
        this.a = (byte) 3;
        if (v0cVar.B()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.o.close();
    }

    public final void d(wr0 wr0Var, long j, long j2) {
        kuc kucVar = wr0Var.a;
        while (true) {
            int i = kucVar.c;
            int i2 = kucVar.b;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            kucVar = kucVar.f;
        }
        while (j2 > 0) {
            int iMin = (int) Math.min(kucVar.c - r6, j2);
            this.X.update(kucVar.a, (int) (kucVar.b + j), iMin);
            j2 -= iMin;
            kucVar = kucVar.f;
            j = 0;
        }
    }

    @Override // defpackage.tld
    public final xje p() {
        return this.b.c.p();
    }
}
