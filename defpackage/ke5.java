package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ke5 extends l5e implements i26 {
    public qc9 X;
    public le5 Y;
    public String Z;
    public int w0;
    public final /* synthetic */ le5 x0;
    public final /* synthetic */ String y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke5(le5 le5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.x0 = le5Var;
        this.y0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ke5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ke5(this.x0, this.y0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [qc9] */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        tc9 tc9Var;
        String str;
        le5 le5Var;
        qc9 qc9Var;
        pu3 pu3Var = pu3.a;
        int i = this.w0;
        try {
            if (i == 0) {
                wx3.H(obj);
                le5 le5Var2 = this.x0;
                tc9Var = le5Var2.l;
                this.X = tc9Var;
                this.Y = le5Var2;
                str = this.y0;
                this.Z = str;
                this.w0 = 1;
                if (tc9Var.d(this) == pu3Var) {
                    return pu3Var;
                }
                le5Var = le5Var2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qc9Var = this.X;
                    try {
                        wx3.H(obj);
                        ((tc9) qc9Var).e(null);
                        return jue.a;
                    } catch (Throwable th) {
                        th = th;
                        ((tc9) qc9Var).e(null);
                        throw th;
                    }
                }
                String str2 = this.Z;
                le5Var = this.Y;
                ?? r5 = this.X;
                wx3.H(obj);
                str = str2;
                tc9Var = r5;
            }
            hcd hcdVar = le5Var.m;
            this.X = tc9Var;
            this.Y = null;
            this.Z = null;
            this.w0 = 2;
            if (hcdVar.a(str, this) == pu3Var) {
                return pu3Var;
            }
            qc9Var = tc9Var;
            ((tc9) qc9Var).e(null);
            return jue.a;
        } catch (Throwable th2) {
            th = th2;
            qc9Var = tc9Var;
            ((tc9) qc9Var).e(null);
            throw th;
        }
    }
}
