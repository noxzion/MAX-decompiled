package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatsTabWidget;

/* loaded from: classes.dex */
public final class dta extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatsTabWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dta(PickerChatsTabWidget pickerChatsTabWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerChatsTabWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dta dtaVar = (dta) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dtaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dta dtaVar = new dta(this.Y, continuation);
        dtaVar.X = obj;
        return dtaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        PickerChatsTabWidget pickerChatsTabWidget = this.Y;
        pickerChatsTabWidget.Z.i(list);
        pickerChatsTabWidget.x0.M(list);
        return jue.a;
    }
}
