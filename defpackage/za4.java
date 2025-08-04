package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class za4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ y4e b;

    public /* synthetic */ za4(y4e y4eVar, int i) {
        this.a = i;
        this.b = y4eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d();
                break;
            default:
                this.b.g.cancel(true);
                break;
        }
    }
}
