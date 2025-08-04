package defpackage;

import android.animation.TypeEvaluator;

/* loaded from: classes2.dex */
public final class mhb implements TypeEvaluator {
    public ela[] a = null;

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        ela[] elaVarArr = (ela[]) obj;
        ela[] elaVarArr2 = (ela[]) obj2;
        if (!h2g.b(elaVarArr, elaVarArr2)) {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
        if (!h2g.b(this.a, elaVarArr)) {
            this.a = elaVarArr != null ? h2g.g(elaVarArr) : null;
        }
        ela[] elaVarArr3 = this.a;
        if (elaVarArr3 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (elaVarArr == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int length = elaVarArr.length;
        for (int i = 0; i < length; i++) {
            if (elaVarArr2 != null) {
                elaVarArr3[i].b(elaVarArr[i], elaVarArr2[i], f);
            }
        }
        return elaVarArr3;
    }
}
