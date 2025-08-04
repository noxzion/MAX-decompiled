package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface hd4 {
    Object delay(long j, Continuation continuation);

    aj4 invokeOnTimeout(long j, Runnable runnable, hu3 hu3Var);

    /* renamed from: scheduleResumeAfterDelay */
    void mo17scheduleResumeAfterDelay(long j, yv1 yv1Var);
}
