package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class au9 extends w2 {
    public final /* synthetic */ int b;
    public final j26 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ au9(nv9 nv9Var, j26 j26Var, int i) {
        super(nv9Var);
        this.b = i;
        this.c = j26Var;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        switch (this.b) {
            case 0:
                this.a.a(new zt9(bw9Var, this.c, 0));
                break;
            case 1:
                this.a.a(new zt9(bw9Var, this.c, 1));
                break;
            case 2:
                this.a.a(new bu9(bw9Var, this.c, 0));
                break;
            case 3:
                this.a.a(new st9(bw9Var, this.c, 1));
                break;
            case 4:
                lga lgaVar = new lga(bw9Var, (i95) this.c);
                bw9Var.d((bw1) lgaVar.X);
                this.a.a(lgaVar);
                break;
            case 5:
                this.a.a(new bu9(bw9Var, this.c, 1));
                break;
            default:
                czc czcVar = new czc(new ajb());
                try {
                    Object objMo45apply = this.c.mo45apply(czcVar);
                    Objects.requireNonNull(objMo45apply, "The handler returned a null ObservableSource");
                    nv9 nv9Var = (nv9) objMo45apply;
                    gv9 gv9Var = new gv9(bw9Var, czcVar, this.a);
                    bw9Var.d(gv9Var);
                    nv9Var.a(gv9Var.X);
                    gv9Var.a();
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    cw4.b(th, bw9Var);
                }
        }
    }
}
