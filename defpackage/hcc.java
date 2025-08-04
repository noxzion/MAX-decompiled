package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class hcc extends bh0 {
    public hcc(Continuation continuation) {
        super(continuation);
        if (continuation != null && continuation.getContext() != bw4.a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final hu3 getContext() {
        return bw4.a;
    }
}
