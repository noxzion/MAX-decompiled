package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatController;

/* loaded from: classes.dex */
public final class bra extends l5e implements i26 {
    public final /* synthetic */ PickerChatController X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bra(PickerChatController pickerChatController, Continuation continuation) {
        super(2, continuation);
        this.X = pickerChatController;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        bra braVar = (bra) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        braVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bra(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = PickerChatController.F0;
        ek8.g(this.X.n0(), PickerChatController.G0, null);
        return jue.a;
    }
}
