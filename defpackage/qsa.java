package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatsListWidget;

/* loaded from: classes.dex */
public final class qsa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsa(PickerChatsListWidget pickerChatsListWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerChatsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qsa qsaVar = (qsa) n((wia) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qsaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qsa qsaVar = new qsa(this.Y, continuation);
        qsaVar.X = obj;
        return qsaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wia wiaVar = (wia) this.X;
        PickerChatsListWidget pickerChatsListWidget = this.Y;
        PickerChatsListWidget.m0(pickerChatsListWidget, wiaVar, pickerChatsListWidget.z0);
        return jue.a;
    }
}
