package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uo3 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ View Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uo3(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                uo3 uo3Var = new uo3(3, continuation, 0);
                uo3Var.Y = view;
                jue jueVar = jue.a;
                uo3Var.o(jueVar);
                return jueVar;
            default:
                uo3 uo3Var2 = new uo3(3, continuation, 1);
                uo3Var2.Y = view;
                jue jueVar2 = jue.a;
                uo3Var2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                View view = this.Y;
                view.setBackgroundColor(km4.y0.r(view).b().i);
                break;
            default:
                wx3.H(obj);
                View view2 = this.Y;
                view2.setBackgroundColor(km4.y0.r(view2).h().k);
                break;
        }
        return jue.a;
    }
}
