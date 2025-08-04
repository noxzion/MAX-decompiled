package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class lc7 implements dc7 {
    public final /* synthetic */ fm a;
    public final /* synthetic */ mc7 b;
    public final /* synthetic */ pc7 c;

    public lc7(fm fmVar, mc7 mc7Var, pc7 pc7Var) {
        this.a = fmVar;
        this.b = mc7Var;
        this.c = pc7Var;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        mc7 mc7Var;
        if (nb7Var.a().compareTo(ob7.a) <= 0) {
            udd.H("LifecycleOnOffsetChangedListener", "handle ON_DESTROY state", null);
            ArrayList arrayList = this.a.z0;
            if (arrayList != null && (mc7Var = this.b) != null) {
                arrayList.remove(mc7Var);
            }
            this.c.f(this);
        }
    }
}
