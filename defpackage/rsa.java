package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatsListWidget;

/* loaded from: classes.dex */
public final class rsa extends l5e implements i26 {
    public final /* synthetic */ PickerChatsListWidget X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rsa(PickerChatsListWidget pickerChatsListWidget, Continuation continuation) {
        super(2, continuation);
        this.X = pickerChatsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rsa rsaVar = (rsa) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        rsaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rsa(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = PickerChatsListWidget.A0;
        this.X.n0().Y();
        return jue.a;
    }
}
