package defpackage;

/* loaded from: classes2.dex */
public final class ip7 extends ol implements qce {
    public final String o;

    public ip7(long j, String str) {
        super(j);
        this.o = str;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.b().c(new wt(this.a, 8));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.b().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.ol
    public final ibe i() {
        kp7 kp7Var = new kp7(dfa.A0);
        String str = this.o;
        if (str != null && str.length() != 0) {
            kp7Var.s("pushToken", str);
        }
        return kp7Var;
    }
}
