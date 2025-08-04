package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gj4 implements pj5 {
    public final pj5 a;
    public final u16 b;
    public final i26 c;

    public gj4(pj5 pj5Var, i26 i26Var) {
        t13 t13Var = lp.c;
        this.a = pj5Var;
        this.b = t13Var;
        this.c = i26Var;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        l7c l7cVar = new l7c();
        l7cVar.a = wr9.a;
        Object objC = this.a.c(new a40((Object) this, (Object) l7cVar, rj5Var, 5), continuation);
        return objC == pu3.a ? objC : jue.a;
    }
}
