package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w77 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ RecyclerView Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w77(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        RecyclerView recyclerView = (RecyclerView) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                w77 w77Var = new w77(3, continuation, 0);
                w77Var.Y = recyclerView;
                jue jueVar = jue.a;
                w77Var.o(jueVar);
                return jueVar;
            case 1:
                w77 w77Var2 = new w77(3, continuation, 1);
                w77Var2.Y = recyclerView;
                jue jueVar2 = jue.a;
                w77Var2.o(jueVar2);
                return jueVar2;
            default:
                w77 w77Var3 = new w77(3, continuation, 2);
                w77Var3.Y = recyclerView;
                jue jueVar3 = jue.a;
                w77Var3.o(jueVar3);
                return jueVar3;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                RecyclerView recyclerView = this.Y;
                recyclerView.setBackgroundColor(km4.y0.r(recyclerView).b().j);
                break;
            case 1:
                wx3.H(obj);
                RecyclerView recyclerView2 = this.Y;
                recyclerView2.setBackgroundColor(km4.y0.r(recyclerView2).b().k);
                break;
            default:
                wx3.H(obj);
                RecyclerView recyclerView3 = this.Y;
                s59 s59Var = km4.y0;
                recyclerView3.setBackgroundColor(s59Var.r(recyclerView3).b().j);
                km4.d(s59Var.n(recyclerView3.getContext()), recyclerView3);
                break;
        }
        return jue.a;
    }
}
