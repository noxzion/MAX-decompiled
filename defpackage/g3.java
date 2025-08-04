package defpackage;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class g3 extends ah0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g3(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.ah0
    public final void d() {
        switch (this.b) {
            case 0:
                c13 c13Var = (c13) this.c;
                synchronized (c13Var) {
                    ez3.o(c13Var.g());
                }
                return;
            default:
                try {
                    n06.s();
                    oa9 oa9Var = (oa9) this.c;
                    synchronized (oa9Var) {
                        try {
                            if (oa9Var.g == this) {
                                oa9Var.g = null;
                                oa9Var.f = null;
                                oa9.b(oa9Var.c);
                                oa9Var.c = null;
                                oa9Var.i(3);
                            }
                        } finally {
                        }
                    }
                    return;
                } finally {
                    n06.s();
                }
        }
    }

    @Override // defpackage.ah0
    public final void f(Throwable th) {
        switch (this.b) {
            case 0:
                c13 c13Var = (c13) this.c;
                d4d d4dVar = c13Var.h;
                if (c13Var.j(th, d4dVar.Y)) {
                    c13Var.i.f(d4dVar, th);
                    return;
                }
                return;
            default:
                try {
                    if (n06.w()) {
                        n06.g("MultiplexProducer#onFailure");
                    }
                    ((oa9) this.c).f(this, th);
                    if (n06.w()) {
                        n06.m();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (n06.w()) {
                        n06.m();
                    }
                    throw th2;
                }
        }
    }

    @Override // defpackage.ah0
    public final void h(int i, Object obj) {
        switch (this.b) {
            case 0:
                c13 c13Var = (c13) this.c;
                c13Var.o(obj, i, c13Var.h);
                return;
            default:
                Closeable closeable = (Closeable) obj;
                try {
                    if (n06.w()) {
                        n06.g("MultiplexProducer#onNewResult");
                    }
                    ((oa9) this.c).g(this, closeable, i);
                    if (n06.w()) {
                        n06.m();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (n06.w()) {
                        n06.m();
                    }
                    throw th;
                }
        }
    }

    @Override // defpackage.ah0
    public final void j(float f) {
        switch (this.b) {
            case 0:
                ((c13) this.c).k(f);
                return;
            default:
                try {
                    if (n06.w()) {
                        n06.g("MultiplexProducer#onProgressUpdate");
                    }
                    ((oa9) this.c).h(this, f);
                    if (n06.w()) {
                        n06.m();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (n06.w()) {
                        n06.m();
                    }
                    throw th;
                }
        }
    }
}
