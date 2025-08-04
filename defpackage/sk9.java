package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sk9 extends e0 implements g37 {
    public static final sk9 a = new sk9(xhd.c);

    @Override // defpackage.g37
    public final vw2 attachChild(yw2 yw2Var) {
        return zk9.a;
    }

    @Override // defpackage.g37, defpackage.n1c
    public final void cancel(CancellationException cancellationException) {
    }

    @Override // defpackage.g37
    public final CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.g37
    public final dyc getChildren() {
        return pw4.a;
    }

    @Override // defpackage.g37
    public final aj4 invokeOnCompletion(u16 u16Var) {
        return zk9.a;
    }

    @Override // defpackage.g37
    public final boolean isActive() {
        return true;
    }

    @Override // defpackage.g37
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.g37
    public final boolean isCompleted() {
        return false;
    }

    @Override // defpackage.g37
    public final Object join(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.g37
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.g37
    public final aj4 invokeOnCompletion(boolean z, boolean z2, u16 u16Var) {
        return zk9.a;
    }
}
