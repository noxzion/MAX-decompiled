package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class h2c implements v1b, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i2c b;

    public /* synthetic */ h2c(i2c i2cVar, int i) {
        this.a = i;
        this.b = i2cVar;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 4:
                i2c i2cVar = this.b;
                i2cVar.getClass();
                return new y63(1, new sz(i2cVar, 8, (tf3) obj));
            default:
                i2c i2cVar2 = this.b;
                i2cVar2.getClass();
                return new y63(1, new sz(i2cVar2, 9, (i22) obj));
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        tf3 tf3VarK;
        tf3 tf3VarK2;
        tf3 tf3VarK3;
        xm8 xm8Var;
        switch (this.a) {
            case 0:
                i22 i22VarE = this.b.a.E(((tf3) obj).n());
                if (i22VarE == null || i22VarE.b.Y == 0) {
                }
                break;
            case 1:
                i22 i22Var = (i22) obj;
                if (this.b.a.P(i22Var) || i22Var.b.Z == 0 || !i22Var.J() || ((tf3VarK = i22Var.k()) != null && tf3VarK.s())) {
                }
                break;
            case 2:
                i22 i22Var2 = (i22) obj;
                this.b.getClass();
                if (i22Var2.b.Y == 0 || ((tf3VarK2 = i22Var2.k()) != null && tf3VarK2.s())) {
                }
                break;
            case 3:
                i22 i22Var3 = (i22) obj;
                this.b.getClass();
                if (!i22Var3.J() || (((tf3VarK3 = i22Var3.k()) != null && tf3VarK3.s()) || !i22Var3.b.g() || (xm8Var = i22Var3.c) == null || xm8Var.a.v())) {
                }
                break;
            default:
                tf3 tf3Var = (tf3) obj;
                this.b.getClass();
                if (tf3Var.a.c.r == 0 || tf3Var.s()) {
                }
                break;
        }
        return false;
    }
}
