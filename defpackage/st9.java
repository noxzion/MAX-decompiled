package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class st9 extends pj0 {
    public final /* synthetic */ int Y;
    public final Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ st9(bw9 bw9Var, Object obj, int i) {
        super(bw9Var);
        this.Y = i;
        this.Z = obj;
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        switch (this.Y) {
            case 0:
                int i = this.X;
                bw9 bw9Var = this.a;
                if (i != 0) {
                    bw9Var.c(null);
                    break;
                } else {
                    try {
                        if (((v1b) this.Z).test(obj)) {
                            bw9Var.c(obj);
                            break;
                        }
                    } catch (Throwable th) {
                        ek8.a0(th);
                        this.b.f();
                        this.onError(th);
                        return;
                    }
                }
                break;
            default:
                if (!this.o) {
                    int i2 = this.X;
                    bw9 bw9Var2 = this.a;
                    if (i2 != 0) {
                        bw9Var2.c(null);
                        break;
                    } else {
                        try {
                            Object objMo45apply = ((j26) this.Z).mo45apply(obj);
                            Objects.requireNonNull(objMo45apply, "The mapper function returned a null value.");
                            bw9Var2.c(objMo45apply);
                            break;
                        } catch (Throwable th2) {
                            ek8.a0(th2);
                            this.b.f();
                            onError(th2);
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.xgd
    public final Object poll() {
        Object objPoll;
        switch (this.Y) {
            case 0:
                break;
            default:
                Object objPoll2 = this.c.poll();
                if (objPoll2 == null) {
                    return null;
                }
                Object objMo45apply = ((j26) this.Z).mo45apply(objPoll2);
                Objects.requireNonNull(objMo45apply, "The mapper function returned a null value.");
                return objMo45apply;
        }
        do {
            objPoll = this.c.poll();
            if (objPoll != null) {
            }
            return objPoll;
        } while (!((v1b) this.Z).test(objPoll));
        return objPoll;
    }
}
