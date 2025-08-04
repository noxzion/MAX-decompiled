package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.chats.PickerChatsListWidget2;

/* loaded from: classes.dex */
public final class xsa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatsListWidget2 Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xsa(Continuation continuation, PickerChatsListWidget2 pickerChatsListWidget2, View view) {
        super(2, continuation);
        this.Y = pickerChatsListWidget2;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xsa xsaVar = (xsa) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xsaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xsa xsaVar = new xsa(continuation, this.Y, this.Z);
        xsaVar.X = obj;
        return xsaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        PickerChatsListWidget2 pickerChatsListWidget2 = this.Y;
        pickerChatsListWidget2.C0.E(list);
        if (pickerChatsListWidget2.getView() != null) {
            pickerChatsListWidget2.o0().setRefreshingNext(false);
        }
        if (hhd.f(pickerChatsListWidget2.b, "all.chat.folder")) {
            View view = this.Z;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            nl0 nl0Var = pickerChatsListWidget2.D0;
            if (viewGroup != null) {
                jjd.f(viewGroup, (View) nl0Var.getValue(), -1);
            }
            pickerChatsListWidget2.o0().setVisibility((list == null || (list.isEmpty() ^ true)) ? 0 : 4);
            ((p4a) nl0Var.getValue()).setVisibility((list == null || !list.isEmpty()) ? 4 : 0);
        }
        return jue.a;
    }
}
