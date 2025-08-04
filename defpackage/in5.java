package defpackage;

import java.util.Collection;
import java.util.Objects;

/* loaded from: classes.dex */
public final class in5 implements ko5, zjb {
    public int X;
    public final Collection Y;
    public final j26 Z;
    public final b1e a;
    public d1e b;
    public zjb c;
    public boolean o;

    public in5(b1e b1eVar, j26 j26Var, Collection collection) {
        this.a = b1eVar;
        this.Z = j26Var;
        this.Y = collection;
    }

    @Override // defpackage.b1e
    public final void b() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.Y.clear();
        this.a.b();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.o) {
            return;
        }
        int i = this.X;
        b1e b1eVar = this.a;
        if (i != 0) {
            b1eVar.c(null);
            return;
        }
        try {
            Object objMo45apply = this.Z.mo45apply(obj);
            Objects.requireNonNull(objMo45apply, "The keySelector returned a null key");
            if (this.Y.add(objMo45apply)) {
                b1eVar.c(obj);
            } else {
                this.b.i(1L);
            }
        } catch (Throwable th) {
            ek8.a0(th);
            this.b.cancel();
            onError(th);
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.xgd
    public final void clear() {
        this.Y.clear();
        this.c.clear();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.b, d1eVar)) {
            this.b = d1eVar;
            if (d1eVar instanceof zjb) {
                this.c = (zjb) d1eVar;
            }
            this.a.e(this);
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        this.b.i(j);
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.xgd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.b1e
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
        while (true) {
            objPoll = this.c.poll();
            if (objPoll == null) {
                break;
            }
            Object objMo45apply = this.Z.mo45apply(objPoll);
            Objects.requireNonNull(objMo45apply, "The keySelector returned a null key");
            if (this.Y.add(objMo45apply)) {
                break;
            }
            if (this.X == 2) {
                this.b.i(1L);
            }
        }
        return objPoll;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        zjb zjbVar = this.c;
        if (zjbVar == null || (i & 4) != 0) {
            return 0;
        }
        int iQ = zjbVar.q(i);
        if (iQ == 0) {
            return iQ;
        }
        this.X = iQ;
        return iQ;
    }
}
