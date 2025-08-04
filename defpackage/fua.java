package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.members.PickerMembersListWidget;

/* loaded from: classes.dex */
public final class fua extends l5e implements i26 {
    public final /* synthetic */ PickerMembersListWidget X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fua(PickerMembersListWidget pickerMembersListWidget, Continuation continuation) {
        super(2, continuation);
        this.X = pickerMembersListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fua fuaVar = (fua) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fuaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fua(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = PickerMembersListWidget.B0;
        this.X.o0().Y();
        return jue.a;
    }
}
