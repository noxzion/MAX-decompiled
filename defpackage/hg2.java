package defpackage;

import java.util.function.LongUnaryOperator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hg2 extends l5e implements i26 {
    public long X;
    public int Y;
    public final /* synthetic */ ah2 Z;
    public final /* synthetic */ int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg2(ah2 ah2Var, int i, Continuation continuation) {
        super(2, continuation);
        this.Z = ah2Var;
        this.w0 = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hg2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hg2(this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        final long j;
        Object objE;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        ah2 ah2Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            v2f v2fVar = ((cg2) ah2Var.a1.a.getValue()).b;
            String str = ah2Var.A0;
            if (v2fVar == null) {
                udd.q(str, "Can't load frame for preview because videoContent is null");
                return jueVar;
            }
            t97 t97Var = ah2Var.H0;
            if (!hhd.f(((xy5) t97Var.getValue()).c().a, v2fVar)) {
                ((xy5) t97Var.getValue()).f(new uy5(v2fVar, 6));
                if (!((xy5) t97Var.getValue()).d()) {
                    udd.q(str, "Can't load frame for preview because can't extract frame");
                    return jueVar;
                }
                ((xy5) t97Var.getValue()).prepare();
            }
            long j2 = ah2Var.Q0.get();
            long jC = v2fVar.c();
            int i2 = this.w0;
            if (jC == 0 || Math.abs(j2 - i2) > v2fVar.c() * 0.01d) {
                grd grdVar = ah2Var.V0;
                grdVar.m(null, yf2.a((yf2) grdVar.getValue(), new xf2(null, true, false, 5)));
                j = i2;
                xy5 xy5Var = (xy5) t97Var.getValue();
                this.X = j;
                this.Y = 1;
                objE = xy5Var.e(j, this);
                if (objE == pu3Var) {
                    return pu3Var;
                }
            }
            return jueVar;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j3 = this.X;
        wx3.H(obj);
        j = j3;
        objE = obj;
        grd grdVar2 = ah2Var.V0;
        grdVar2.m(null, yf2.a((yf2) grdVar2.getValue(), new xf2((vy5) objE, false, false, 6)));
        ah2Var.Q0.updateAndGet(new LongUnaryOperator() { // from class: gg2
            @Override // java.util.function.LongUnaryOperator
            public final long applyAsLong(long j4) {
                return j;
            }
        });
        return jueVar;
    }
}
