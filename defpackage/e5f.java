package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e5f implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;

    public /* synthetic */ e5f(pj5 pj5Var, int i) {
        this.a = i;
        this.b = pj5Var;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new j4d(rj5Var, 5), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC2 = this.b.c(new j4d(rj5Var, 6), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
