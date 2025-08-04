package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes.dex */
public final class l15 implements tld {
    public boolean X;
    public final long Y;
    public final /* synthetic */ pd Z;
    public final tld a;
    public long b;
    public boolean c = true;
    public boolean o;

    public l15(pd pdVar, tld tldVar, long j) {
        this.Z = pdVar;
        this.a = tldVar;
        this.Y = j;
        if (j == 0) {
            n(null);
        }
    }

    @Override // defpackage.tld
    public final long c(wr0 wr0Var, long j) throws IOException {
        if (!(!this.X)) {
            throw new IllegalStateException("closed".toString());
        }
        try {
            long jC = this.a.c(wr0Var, j);
            if (this.c) {
                this.c = false;
                ((j06) this.Z.o).getClass();
            }
            if (jC == -1) {
                n(null);
                return -1L;
            }
            long j2 = this.b + jC;
            long j3 = this.Y;
            if (j3 == -1 || j2 <= j3) {
                this.b = j2;
                if (j2 == j3) {
                    n(null);
                }
                return jC;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw n(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.X) {
            return;
        }
        this.X = true;
        try {
            m();
            n(null);
        } catch (IOException e) {
            throw n(e);
        }
    }

    public final void m() throws IOException {
        this.a.close();
    }

    public final IOException n(IOException iOException) {
        if (this.o) {
            return iOException;
        }
        this.o = true;
        pd pdVar = this.Z;
        if (iOException == null && this.c) {
            this.c = false;
            ((j06) pdVar.o).getClass();
        }
        return pdVar.a(true, false, iOException);
    }

    @Override // defpackage.tld
    public final xje p() {
        return this.a.p();
    }

    public final String toString() {
        return l15.class.getSimpleName() + '(' + this.a + ')';
    }
}
