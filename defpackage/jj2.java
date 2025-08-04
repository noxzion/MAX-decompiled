package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class jj2 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ EndlessRecyclerView2 Y;
    public final /* synthetic */ ryd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj2(ryd rydVar, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = rydVar;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EndlessRecyclerView2 endlessRecyclerView2 = (EndlessRecyclerView2) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                jj2 jj2Var = new jj2(this.Z, continuation, 0);
                jj2Var.Y = endlessRecyclerView2;
                jue jueVar = jue.a;
                jj2Var.o(jueVar);
                return jueVar;
            default:
                jj2 jj2Var2 = new jj2(this.Z, continuation, 1);
                jj2Var2.Y = endlessRecyclerView2;
                jue jueVar2 = jue.a;
                jj2Var2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                EndlessRecyclerView2 endlessRecyclerView2 = this.Y;
                this.Z.j();
                endlessRecyclerView2.Y();
                break;
            default:
                wx3.H(obj);
                EndlessRecyclerView2 endlessRecyclerView22 = this.Y;
                this.Z.j();
                endlessRecyclerView22.Y();
                break;
        }
        return jue.a;
    }
}
