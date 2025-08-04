package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class lx7 extends ms9 {
    public final /* synthetic */ int a;
    public final j26 b;
    public final Object c;

    public /* synthetic */ lx7(Object obj, j26 j26Var, int i) {
        this.a = i;
        this.c = obj;
        this.b = j26Var;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        dhd dhdVar;
        switch (this.a) {
            case 0:
                kx7 kx7Var = new kx7(bw9Var, this.b, 0);
                bw9Var.d(kx7Var);
                ((ay7) this.c).a(kx7Var);
                break;
            case 1:
                nv9 nv9Var = (nv9) this.c;
                boolean z = nv9Var instanceof q3e;
                j26 j26Var = this.b;
                if (!z) {
                    nv9Var.a(new zs9(bw9Var, j26Var));
                    break;
                } else {
                    try {
                        Object obj = ((q3e) nv9Var).get();
                        if (obj != null) {
                            Object objMo45apply = j26Var.mo45apply(obj);
                            Objects.requireNonNull(objMo45apply, "The mapper returned a null SingleSource");
                            dhdVar = (dhd) objMo45apply;
                        } else {
                            dhdVar = null;
                        }
                        if (dhdVar != null) {
                            dhdVar.k(new dy7(bw9Var, 1));
                            break;
                        } else {
                            cw4.a(bw9Var);
                            break;
                        }
                    } catch (Throwable th) {
                        ek8.a0(th);
                        cw4.b(th, bw9Var);
                        return;
                    }
                }
            case 2:
                try {
                    Object objMo45apply2 = this.b.mo45apply(this.c);
                    Objects.requireNonNull(objMo45apply2, "The mapper returned a null ObservableSource");
                    nv9 nv9Var2 = (nv9) objMo45apply2;
                    if (!(nv9Var2 instanceof q3e)) {
                        nv9Var2.a(bw9Var);
                        break;
                    } else {
                        try {
                            Object obj2 = ((q3e) nv9Var2).get();
                            if (obj2 != null) {
                                lv9 lv9Var = new lv9(bw9Var, obj2);
                                bw9Var.d(lv9Var);
                                lv9Var.run();
                                break;
                            } else {
                                cw4.a(bw9Var);
                                break;
                            }
                        } catch (Throwable th2) {
                            ek8.a0(th2);
                            cw4.b(th2, bw9Var);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    ek8.a0(th3);
                    cw4.b(th3, bw9Var);
                    return;
                }
            default:
                kx7 kx7Var2 = new kx7(bw9Var, this.b, 1);
                bw9Var.d(kx7Var2);
                ((dhd) this.c).k(kx7Var2);
                break;
        }
    }
}
