package defpackage;

/* loaded from: classes.dex */
public final class g4a implements kl4 {
    public final /* synthetic */ String a;
    public final /* synthetic */ d5b b;

    public g4a(String str, d5b d5bVar) {
        this.a = str;
        this.b = d5bVar;
    }

    @Override // defpackage.kl4
    public final void e(zj4 zj4Var, Exception exc) {
        if (hhd.f(zj4Var.a.a, this.a)) {
            udd.q("OneMeDownloadController", "onDownloadChanged, " + zj4Var.a.a + ", " + zj4Var.b + ", " + zj4Var.h.b + "%");
            if (exc != null) {
                ((a5b) this.b).i(exc);
                return;
            }
            a5b a5bVar = (a5b) this.b;
            a5bVar.getClass();
            a5bVar.n(zj4Var);
            int i = zj4Var.b;
            if (i == 1 || i == 3 || i == 4 || i == 5) {
                a5b a5bVar2 = (a5b) this.b;
                a5bVar2.getClass();
                if (a5bVar2.a.p()) {
                    return;
                }
                a5b a5bVar3 = (a5b) this.b;
                a5bVar3.getClass();
                a5bVar3.i(null);
            }
        }
    }

    @Override // defpackage.kl4
    public final void f(ml4 ml4Var, zj4 zj4Var) {
        if (hhd.f(zj4Var.a.a, this.a)) {
            ml4Var.e.remove(this);
            a5b a5bVar = (a5b) this.b;
            a5bVar.getClass();
            if (a5bVar.a.p()) {
                return;
            }
            a5bVar.getClass();
            a5bVar.i(null);
        }
    }
}
