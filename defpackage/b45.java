package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class b45 implements nh7, lh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n45 b;

    public /* synthetic */ b45(n45 n45Var, int i) {
        this.a = i;
        this.b = n45Var;
    }

    @Override // defpackage.nh7
    public void d(Object obj, wi5 wi5Var) {
        n45 n45Var = this.b;
        n45Var.getClass();
        ((hya) obj).Y(n45Var.Z, new fya(wi5Var));
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        hya hyaVar = (hya) obj;
        switch (this.a) {
            case 1:
                hyaVar.c0(this.b.d1);
                break;
            default:
                hyaVar.q0(this.b.b1);
                break;
        }
    }
}
