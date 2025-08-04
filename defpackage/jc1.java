package defpackage;

import android.widget.LinearLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jc1 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ LinearLayout Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc1(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LinearLayout linearLayout = (LinearLayout) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                jc1 jc1Var = new jc1(3, continuation, 0);
                jc1Var.Y = linearLayout;
                jue jueVar = jue.a;
                jc1Var.o(jueVar);
                return jueVar;
            case 1:
                jc1 jc1Var2 = new jc1(3, continuation, 1);
                jc1Var2.Y = linearLayout;
                jue jueVar2 = jue.a;
                jc1Var2.o(jueVar2);
                return jueVar2;
            default:
                jc1 jc1Var3 = new jc1(3, continuation, 2);
                jc1Var3.Y = linearLayout;
                jue jueVar3 = jue.a;
                jc1Var3.o(jueVar3);
                return jueVar3;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setBackgroundColor(-14342611);
                break;
            case 1:
                wx3.H(obj);
                LinearLayout linearLayout = this.Y;
                linearLayout.setBackgroundColor(km4.y0.r(linearLayout).b().k);
                break;
            default:
                wx3.H(obj);
                LinearLayout linearLayout2 = this.Y;
                linearLayout2.setBackgroundColor(km4.y0.r(linearLayout2).b().h);
                break;
        }
        return jue.a;
    }
}
