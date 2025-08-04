package defpackage;

import java.lang.ref.SoftReference;

/* loaded from: classes2.dex */
public abstract class wcc implements wy6 {
    public SoftReference a;

    @Override // defpackage.wy6
    public final Object a(w4 w4Var) {
        SoftReference softReference = this.a;
        Object objB = softReference != null ? softReference.get() : null;
        if (objB == null) {
            objB = b(w4Var);
            this.a = objB != null ? new SoftReference(objB) : null;
        }
        return objB;
    }

    public abstract Object b(w4 w4Var);
}
