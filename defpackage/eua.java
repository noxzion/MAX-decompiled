package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.members.PickerMembersListWidget;

/* loaded from: classes.dex */
public final class eua extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerMembersListWidget Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eua(Continuation continuation, PickerMembersListWidget pickerMembersListWidget, View view) {
        super(2, continuation);
        this.Y = pickerMembersListWidget;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        eua euaVar = (eua) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        euaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        eua euaVar = new eua(continuation, this.Y, this.Z);
        euaVar.X = obj;
        return euaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        PickerMembersListWidget pickerMembersListWidget = this.Y;
        pickerMembersListWidget.Z.E(list);
        View view = this.Z;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        nl0 nl0Var = pickerMembersListWidget.w0;
        if (viewGroup != null) {
            jjd.f(viewGroup, (View) nl0Var.getValue(), -1);
        }
        pickerMembersListWidget.o0().setVisibility((list == null || (list.isEmpty() ^ true)) ? 0 : 4);
        ((p4a) nl0Var.getValue()).setVisibility((list == null || !list.isEmpty()) ? 4 : 0);
        return jue.a;
    }
}
