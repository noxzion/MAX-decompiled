package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.picker.chats.PickerChatsTabWidget2;

/* loaded from: classes.dex */
public final class jta extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ PickerChatsTabWidget2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jta(PickerChatsTabWidget2 pickerChatsTabWidget2, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerChatsTabWidget2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        jta jtaVar = (jta) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        jtaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        jta jtaVar = new jta(this.Y, continuation);
        jtaVar.X = ((Boolean) obj).booleanValue();
        return jtaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean z = this.X;
        PickerChatsTabWidget2 pickerChatsTabWidget2 = this.Y;
        if (z) {
            k77[] k77VarArr = PickerChatsTabWidget2.C0;
            if (pickerChatsTabWidget2.m0().getCurrentItem() != 0) {
                pickerChatsTabWidget2.m0().e(0, false);
            }
        }
        k77[] k77VarArr2 = PickerChatsTabWidget2.C0;
        pickerChatsTabWidget2.m0().setUserInputEnabled(!z);
        ire.a(pickerChatsTabWidget2.l0(), pickerChatsTabWidget2.B0);
        pickerChatsTabWidget2.l0().setVisibility(z ^ true ? 0 : 8);
        return jue.a;
    }
}
