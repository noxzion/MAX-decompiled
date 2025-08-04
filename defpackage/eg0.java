package defpackage;

import android.os.Build;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class eg0 extends l5e implements i26 {
    public boolean X;
    public boolean Y;
    public boolean Z;
    public int w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ fg0 y0;
    public final /* synthetic */ sf0 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg0(fg0 fg0Var, sf0 sf0Var, Continuation continuation) {
        super(2, continuation);
        this.y0 = fg0Var;
        this.z0 = sf0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((eg0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        eg0 eg0Var = new eg0(this.y0, this.z0, continuation);
        eg0Var.x0 = obj;
        return eg0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean zB;
        boolean z;
        boolean z2;
        boolean z3;
        pu3 pu3Var = pu3.a;
        int i = this.w0;
        fg0 fg0Var = this.y0;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.x0;
            boolean z4 = !((qna) fg0Var.a.getValue()).b(qna.f);
            t97 t97Var = fg0Var.a;
            qna qnaVar = (qna) t97Var.getValue();
            if (Build.VERSION.SDK_INT >= 33) {
                zB = qnaVar.b(qna.k);
            } else {
                qnaVar.getClass();
                zB = true;
            }
            boolean z5 = !zB;
            boolean z6 = !((qna) t97Var.getValue()).b(qna.h);
            t97 t97Var2 = fg0Var.d;
            yc4[] yc4VarArr = {xs7.d(ou3Var, ((n3a) ((pae) t97Var2.getValue())).b(), new bg0(fg0Var, null), 2), xs7.d(ou3Var, ((n3a) ((pae) t97Var2.getValue())).b(), new cg0(fg0Var, null), 2), xs7.d(ou3Var, ((n3a) ((pae) t97Var2.getValue())).a(), new dg0(this.z0, null), 2)};
            this.X = z4;
            this.Y = z5;
            this.Z = z6;
            this.w0 = 1;
            obj = new dd0(yc4VarArr).a(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            z = z4;
            z2 = z6;
            z3 = z5;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = this.Z;
            z3 = this.Y;
            z = this.X;
            wx3.H(obj);
        }
        List list = (List) obj;
        ((Boolean) list.get(0)).booleanValue();
        ((Boolean) list.get(1)).booleanValue();
        ((Boolean) list.get(2)).booleanValue();
        fg0Var.e = z;
        fg0Var.g = z3;
        fg0Var.f = z2;
        return jue.a;
    }
}
