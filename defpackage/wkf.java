package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wkf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ xkf Z;
    public final /* synthetic */ alf w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wkf(xkf xkfVar, alf alfVar, Continuation continuation) {
        super(2, continuation);
        this.Z = xkfVar;
        this.w0 = alfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wkf) n((Throwable) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wkf wkfVar = new wkf(this.Z, this.w0, continuation);
        wkfVar.Y = obj;
        return wkfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        o57 m57Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Throwable th = (Throwable) this.Y;
            xkf xkfVar = this.Z;
            xkfVar.getClass();
            skf skfVar = th instanceof skf ? (skf) th : null;
            if (skfVar instanceof skf) {
                m57Var = new m57(new p57("request_denied", 0));
            } else {
                if (skfVar != null) {
                    throw new NoWhenBranchMatchedException();
                }
                m57Var = n57.d;
            }
            o57 o57Var = m57Var;
            m53 m53Var = (m53) xkfVar.c.getValue();
            tkf tkfVar = tkf.b;
            String str = this.w0.a;
            this.X = 1;
            if (m53Var.a(xkfVar.e, o57Var, tkfVar, str, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
