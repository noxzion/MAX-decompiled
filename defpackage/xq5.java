package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.folders.picker.FolderMemberPickerScreen;

/* loaded from: classes.dex */
public final class xq5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ FolderMemberPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq5(Continuation continuation, FolderMemberPickerScreen folderMemberPickerScreen) {
        super(2, continuation);
        this.Y = folderMemberPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xq5 xq5Var = (xq5) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xq5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xq5 xq5Var = new xq5(continuation, this.Y);
        xq5Var.X = obj;
        return xq5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = !((Set) this.X).isEmpty();
        FolderMemberPickerScreen folderMemberPickerScreen = this.Y;
        if (z) {
            k77[] k77VarArr = FolderMemberPickerScreen.C0;
            folderMemberPickerScreen.t0().setRightActions(new xda(new ty0(4, folderMemberPickerScreen)));
        } else {
            k77[] k77VarArr2 = FolderMemberPickerScreen.C0;
            folderMemberPickerScreen.t0().setRightActions(yda.a);
        }
        return jue.a;
    }
}
