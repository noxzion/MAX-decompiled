package defpackage;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q9b extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ CoordinatorLayout Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q9b(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                q9b q9bVar = new q9b(3, continuation, 0);
                q9bVar.Y = coordinatorLayout;
                q9bVar.Z = pdaVar;
                jue jueVar = jue.a;
                q9bVar.o(jueVar);
                return jueVar;
            default:
                q9b q9bVar2 = new q9b(3, continuation, 1);
                q9bVar2.Y = coordinatorLayout;
                q9bVar2.Z = pdaVar;
                jue jueVar2 = jue.a;
                q9bVar2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().h);
                break;
            default:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().h);
                break;
        }
        return jue.a;
    }
}
