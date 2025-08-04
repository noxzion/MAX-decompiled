package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m49 implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;
    public final /* synthetic */ q49 c;

    public /* synthetic */ m49(pj5 pj5Var, q49 q49Var, int i) {
        this.a = i;
        this.b = pj5Var;
        this.c = q49Var;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new l49(rj5Var, this.c, 0), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC2 = this.b.c(new l49(rj5Var, this.c, 1), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
