package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d6e implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;
    public final /* synthetic */ h6e c;

    public /* synthetic */ d6e(pj5 pj5Var, h6e h6eVar, int i) {
        this.a = i;
        this.b = pj5Var;
        this.c = h6eVar;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new c6e(rj5Var, this.c, 0), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            case 1:
                Object objC2 = this.b.c(new c6e(rj5Var, this.c, 1), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC3 = this.b.c(new c6e(rj5Var, this.c, 2), continuation);
                if (objC3 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
