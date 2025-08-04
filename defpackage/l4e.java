package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class l4e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ n4e b;

    public /* synthetic */ l4e(n4e n4eVar, int i) {
        this.a = i;
        this.b = n4eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a();
                break;
            case 1:
                this.b.b();
                break;
            default:
                n4e n4eVar = this.b;
                q4e q4eVar = n4eVar.q;
                if (q4eVar != null) {
                    q4eVar.m();
                }
                if (n4eVar.p == null) {
                    n4eVar.o.c();
                    break;
                }
                break;
        }
    }
}
