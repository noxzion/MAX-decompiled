package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class sk6 extends qk6 {
    public boolean X;
    public final sm6 Y;
    public final /* synthetic */ b9 Z;
    public long o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk6(b9 b9Var, sm6 sm6Var) {
        super(b9Var);
        this.Z = b9Var;
        this.Y = sm6Var;
        this.o = -1L;
        this.X = true;
    }

    @Override // defpackage.qk6, defpackage.tld
    public final long c(wr0 wr0Var, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "byteCount < 0: ").toString());
        }
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!this.X) {
            return -1L;
        }
        long j2 = this.o;
        b9 b9Var = this.Z;
        if (j2 == 0 || j2 == -1) {
            if (j2 != -1) {
                ((at0) b9Var.Y).X();
            }
            try {
                this.o = ((at0) b9Var.Y).j0();
                String string = h0e.B0(((at0) b9Var.Y).X()).toString();
                if (this.o < 0 || (string.length() > 0 && !p0e.Q(string, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.o + string + '\"');
                }
                if (this.o == 0) {
                    this.X = false;
                    im6.b(((qw9) b9Var.o).y0, this.Y, ((xw2) b9Var.c).Y());
                    m();
                }
                if (!this.X) {
                    return -1L;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        long jC = super.c(wr0Var, Math.min(j, this.o));
        if (jC != -1) {
            this.o -= jC;
            return jC;
        }
        ((c1c) b9Var.X).k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        m();
        throw protocolException;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zT;
        if (this.b) {
            return;
        }
        if (this.X) {
            try {
                zT = nze.t(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                zT = false;
            }
            if (!zT) {
                ((c1c) this.Z.X).k();
                m();
            }
        }
        this.b = true;
    }
}
