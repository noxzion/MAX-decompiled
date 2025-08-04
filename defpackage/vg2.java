package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vg2 implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;
    public final /* synthetic */ ah2 c;

    public /* synthetic */ vg2(t0c t0cVar, ah2 ah2Var, int i) {
        this.a = i;
        this.b = t0cVar;
        this.c = ah2Var;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new ug2(rj5Var, this.c, 0), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC2 = this.b.c(new ug2(rj5Var, this.c, 1), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
