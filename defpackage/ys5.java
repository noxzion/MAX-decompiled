package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.Continuation;
import one.me.folders.pickerfolders.FoldersPickerScreen;

/* loaded from: classes.dex */
public final class ys5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FoldersPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys5(Continuation continuation, FoldersPickerScreen foldersPickerScreen) {
        super(2, continuation);
        this.Y = foldersPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ys5 ys5Var = (ys5) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ys5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ys5 ys5Var = new ys5(continuation, this.Y);
        ys5Var.X = obj;
        return ys5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = FoldersPickerScreen.w0;
        FoldersPickerScreen foldersPickerScreen = this.Y;
        foldersPickerScreen.getClass();
        ((RecyclerView) foldersPickerScreen.X.T0(foldersPickerScreen, FoldersPickerScreen.w0[1])).invalidate();
        return jue.a;
    }
}
