package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w56 implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;
    public final /* synthetic */ m66 c;

    public /* synthetic */ w56(pj5 pj5Var, m66 m66Var, int i) {
        this.a = i;
        this.b = pj5Var;
        this.c = m66Var;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new v56(rj5Var, this.c, 0), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            case 1:
                Object objC2 = this.b.c(new v56(rj5Var, this.c, 1), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC3 = this.b.c(new v56(rj5Var, this.c, 2), continuation);
                if (objC3 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
