package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class kh5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ lh5 b;

    public /* synthetic */ kh5(lh5 lh5Var, int i) {
        this.a = i;
        this.b = lh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a();
                break;
            default:
                this.b.a();
                break;
        }
    }
}
