package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes.dex */
public final class k15 implements fjd {
    public final long X;
    public final /* synthetic */ pd Y;
    public final fjd a;
    public boolean b;
    public long c;
    public boolean o;

    public k15(pd pdVar, fjd fjdVar, long j) {
        this.Y = pdVar;
        this.a = fjdVar;
        this.X = j;
    }

    @Override // defpackage.fjd
    public final void N(wr0 wr0Var, long j) throws IOException {
        if (!(!this.o)) {
            throw new IllegalStateException("closed".toString());
        }
        long j2 = this.X;
        if (j2 != -1 && this.c + j > j2) {
            StringBuilder sbK = hr1.k(j2, "expected ", " bytes but received ");
            sbK.append(this.c + j);
            throw new ProtocolException(sbK.toString());
        }
        try {
            this.a.N(wr0Var, j);
            this.c += j;
        } catch (IOException e) {
            throw n(e);
        }
    }

    @Override // defpackage.fjd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.o) {
            return;
        }
        this.o = true;
        long j = this.X;
        if (j != -1 && this.c != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            m();
            n(null);
        } catch (IOException e) {
            throw n(e);
        }
    }

    @Override // defpackage.fjd, java.io.Flushable
    public final void flush() throws IOException {
        try {
            o();
        } catch (IOException e) {
            throw n(e);
        }
    }

    public final void m() {
        this.a.close();
    }

    public final IOException n(IOException iOException) {
        if (this.b) {
            return iOException;
        }
        this.b = true;
        return this.Y.a(false, true, iOException);
    }

    public final void o() {
        this.a.flush();
    }

    @Override // defpackage.fjd
    public final xje p() {
        return this.a.p();
    }

    public final String toString() {
        return k15.class.getSimpleName() + '(' + this.a + ')';
    }
}
