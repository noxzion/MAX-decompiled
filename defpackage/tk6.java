package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class tk6 extends qk6 {
    public final /* synthetic */ b9 X;
    public long o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk6(b9 b9Var, long j) {
        super(b9Var);
        this.X = b9Var;
        this.o = j;
        if (j == 0) {
            m();
        }
    }

    @Override // defpackage.qk6, defpackage.tld
    public final long c(wr0 wr0Var, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "byteCount < 0: ").toString());
        }
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        long j2 = this.o;
        if (j2 == 0) {
            return -1L;
        }
        long jC = super.c(wr0Var, Math.min(j2, j));
        if (jC == -1) {
            ((c1c) this.X.X).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m();
            throw protocolException;
        }
        long j3 = this.o - jC;
        this.o = j3;
        if (j3 == 0) {
            m();
        }
        return jC;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zT;
        if (this.b) {
            return;
        }
        if (this.o != 0) {
            try {
                zT = nze.t(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                ((c1c) this.X.X).k();
                m();
            }
        }
        this.b = true;
    }
}
