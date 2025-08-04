package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ConcurrentKt;

/* loaded from: classes.dex */
public final class s15 extends r15 implements hd4 {
    public final Executor a;

    public s15(Executor executor) {
        this.a = executor;
        ConcurrentKt.removeFutureOnCancel(executor);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.a;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.hd4
    public final Object delay(long j, Continuation continuation) {
        return iu7.q(this, j, continuation);
    }

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        try {
            this.a.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            g37 g37Var = (g37) hu3Var.get(xhd.c);
            if (g37Var != null) {
                g37Var.cancel(cancellationException);
            }
            oi4.c.mo16dispatch(hu3Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof s15) && ((s15) obj).a == this.a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    @Override // defpackage.hd4
    public final aj4 invokeOnTimeout(long j, Runnable runnable, hu3 hu3Var) {
        Executor executor = this.a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                g37 g37Var = (g37) hu3Var.get(xhd.c);
                if (g37Var != null) {
                    g37Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new zi4(scheduledFutureSchedule) : o74.w0.invokeOnTimeout(j, runnable, hu3Var);
    }

    @Override // defpackage.r15
    public final Executor n() {
        return this.a;
    }

    @Override // defpackage.hd4
    /* renamed from: scheduleResumeAfterDelay */
    public final void mo17scheduleResumeAfterDelay(long j, yv1 yv1Var) {
        Executor executor = this.a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            q36 q36Var = new q36(this, 16, yv1Var);
            hu3 context = yv1Var.getContext();
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(q36Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                g37 g37Var = (g37) context.get(xhd.c);
                if (g37Var != null) {
                    g37Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            bm3.s(yv1Var, new ov1(0, scheduledFutureSchedule));
        } else {
            o74.w0.mo17scheduleResumeAfterDelay(j, yv1Var);
        }
    }

    @Override // defpackage.ju3
    /* renamed from: toString */
    public final String getName() {
        return this.a.toString();
    }
}
