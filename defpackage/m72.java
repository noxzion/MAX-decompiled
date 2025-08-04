package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m72 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ rr4 Y;
    public final /* synthetic */ n72 Z;
    public final /* synthetic */ i22 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m72(rr4 rr4Var, n72 n72Var, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rr4Var;
        this.Z = n72Var;
        this.w0 = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((m72) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new m72(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Long l;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        i22 i22Var = this.w0;
        n72 n72Var = this.Z;
        rr4 rr4Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            String str = rr4Var.d;
            rr4 rr4Var2 = (rr4) n72Var.i.getValue();
            if (!hhd.f(str, rr4Var2 != null ? rr4Var2.d : null) && rr4Var.d != null) {
                xy1 xy1Var = (xy1) n72Var.v.getValue();
                long j = i22Var.a;
                this.X = 1;
                xy1Var.getClass();
                udd.q(xy1.class.getName(), "changeChatTitle, chatId = " + j);
                t97 t97Var = xy1Var.c;
                ((aw2) ((bv2) t97Var.getValue())).l().c(j, z52.a);
                bv2 bv2Var = (bv2) t97Var.getValue();
                String str2 = rr4Var.d;
                i22 i22VarF = ((aw2) bv2Var).f(j, new uy1(str2, 1));
                if (i22VarF != null) {
                    ((tt0) xy1Var.b.getValue()).c(new mw2(hr1.o(j), false, false, null, null, 124));
                    l = new Long(((gy9) ((pk) xy1Var.a.getValue())).m(j, i22VarF.b.a, str2, null, null));
                } else {
                    l = new Long(0L);
                }
                if (l == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        String str3 = rr4Var.f;
        rr4 rr4Var3 = (rr4) n72Var.i.getValue();
        if (!hhd.f(str3, rr4Var3 != null ? rr4Var3.f : null)) {
            ((gy9) ((pk) n72Var.q.getValue())).n(i22Var.a, rr4Var.f, i22Var.b.a);
        }
        return jue.a;
    }
}
