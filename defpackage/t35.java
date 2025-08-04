package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t35 implements k9c {
    public final xw2 a = new xw2(15);
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final k13 e;
    public final int f;
    public final zs g;

    public t35(boolean z, boolean z2, boolean z3, jg8 jg8Var, int i, zs zsVar) {
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = jg8Var;
        this.f = i;
        this.g = zsVar;
    }

    @Override // defpackage.k9c
    public final qi0[] a(Handler handler, h45 h45Var, h45 h45Var2, h45 h45Var3, h45 h45Var4) {
        ArrayList arrayList = new ArrayList();
        boolean z = this.b;
        k13 k13Var = this.e;
        if (!z) {
            arrayList.add(new b35((jg8) k13Var, this.a, this.g));
        }
        if (!this.c) {
            int i = this.f;
            arrayList.add(new d35(this.d, (jg8) k13Var, i, this.a, this.g));
        }
        return (qi0[]) arrayList.toArray(new qi0[arrayList.size()]);
    }
}
