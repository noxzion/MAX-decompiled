package defpackage;

/* loaded from: classes2.dex */
public final class dbc implements t97 {
    public final s16 a;
    public volatile Object b = dr9.o;
    public final Object c = this;

    public dbc(s16 s16Var) {
        this.a = s16Var;
    }

    @Override // defpackage.t97
    public final boolean a() {
        return this.b != dr9.o;
    }

    public final void b() {
        synchronized (this.c) {
            this.b = dr9.o;
        }
    }

    @Override // defpackage.t97
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.b;
        dr9 dr9Var = dr9.o;
        if (obj != dr9Var) {
            return obj;
        }
        synchronized (this.c) {
            objInvoke = this.b;
            if (objInvoke == dr9Var) {
                objInvoke = this.a.invoke();
                this.b = objInvoke;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
