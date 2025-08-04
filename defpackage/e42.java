package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e42 implements pj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pj5 b;
    public final /* synthetic */ o42 c;

    public /* synthetic */ e42(pj5 pj5Var, o42 o42Var, int i) {
        this.a = i;
        this.b = pj5Var;
        this.c = o42Var;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objC = this.b.c(new d42(rj5Var, this.c, 0), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC2 = this.b.c(new d42(rj5Var, this.c, 1), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
