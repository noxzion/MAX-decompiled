package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.chats.PickerChatsListWidget2;

/* loaded from: classes.dex */
public final class wsa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatsListWidget2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wsa(Continuation continuation, PickerChatsListWidget2 pickerChatsListWidget2) {
        super(2, continuation);
        this.Y = pickerChatsListWidget2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wsa wsaVar = (wsa) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wsaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wsa wsaVar = new wsa(continuation, this.Y);
        wsaVar.X = obj;
        return wsaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        PickerChatsListWidget2 pickerChatsListWidget2 = this.Y;
        boolean zM0 = PickerChatsListWidget2.m0(pickerChatsListWidget2);
        pickerChatsListWidget2.B0.E(list);
        if (pickerChatsListWidget2.getView() != null) {
            pickerChatsListWidget2.o0().setRefreshingNext(zM0);
        }
        return jue.a;
    }
}
