package defpackage;

import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class qn5 extends rj0 implements ko5 {
    public int A0;
    public int B0;
    public d1e Y;
    public xgd Z;
    public final b1e a;
    public final j26 b;
    public final int c;
    public final int o;
    public volatile boolean w0;
    public volatile boolean x0;
    public Iterator z0;
    public final AtomicReference y0 = new AtomicReference();
    public final AtomicLong X = new AtomicLong();

    public qn5(b1e b1eVar, j26 j26Var, int i) {
        this.a = b1eVar;
        this.b = j26Var;
        this.c = i;
        this.o = i - (i >> 2);
    }

    @Override // defpackage.b1e
    public final void b() {
        if (this.w0) {
            return;
        }
        this.w0 = true;
        h();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.w0) {
            return;
        }
        if (this.B0 != 0 || this.Z.offer(obj)) {
            h();
        } else {
            onError(new QueueOverflowException());
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        this.Y.cancel();
        if (getAndIncrement() == 0) {
            this.Z.clear();
        }
    }

    @Override // defpackage.xgd
    public final void clear() {
        this.z0 = null;
        this.Z.clear();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.Y, d1eVar)) {
            this.Y = d1eVar;
            if (d1eVar instanceof zjb) {
                zjb zjbVar = (zjb) d1eVar;
                int iQ = zjbVar.q(3);
                if (iQ == 1) {
                    this.B0 = iQ;
                    this.Z = zjbVar;
                    this.w0 = true;
                    this.a.e(this);
                    return;
                }
                if (iQ == 2) {
                    this.B0 = iQ;
                    this.Z = zjbVar;
                    this.a.e(this);
                    d1eVar.i(this.c);
                    return;
                }
            }
            this.Z = new jnd(this.c);
            this.a.e(this);
            d1eVar.i(this.c);
        }
    }

    public final boolean f(boolean z, boolean z2, b1e b1eVar, xgd xgdVar) {
        if (this.x0) {
            this.z0 = null;
            xgdVar.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        if (((Throwable) this.y0.get()) == null) {
            if (!z2) {
                return false;
            }
            b1eVar.b();
            return true;
        }
        Throwable thD = i15.d(this.y0);
        this.z0 = null;
        xgdVar.clear();
        b1eVar.onError(thD);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0146 A[PHI: r6
  0x0146: PHI (r6v4 java.util.Iterator) = (r6v3 java.util.Iterator), (r6v6 java.util.Iterator) binds: [B:36:0x0091, B:77:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn5.h():void");
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            z3d.b(this.X, j);
            h();
        }
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return this.z0 == null && this.Z.isEmpty();
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        if (this.w0 || !i15.a(this.y0, th)) {
            xs7.F(th);
        } else {
            this.w0 = true;
            h();
        }
    }

    @Override // defpackage.xgd
    public final Object poll() {
        Iterator it = this.z0;
        while (true) {
            if (it == null) {
                Object objPoll = this.Z.poll();
                if (objPoll != null) {
                    it = ((Iterable) this.b.mo45apply(objPoll)).iterator();
                    if (it.hasNext()) {
                        this.z0 = it;
                        break;
                    }
                    it = null;
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        Object next = it.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.z0 = null;
        }
        return next;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        return this.B0 == 1 ? 1 : 0;
    }
}
