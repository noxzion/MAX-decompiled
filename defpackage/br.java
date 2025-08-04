package defpackage;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class br extends l5e implements i26 {
    public int X;
    public final /* synthetic */ g32 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ dr w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(g32 g32Var, boolean z, dr drVar, Continuation continuation) {
        super(2, continuation);
        this.Y = g32Var;
        this.Z = z;
        this.w0 = drVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((br) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new br(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            g32 g32Var = this.Y;
            String str = g32Var.b.a;
            k77[] k77VarArr = dr.N0;
            dr drVar = this.w0;
            js.C(str, this.Z, ((j2b) drVar.u()).a);
            aj7 aj7Var = (aj7) drVar.F0.getValue();
            Context contextT = drVar.t();
            this.X = 1;
            if (xs7.U(((n3a) ((pae) aj7Var.a.getValue())).b(), new zi7(aj7Var, g32Var.b, contextT, true, null), this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
