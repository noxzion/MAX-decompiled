package defpackage;

import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final /* synthetic */ class bu implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ vc2 b;
    public final /* synthetic */ rg6 c;

    public /* synthetic */ bu(vc2 vc2Var, xm8 xm8Var, int i) {
        this.a = i;
        this.b = vc2Var;
        this.c = xm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rg6 rg6Var = this.c;
                vc2 vc2Var = this.b;
                vc2Var.getClass();
                try {
                    vc2Var.b.b(rg6Var);
                    break;
                } catch (Throwable th) {
                    udd.s(vc2Var.a, "addHistoryItem: exception", th);
                    vc2Var.Y.a(new HandledException(th));
                    return;
                }
            default:
                rg6 rg6Var2 = this.c;
                vc2 vc2Var2 = this.b;
                vc2Var2.getClass();
                try {
                    vc2Var2.b.r(rg6Var2);
                    break;
                } catch (Throwable th2) {
                    udd.s(vc2Var2.a, "updateHistoryItemSync: exception", th2);
                    vc2Var2.Y.a(new HandledException(th2));
                }
        }
    }
}
