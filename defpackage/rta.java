package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.contacts.PickerContactsListWidget;

/* loaded from: classes.dex */
public final class rta extends l5e implements i26 {
    public final /* synthetic */ PickerContactsListWidget X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rta(PickerContactsListWidget pickerContactsListWidget, Continuation continuation) {
        super(2, continuation);
        this.X = pickerContactsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        rta rtaVar = (rta) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        rtaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rta(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = PickerContactsListWidget.C0;
        PickerContactsListWidget pickerContactsListWidget = this.X;
        z3d.L(pickerContactsListWidget.n0(), new qta(pickerContactsListWidget.n0(), 0));
        return jue.a;
    }
}
