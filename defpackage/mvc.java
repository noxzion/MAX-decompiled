package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mvc implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;
    public final /* synthetic */ qvc c;

    public /* synthetic */ mvc(pj5 pj5Var, qvc qvcVar, int i) {
        this.a = i;
        this.b = pj5Var;
        this.c = qvcVar;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new lvc(rj5Var, this.c, 0), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC2 = this.b.c(new lvc(rj5Var, this.c, 1), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
