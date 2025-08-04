package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.folders.list.FoldersListScreen;

/* loaded from: classes.dex */
public final class hs5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FoldersListScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs5(Continuation continuation, FoldersListScreen foldersListScreen) {
        super(2, continuation);
        this.Y = foldersListScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hs5 hs5Var = (hs5) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hs5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hs5 hs5Var = new hs5(continuation, this.Y);
        hs5Var.X = obj;
        return hs5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        k77[] k77VarArr = FoldersListScreen.Z;
        FoldersListScreen foldersListScreen = this.Y;
        foldersListScreen.getClass();
        ((ds5) ((RecyclerView) foldersListScreen.Y.T0(foldersListScreen, FoldersListScreen.Z[0])).getAdapter()).F(list, new re(22, foldersListScreen));
        return jue.a;
    }
}
