package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gjb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hjb Y;
    public final /* synthetic */ cb5 Z;
    public final /* synthetic */ oa5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gjb(hjb hjbVar, cb5 cb5Var, oa5 oa5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hjbVar;
        this.Z = cb5Var;
        this.w0 = oa5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gjb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gjb(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        fn6 fn6Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            xp9 xp9Var = (xp9) this.Y.w0.getValue();
            cb5 cb5Var = this.Z;
            this.X = 1;
            xp9Var.getClass();
            if (r1g.h(xp9Var.a, new uh(xp9Var, 15, cb5Var), this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                m14 m14Var = (m14) this.Y.o.getValue();
                cb5 cb5Var2 = this.Z;
                boolean z = !((rf4) this.Y.b.getValue()).d();
                m14Var.getClass();
                str = m14.k;
                fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, "notifyServerChatIdsDebounced", null);
                }
                m14Var.c(new l14(m14Var, cb5Var2, z, null));
                return jue.a;
            }
            wx3.H(obj);
        }
        hjb hjbVar = this.Y;
        cb5 cb5Var3 = this.Z;
        oa5 oa5Var = this.w0;
        this.X = 2;
        if (hjb.b(hjbVar, cb5Var3, oa5Var, this) == pu3Var) {
            return pu3Var;
        }
        m14 m14Var2 = (m14) this.Y.o.getValue();
        cb5 cb5Var22 = this.Z;
        boolean z2 = !((rf4) this.Y.b.getValue()).d();
        m14Var2.getClass();
        str = m14.k;
        fn6Var = udd.e;
        if (fn6Var != null) {
            fn6Var.d(tn7.X, str, "notifyServerChatIdsDebounced", null);
        }
        m14Var2.c(new l14(m14Var2, cb5Var22, z2, null));
        return jue.a;
    }
}
