package defpackage;

import android.content.Context;
import android.util.SparseArray;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ny6 {
    public final Context a;
    public final z23 b;
    public final h96 c;
    public final ew0 d;
    public final l96 e;
    public final Executor f;
    public final SparseArray g;
    public final int h;
    public final boolean i;
    public o96 j;
    public v2 k;

    public ny6(Context context, z23 z23Var, h96 h96Var, ew0 ew0Var, Executor executor, kc4 kc4Var, int i, boolean z, boolean z2, boolean z3) {
        this.a = context;
        this.b = z23Var;
        this.c = h96Var;
        this.d = ew0Var;
        this.f = executor;
        this.e = kc4Var;
        SparseArray sparseArray = new SparseArray();
        this.g = sparseArray;
        this.h = i;
        this.i = z2;
        sparseArray.put(1, new my6(new y65(h96Var, ew0Var, z, z2)));
        sparseArray.put(2, new my6(new jn0(h96Var, ew0Var, z3)));
        sparseArray.put(3, new my6(new xee(h96Var, ew0Var)));
    }

    public final void a() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.g;
            if (i >= sparseArray.size()) {
                return;
            }
            my6 my6Var = (my6) sparseArray.get(sparseArray.keyAt(i));
            my6Var.a.release();
            u65 u65Var = my6Var.b;
            if (u65Var != null) {
                ((na4) u65Var).release();
            }
            i++;
        }
    }
}
