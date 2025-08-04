package defpackage;

import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.folders.edit.FolderEditScreen;
import one.me.folders.picker.FolderMemberPickerScreen;

/* loaded from: classes.dex */
public final class yq5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FolderMemberPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq5(Continuation continuation, FolderMemberPickerScreen folderMemberPickerScreen) {
        super(2, continuation);
        this.Y = folderMemberPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yq5 yq5Var = (yq5) n((uq5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yq5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yq5 yq5Var = new yq5(continuation, this.Y);
        yq5Var.X = obj;
        return yq5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        uq5 uq5Var = (uq5) this.X;
        if (!(uq5Var instanceof uq5)) {
            throw new NoWhenBranchMatchedException();
        }
        k77[] k77VarArr = FolderMemberPickerScreen.C0;
        FolderMemberPickerScreen folderMemberPickerScreen = this.Y;
        folderMemberPickerScreen.getClass();
        k77[] k77VarArr2 = FolderMemberPickerScreen.C0;
        k77 k77Var = k77VarArr2[1];
        jr jrVar = folderMemberPickerScreen.B0;
        if (!h0e.c0((String) jrVar.a(folderMemberPickerScreen))) {
            sgc router = folderMemberPickerScreen.getRouter();
            k77 k77Var2 = k77VarArr2[1];
            Object objG = router.g((String) jrVar.a(folderMemberPickerScreen));
            gr5 gr5Var = objG instanceof gr5 ? (gr5) objG : null;
            if (gr5Var != null) {
                Set set = uq5Var.a;
                rq5 rq5VarM0 = ((FolderEditScreen) gr5Var).m0();
                rq5VarM0.G0.o1(rq5VarM0, rq5.H0[1], xs7.D(rq5VarM0.a, ((n3a) rq5VarM0.o).b(), ru3.b, new kq5(rq5VarM0, set, null)));
            }
        }
        folderMemberPickerScreen.getRouter().C();
        return jue.a;
    }
}
