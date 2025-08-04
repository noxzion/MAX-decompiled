package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class mv9 extends dhd {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ mv9(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        switch (this.a) {
            case 0:
                ((nv9) this.b).a(new qs9(zhdVar));
                break;
            case 1:
                ihd ihdVar = new ihd(zhdVar);
                zhdVar.d(ihdVar);
                try {
                    ((bid) this.b).j(ihdVar);
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    ihdVar.onError(th);
                    return;
                }
            case 2:
                xi4 a7Var = new a7(1, z3d.h);
                zhdVar.d(a7Var);
                if (!a7Var.h()) {
                    try {
                        Object objCall = ((Callable) this.b).call();
                        Objects.requireNonNull(objCall, "The callable returned a null value");
                        if (!a7Var.h()) {
                            zhdVar.a(objCall);
                            break;
                        }
                    } catch (Throwable th2) {
                        ek8.a0(th2);
                        if (a7Var.h()) {
                            xs7.F(th2);
                            return;
                        } else {
                            zhdVar.onError(th2);
                            return;
                        }
                    }
                }
                break;
            default:
                zhdVar.d(cw4.a);
                zhdVar.a(this.b);
                break;
        }
    }
}
