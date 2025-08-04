package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class u34 implements lh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gd b;

    public /* synthetic */ u34(gd gdVar, int i) {
        this.a = i;
        this.b = gdVar;
    }

    @Override // defpackage.lh7
    public final void invoke(Object obj) {
        hd hdVar = (hd) obj;
        switch (this.a) {
            case 0:
                hdVar.l0(this.b);
                break;
            case 1:
                hdVar.Q(this.b);
                break;
            case 2:
                hdVar.j0(this.b);
                break;
            case 3:
                hdVar.v0(this.b);
                break;
            case 4:
                hdVar.x(this.b);
                break;
            case 5:
                hdVar.D0(this.b);
                break;
            default:
                hdVar.s(this.b);
                break;
        }
    }

    public /* synthetic */ u34(gd gdVar, l24 l24Var, int i) {
        this.a = i;
        this.b = gdVar;
    }
}
