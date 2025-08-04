package defpackage;

import android.content.Context;
import java.util.Set;
import java.util.function.UnaryOperator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vf2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ah2 Y;
    public final /* synthetic */ t97 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf2(ah2 ah2Var, t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ah2Var;
        this.Z = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vf2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vf2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objA;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ah2 ah2Var = this.Y;
            b29 b29Var = ah2Var.w0;
            long j = ah2Var.o;
            this.X = 1;
            objA = b29Var.a(j, this);
            if (objA == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objA = obj;
        }
        final vo8 vo8Var = (vo8) objA;
        if (vo8Var == null) {
            return jueVar;
        }
        if (this.Y.Y && vo8Var.w()) {
            ah2 ah2Var2 = this.Y;
            this.X = 2;
            return ah2.t(ah2Var2, vo8Var, this) == pu3Var ? pu3Var : jueVar;
        }
        long j2 = vo8Var.o;
        ah2 ah2Var3 = this.Y;
        new Long(j2);
        ah2Var3.getClass();
        final s78 s78Var = (s78) ((aw2) this.Y.w()).l().I(this.Y.b).getValue();
        final ah2 ah2Var4 = this.Y;
        ah2Var4.M0.updateAndGet(new UnaryOperator() { // from class: uf2
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                ah2 ah2Var5 = ah2Var4;
                s78 s78Var2 = s78Var;
                if (ah2.u(ah2Var5, s78Var2)) {
                    return s78Var2;
                }
                long j3 = vo8Var.c;
                return new s78(j3, j3, ah2Var5.L0, ah2Var5.b);
            }
        });
        String str = this.Y.A0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Media viewer. Create loader with initialTime:" + j2 + ", saved markers:" + s78Var, null);
        }
        ah2 ah2Var5 = this.Y;
        wa2 wa2Var = (wa2) this.Z.getValue();
        ah2 ah2Var6 = this.Y;
        long j3 = ah2Var6.b;
        long j4 = ah2Var6.o;
        Set set = ah2Var6.L0;
        w4 w4Var = wa2Var.a;
        Context context = (Context) w4Var.c(Context.class);
        pae paeVar = (pae) w4Var.c(pae.class);
        r7e r7eVarD = w4Var.d(bv2.class);
        r7e r7eVarD2 = w4Var.d(b29.class);
        r7e r7eVarD3 = w4Var.d(to8.class);
        r7e r7eVarD4 = w4Var.d(n1b.class);
        r7e r7eVarD5 = w4Var.d(l3a.class);
        r7e r7eVarD6 = w4Var.d(ap3.class);
        j60 j60Var = new j60(r7eVarD, j3, j4, j2, set);
        kh6 kh6Var = new kh6(us8.i(j3, "MediaLoader#"));
        gd2 gd2Var = new gd2(r7eVarD, w4Var.d(l3a.class), w4Var.d(g15.class), r7eVarD2, w4Var.d(jb5.class), paeVar, j3, set);
        zd2 zd2Var = new zd2(r7eVarD, r7eVarD3, w4Var.d(f03.class), w4Var.d(pk.class), gd2Var, j3, set, ah2Var6);
        r7e r7eVar = new r7e(new va2(context, w4Var, 1));
        r7e r7eVar2 = new r7e(new va2(context, w4Var, 0));
        fw fwVar = new fw(r7eVarD, r7eVarD2, r7eVarD5, w4Var.d(s76.class), j3, paeVar, kh6Var, new ew8(j3, (tt0) w4Var.c(tt0.class), paeVar), r7eVar, r7eVar2, (ku3) w4Var.c(ku3.class), new d3a(r7eVar, r7eVar2, r7eVarD4, r7eVarD6), j60Var, gd2Var, zd2Var, (ua3) w4Var.c(ua3.class), 100, 100);
        ah2 ah2Var7 = this.Y;
        ah2Var7.getClass();
        ez3.N(ez3.J(new ck5(new vg2(fwVar.B, ah2Var7, 1), new zg2(ah2Var7, null), 5), ((n3a) ah2Var7.x0).b()), ah2Var7.a);
        ez3.N(ez3.J(new ck5(new vg2(new t0c(((aw2) ah2Var7.w()).l().I(ah2Var7.b)), ah2Var7, 0), new wg2(ah2Var7, null), 5), ((n3a) ah2Var7.x0).a()), ah2Var7.a);
        udd.q(ah2Var7.A0, "Media viewer. Start load around");
        fwVar.r(j2);
        ah2Var5.J0 = fwVar;
        return jueVar;
    }
}
