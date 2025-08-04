package defpackage;

/* loaded from: classes.dex */
public final class n9c implements dc7 {
    public final /* synthetic */ yv1 X;
    public final /* synthetic */ qc9 Y;
    public final /* synthetic */ i26 Z;
    public final /* synthetic */ nb7 a;
    public final /* synthetic */ l7c b;
    public final /* synthetic */ ou3 c;
    public final /* synthetic */ nb7 o;

    public n9c(nb7 nb7Var, l7c l7cVar, ou3 ou3Var, nb7 nb7Var2, zv1 zv1Var, tc9 tc9Var, i26 i26Var) {
        this.a = nb7Var;
        this.b = l7cVar;
        this.c = ou3Var;
        this.o = nb7Var2;
        this.X = zv1Var;
        this.Y = tc9Var;
        this.Z = i26Var;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        nb7 nb7Var2 = this.a;
        l7c l7cVar = this.b;
        if (nb7Var == nb7Var2) {
            l7cVar.a = xs7.E(this.c, null, null, new m9c(this.Y, this.Z, null), 3);
            return;
        }
        if (nb7Var == this.o) {
            g37 g37Var = (g37) l7cVar.a;
            if (g37Var != null) {
                g37Var.cancel(null);
            }
            l7cVar.a = null;
        }
        if (nb7Var == nb7.ON_DESTROY) {
            this.X.resumeWith(jue.a);
        }
    }
}
