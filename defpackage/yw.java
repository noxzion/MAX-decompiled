package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class yw implements fjd {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ yw(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.fjd
    public final void N(wr0 wr0Var, long j) {
        switch (this.a) {
            case 0:
                oyb.i(wr0Var.b, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j <= 0) {
                        return;
                    }
                    kuc kucVar = wr0Var.a;
                    while (true) {
                        if (j2 < 65536) {
                            j2 += kucVar.c - kucVar.b;
                            if (j2 >= j) {
                                j2 = j;
                            } else {
                                kucVar = kucVar.f;
                            }
                        }
                    }
                    ax axVar = (ax) this.b;
                    axVar.i();
                    try {
                        ((fjd) this.c).N(wr0Var, j2);
                        if (axVar.j()) {
                            throw axVar.k(null);
                        }
                        j -= j2;
                    } catch (IOException e) {
                        if (!axVar.j()) {
                            throw e;
                        }
                        throw axVar.k(e);
                    } finally {
                        axVar.j();
                    }
                }
            default:
                oyb.i(wr0Var.b, 0L, j);
                while (j > 0) {
                    ((xje) this.c).f();
                    kuc kucVar2 = wr0Var.a;
                    int iMin = (int) Math.min(j, kucVar2.c - kucVar2.b);
                    ((OutputStream) this.b).write(kucVar2.a, kucVar2.b, iMin);
                    int i = kucVar2.b + iMin;
                    kucVar2.b = i;
                    long j3 = iMin;
                    j -= j3;
                    wr0Var.b -= j3;
                    if (i == kucVar2.c) {
                        wr0Var.a = kucVar2.a();
                        bvc.a(kucVar2);
                    }
                }
                return;
        }
    }

    @Override // defpackage.fjd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.a) {
            case 0:
                ax axVar = (ax) this.b;
                axVar.i();
                try {
                    ((fjd) this.c).close();
                    if (axVar.j()) {
                        throw axVar.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!axVar.j()) {
                        throw e;
                    }
                    throw axVar.k(e);
                } finally {
                    axVar.j();
                }
            default:
                ((OutputStream) this.b).close();
                return;
        }
    }

    @Override // defpackage.fjd, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.a) {
            case 0:
                ax axVar = (ax) this.b;
                axVar.i();
                try {
                    ((fjd) this.c).flush();
                    if (axVar.j()) {
                        throw axVar.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!axVar.j()) {
                        throw e;
                    }
                    throw axVar.k(e);
                } finally {
                    axVar.j();
                }
            default:
                ((OutputStream) this.b).flush();
                return;
        }
    }

    @Override // defpackage.fjd
    public final xje p() {
        switch (this.a) {
            case 0:
                return (ax) this.b;
            default:
                return (xje) this.c;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "AsyncTimeout.sink(" + ((fjd) this.c) + ')';
            default:
                return "sink(" + ((OutputStream) this.b) + ')';
        }
    }
}
