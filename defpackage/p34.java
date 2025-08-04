package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class p34 implements lh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gd b;
    public final /* synthetic */ int c;

    public /* synthetic */ p34(gd gdVar, int i, int i2) {
        this.a = i2;
        this.b = gdVar;
        this.c = i;
    }

    @Override // defpackage.lh7
    public final void invoke(Object obj) {
        hd hdVar = (hd) obj;
        switch (this.a) {
            case 0:
                hdVar.C0(this.b, this.c);
                break;
            case 1:
                hdVar.G(this.b, this.c);
                break;
            case 2:
                hdVar.F(this.b, this.c);
                break;
            case 3:
                hdVar.L(this.b, this.c);
                break;
            case 4:
                hdVar.getClass();
                hdVar.k0(this.b, this.c);
                break;
            case 5:
                hdVar.U(this.b, this.c);
                break;
            default:
                hdVar.Z(this.b, this.c);
                break;
        }
    }

    public /* synthetic */ p34(gd gdVar, int i, long j) {
        this.a = 1;
        this.b = gdVar;
        this.c = i;
    }

    public /* synthetic */ p34(gd gdVar, l68 l68Var, int i) {
        this.a = 6;
        this.b = gdVar;
        this.c = i;
    }
}
