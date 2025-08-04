package defpackage;

import android.util.Pair;

/* loaded from: classes.dex */
public final class qie extends rd4 {
    public final /* synthetic */ rie c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qie(rie rieVar, ah0 ah0Var) {
        super(ah0Var);
        this.c = rieVar;
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void d() {
        this.b.c();
        m();
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void f(Throwable th) {
        this.b.e(th);
        m();
    }

    @Override // defpackage.ah0
    public final void h(int i, Object obj) {
        this.b.g(i, obj);
        if (ah0.a(i)) {
            m();
        }
    }

    public final void m() {
        Pair pair;
        synchronized (this.c) {
            try {
                pair = (Pair) this.c.c.poll();
                if (pair == null) {
                    rie rieVar = this.c;
                    rieVar.b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pair != null) {
            this.c.d.execute(new p36((Object) this, (Object) pair, false, 26));
        }
    }
}
