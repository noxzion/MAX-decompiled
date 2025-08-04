package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes.dex */
public final class oo5 implements ko5, xi4 {
    public final zhd a;
    public d1e b;
    public Collection c;

    public oo5(zhd zhdVar, ArrayList arrayList) {
        this.a = zhdVar;
        this.c = arrayList;
    }

    @Override // defpackage.b1e
    public final void b() {
        this.b = f1e.a;
        this.a.a(this.c);
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        this.c.add(obj);
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.b, d1eVar)) {
            this.b = d1eVar;
            this.a.d(this);
            d1eVar.i(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.b.cancel();
        this.b = f1e.a;
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b == f1e.a;
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        this.c = null;
        this.b = f1e.a;
        this.a.onError(th);
    }
}
