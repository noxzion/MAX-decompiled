package defpackage;

/* loaded from: classes2.dex */
public final class ffd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ jfd b;

    public /* synthetic */ ffd(jfd jfdVar, int i) {
        this.a = i;
        this.b = jfdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.requestLayout();
                break;
            default:
                jfd jfdVar = this.b;
                jfdVar.t1 = false;
                jfdVar.b();
                break;
        }
    }
}
