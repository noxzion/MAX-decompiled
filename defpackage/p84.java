package defpackage;

import java.util.concurrent.Executor;
import kotlinx.coroutines.internal.SystemPropsKt;
import kotlinx.coroutines.internal.SystemPropsKt__SystemProps_commonKt;

/* loaded from: classes.dex */
public final class p84 extends r15 implements Executor {
    public static final p84 a = new p84();
    public static final ju3 b;

    static {
        que queVar = que.a;
        int available_processors = SystemPropsKt.getAVAILABLE_PROCESSORS();
        b = ju3.limitedParallelism$default(queVar, SystemPropsKt__SystemProps_commonKt.systemProp$default("kotlinx.coroutines.io.parallelism", 64 < available_processors ? available_processors : 64, 0, 0, 12, (Object) null), null, 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // defpackage.ju3
    /* renamed from: dispatch */
    public final void mo16dispatch(hu3 hu3Var, Runnable runnable) {
        b.mo16dispatch(hu3Var, runnable);
    }

    @Override // defpackage.ju3
    public final void dispatchYield(hu3 hu3Var, Runnable runnable) {
        b.dispatchYield(hu3Var, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo16dispatch(bw4.a, runnable);
    }

    @Override // defpackage.ju3
    public final ju3 limitedParallelism(int i, String str) {
        return que.a.limitedParallelism(i, str);
    }

    @Override // defpackage.r15
    public final Executor n() {
        return this;
    }

    @Override // defpackage.ju3
    public final String toString() {
        return "Dispatchers.IO";
    }
}
