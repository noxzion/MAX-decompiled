package androidx.loader.app;

import defpackage.fmd;
import defpackage.l2g;
import defpackage.mj7;
import defpackage.nj7;
import defpackage.uaf;

/* loaded from: classes.dex */
class LoaderManagerImpl$LoaderViewModel extends uaf {
    public static final a d = new a();
    public final fmd b = new fmd();
    public boolean c = false;

    @Override // defpackage.uaf
    public final void d() {
        fmd fmdVar = this.b;
        int i = fmdVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            mj7 mj7Var = (mj7) fmdVar.b[i2];
            l2g l2gVar = mj7Var.n;
            l2gVar.a();
            l2gVar.d = true;
            nj7 nj7Var = mj7Var.p;
            if (nj7Var != null) {
                mj7Var.j(nj7Var);
                if (nj7Var.b) {
                    nj7Var.a.getClass();
                }
            }
            mj7 mj7Var2 = l2gVar.b;
            if (mj7Var2 == null) {
                throw new IllegalStateException("No listener register");
            }
            if (mj7Var2 != mj7Var) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            l2gVar.b = null;
            if (nj7Var != null) {
                boolean z = nj7Var.b;
            }
            l2gVar.e = true;
            l2gVar.c = false;
            l2gVar.d = false;
            l2gVar.f = false;
        }
        int i3 = fmdVar.c;
        Object[] objArr = fmdVar.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        fmdVar.c = 0;
    }
}
