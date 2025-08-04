package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class v0c implements at0 {
    public final wr0 a = new wr0();
    public boolean b;
    public final tld c;

    public v0c(tld tldVar) {
        this.c = tldVar;
    }

    @Override // defpackage.at0
    public final boolean B() {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        wr0 wr0Var = this.a;
        if (wr0Var.B()) {
            if (this.c.c(wr0Var, 8192) == -1) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.at0
    public final String G(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "limit < 0: ").toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        byte b = (byte) 10;
        long jA = a(b, 0L, j2);
        wr0 wr0Var = this.a;
        if (jA != -1) {
            return es0.a(wr0Var, jA);
        }
        if (j2 < Long.MAX_VALUE && n(j2) && wr0Var.S(j2 - 1) == ((byte) 13) && n(1 + j2) && wr0Var.S(j2) == b) {
            return es0.a(wr0Var, j2);
        }
        wr0 wr0Var2 = new wr0();
        wr0Var.o(wr0Var2, 0L, Math.min(32, wr0Var.b));
        throw new EOFException("\\n not found: limit=" + Math.min(wr0Var.b, j) + " content=" + wr0Var2.e(wr0Var2.b).d() + "…");
    }

    @Override // defpackage.at0
    public final long K(yw ywVar) {
        wr0 wr0Var;
        long j = 0;
        while (true) {
            tld tldVar = this.c;
            wr0Var = this.a;
            if (tldVar.c(wr0Var, 8192) == -1) {
                break;
            }
            long jN = wr0Var.n();
            if (jN > 0) {
                j += jN;
                ywVar.N(wr0Var, jN);
            }
        }
        long j2 = wr0Var.b;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        ywVar.N(wr0Var, j2);
        return j3;
    }

    @Override // defpackage.at0
    public final String O(Charset charset) {
        wr0 wr0Var = this.a;
        wr0Var.t0(this.c);
        return wr0Var.o0(wr0Var.b, charset);
    }

    @Override // defpackage.at0
    public final void Q(wr0 wr0Var, long j) throws EOFException {
        wr0 wr0Var2 = this.a;
        try {
            h0(j);
            wr0Var2.Q(wr0Var, j);
        } catch (EOFException e) {
            wr0Var.t0(wr0Var2);
            throw e;
        }
    }

    @Override // defpackage.at0
    public final void R(long j) throws EOFException {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j > 0) {
            wr0 wr0Var = this.a;
            if (wr0Var.b == 0) {
                if (this.c.c(wr0Var, 8192) == -1) {
                    throw new EOFException();
                }
            }
            long jMin = Math.min(j, wr0Var.b);
            wr0Var.R(jMin);
            j -= jMin;
        }
    }

    @Override // defpackage.at0
    public final String X() {
        return G(Long.MAX_VALUE);
    }

    public final long a(byte b, long j, long j2) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        long jMax = 0;
        if (j2 < 0) {
            throw new IllegalArgumentException(us8.i(j2, "fromIndex=0 toIndex=").toString());
        }
        while (jMax < j2) {
            long jU = this.a.U(b, jMax, j2);
            if (jU != -1) {
                return jU;
            }
            wr0 wr0Var = this.a;
            long j3 = wr0Var.b;
            if (j3 >= j2) {
                return -1L;
            }
            if (this.c.c(wr0Var, 8192) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j3);
        }
        return -1L;
    }

    @Override // defpackage.tld
    public final long c(wr0 wr0Var, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "byteCount < 0: ").toString());
        }
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        wr0 wr0Var2 = this.a;
        if (wr0Var2.b == 0) {
            if (this.c.c(wr0Var2, 8192) == -1) {
                return -1L;
            }
        }
        return wr0Var2.c(wr0Var, Math.min(j, wr0Var2.b));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c.close();
        this.a.m();
    }

    @Override // defpackage.at0
    public final int d0(gga ggaVar) throws EOFException {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            wr0 wr0Var = this.a;
            int iB = es0.b(wr0Var, ggaVar, true);
            if (iB == -2) {
                if (this.c.c(wr0Var, 8192) == -1) {
                    break;
                }
            } else if (iB != -1) {
                wr0Var.R(ggaVar.a[iB].c());
                return iB;
            }
        }
        return -1;
    }

    @Override // defpackage.at0
    public final uu0 e(long j) throws EOFException {
        h0(j);
        return this.a.e(j);
    }

    @Override // defpackage.at0
    public final wr0 getBuffer() {
        return this.a;
    }

    @Override // defpackage.at0
    public final void h0(long j) throws EOFException {
        if (!n(j)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.b;
    }

    @Override // defpackage.at0
    public final long j0() throws EOFException {
        wr0 wr0Var;
        byte bS;
        h0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zN = n(i2);
            wr0Var = this.a;
            if (!zN) {
                break;
            }
            bS = wr0Var.S(i);
            if ((bS < ((byte) 48) || bS > ((byte) 57)) && ((bS < ((byte) 97) || bS > ((byte) HttpStatus.SC_PROCESSING)) && (bS < ((byte) 65) || bS > ((byte) 70)))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            iu7.f(16);
            iu7.f(16);
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(Integer.toString(bS, 16)));
        }
        return wr0Var.j0();
    }

    @Override // defpackage.at0
    public final InputStream l0() {
        return new pr0(this, 1);
    }

    public final int m() throws EOFException {
        h0(4L);
        int i = this.a.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public final boolean n(long j) {
        wr0 wr0Var;
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "byteCount < 0: ").toString());
        }
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            wr0Var = this.a;
            if (wr0Var.b >= j) {
                return true;
            }
        } while (this.c.c(wr0Var, 8192) != -1);
        return false;
    }

    @Override // defpackage.tld
    public final xje p() {
        return this.c.p();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        wr0 wr0Var = this.a;
        if (wr0Var.b == 0) {
            if (this.c.c(wr0Var, 8192) == -1) {
                return -1;
            }
        }
        return wr0Var.read(byteBuffer);
    }

    @Override // defpackage.at0
    public final byte readByte() {
        h0(1L);
        return this.a.readByte();
    }

    @Override // defpackage.at0
    public final void readFully(byte[] bArr) throws EOFException {
        wr0 wr0Var = this.a;
        try {
            h0(bArr.length);
            wr0Var.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = wr0Var.b;
                if (j <= 0) {
                    throw e;
                }
                int iE0 = wr0Var.e0(bArr, i, (int) j);
                if (iE0 == -1) {
                    throw new AssertionError();
                }
                i += iE0;
            }
        }
    }

    @Override // defpackage.at0
    public final int readInt() throws EOFException {
        h0(4L);
        return this.a.readInt();
    }

    @Override // defpackage.at0
    public final long readLong() throws EOFException {
        h0(8L);
        return this.a.readLong();
    }

    @Override // defpackage.at0
    public final short readShort() throws EOFException {
        h0(2L);
        return this.a.readShort();
    }

    public final String toString() {
        return "buffer(" + this.c + ')';
    }
}
