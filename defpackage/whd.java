package defpackage;

/* loaded from: classes2.dex */
public abstract class whd implements wy6 {
    public volatile Object a = gt0.g;

    @Override // defpackage.wy6
    public final Object a(w4 w4Var) {
        Object objB;
        Object obj = this.a;
        Object obj2 = gt0.g;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            objB = this.a;
            if (objB == obj2) {
                objB = b(w4Var);
                this.a = objB;
            }
        }
        return objB;
    }

    public abstract Object b(w4 w4Var);
}
