package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class tbe implements Runnable {
    public final /* synthetic */ ol X;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ it4 b;
    public final /* synthetic */ qce c;
    public final /* synthetic */ lbe o;

    public /* synthetic */ tbe(it4 it4Var, ol olVar, qce qceVar, lbe lbeVar) {
        this.b = it4Var;
        this.X = olVar;
        this.c = qceVar;
        this.o = lbeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                it4 it4Var = this.b;
                it4Var.getClass();
                ol olVar = this.X;
                ibe ibeVarS = olVar.s();
                if (ibeVarS != null) {
                    ((ybe) it4Var.c).a.remove(ibeVarS.getClass().getName());
                }
                qce qceVar = this.c;
                qceVar.b().a(new tbe(it4Var, qceVar, this.o, olVar));
                break;
            default:
                qce qceVar2 = this.c;
                lbe lbeVar = this.o;
                ol olVar2 = this.X;
                it4 it4Var2 = this.b;
                it4Var2.getClass();
                try {
                    qceVar2.c(lbeVar);
                    ybe.a((ybe) it4Var2.c, olVar2);
                    break;
                } catch (Exception e) {
                    udd.u(ybe.F0, e, "failure to run task %s", olVar2);
                    qceVar2.d(new uae("app.exception", e.getMessage(), null));
                }
        }
    }

    public /* synthetic */ tbe(it4 it4Var, qce qceVar, lbe lbeVar, ol olVar) {
        this.b = it4Var;
        this.c = qceVar;
        this.o = lbeVar;
        this.X = olVar;
    }
}
