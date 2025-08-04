package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class ht9 extends pj0 {
    public final j26 Y;
    public Object Z;
    public boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht9(bw9 bw9Var) {
        super(bw9Var);
        ns7 ns7Var = z3d.g;
        this.Y = ns7Var;
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.o) {
            return;
        }
        int i = this.X;
        bw9 bw9Var = this.a;
        if (i != 0) {
            bw9Var.c(obj);
            return;
        }
        try {
            Object objMo45apply = this.Y.mo45apply(obj);
            if (this.w0) {
                boolean zEquals = Objects.equals(this.Z, objMo45apply);
                this.Z = objMo45apply;
                if (zEquals) {
                    return;
                }
            } else {
                this.w0 = true;
                this.Z = objMo45apply;
            }
            bw9Var.c(obj);
        } catch (Throwable th) {
            ek8.a0(th);
            this.b.f();
            onError(th);
        }
    }

    @Override // defpackage.xgd
    public final Object poll() {
        while (true) {
            Object objPoll = this.c.poll();
            if (objPoll == null) {
                return null;
            }
            Object objMo45apply = this.Y.mo45apply(objPoll);
            if (!this.w0) {
                this.w0 = true;
                this.Z = objMo45apply;
                return objPoll;
            }
            if (!Objects.equals(this.Z, objMo45apply)) {
                this.Z = objMo45apply;
                return objPoll;
            }
            this.Z = objMo45apply;
        }
    }
}
