package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.chats.PickerChatsTabWidget2;

/* loaded from: classes.dex */
public final class hta extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatsTabWidget2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hta(PickerChatsTabWidget2 pickerChatsTabWidget2, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerChatsTabWidget2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hta htaVar = (hta) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        htaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hta htaVar = new hta(this.Y, continuation);
        htaVar.X = obj;
        return htaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        PickerChatsTabWidget2 pickerChatsTabWidget2 = this.Y;
        pickerChatsTabWidget2.y0.i(list);
        pickerChatsTabWidget2.A0.M(list);
        return jue.a;
    }
}
