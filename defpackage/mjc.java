package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class mjc implements t97, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(mjc.class, Object.class, "b");
    public volatile s16 a;
    public volatile Object b;

    @Override // defpackage.t97
    public final boolean a() {
        return this.b != s59.X;
    }

    @Override // defpackage.t97
    public final Object getValue() {
        Object obj = this.b;
        s59 s59Var = s59.X;
        if (obj != s59Var) {
            return obj;
        }
        s16 s16Var = this.a;
        if (s16Var != null) {
            Object objInvoke = s16Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, s59Var, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != s59Var) {
                }
            }
            this.a = null;
            return objInvoke;
        }
        return this.b;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
