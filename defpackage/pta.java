package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.contacts.PickerContactsListWidget;

/* loaded from: classes.dex */
public final class pta extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerContactsListWidget Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pta(Continuation continuation, PickerContactsListWidget pickerContactsListWidget, View view) {
        super(2, continuation);
        this.Y = pickerContactsListWidget;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pta ptaVar = (pta) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ptaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pta ptaVar = new pta(continuation, this.Y, this.Z);
        ptaVar.X = obj;
        return ptaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        PickerContactsListWidget pickerContactsListWidget = this.Y;
        pickerContactsListWidget.Y.E(list);
        boolean z = !h0e.c0((CharSequence) pickerContactsListWidget.m0().y0.a.getValue());
        nl0 nl0Var = pickerContactsListWidget.x0;
        if (z) {
            View view = this.Z;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                jjd.f(viewGroup, (View) nl0Var.getValue(), -1);
            }
            pickerContactsListWidget.n0().setVisibility((list == null || (list.isEmpty() ^ true)) ? 0 : 4);
            ((p4a) nl0Var.getValue()).setVisibility((list == null || !list.isEmpty()) ? 4 : 0);
        } else {
            pickerContactsListWidget.n0().setVisibility(0);
            ((p4a) nl0Var.getValue()).setVisibility(4);
        }
        return jue.a;
    }
}
