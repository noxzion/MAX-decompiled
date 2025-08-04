package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;

/* loaded from: classes.dex */
public final class aa7 extends qod {
    public final Continuation a;

    public aa7(hu3 hu3Var, i26 i26Var) {
        super(hu3Var, true, false);
        this.a = urd.p(i26Var, this, this);
    }

    @Override // defpackage.i47
    public final void onStart() {
        try {
            DispatchedContinuationKt.resumeCancellableWith$default(urd.y(this.a), jue.a, null, 2, null);
        } catch (Throwable th) {
            resumeWith(new kcc(th));
            throw th;
        }
    }
}
