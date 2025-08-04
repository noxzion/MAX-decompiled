package defpackage;

import android.widget.FrameLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d78 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ FrameLayout Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d78(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FrameLayout frameLayout = (FrameLayout) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                d78 d78Var = new d78(3, continuation, 0);
                d78Var.Y = frameLayout;
                jue jueVar = jue.a;
                d78Var.o(jueVar);
                return jueVar;
            case 1:
                d78 d78Var2 = new d78(3, continuation, 1);
                d78Var2.Y = frameLayout;
                jue jueVar2 = jue.a;
                d78Var2.o(jueVar2);
                return jueVar2;
            case 2:
                d78 d78Var3 = new d78(3, continuation, 2);
                d78Var3.Y = frameLayout;
                jue jueVar3 = jue.a;
                d78Var3.o(jueVar3);
                return jueVar3;
            case 3:
                d78 d78Var4 = new d78(3, continuation, 3);
                d78Var4.Y = frameLayout;
                jue jueVar4 = jue.a;
                d78Var4.o(jueVar4);
                return jueVar4;
            default:
                d78 d78Var5 = new d78(3, continuation, 4);
                d78Var5.Y = frameLayout;
                jue jueVar5 = jue.a;
                d78Var5.o(jueVar5);
                return jueVar5;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                FrameLayout frameLayout = this.Y;
                frameLayout.setBackgroundColor(km4.y0.r(frameLayout).b().j);
                break;
            case 1:
                wx3.H(obj);
                FrameLayout frameLayout2 = this.Y;
                frameLayout2.setBackgroundColor(km4.y0.r(frameLayout2).b().k);
                break;
            case 2:
                wx3.H(obj);
                FrameLayout frameLayout3 = this.Y;
                frameLayout3.setBackgroundColor(km4.y0.r(frameLayout3).a().d().a.a);
                break;
            case 3:
                wx3.H(obj);
                FrameLayout frameLayout4 = this.Y;
                frameLayout4.setBackgroundColor(km4.y0.r(frameLayout4).b().i);
                break;
            default:
                wx3.H(obj);
                FrameLayout frameLayout5 = this.Y;
                frameLayout5.setBackgroundColor(km4.y0.r(frameLayout5).b().i);
                break;
        }
        return jue.a;
    }
}
