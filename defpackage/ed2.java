package defpackage;

import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes.dex */
public final class ed2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ gd2 Z;
    public final /* synthetic */ i22 w0;
    public vo8 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed2(Object obj, Continuation continuation, gd2 gd2Var, i22 i22Var) {
        super(2, continuation);
        this.Y = obj;
        this.Z = gd2Var;
        this.w0 = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ed2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ed2(this.Y, continuation, this.Z, this.w0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Exception e;
        vo8 vo8Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        gd2 gd2Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            vo8 vo8Var2 = (vo8) this.Y;
            try {
                l3a l3aVar = (l3a) gd2Var.e.getValue();
                i22 i22Var = this.w0;
                this.x0 = vo8Var2;
                this.X = 1;
                Object objH = l3aVar.h(i22Var, vo8Var2, this);
                if (objH == pu3Var) {
                    return pu3Var;
                }
                obj = objH;
                vo8Var = vo8Var2;
            } catch (Exception e2) {
                e = e2;
                vo8Var = vo8Var2;
                ((r4a) ((g15) gd2Var.f.getValue())).c(new RuntimeException("Error during mapping message=" + vo8Var, e), true);
                return null;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vo8Var = this.x0;
            try {
                wx3.H(obj);
            } catch (Exception e3) {
                e = e3;
                ((r4a) ((g15) gd2Var.f.getValue())).c(new RuntimeException("Error during mapping message=" + vo8Var, e), true);
                return null;
            }
        }
        return (MessageModel) obj;
    }
}
