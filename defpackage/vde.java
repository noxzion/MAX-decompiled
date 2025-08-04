package defpackage;

/* loaded from: classes.dex */
public final class vde {
    public final n6g a = new n6g();

    public final void a(Exception exc) {
        this.a.m(exc);
    }

    public final void b(Object obj) {
        this.a.n(obj);
    }

    public final void c(Exception exc) {
        n6g n6gVar = this.a;
        n6gVar.getClass();
        a24.p(exc, "Exception must not be null");
        synchronized (n6gVar.a) {
            try {
                if (n6gVar.c) {
                    return;
                }
                n6gVar.c = true;
                n6gVar.f = exc;
                n6gVar.b.z(n6gVar);
            } finally {
            }
        }
    }

    public final void d(Object obj) {
        n6g n6gVar = this.a;
        synchronized (n6gVar.a) {
            try {
                if (n6gVar.c) {
                    return;
                }
                n6gVar.c = true;
                n6gVar.e = obj;
                n6gVar.b.z(n6gVar);
            } finally {
            }
        }
    }
}
