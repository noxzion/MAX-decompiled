package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class r7e implements t97, Serializable {
    public s16 a;
    public volatile Object b = s59.X;
    public final Object c = this;

    public r7e(s16 s16Var) {
        this.a = s16Var;
    }

    @Override // defpackage.t97
    public final boolean a() {
        return this.b != s59.X;
    }

    @Override // defpackage.t97
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.b;
        s59 s59Var = s59.X;
        if (obj != s59Var) {
            return obj;
        }
        synchronized (this.c) {
            objInvoke = this.b;
            if (objInvoke == s59Var) {
                objInvoke = this.a.invoke();
                this.b = objInvoke;
                this.a = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
