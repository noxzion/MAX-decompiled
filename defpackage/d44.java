package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class d44 implements lh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gd b;
    public final /* synthetic */ i78 c;

    public /* synthetic */ d44(gd gdVar, i78 i78Var, int i) {
        this.a = i;
        this.b = gdVar;
        this.c = i78Var;
    }

    @Override // defpackage.lh7
    public final void invoke(Object obj) {
        hd hdVar = (hd) obj;
        switch (this.a) {
            case 0:
                hdVar.E0(this.b, this.c);
                break;
            default:
                hdVar.W(this.b, this.c);
                break;
        }
    }
}
