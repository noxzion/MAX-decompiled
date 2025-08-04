package defpackage;

import java.io.IOException;
import okhttp3.internal.http2.StreamResetException;

/* loaded from: classes.dex */
public final class ll6 implements tld {
    public boolean X;
    public final /* synthetic */ nl6 Y;
    public final wr0 a = new wr0();
    public final wr0 b = new wr0();
    public boolean c;
    public final long o;

    public ll6(nl6 nl6Var, long j, boolean z) {
        this.Y = nl6Var;
        this.o = j;
        this.X = z;
    }

    public final void a(long j) {
        byte[] bArr = nze.a;
        this.Y.n.o(j);
    }

    @Override // defpackage.tld
    public final long c(wr0 wr0Var, long j) throws Throwable {
        Throwable streamResetException;
        boolean z;
        long jC;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException(us8.i(j, "byteCount < 0: ").toString());
        }
        while (true) {
            synchronized (this.Y) {
                this.Y.i.i();
                try {
                    if (this.Y.f() != 0) {
                        streamResetException = this.Y.l;
                        if (streamResetException == null) {
                            streamResetException = new StreamResetException(this.Y.f());
                        }
                    } else {
                        streamResetException = null;
                    }
                    if (this.c) {
                        throw new IOException("stream closed");
                    }
                    wr0 wr0Var2 = this.b;
                    long j3 = wr0Var2.b;
                    z = false;
                    if (j3 > j2) {
                        jC = wr0Var2.c(wr0Var, Math.min(j, j3));
                        nl6 nl6Var = this.Y;
                        long j4 = nl6Var.a + jC;
                        nl6Var.a = j4;
                        long j5 = j4 - nl6Var.b;
                        if (streamResetException == null && j5 >= nl6Var.n.G0.a() / 2) {
                            nl6 nl6Var2 = this.Y;
                            nl6Var2.n.e0(nl6Var2.m, j5);
                            nl6 nl6Var3 = this.Y;
                            nl6Var3.b = nl6Var3.a;
                        }
                    } else {
                        if (!this.X && streamResetException == null) {
                            this.Y.k();
                            z = true;
                        }
                        jC = -1;
                    }
                    this.Y.i.m();
                } catch (Throwable th) {
                    this.Y.i.m();
                    throw th;
                }
            }
            if (!z) {
                if (jC != -1) {
                    a(jC);
                    return jC;
                }
                if (streamResetException == null) {
                    return -1L;
                }
                throw streamResetException;
            }
            j2 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        synchronized (this.Y) {
            this.c = true;
            wr0 wr0Var = this.b;
            j = wr0Var.b;
            wr0Var.m();
            nl6 nl6Var = this.Y;
            if (nl6Var == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
            }
            nl6Var.notifyAll();
        }
        if (j > 0) {
            a(j);
        }
        this.Y.a();
    }

    @Override // defpackage.tld
    public final xje p() {
        return this.Y.i;
    }
}
