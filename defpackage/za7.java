package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class za7 extends l5e implements i26 {
    public qc9 X;
    public ab7 Y;
    public lte Z;
    public int w0;
    public final /* synthetic */ ab7 x0;
    public final /* synthetic */ lte y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za7(ab7 ab7Var, lte lteVar, Continuation continuation) {
        super(2, continuation);
        this.x0 = ab7Var;
        this.y0 = lteVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((za7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new za7(this.x0, this.y0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [qc9] */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        tc9 tc9Var;
        lte lteVar;
        ab7 ab7Var;
        qc9 qc9Var;
        pu3 pu3Var = pu3.a;
        int i = this.w0;
        jue jueVar = jue.a;
        try {
            try {
                if (i == 0) {
                    wx3.H(obj);
                    ab7 ab7Var2 = this.x0;
                    tc9Var = ab7Var2.f;
                    this.X = tc9Var;
                    this.Y = ab7Var2;
                    lteVar = this.y0;
                    this.Z = lteVar;
                    this.w0 = 1;
                    if (tc9Var.d(this) == pu3Var) {
                        return pu3Var;
                    }
                    ab7Var = ab7Var2;
                } else {
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        qc9Var = this.X;
                        try {
                            wx3.H(obj);
                            ((tc9) qc9Var).e(null);
                            return jueVar;
                        } catch (Throwable th) {
                            th = th;
                            ((tc9) qc9Var).e(null);
                            throw th;
                        }
                    }
                    lte lteVar2 = this.Z;
                    ab7Var = this.Y;
                    ?? r7 = this.X;
                    wx3.H(obj);
                    lteVar = lteVar2;
                    tc9Var = r7;
                }
                boolean zContainsKey = ab7Var.a.k.containsKey(Long.valueOf(lteVar.b));
                long j = lteVar.b;
                if (zContainsKey) {
                    this.X = tc9Var;
                    this.Y = null;
                    this.Z = null;
                    this.w0 = 2;
                    ab7.a(ab7Var, j);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else {
                    this.X = tc9Var;
                    this.Y = null;
                    this.Z = null;
                    this.w0 = 3;
                    ab7.b(ab7Var, j);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                }
                qc9Var = tc9Var;
                ((tc9) qc9Var).e(null);
                return jueVar;
            } catch (Throwable th2) {
                th = th2;
                qc9Var = tc9Var;
                ((tc9) qc9Var).e(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
