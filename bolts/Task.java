package bolts;

import defpackage.dr3;
import defpackage.gw1;
import defpackage.hde;
import defpackage.ide;
import defpackage.jde;
import defpackage.kde;
import defpackage.lde;
import defpackage.md;
import defpackage.mde;
import defpackage.nde;
import defpackage.ode;
import defpackage.pde;
import defpackage.q36;
import defpackage.qde;
import defpackage.sue;
import defpackage.th4;
import defpackage.to0;
import defpackage.u5g;
import defpackage.wde;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class Task<TResult> {
    public static final ExecutorService BACKGROUND_EXECUTOR;
    private static final Executor IMMEDIATE_EXECUTOR;
    private static Task<?> TASK_CANCELLED;
    private static Task<Boolean> TASK_FALSE;
    private static Task<?> TASK_NULL;
    private static Task<Boolean> TASK_TRUE;
    public static final Executor UI_THREAD_EXECUTOR;
    private static volatile qde unobservedExceptionHandler;
    private boolean cancelled;
    private boolean complete;
    private Exception error;
    private boolean errorHasBeenObserved;
    private TResult result;
    private sue unobservedErrorNotifier;
    private final Object lock = new Object();
    private List<dr3> continuations = new ArrayList();

    static {
        to0 to0Var = to0.d;
        BACKGROUND_EXECUTOR = to0Var.a;
        IMMEDIATE_EXECUTOR = to0Var.c;
        UI_THREAD_EXECUTOR = md.b.a;
        TASK_NULL = new Task<>((Object) null);
        TASK_TRUE = new Task<>(Boolean.TRUE);
        TASK_FALSE = new Task<>(Boolean.FALSE);
        TASK_CANCELLED = new Task<>(true);
    }

    public Task() {
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable, Executor executor) {
        return call(callable, executor, null);
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable) {
        return call(callable, BACKGROUND_EXECUTOR, null);
    }

    public static <TResult> Task<TResult> cancelled() {
        return (Task<TResult>) TASK_CANCELLED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void completeAfterTask(wde wdeVar, dr3 dr3Var, Task<TResult> task, Executor executor, gw1 gw1Var) {
        try {
            executor.execute(new jde(wdeVar, dr3Var, task, 1));
        } catch (Exception e) {
            wdeVar.b(new ExecutorException(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void completeImmediately(wde wdeVar, dr3 dr3Var, Task<TResult> task, Executor executor, gw1 gw1Var) {
        try {
            executor.execute(new jde(wdeVar, dr3Var, task, 0));
        } catch (Exception e) {
            wdeVar.b(new ExecutorException(e));
        }
    }

    public static <TResult> pde create() {
        new Task();
        return new pde();
    }

    public static Task<Void> delay(long j) {
        return delay(j, to0.d.b, null);
    }

    public static <TResult> Task<TResult> forError(Exception exc) {
        Task<TResult> task = new Task<>();
        if (task.trySetError(exc)) {
            return task;
        }
        throw new IllegalStateException("Cannot set the error on a completed task.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <TResult> Task<TResult> forResult(TResult tresult) {
        if (tresult == 0) {
            return (Task<TResult>) TASK_NULL;
        }
        if (tresult instanceof Boolean) {
            return ((Boolean) tresult).booleanValue() ? (Task<TResult>) TASK_TRUE : (Task<TResult>) TASK_FALSE;
        }
        Task<TResult> task = new Task<>();
        if (task.trySetResult(tresult)) {
            return task;
        }
        throw new IllegalStateException("Cannot set the result of a completed task.");
    }

    public static qde getUnobservedExceptionHandler() {
        return null;
    }

    private void runContinuations() {
        synchronized (this.lock) {
            Iterator<dr3> it = this.continuations.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.continuations = null;
        }
    }

    public static void setUnobservedExceptionHandler(qde qdeVar) {
    }

    public static Task<Void> whenAll(Collection<? extends Task<?>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        wde wdeVar = new wde();
        ArrayList arrayList = new ArrayList();
        Object obj = new Object();
        AtomicInteger atomicInteger = new AtomicInteger(collection.size());
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new ode(obj, arrayList, atomicBoolean, atomicInteger, wdeVar));
        }
        return wdeVar.a;
    }

    public static <TResult> Task<List<TResult>> whenAllResult(Collection<? extends Task<TResult>> collection) {
        return (Task<List<TResult>>) whenAll(collection).onSuccess(new kde(1, collection));
    }

    public static Task<Task<?>> whenAny(Collection<? extends Task<?>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        wde wdeVar = new wde();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new nde(atomicBoolean, wdeVar, 1));
        }
        return wdeVar.a;
    }

    public static <TResult> Task<Task<TResult>> whenAnyResult(Collection<? extends Task<TResult>> collection) {
        if (collection.size() == 0) {
            return forResult(null);
        }
        wde wdeVar = new wde();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Iterator<? extends Task<TResult>> it = collection.iterator();
        while (it.hasNext()) {
            it.next().continueWith(new nde(atomicBoolean, wdeVar, 0));
        }
        return wdeVar.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <TOut> Task<TOut> cast() {
        return this;
    }

    public Task<Void> continueWhile(Callable<Boolean> callable, dr3 dr3Var) {
        return continueWhile(callable, dr3Var, IMMEDIATE_EXECUTOR, null);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(dr3 dr3Var, Executor executor) {
        return continueWith(dr3Var, executor, null);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(dr3 dr3Var, Executor executor) {
        return continueWithTask(dr3Var, executor, null);
    }

    public Exception getError() {
        Exception exc;
        synchronized (this.lock) {
            try {
                exc = this.error;
                if (exc != null) {
                    this.errorHasBeenObserved = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public TResult getResult() {
        TResult tresult;
        synchronized (this.lock) {
            tresult = this.result;
        }
        return tresult;
    }

    public boolean isCancelled() {
        boolean z;
        synchronized (this.lock) {
            z = this.cancelled;
        }
        return z;
    }

    public boolean isCompleted() {
        boolean z;
        synchronized (this.lock) {
            z = this.complete;
        }
        return z;
    }

    public boolean isFaulted() {
        boolean z;
        synchronized (this.lock) {
            z = getError() != null;
        }
        return z;
    }

    public Task<Void> makeVoid() {
        return continueWithTask(new mde());
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccess(dr3 dr3Var, Executor executor) {
        return onSuccess(dr3Var, executor, null);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(dr3 dr3Var, Executor executor) {
        return onSuccessTask(dr3Var, executor, null);
    }

    public boolean trySetCancelled() {
        synchronized (this.lock) {
            try {
                if (this.complete) {
                    return false;
                }
                this.complete = true;
                this.cancelled = true;
                this.lock.notifyAll();
                runContinuations();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean trySetError(Exception exc) {
        synchronized (this.lock) {
            try {
                if (this.complete) {
                    return false;
                }
                this.complete = true;
                this.error = exc;
                this.errorHasBeenObserved = false;
                this.lock.notifyAll();
                runContinuations();
                if (!this.errorHasBeenObserved) {
                    getUnobservedExceptionHandler();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean trySetResult(TResult tresult) {
        synchronized (this.lock) {
            try {
                if (this.complete) {
                    return false;
                }
                this.complete = true;
                this.result = tresult;
                this.lock.notifyAll();
                runContinuations();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void waitForCompletion() throws InterruptedException {
        synchronized (this.lock) {
            try {
                if (!isCompleted()) {
                    this.lock.wait();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable, Executor executor, gw1 gw1Var) {
        wde wdeVar = new wde();
        try {
            executor.execute(new q36(wdeVar, 23, callable));
        } catch (Exception e) {
            wdeVar.b(new ExecutorException(e));
        }
        return wdeVar.a;
    }

    public static <TResult> Task<TResult> callInBackground(Callable<TResult> callable, gw1 gw1Var) {
        return call(callable, BACKGROUND_EXECUTOR, gw1Var);
    }

    public Task<Void> continueWhile(Callable<Boolean> callable, dr3 dr3Var, gw1 gw1Var) {
        return continueWhile(callable, dr3Var, IMMEDIATE_EXECUTOR, gw1Var);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(dr3 dr3Var, Executor executor, gw1 gw1Var) {
        boolean zIsCompleted;
        wde wdeVar = new wde();
        synchronized (this.lock) {
            try {
                zIsCompleted = isCompleted();
                if (!zIsCompleted) {
                    this.continuations.add(new hde(wdeVar, dr3Var, executor, 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zIsCompleted) {
            completeImmediately(wdeVar, dr3Var, this, executor, gw1Var);
        }
        return wdeVar.a;
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(dr3 dr3Var, Executor executor, gw1 gw1Var) {
        boolean zIsCompleted;
        wde wdeVar = new wde();
        synchronized (this.lock) {
            try {
                zIsCompleted = isCompleted();
                if (!zIsCompleted) {
                    this.continuations.add(new hde(wdeVar, dr3Var, executor, 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zIsCompleted) {
            completeAfterTask(wdeVar, dr3Var, this, executor, gw1Var);
        }
        return wdeVar.a;
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccess(dr3 dr3Var, Executor executor, gw1 gw1Var) {
        return continueWithTask(new ide(dr3Var, 0), executor);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(dr3 dr3Var, Executor executor, gw1 gw1Var) {
        return continueWithTask(new ide(dr3Var, 1), executor);
    }

    public static Task<Void> delay(long j, gw1 gw1Var) {
        return delay(j, to0.d.b, gw1Var);
    }

    public Task<Void> continueWhile(Callable<Boolean> callable, dr3 dr3Var, Executor executor) {
        return continueWhile(callable, dr3Var, executor, null);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccess(dr3 dr3Var) {
        return onSuccess(dr3Var, IMMEDIATE_EXECUTOR, null);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(dr3 dr3Var) {
        return onSuccessTask(dr3Var, IMMEDIATE_EXECUTOR);
    }

    private Task(TResult tresult) {
        trySetResult(tresult);
    }

    public Task<Void> continueWhile(Callable<Boolean> callable, dr3 dr3Var, Executor executor, gw1 gw1Var) {
        u5g u5gVar = new u5g(7, false);
        u5gVar.b = new th4(callable, dr3Var, executor, u5gVar);
        return makeVoid().continueWithTask((dr3) u5gVar.b, executor);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccess(dr3 dr3Var, gw1 gw1Var) {
        return onSuccess(dr3Var, IMMEDIATE_EXECUTOR, gw1Var);
    }

    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(dr3 dr3Var, gw1 gw1Var) {
        return onSuccessTask(dr3Var, IMMEDIATE_EXECUTOR, gw1Var);
    }

    public static Task<Void> delay(long j, ScheduledExecutorService scheduledExecutorService, gw1 gw1Var) {
        if (j <= 0) {
            return forResult(null);
        }
        wde wdeVar = new wde();
        scheduledExecutorService.schedule(new lde(0, wdeVar), j, TimeUnit.MILLISECONDS);
        return wdeVar.a;
    }

    public boolean waitForCompletion(long j, TimeUnit timeUnit) throws InterruptedException {
        boolean zIsCompleted;
        synchronized (this.lock) {
            try {
                if (!isCompleted()) {
                    this.lock.wait(timeUnit.toMillis(j));
                }
                zIsCompleted = isCompleted();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zIsCompleted;
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable) {
        return call(callable, IMMEDIATE_EXECUTOR, null);
    }

    public static <TResult> Task<TResult> call(Callable<TResult> callable, gw1 gw1Var) {
        return call(callable, IMMEDIATE_EXECUTOR, gw1Var);
    }

    private Task(boolean z) {
        if (z) {
            trySetCancelled();
        } else {
            trySetResult(null);
        }
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(dr3 dr3Var) {
        return continueWith(dr3Var, IMMEDIATE_EXECUTOR, null);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(dr3 dr3Var) {
        return continueWithTask(dr3Var, IMMEDIATE_EXECUTOR, null);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWith(dr3 dr3Var, gw1 gw1Var) {
        return continueWith(dr3Var, IMMEDIATE_EXECUTOR, gw1Var);
    }

    public <TContinuationResult> Task<TContinuationResult> continueWithTask(dr3 dr3Var, gw1 gw1Var) {
        return continueWithTask(dr3Var, IMMEDIATE_EXECUTOR, gw1Var);
    }
}
