package defpackage;

import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;

/* loaded from: classes2.dex */
public final class mo8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageContextMenuBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo8(Continuation continuation, MessageContextMenuBottomSheet messageContextMenuBottomSheet) {
        super(2, continuation);
        this.Y = messageContextMenuBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mo8 mo8Var = (mo8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mo8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mo8 mo8Var = new mo8(continuation, this.Y);
        mo8Var.X = obj;
        return mo8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        k77[] k77VarArr = MessageContextMenuBottomSheet.d1;
        MessageContextMenuBottomSheet messageContextMenuBottomSheet = this.Y;
        Bundle bundle = messageContextMenuBottomSheet.getArgs().getBundle("actions");
        List listF = bundle != null ? kjd.f(bundle) : null;
        if (listF == null) {
            listF = hw4.a;
        }
        messageContextMenuBottomSheet.a1.E(o23.i0(Collections.singletonList(new qq3(listF)), list));
        return jue.a;
    }
}
