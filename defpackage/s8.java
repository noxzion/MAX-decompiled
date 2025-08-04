package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s8 extends l5e implements i26 {
    public o58 X;
    public Iterator Y;
    public int Z;
    public /* synthetic */ Object w0;
    public final /* synthetic */ o58 x0;
    public final /* synthetic */ List y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(o58 o58Var, List list, Continuation continuation) {
        super(2, continuation);
        this.x0 = o58Var;
        this.y0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((s8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        s8 s8Var = new s8(this.x0, this.y0, continuation);
        s8Var.w0 = obj;
        return s8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        o58 o58Var;
        Iterator uqeVar;
        ou3 ou3Var;
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.w0;
            String str = this.x0.b;
            List list = this.y0;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.Y, str, "invoke for ".concat(o23.c0(list, ",", "[", "]", r8.a, 24)), null);
            }
            km4 km4VarN = km4.y0.n(this.x0.a);
            vqe vqeVar = new vqe(myc.M(myc.R(myc.Q(new es(2, this.y0), new o8(2)), new l(1, km4VarN)), new o8(3)), new o8(4));
            pda pdaVarG = km4VarN.g();
            vqe vqeVarR = myc.R(hhd.Q(vqeVar, new o8(0), new p8(0, pdaVarG)), new p8(1, pdaVarG));
            o58Var = this.x0;
            uqeVar = new uqe(vqeVarR);
            ou3Var = ou3Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uqeVar = this.Y;
            o58Var = this.X;
            ou3Var = (ou3) this.w0;
            wx3.H(obj);
        }
        while (uqeVar.hasNext()) {
            View view = (View) uqeVar.next();
            String str2 = o58Var.b;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                tn7 tn7Var = tn7.X;
                try {
                    kccVar = o58Var.a.getResources().getResourceName(view.getId());
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                if (kccVar instanceof kcc) {
                    kccVar = null;
                }
                fn6Var2.d(tn7Var, str2, me4.j("colorized ", (String) kccVar, "/", view.getClass().getSimpleName()), null);
            }
            this.w0 = ou3Var;
            this.X = o58Var;
            this.Y = uqeVar;
            this.Z = 1;
            if (e07.O(this) == pu3Var) {
                return pu3Var;
            }
        }
        return jue.a;
    }
}
