package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class yv6 implements tld {
    public int a;
    public boolean b;
    public final at0 c;
    public final Inflater o;

    public yv6(v0c v0cVar, Inflater inflater) {
        this.c = v0cVar;
        this.o = inflater;
    }

    public final long a(wr0 wr0Var, long j) throws DataFormatException, IOException {
        Inflater inflater = this.o;
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "byteCount < 0: ").toString());
        }
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return 0L;
        }
        try {
            kuc kucVarR0 = wr0Var.r0(1);
            int iMin = (int) Math.min(j, 8192 - kucVarR0.c);
            boolean zNeedsInput = inflater.needsInput();
            at0 at0Var = this.c;
            if (zNeedsInput && !at0Var.B()) {
                kuc kucVar = at0Var.getBuffer().a;
                int i = kucVar.c;
                int i2 = kucVar.b;
                int i3 = i - i2;
                this.a = i3;
                inflater.setInput(kucVar.a, i2, i3);
            }
            int iInflate = inflater.inflate(kucVarR0.a, kucVarR0.c, iMin);
            int i4 = this.a;
            if (i4 != 0) {
                int remaining = i4 - inflater.getRemaining();
                this.a -= remaining;
                at0Var.R(remaining);
            }
            if (iInflate > 0) {
                kucVarR0.c += iInflate;
                long j2 = iInflate;
                wr0Var.b += j2;
                return j2;
            }
            if (kucVarR0.b == kucVarR0.c) {
                wr0Var.a = kucVarR0.a();
                bvc.a(kucVarR0);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.tld
    public final long c(wr0 wr0Var, long j) throws DataFormatException, IOException {
        do {
            long jA = a(wr0Var, j);
            if (jA > 0) {
                return jA;
            }
            Inflater inflater = this.o;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.c.B());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.b) {
            return;
        }
        this.o.end();
        this.b = true;
        this.c.close();
    }

    @Override // defpackage.tld
    public final xje p() {
        return this.c.p();
    }
}
