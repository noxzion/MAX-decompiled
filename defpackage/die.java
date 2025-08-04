package defpackage;

import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadLocalKt;

/* loaded from: classes.dex */
public abstract class die {
    public static final ThreadLocal a = ThreadLocalKt.commonThreadLocal(new Symbol("ThreadLocalEventLoop"));

    public static t05 a() {
        ThreadLocal threadLocal = a;
        t05 t05Var = (t05) threadLocal.get();
        if (t05Var != null) {
            return t05Var;
        }
        go0 go0Var = new go0(Thread.currentThread());
        threadLocal.set(go0Var);
        return go0Var;
    }
}
