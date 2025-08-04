package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nz2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ oz2 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz2(oz2 oz2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = oz2Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nz2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new nz2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            String str = (String) this.Y.a;
            long j = this.Z;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, us8.i(j, "start clear draft for chatId:"), null);
            }
            i22 i22Var = (i22) ((aw2) ((bv2) ((t97) this.Y.c).getValue())).m(this.Z).a.getValue();
            if (i22Var == null) {
                udd.q((String) this.Y.a, "can't clear draft because chat is null");
                return jueVar;
            }
            j4a j4aVar = i22Var.b.f0;
            j4a j4aVar2 = j4aVar instanceof j4a ? j4aVar : null;
            if (j4aVar2 == null) {
                udd.q((String) this.Y.a, "Draft empty in chat don't need clear");
                return jueVar;
            }
            udd.q((String) this.Y.a, "Clear local draft");
            oz2 oz2Var = this.Y;
            this.X = 1;
            oz2Var.getClass();
            udd.q((String) oz2Var.a, us8.i(i22Var.a, "dropAllDrafts "));
            o62 o62Var = i22Var.b;
            if (o62Var.f0 != null) {
                Long l = j4aVar2.e;
                long jLongValue = l != null ? l.longValue() : o62Var.g0;
                if (!((vqc) ((xzc) ((t97) oz2Var.f).getValue())).s()) {
                    jLongValue = 0;
                }
                ((aw2) ((bv2) ((t97) oz2Var.c).getValue())).l().k(i22Var.a, jLongValue, null);
            }
            Object objF = oz2Var.f(i22Var.a, j4aVar2, this);
            if (objF != pu3Var) {
                objF = jueVar;
            }
            if (objF == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
