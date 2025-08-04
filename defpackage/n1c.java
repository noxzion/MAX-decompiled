package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface n1c {
    vvc b();

    void cancel(CancellationException cancellationException);

    Object f();

    Object h(Continuation continuation);

    os0 iterator();
}
