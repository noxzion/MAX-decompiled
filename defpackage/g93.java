package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class g93 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ h93 b;
    public final /* synthetic */ p8f c;

    public /* synthetic */ g93(h93 h93Var, p8f p8fVar, int i) {
        this.a = i;
        this.b = h93Var;
        this.c = p8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.getClass();
                this.c.getClass();
                break;
            case 1:
                this.b.getClass();
                this.c.l();
                break;
            default:
                this.b.getClass();
                this.c.onFirstFrameRendered();
                break;
        }
    }

    public /* synthetic */ g93(h93 h93Var, p8f p8fVar, r8f r8fVar) {
        this.a = 0;
        this.b = h93Var;
        this.c = p8fVar;
    }
}
