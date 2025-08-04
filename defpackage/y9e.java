package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class y9e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ z9e b;

    public /* synthetic */ y9e(z9e z9eVar, int i) {
        this.a = i;
        this.b = z9eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z9e z9eVar = this.b;
                z9eVar.o = null;
                z9eVar.c();
                break;
            default:
                this.b.c();
                break;
        }
    }
}
