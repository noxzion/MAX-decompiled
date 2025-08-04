package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cjc implements Continuation, qu3 {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(cjc.class, Object.class, "result");
    public final Continuation a;
    private volatile Object result;

    public cjc(Continuation continuation) {
        pu3 pu3Var = pu3.b;
        this.a = continuation;
        this.result = pu3Var;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        pu3 pu3Var = pu3.b;
        pu3 pu3Var2 = pu3.a;
        if (obj == pu3Var) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, pu3Var, pu3Var2)) {
                if (atomicReferenceFieldUpdater.get(this) != pu3Var) {
                    obj = this.result;
                }
            }
            return pu3Var2;
        }
        if (obj == pu3.c) {
            return pu3Var2;
        }
        if (obj instanceof kcc) {
            throw ((kcc) obj).a;
        }
        return obj;
    }

    @Override // defpackage.qu3
    public final qu3 getCallerFrame() {
        Continuation continuation = this.a;
        if (continuation instanceof qu3) {
            return (qu3) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final hu3 getContext() {
        return this.a.getContext();
    }

    @Override // defpackage.qu3
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            pu3 pu3Var = pu3.b;
            if (obj2 == pu3Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, pu3Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != pu3Var) {
                        break;
                    }
                }
                return;
            }
            pu3 pu3Var2 = pu3.a;
            if (obj2 != pu3Var2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
            pu3 pu3Var3 = pu3.c;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, pu3Var2, pu3Var3)) {
                if (atomicReferenceFieldUpdater2.get(this) != pu3Var2) {
                    break;
                }
            }
            this.a.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.a;
    }
}
