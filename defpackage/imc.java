package defpackage;

/* loaded from: classes2.dex */
public final class imc extends b97 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ t97 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ imc(int i, t97 t97Var) {
        super(0);
        this.a = i;
        this.b = t97Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return ((cbf) this.b.getValue()).v();
            default:
                cbf cbfVar = (cbf) this.b.getValue();
                le6 le6Var = cbfVar instanceof le6 ? (le6) cbfVar : null;
                return le6Var != null ? le6Var.o() : fw3.b;
        }
    }
}
