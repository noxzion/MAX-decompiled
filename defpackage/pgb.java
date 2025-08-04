package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class pgb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ygb b;

    public /* synthetic */ pgb(ygb ygbVar, int i) {
        this.a = i;
        this.b = ygbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.W0 = true;
                break;
            case 1:
                this.b.q();
                break;
            default:
                ygb ygbVar = this.b;
                if (!ygbVar.c1) {
                    q88 q88Var = ygbVar.G0;
                    q88Var.getClass();
                    q88Var.j(ygbVar);
                    break;
                }
                break;
        }
    }
}
