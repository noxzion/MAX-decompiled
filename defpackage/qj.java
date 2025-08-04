package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class qj extends e0 implements ku3 {
    public final /* synthetic */ int a = 2;
    public final /* synthetic */ Object b;

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(rj rjVar) {
        zl3 zl3Var = zl3.b;
        this.b = rjVar;
        super(zl3Var);
    }

    @Override // defpackage.ku3
    public final void g(hu3 hu3Var, Throwable th) {
        switch (this.a) {
            case 0:
                if (!(th instanceof CancellationException)) {
                    udd.s(((rj) this.b).a, "Can't invalidate chats and messages cache", th);
                    break;
                }
                break;
            case 1:
                fw fwVar = (fw) this.b;
                kh6 kh6Var = fwVar.c;
                if (kh6Var != null) {
                    kh6Var.c("failed " + hu3Var + " with " + th + " @" + System.identityHashCode(fwVar));
                }
                fwVar.g.g(hu3Var, th);
                break;
            case 2:
                if (!(th instanceof CancellationException)) {
                    udd.s(((bt2) this.b).N0, "Exception when search chats/messages", th);
                    break;
                }
                break;
            case 3:
                ((r4a) ((g15) ((t97) this.b).getValue())).c(th, true);
                break;
            case 4:
                if (!(th instanceof CancellationException)) {
                    udd.s(((bv4) this.b).c, "Exception while loading emoji sprite", th);
                    break;
                }
                break;
            case 5:
                ((r4a) ((g15) this.b)).c(th, false);
                break;
            case 6:
                if (!(th instanceof CancellationException)) {
                    udd.s(((ok7) this.b).b, "Can't load frames", th);
                    break;
                }
                break;
            case 7:
                if (!(th instanceof CancellationException)) {
                    ((r4a) ((voa) this.b).c).c(th, false);
                    break;
                }
                break;
            default:
                if (!(th instanceof CancellationException)) {
                    udd.s(((c4f) this.b).g, "Fetch video. Exception", th);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(fw fwVar) {
        zl3 zl3Var = zl3.b;
        this.b = fwVar;
        super(zl3Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(bt2 bt2Var) {
        zl3 zl3Var = zl3.b;
        this.b = bt2Var;
        super(zl3Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(bv4 bv4Var) {
        zl3 zl3Var = zl3.b;
        this.b = bv4Var;
        super(zl3Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(g15 g15Var) {
        zl3 zl3Var = zl3.b;
        this.b = g15Var;
        super(zl3Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(ok7 ok7Var) {
        zl3 zl3Var = zl3.b;
        this.b = ok7Var;
        super(zl3Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(voa voaVar) {
        zl3 zl3Var = zl3.b;
        this.b = voaVar;
        super(zl3Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(r7e r7eVar) {
        zl3 zl3Var = zl3.b;
        this.b = r7eVar;
        super(zl3Var);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qj(c4f c4fVar) {
        zl3 zl3Var = zl3.b;
        this.b = c4fVar;
        super(zl3Var);
    }
}
