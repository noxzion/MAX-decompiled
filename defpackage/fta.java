package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatsTabWidget;

/* loaded from: classes.dex */
public final class fta extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ PickerChatsTabWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fta(PickerChatsTabWidget pickerChatsTabWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerChatsTabWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        fta ftaVar = (fta) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        ftaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fta ftaVar = new fta(this.Y, continuation);
        ftaVar.X = ((Boolean) obj).booleanValue();
        return ftaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        k77[] k77VarArr = PickerChatsTabWidget.z0;
        PickerChatsTabWidget pickerChatsTabWidget = this.Y;
        pickerChatsTabWidget.m0().setUserInputEnabled(!z);
        ire.a(pickerChatsTabWidget.l0(), pickerChatsTabWidget.y0);
        pickerChatsTabWidget.l0().setVisibility(z ^ true ? 0 : 8);
        return jue.a;
    }
}
