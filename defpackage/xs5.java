package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.folders.pickerfolders.FoldersPickerScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class xs5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FoldersPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs5(Continuation continuation, FoldersPickerScreen foldersPickerScreen) {
        super(2, continuation);
        this.Y = foldersPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xs5 xs5Var = (xs5) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xs5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xs5 xs5Var = new xs5(continuation, this.Y);
        xs5Var.X = obj;
        return xs5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        k77[] k77VarArr = FoldersPickerScreen.w0;
        FoldersPickerScreen foldersPickerScreen = this.Y;
        foldersPickerScreen.getClass();
        if (list == null || !list.isEmpty()) {
            foldersPickerScreen.o.F(list, new oc4(21, foldersPickerScreen));
        } else {
            View view = foldersPickerScreen.getView();
            ConstraintLayout constraintLayout = view instanceof ConstraintLayout ? (ConstraintLayout) view : null;
            if (constraintLayout != null) {
                k77 k77Var = FoldersPickerScreen.w0[4];
                p4a p4aVar = (p4a) foldersPickerScreen.Z.getValue();
                re3 re3Var = new re3(0, -2);
                re3Var.i = 0;
                re3Var.e = 0;
                re3Var.h = 0;
                re3Var.l = 0;
                jjd.e(constraintLayout, p4aVar, re3Var);
            }
            k77[] k77VarArr2 = FoldersPickerScreen.w0;
            ((RecyclerView) foldersPickerScreen.X.T0(foldersPickerScreen, k77VarArr2[1])).setVisibility(8);
            ((OneMeButton) foldersPickerScreen.Y.T0(foldersPickerScreen, k77VarArr2[3])).setVisibility(8);
        }
        return jue.a;
    }
}
