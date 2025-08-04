package defpackage;

/* loaded from: classes.dex */
public final class w63 extends v63 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ w63(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.v63
    public final void j(g73 g73Var) {
        switch (this.a) {
            case 0:
                ((v63) this.b).i(new pn1(g73Var, 1, (v63) this.c));
                break;
            case 1:
                ((v63) this.b).i(new mn(this, 10, g73Var));
                break;
            default:
                pn1 pn1Var = new pn1(g73Var, 7, (j26) this.c);
                g73Var.d(pn1Var);
                ((dhd) this.b).k(pn1Var);
                break;
        }
    }
}
