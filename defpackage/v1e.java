package defpackage;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class v1e implements e75 {
    public final e75 a;
    public final s1e b;
    public it4 c;

    public v1e(e75 e75Var, s1e s1eVar) {
        this.a = e75Var;
        this.b = s1eVar;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        it4 it4Var = new it4(i75Var, this.b);
        this.c = it4Var;
        this.a.S(it4Var);
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        it4 it4Var = this.c;
        if (it4Var != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = (SparseArray) it4Var.c;
                if (i >= sparseArray.size()) {
                    break;
                }
                u1e u1eVar = ((w1e) sparseArray.valueAt(i)).h;
                if (u1eVar != null) {
                    u1eVar.reset();
                }
                i++;
            }
        }
        this.a.d(j, j2);
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) {
        return this.a.g(g75Var, le4Var);
    }

    @Override // defpackage.e75
    public final e75 m() {
        return this.a;
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        return this.a.n(g75Var);
    }

    @Override // defpackage.e75
    public final void release() {
        this.a.release();
    }
}
