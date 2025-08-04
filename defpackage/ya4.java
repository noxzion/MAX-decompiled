package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ya4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ sn1 b;

    public /* synthetic */ ya4(sn1 sn1Var, int i) {
        this.a = i;
        this.b = sn1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                break;
            default:
                this.b.b(null);
                break;
        }
    }
}
