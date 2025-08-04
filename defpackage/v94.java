package defpackage;

import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class v94 extends mw9 {
    public final /* synthetic */ int b = 2;
    public final jic c;
    public final uk d;
    public final nw9 e;

    public v94(g1b g1bVar) {
        super(g1bVar);
        this.e = new om3();
        uk ukVar = g1bVar.l;
        if (ukVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.d = ukVar;
        this.c = new jic(ukVar);
    }

    @Override // defpackage.mw9
    public final uk a() {
        switch (this.b) {
            case 0:
                return (te4) this.d;
            case 1:
                return (te4) this.d;
            default:
                return this.d;
        }
    }

    @Override // defpackage.mw9
    public final nw9 b() {
        switch (this.b) {
            case 0:
                return (ydc) this.e;
            case 1:
                return (jj7) this.e;
            default:
                return (om3) this.e;
        }
    }

    @Override // defpackage.mw9
    public final jic c() {
        switch (this.b) {
        }
        return this.c;
    }

    public v94(l83 l83Var, nl nlVar, rl rlVar, jj7 jj7Var) {
        super(l83Var);
        ew ewVar = new ew(nlVar, 2, jj7Var);
        ql6 ql6Var = new ql6(new qr4(18));
        ql6Var.e = (hl) l83Var.d;
        ql6Var.b.b = new iu(new mod(10, ewVar));
        te4 te4Var = new te4(ql6Var, ewVar, rlVar, (Provider) l83Var.c);
        this.e = new ydc(ewVar, te4Var, ql6Var, 11);
        this.d = te4Var;
        this.c = new jic(te4Var);
    }

    public v94(l83 l83Var, ya3 ya3Var, mle mleVar) {
        super(l83Var);
        fq3 fq3Var = new fq3(ya3Var);
        ql6 ql6Var = new ql6(new qr4(18));
        ql6Var.e = (hl) l83Var.d;
        ql6Var.b.b = new iu(new mod(10, fq3Var));
        te4 te4Var = new te4(ql6Var, fq3Var, mleVar, (Provider) l83Var.c);
        this.e = new jj7(fq3Var, te4Var, ql6Var);
        this.d = te4Var;
        this.c = new jic(te4Var);
    }
}
