package defpackage;

import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final /* synthetic */ class eu implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vc2 b;

    public /* synthetic */ eu(vc2 vc2Var, int i) {
        this.a = i;
        this.b = vc2Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.a) {
            case 0:
                this.b.x0.c();
                break;
            case 1:
                vc2 vc2Var = this.b;
                udd.s(vc2Var.a, "loadPrev: exception", th);
                vc2Var.Y.a(new HandledException(th));
                break;
            case 2:
                this.b.w0.c();
                break;
            default:
                vc2 vc2Var2 = this.b;
                udd.s(vc2Var2.a, "load: exception", th);
                vc2Var2.Y.a(new HandledException(th));
                break;
        }
    }
}
