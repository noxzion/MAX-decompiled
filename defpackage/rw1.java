package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class rw1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ yic b;

    public /* synthetic */ rw1(yic yicVar, int i) {
        this.a = i;
        this.b = yicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a();
                break;
            case 1:
                yic yicVar = this.b;
                if (yicVar != null) {
                    yicVar.a();
                    break;
                }
                break;
            default:
                this.b.a();
                break;
        }
    }
}
