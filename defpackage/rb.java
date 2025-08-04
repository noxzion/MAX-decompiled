package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rb extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ RecyclerView Y;
    public final /* synthetic */ ryd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rb(ryd rydVar, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = rydVar;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        RecyclerView recyclerView = (RecyclerView) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                rb rbVar = new rb(this.Z, continuation, 0);
                rbVar.Y = recyclerView;
                jue jueVar = jue.a;
                rbVar.o(jueVar);
                return jueVar;
            case 1:
                rb rbVar2 = new rb(this.Z, continuation, 1);
                rbVar2.Y = recyclerView;
                jue jueVar2 = jue.a;
                rbVar2.o(jueVar2);
                return jueVar2;
            case 2:
                rb rbVar3 = new rb(this.Z, continuation, 2);
                rbVar3.Y = recyclerView;
                jue jueVar3 = jue.a;
                rbVar3.o(jueVar3);
                return jueVar3;
            case 3:
                rb rbVar4 = new rb(this.Z, continuation, 3);
                rbVar4.Y = recyclerView;
                jue jueVar4 = jue.a;
                rbVar4.o(jueVar4);
                return jueVar4;
            default:
                rb rbVar5 = new rb(this.Z, continuation, 4);
                rbVar5.Y = recyclerView;
                jue jueVar5 = jue.a;
                rbVar5.o(jueVar5);
                return jueVar5;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                RecyclerView recyclerView = this.Y;
                this.Z.j();
                recyclerView.Y();
                break;
            case 1:
                wx3.H(obj);
                RecyclerView recyclerView2 = this.Y;
                this.Z.j();
                recyclerView2.Y();
                break;
            case 2:
                wx3.H(obj);
                RecyclerView recyclerView3 = this.Y;
                this.Z.j();
                recyclerView3.Y();
                break;
            case 3:
                wx3.H(obj);
                RecyclerView recyclerView4 = this.Y;
                this.Z.j();
                recyclerView4.Y();
                break;
            default:
                wx3.H(obj);
                RecyclerView recyclerView5 = this.Y;
                this.Z.j();
                recyclerView5.Y();
                break;
        }
        return jue.a;
    }
}
