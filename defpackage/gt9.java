package defpackage;

import java.util.Collection;
import java.util.Objects;

/* loaded from: classes.dex */
public final class gt9 extends pj0 {
    public final Collection Y;
    public final j26 Z;

    public gt9(bw9 bw9Var, j26 j26Var, Collection collection) {
        super(bw9Var);
        this.Z = j26Var;
        this.Y = collection;
    }

    @Override // defpackage.pj0, defpackage.bw9
    public final void b() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.Y.clear();
        this.a.b();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.o) {
            return;
        }
        int i = this.X;
        bw9 bw9Var = this.a;
        if (i != 0) {
            bw9Var.c(null);
            return;
        }
        try {
            Object objMo45apply = this.Z.mo45apply(obj);
            Objects.requireNonNull(objMo45apply, "The keySelector returned a null key");
            if (this.Y.add(objMo45apply)) {
                bw9Var.c(obj);
            }
        } catch (Throwable th) {
            ek8.a0(th);
            this.b.f();
            this.onError(th);
        }
    }

    @Override // defpackage.pj0, defpackage.xgd
    public final void clear() {
        this.Y.clear();
        super.clear();
    }

    @Override // defpackage.pj0, defpackage.bw9
    public final void onError(Throwable th) {
        if (this.o) {
            xs7.F(th);
            return;
        }
        this.o = true;
        this.Y.clear();
        this.a.onError(th);
    }

    @Override // defpackage.xgd
    public final Object poll() {
        Object objPoll;
        Object objMo45apply;
        do {
            objPoll = this.c.poll();
            if (objPoll == null) {
                break;
            }
            objMo45apply = this.Z.mo45apply(objPoll);
            Objects.requireNonNull(objMo45apply, "The keySelector returned a null key");
        } while (!this.Y.add(objMo45apply));
        return objPoll;
    }
}
