package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface g37 extends fu3 {
    public static final /* synthetic */ int N = 0;

    vw2 attachChild(yw2 yw2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    dyc getChildren();

    aj4 invokeOnCompletion(u16 u16Var);

    aj4 invokeOnCompletion(boolean z, boolean z2, u16 u16Var);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    Object join(Continuation continuation);

    boolean start();
}
