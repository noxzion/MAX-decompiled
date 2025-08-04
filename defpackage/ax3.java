package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class ax3 implements bc9 {
    public Boolean X;
    public final rgc a;
    public Boolean b;
    public Boolean c;
    public Boolean o;

    public ax3(rgc rgcVar) {
        this.a = rgcVar;
    }

    @Override // defpackage.bc9
    public final void j(cc9 cc9Var) {
        pe1 pe1Var;
        ke1 ke1Var;
        ge1 ge1Var;
        boolean z = (hhd.f(this.b, Boolean.valueOf(cc9Var.e)) && hhd.f(this.c, Boolean.valueOf(cc9Var.f)) && hhd.f(this.o, Boolean.valueOf(cc9Var.g)) && hhd.f(this.X, Boolean.valueOf(cc9Var.b))) ? false : true;
        this.b = Boolean.valueOf(cc9Var.e);
        this.c = Boolean.valueOf(cc9Var.f);
        this.o = Boolean.valueOf(cc9Var.g);
        this.X = Boolean.valueOf(cc9Var.b);
        if (!z || (ge1Var = (ke1Var = (pe1Var = (pe1) this.a.b).a).a) == null) {
            return;
        }
        pe1Var.e(pe1Var.c(ge1Var), Collections.singletonList(ke1Var));
    }
}
