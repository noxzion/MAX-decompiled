package defpackage;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class n39 {
    public final SparseArray a;
    public hte b;

    public n39(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(hte hteVar, int i, int i2) {
        int iA = hteVar.a(i);
        SparseArray sparseArray = this.a;
        n39 n39Var = sparseArray == null ? null : (n39) sparseArray.get(iA);
        if (n39Var == null) {
            n39Var = new n39(1);
            sparseArray.put(hteVar.a(i), n39Var);
        }
        if (i2 > i) {
            n39Var.a(hteVar, i + 1, i2);
        } else {
            n39Var.b = hteVar;
        }
    }
}
