package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class c3e extends l5e implements i26 {
    public final /* synthetic */ ul7 A0;
    public p2e X;
    public int Y;
    public final /* synthetic */ e3e Z;
    public final /* synthetic */ String w0;
    public final /* synthetic */ int x0;
    public final /* synthetic */ n62 y0;
    public final /* synthetic */ yha z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3e(e3e e3eVar, String str, int i, n62 n62Var, yha yhaVar, ul7 ul7Var, Continuation continuation) {
        super(2, continuation);
        this.Z = e3eVar;
        this.w0 = str;
        this.x0 = i;
        this.y0 = n62Var;
        this.z0 = yhaVar;
        this.A0 = ul7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((c3e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new c3e(this.Z, this.w0, this.x0, this.y0, this.z0, this.A0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Object objU;
        p2e p2eVar;
        i22 i22Var;
        Object value;
        Object value2;
        Object value3;
        grd grdVar;
        Object value4;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        e3e e3eVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            String str = e3eVar.F0.a;
            String str2 = this.w0;
            if (!hhd.f(str, str2)) {
                e3eVar.F0 = m3e.g;
            }
            zqd zqdVar = e3eVar.b;
            i22 i22Var2 = (i22) zqdVar.getValue();
            boolean z = false;
            if (i22Var2 != null && i22Var2.F()) {
                z = true;
            }
            p2e p2eVarD = k2e.d(str2, this.x0, this.y0);
            p2e p2eVar2 = p2e.X;
            grd grdVar2 = e3eVar.G0;
            if (p2eVarD == p2eVar2) {
                do {
                    value3 = grdVar2.getValue();
                } while (!grdVar2.b(value3, null));
                return jueVar;
            }
            if (z && (p2eVarD == p2e.a || p2eVarD == p2e.b)) {
                do {
                    value2 = grdVar2.getValue();
                } while (!grdVar2.b(value2, null));
                return jueVar;
            }
            if (p2eVarD == p2e.c && ((i22Var = (i22) zqdVar.getValue()) == null || !i22Var.k0())) {
                do {
                    value = grdVar2.getValue();
                } while (!grdVar2.b(value, null));
                return jueVar;
            }
            m3e m3eVar = e3eVar.F0;
            this.X = p2eVarD;
            this.Y = 1;
            yha yhaVar = this.z0;
            objU = xs7.U(((n3a) ((pae) yhaVar.b)).a(), new n2e(m3eVar, this.w0, this.x0, yhaVar, null), this);
            if (objU == pu3Var) {
                return pu3Var;
            }
            p2eVar = p2eVarD;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p2eVar = this.X;
            wx3.H(obj);
            objU = obj;
        }
        m3e m3eVar2 = (m3e) objU;
        e3eVar.F0 = m3eVar2;
        ArrayList arrayListD = this.A0.D(m3eVar2.d);
        do {
            grdVar = e3eVar.G0;
            value4 = grdVar.getValue();
        } while (!grdVar.b(value4, new q2e(p2eVar, arrayListD)));
        return jueVar;
    }
}
