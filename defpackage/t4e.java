package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class t4e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ x4e b;
    public final /* synthetic */ cb0 c;

    public /* synthetic */ t4e(x4e x4eVar, cb0 cb0Var, int i) {
        this.a = i;
        this.b = x4eVar;
        this.c = cb0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.g(this.c);
                break;
            default:
                this.b.g(this.c);
                break;
        }
    }
}
