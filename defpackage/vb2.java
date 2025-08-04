package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vb2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ a10 Z;
    public final /* synthetic */ zb2 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb2(a10 a10Var, zb2 zb2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = a10Var;
        this.w0 = zb2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vb2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vb2 vb2Var = new vb2(this.Z, this.w0, continuation);
        vb2Var.Y = obj;
        return vb2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String strA;
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        zb2 zb2Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            a10 a10Var = this.Z;
            if (a10Var.X) {
                String str = a10Var.a;
                strA = null;
                if (!r1g.p(str) && !r1g.p(str)) {
                    strA = hr1.g(str, "&fn=legacy_44");
                }
            } else {
                strA = a10Var.a();
            }
            ikc ikcVar = zb2Var.o;
            this.Y = ou3Var2;
            this.X = 1;
            Object objC = ikc.c(ikcVar, strA, a10Var.X, this);
            if (objC == pu3Var) {
                return pu3Var;
            }
            obj = objC;
            ou3Var = ou3Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        Uri uri = (Uri) obj;
        ob2 ob2Var = (ob2) zb2Var.D0.getAndUpdate(new pb2(0));
        boolean zA = n1g.A(ou3Var);
        jue jueVar = jue.a;
        if (!zA) {
            return jueVar;
        }
        hcd hcdVar = zb2Var.y0;
        if (uri != null && ob2Var != null) {
            hcdVar.g(new fk4(uri, ob2Var.d));
        } else if (uri == null && ob2Var != null) {
            hcdVar.g(new ek4(zb2.u(ob2Var.d, false)));
        }
        return jueVar;
    }
}
