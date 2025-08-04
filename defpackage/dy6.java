package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dy6 extends l5e implements i26 {
    public String X;
    public int Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String w0;
    public final /* synthetic */ ly6 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy6(String str, String str2, ly6 ly6Var, Continuation continuation) {
        super(2, continuation);
        this.Z = str;
        this.w0 = str2;
        this.x0 = ly6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dy6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dy6(this.Z, this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean zM;
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        ly6 ly6Var = this.x0;
        if (i != 0) {
            if (i == 1) {
                wx3.H(obj);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.X;
            wx3.H(obj);
            g70 g70Var = (g70) obj;
            taf.o(ly6Var.Y, new tx6(g70Var.c, str, g70Var.o));
            return jueVar;
        }
        wx3.H(obj);
        String str2 = this.Z + " " + this.w0;
        if ("".equals(((v3a) ly6Var.A0.getValue()).a)) {
            zM = true;
        } else {
            t97 t97Var = ly6Var.X;
            zM = ((loa) t97Var.getValue()).m(((loa) t97Var.getValue()).t(null, str2));
        }
        if (!zM) {
            hcd hcdVar = ly6Var.Z;
            oo7 oo7Var = new oo7(new hge(utb.oneme_login_input_is_not_valid_phone_error), null);
            this.Y = 1;
            return hcdVar.a(oo7Var, this) == pu3Var ? pu3Var : jueVar;
        }
        String strB = ly6Var.E0.b("", str2);
        h70 h70Var = (h70) ly6Var.c.getValue();
        this.X = str2;
        this.Y = 2;
        Object objA = h70Var.a(strB, 1, this);
        if (objA == pu3Var) {
            return pu3Var;
        }
        obj = objA;
        str = str2;
        g70 g70Var2 = (g70) obj;
        taf.o(ly6Var.Y, new tx6(g70Var2.c, str, g70Var2.o));
        return jueVar;
    }
}
