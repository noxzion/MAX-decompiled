package defpackage;

import java.util.Collections;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yz8 extends l5e implements i26 {
    public ryb X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ i22 w0;
    public final /* synthetic */ zz8 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz8(i22 i22Var, zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = i22Var;
        this.x0 = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yz8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yz8 yz8Var = new yz8(this.w0, this.x0, continuation);
        yz8Var.Z = obj;
        return yz8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Object objU;
        ryb rybVar;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Z;
            i22 i22Var = this.w0;
            if (i22Var.C0 == null) {
                go2 go2Var = i22Var.F0;
                String str = i22Var.b.m0;
                go2Var.getClass();
                i22Var.C0 = r1g.p(str) ? null : ((zr8) go2Var.f.get()).b(str);
            }
            ryb rybVar2 = i22Var.C0;
            if (rybVar2 == null) {
                return jueVar;
            }
            s86 s86Var = this.x0.y0;
            i22 i22Var2 = this.w0;
            long j = i22Var2.a;
            long j2 = i22Var2.b.l0;
            this.Z = ou3Var;
            this.X = rybVar2;
            this.Y = 1;
            objU = xs7.U(((n3a) ((pae) s86Var.a)).b(), new r86(s86Var, j, j2, null), this);
            if (objU == pu3Var) {
                return pu3Var;
            }
            rybVar = rybVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ryb rybVar3 = this.X;
            wx3.H(obj);
            objU = obj;
            rybVar = rybVar3;
        }
        vo8 vo8Var = (vo8) objU;
        if (vo8Var == null) {
            String str2 = this.x0.F0;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.w0, str2, "Chat model has reaction info, but can't find message for this reaction", null);
            }
            return jueVar;
        }
        Set setSingleton = Collections.singleton(rybVar);
        zz8 zz8Var = this.x0;
        long j3 = vo8Var.b;
        k77[] k77VarArr = zz8.I1;
        zz8Var.getClass();
        if (!setSingleton.isEmpty()) {
            ryb rybVar4 = (ryb) o23.U(setSingleton);
            ph phVarG = ((gj) zz8Var.c1.getValue()).g(rybVar4.a.toString());
            String str3 = phVarG != null ? phVarG.d : null;
            if (str3 != null) {
                taf.o(zz8Var.y1, new ba(j3, rybVar4, str3));
            }
        }
        grd grdVar = this.x0.v1;
        grdVar.m(null, jpc.a((jpc) grdVar.getValue(), 0, false, false, new ipc(this.w0.b.l0, vo8Var.k(), rybVar), 7));
        return jueVar;
    }
}
