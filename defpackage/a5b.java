package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.JobCancellationException;

/* loaded from: classes.dex */
public final class a5b extends d0 implements d5b, i02 {
    public final i02 a;

    public a5b(hu3 hu3Var, us0 us0Var) {
        super(hu3Var, true, true);
        this.a = us0Var;
    }

    @Override // defpackage.n1c
    public final vvc b() {
        return this.a.b();
    }

    @Override // defpackage.i47, defpackage.g37, defpackage.n1c
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(cancellationException);
    }

    @Override // defpackage.i47
    public final void cancelInternal(Throwable th) {
        CancellationException cancellationException$default = i47.toCancellationException$default(this, th, null, 1, null);
        this.a.cancel(cancellationException$default);
        cancelCoroutine(cancellationException$default);
    }

    @Override // defpackage.n1c
    public final Object f() {
        return this.a.f();
    }

    @Override // defpackage.n1c
    public final Object h(Continuation continuation) {
        return this.a.h(continuation);
    }

    @Override // defpackage.kxc
    public final boolean i(Throwable th) {
        return this.a.i(th);
    }

    @Override // defpackage.n1c
    public final os0 iterator() {
        return this.a.iterator();
    }

    @Override // defpackage.kxc
    public final void k(ty0 ty0Var) {
        this.a.k(ty0Var);
    }

    @Override // defpackage.kxc
    public final Object n(Object obj) {
        return this.a.n(obj);
    }

    @Override // defpackage.kxc
    public final Object o(Object obj, Continuation continuation) {
        return this.a.o(obj, continuation);
    }

    @Override // defpackage.d0
    public final void onCancelled(Throwable th, boolean z) {
        if (this.a.i(th) || z) {
            return;
        }
        gwf.x(getContext(), th);
    }

    @Override // defpackage.d0
    public final void onCompleted(Object obj) {
        this.a.i(null);
    }

    @Override // defpackage.kxc
    public final boolean p() {
        return this.a.p();
    }

    @Override // defpackage.i47
    public final /* synthetic */ void cancel() {
        cancelInternal(new JobCancellationException(cancellationExceptionMessage(), null, this));
    }

    @Override // defpackage.i47
    public final /* synthetic */ boolean cancel(Throwable th) {
        cancelInternal(new JobCancellationException(cancellationExceptionMessage(), null, this));
        return true;
    }
}
