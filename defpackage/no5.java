package defpackage;

import java.util.Collection;

/* loaded from: classes.dex */
public final class no5 extends dd4 implements ko5 {
    public d1e c;

    @Override // defpackage.b1e
    public final void b() {
        f(this.b);
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        Collection collection = (Collection) this.b;
        if (collection != null) {
            collection.add(obj);
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        set(4);
        this.b = null;
        this.c.cancel();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.c, d1eVar)) {
            this.c = d1eVar;
            this.a.e(this);
            d1eVar.i(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        this.b = null;
        this.a.onError(th);
    }
}
