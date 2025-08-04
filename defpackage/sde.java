package defpackage;

/* loaded from: classes.dex */
public abstract class sde implements Runnable {
    public long submissionTime;
    public xde taskContext;

    public sde(long j, xde xdeVar) {
        this.submissionTime = j;
        this.taskContext = xdeVar;
    }

    public final int getMode$kotlinx_coroutines_core() {
        return ((ii5) this.taskContext).b;
    }
}
