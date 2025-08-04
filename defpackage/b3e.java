package defpackage;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b3e extends l5e implements i26 {
    public int X;
    public final /* synthetic */ n62 Y;
    public final /* synthetic */ e3e Z;
    public final /* synthetic */ Context w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3e(n62 n62Var, e3e e3eVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.Y = n62Var;
        this.Z = e3eVar;
        this.w0 = context;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b3e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b3e(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objD;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        n62 n62Var = this.Y;
        e3e e3eVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            if (n62Var == null) {
                return jueVar;
            }
            ik5 ik5Var = new ik5(e3eVar.b, 2);
            this.X = 1;
            objD = ez3.D(ik5Var, this);
            if (objD == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objD = obj;
        }
        i22 i22Var = (i22) objD;
        pk pkVar = (pk) e3eVar.Z.getValue();
        tt0 tt0Var = (tt0) e3eVar.w0.getValue();
        t52 t52Var = (t52) e3eVar.y0.getValue();
        zo0 zo0Var = (zo0) e3eVar.z0.getValue();
        qmc qmcVarA = ((nbe) ((mbe) e3eVar.A0.getValue())).a();
        t97 t97Var = e3eVar.X;
        gsc gscVar = (gsc) t97Var.getValue();
        t97 t97Var2 = e3eVar.E0;
        w6a w6aVar = (w6a) t97Var2.getValue();
        t97 t97Var3 = e3eVar.B0;
        g2b g2bVar = (g2b) t97Var3.getValue();
        t97 t97Var4 = e3eVar.C0;
        k3e k3eVar = new k3e(pkVar, tt0Var, t52Var, zo0Var, i22Var, qmcVarA, gscVar, w6aVar, g2bVar, (o2b) t97Var4.getValue(), (f3d) e3eVar.D0.getValue());
        t97 t97Var5 = e3eVar.Y;
        yha yhaVar = new yha(n62Var, (pae) t97Var5.getValue(), k3eVar, new jp3(this.Y, (di3) e3eVar.x0.getValue(), (pae) t97Var5.getValue(), (gsc) t97Var.getValue(), (w6a) t97Var2.getValue(), (g2b) t97Var3.getValue(), (o2b) t97Var4.getValue()));
        Context context = this.w0;
        t97 t97Var6 = mqc.h;
        ul7 ul7Var = new ul7();
        ul7Var.c = context;
        ul7Var.a = n62Var;
        ul7Var.b = t97Var6;
        e3eVar.T0 = n62Var;
        e3eVar.S0 = yhaVar;
        e3eVar.U0 = ul7Var;
        return jueVar;
    }
}
