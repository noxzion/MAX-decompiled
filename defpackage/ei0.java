package defpackage;

/* loaded from: classes2.dex */
public final class ei0 extends fre {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ei0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.fre, defpackage.zqe
    public final void c(cre creVar) {
        switch (this.a) {
            case 0:
                be9 be9Var = ((yd9) this.b).b;
                be9Var.c.remove(0L);
                be9Var.e2();
                break;
            default:
                ((cre) this.b).H();
                creVar.E(this);
                break;
        }
    }
}
