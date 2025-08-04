package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class fo7 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ go7 Z;
    public final /* synthetic */ jo7 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo7(go7 go7Var, jo7 jo7Var, Continuation continuation) {
        super(2, continuation);
        this.Z = go7Var;
        this.w0 = jo7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fo7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fo7 fo7Var = new fo7(this.Z, this.w0, continuation);
        fo7Var.Y = obj;
        return fo7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        String name;
        fn6 fn6Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
            if (i == 0) {
                wx3.H(obj);
                ou3 ou3Var2 = (ou3) this.Y;
                try {
                    pl plVar = this.Z.c;
                    if (plVar == null) {
                        plVar = null;
                    }
                    bp7 bp7Var = (bp7) plVar.j.getValue();
                    go7 go7Var = this.Z;
                    long j = go7Var.a;
                    jo7 jo7Var = this.w0;
                    long j2 = go7Var.X;
                    this.Y = ou3Var2;
                    this.X = 1;
                    Object objS = bp7Var.s(j, jo7Var, j2, this);
                    this = objS;
                    if (objS == pu3Var) {
                        return pu3Var;
                    }
                } catch (Throwable unused) {
                    ou3Var = ou3Var2;
                    name = ou3Var.getClass().getName();
                    fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.w0, name, "beans.loginLogic.onLogin fail", null);
                    }
                    return jue.a;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ou3Var = (ou3) this.Y;
                try {
                    wx3.H(obj);
                    this = this;
                } catch (Throwable unused2) {
                    name = ou3Var.getClass().getName();
                    fn6Var = udd.e;
                    if (fn6Var != null) {
                        fn6Var.d(tn7.w0, name, "beans.loginLogic.onLogin fail", null);
                    }
                    return jue.a;
                }
            }
        } catch (TamErrorException e) {
            this.Z.d(e.a);
        }
        return jue.a;
    }
}
