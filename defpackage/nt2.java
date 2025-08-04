package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nt2 implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;
    public final /* synthetic */ fu2 c;

    public /* synthetic */ nt2(pj5 pj5Var, fu2 fu2Var, int i) {
        this.a = i;
        this.b = pj5Var;
        this.c = fu2Var;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new mt2(rj5Var, this.c, 0), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            case 1:
                Object objC2 = this.b.c(new mt2(rj5Var, this.c, 1), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
            case 2:
                Object objC3 = this.b.c(new mt2(rj5Var, this.c, 2), continuation);
                if (objC3 != pu3.a) {
                    break;
                }
                break;
            case 3:
                Object objC4 = this.b.c(new mt2(rj5Var, this.c, 3), continuation);
                if (objC4 != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC5 = this.b.c(new mt2(rj5Var, this.c, 4), continuation);
                if (objC5 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
