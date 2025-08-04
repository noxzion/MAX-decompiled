package defpackage;

/* loaded from: classes.dex */
public final class jx7 extends ax7 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ jx7(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.ax7
    public final void g(wx7 wx7Var) {
        switch (this.a) {
            case 0:
                ((dhd) this.b).k(new ix7(wx7Var, (v1b) this.c, 0));
                break;
            case 1:
                ((ay7) this.b).a(new mx7(wx7Var, (j26) this.c, 0));
                break;
            default:
                ((dhd) this.b).k(new mx7(wx7Var, (j26) this.c, 1));
                break;
        }
    }
}
