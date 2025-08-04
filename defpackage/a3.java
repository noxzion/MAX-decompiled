package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a3 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ View Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a3(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                a3 a3Var = new a3(3, continuation, 0);
                a3Var.Y = view;
                a3Var.Z = pdaVar;
                jue jueVar = jue.a;
                a3Var.o(jueVar);
                return jueVar;
            case 1:
                a3 a3Var2 = new a3(3, continuation, 1);
                a3Var2.Y = view;
                a3Var2.Z = pdaVar;
                jue jueVar2 = jue.a;
                a3Var2.o(jueVar2);
                return jueVar2;
            default:
                a3 a3Var3 = new a3(3, continuation, 2);
                a3Var3.Y = view;
                a3Var3.Z = pdaVar;
                jue jueVar3 = jue.a;
                a3Var3.o(jueVar3);
                return jueVar3;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.h().j);
                break;
            case 1:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.h().k);
                break;
            default:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().i);
                break;
        }
        return jue.a;
    }
}
