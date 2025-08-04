package defpackage;

/* loaded from: classes2.dex */
public final class ica implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ jca b;

    public /* synthetic */ ica(jca jcaVar, int i) {
        this.a = i;
        this.b = jcaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.invalidate();
                break;
            default:
                this.b.invalidate();
                break;
        }
    }
}
