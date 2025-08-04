package defpackage;

import kotlin.coroutines.Continuation;
import one.me.login.inputname.InputNameScreen;

/* loaded from: classes2.dex */
public final class nx6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InputNameScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx6(Continuation continuation, InputNameScreen inputNameScreen) {
        super(2, continuation);
        this.Y = inputNameScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        nx6 nx6Var = (nx6) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        nx6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nx6 nx6Var = new nx6(continuation, this.Y);
        nx6Var.X = obj;
        return nx6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        InputNameScreen inputNameScreen = this.Y;
        if (zBooleanValue) {
            k77[] k77VarArr = InputNameScreen.F0;
            boolean zB = ((qna) inputNameScreen.Y.getValue()).b(qna.f);
            t97 t97Var = inputNameScreen.Y;
            t97 t97Var2 = inputNameScreen.Z;
            if (!zB) {
                ((lqc) ((f03) t97Var2.getValue())).i("app.writeConctatsRequested", true);
                ((qna) t97Var.getValue()).e(new jrf(inputNameScreen, 1));
            } else if (!((qna) t97Var.getValue()).b(qna.g)) {
                lqc lqcVar = (lqc) ((f03) t97Var2.getValue());
                lqcVar.getClass();
                if (!((i03) lqcVar).g.getBoolean("app.writeConctatsRequested", false)) {
                    ((lqc) ((f03) t97Var2.getValue())).i("app.writeConctatsRequested", true);
                    ((qna) t97Var.getValue()).e(new jrf(inputNameScreen, 1));
                }
            }
        } else {
            int i = e87.a;
            if (!e87.b(e87.c)) {
                k77[] k77VarArr2 = InputNameScreen.F0;
                bm3.H(inputNameScreen.m0().a);
            }
        }
        return jue.a;
    }
}
