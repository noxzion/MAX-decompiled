package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class k4e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ o4e b;

    public /* synthetic */ k4e(o4e o4eVar, int i) {
        this.a = i;
        this.b = o4eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o4e o4eVar = this.b;
                o4eVar.getClass();
                pa2.A().execute(new k4e(o4eVar, 1));
                break;
            default:
                o4e o4eVar2 = this.b;
                if (!o4eVar2.n) {
                    o4eVar2.e();
                    break;
                }
                break;
        }
    }
}
