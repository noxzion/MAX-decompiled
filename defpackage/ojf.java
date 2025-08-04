package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ojf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pjf Z;
    public final /* synthetic */ sjf w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ojf(pjf pjfVar, sjf sjfVar, Continuation continuation) {
        super(2, continuation);
        this.Z = pjfVar;
        this.w0 = sjfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ojf) n((Throwable) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ojf ojfVar = new ojf(this.Z, this.w0, continuation);
        ojfVar.Y = obj;
        return ojfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Throwable th = (Throwable) this.Y;
            pjf pjfVar = this.Z;
            o57 o57VarE = pjf.e(pjfVar, th);
            m53 m53Var = (m53) pjfVar.c.getValue();
            fjf fjfVar = fjf.b;
            String str = this.w0.a;
            this.X = 1;
            if (m53Var.a(pjfVar.f, o57VarE, fjfVar, str, this) == pu3Var) {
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
