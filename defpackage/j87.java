package defpackage;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.Continuation;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class j87 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ KeyboardStickersWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j87(KeyboardStickersWidget keyboardStickersWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = keyboardStickersWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        j87 j87Var = (j87) n((uxd) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        j87Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j87 j87Var = new j87(this.Y, continuation);
        j87Var.X = obj;
        return j87Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        uxd uxdVar = (uxd) this.X;
        k77[] k77VarArr = KeyboardStickersWidget.x0;
        KeyboardStickersWidget keyboardStickersWidget = this.Y;
        EndlessRecyclerView2 endlessRecyclerView2L0 = keyboardStickersWidget.l0();
        int i = uxdVar.b;
        if (i >= 0) {
            endlessRecyclerView2L0.E0();
            GridLayoutManager gridLayoutManagerP = gp0.p(endlessRecyclerView2L0);
            if (gridLayoutManagerP != null) {
                gridLayoutManagerP.n1(i, 0);
            }
        }
        RecyclerView recyclerViewM0 = keyboardStickersWidget.m0();
        int i2 = uxdVar.c;
        if (i2 >= 0) {
            recyclerViewM0.E0();
            recyclerViewM0.x0(i2);
        }
        return jue.a;
    }
}
