package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rc9 extends l5e implements i26 {
    public qc9 X;
    public u16 Y;
    public int Z;
    public final /* synthetic */ qc9 w0;
    public final /* synthetic */ u16 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc9(qc9 qc9Var, k3a k3aVar, Continuation continuation) {
        super(2, continuation);
        this.w0 = qc9Var;
        this.x0 = k3aVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rc9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rc9(this.w0, (k3a) this.x0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [qc9] */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        u16 u16Var;
        tc9 tc9Var;
        Throwable th;
        qc9 qc9Var;
        pu3 pu3Var = pu3.a;
        int i = this.Z;
        try {
            if (i == 0) {
                wx3.H(obj);
                qc9 qc9Var2 = this.w0;
                this.X = qc9Var2;
                u16Var = this.x0;
                this.Y = u16Var;
                this.Z = 1;
                tc9Var = (tc9) qc9Var2;
                if (tc9Var.d(this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qc9Var = this.X;
                    try {
                        wx3.H(obj);
                        ((tc9) qc9Var).e(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        ((tc9) qc9Var).e(null);
                        throw th;
                    }
                }
                u16Var = this.Y;
                ?? r3 = this.X;
                wx3.H(obj);
                tc9Var = r3;
            }
            this.X = tc9Var;
            this.Y = null;
            this.Z = 2;
            Object objInvoke = u16Var.invoke(this);
            if (objInvoke == pu3Var) {
                return pu3Var;
            }
            tc9 tc9Var2 = tc9Var;
            obj = objInvoke;
            qc9Var = tc9Var2;
            ((tc9) qc9Var).e(null);
            return obj;
        } catch (Throwable th3) {
            tc9 tc9Var3 = tc9Var;
            th = th3;
            qc9Var = tc9Var3;
            ((tc9) qc9Var).e(null);
            throw th;
        }
    }
}
