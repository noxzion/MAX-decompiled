package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class rbe implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ qce b;
    public final /* synthetic */ uae c;

    public /* synthetic */ rbe(qce qceVar, uae uaeVar, int i) {
        this.a = i;
        this.b = qceVar;
        this.c = uaeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d(this.c);
                break;
            case 1:
                this.b.d(this.c);
                break;
            default:
                this.b.d(this.c);
                break;
        }
    }
}
