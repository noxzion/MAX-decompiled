package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.folders.edit.FolderEditScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class aq5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FolderEditScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq5(FolderEditScreen folderEditScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = folderEditScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        aq5 aq5Var = (aq5) n((dq5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        aq5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        aq5 aq5Var = new aq5(this.Y, continuation);
        aq5Var.X = obj;
        return aq5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        dq5 dq5Var = (dq5) this.X;
        boolean z = dq5Var instanceof bq5;
        dea xdaVar = yda.a;
        FolderEditScreen folderEditScreen = this.Y;
        if (z) {
            FolderEditScreen.l0(folderEditScreen).setTitle(f5a.k);
            k77[] k77VarArr = FolderEditScreen.w0;
            k77 k77Var = k77VarArr[3];
            n0c n0cVar = folderEditScreen.Z;
            ((OneMeButton) n0cVar.T0(folderEditScreen, k77Var)).setVisibility(0);
            ((OneMeButton) n0cVar.T0(folderEditScreen, k77VarArr[3])).setEnabled(((bq5) dq5Var).b);
            FolderEditScreen.l0(folderEditScreen).setRightActions(xdaVar);
        } else {
            if (!(dq5Var instanceof cq5)) {
                throw new NoWhenBranchMatchedException();
            }
            FolderEditScreen.l0(folderEditScreen).setTitle(f5a.l);
            ((OneMeButton) folderEditScreen.Z.T0(folderEditScreen, FolderEditScreen.w0[3])).setVisibility(8);
            nea neaVarL0 = FolderEditScreen.l0(folderEditScreen);
            if (((cq5) dq5Var).c) {
                xdaVar = new xda(new yp5(folderEditScreen, 1));
            }
            neaVarL0.setRightActions(xdaVar);
        }
        return jue.a;
    }
}
