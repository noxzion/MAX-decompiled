package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cu2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fu2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu2(fu2 fu2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = fu2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cu2 cu2Var = (cu2) n((zb9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cu2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cu2 cu2Var = new cu2(this.Y, continuation);
        cu2Var.X = obj;
        return cu2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        zb9 zb9Var = (zb9) this.X;
        r59 r59Var = (r59) this.Y.F0.getValue();
        r59Var.getClass();
        if (!zb9Var.i()) {
            List listB = r59Var.b(zb9Var);
            if (!listB.isEmpty()) {
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, "MissedContactsController", wn6.i("requestForChatListScreen: ids=[", o23.c0(listB, null, null, null, null, 63), "]"), null);
                }
                r59Var.h().d(listB);
            }
        }
        return jue.a;
    }
}
