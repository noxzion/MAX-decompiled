package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.ActChatPickerCompat;
import one.me.chats.picker.PickerChatController;

/* loaded from: classes.dex */
public final class vqa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatController Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqa(PickerChatController pickerChatController, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerChatController;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vqa vqaVar = (vqa) n((w03) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vqaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vqa vqaVar = new vqa(this.Y, continuation);
        vqaVar.X = obj;
        return vqaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (!(((w03) this.X) instanceof w03)) {
            throw new NoWhenBranchMatchedException();
        }
        PickerChatController pickerChatController = this.Y;
        sgc sgcVar = pickerChatController.C0;
        if (sgcVar != null && sgcVar.n()) {
            pickerChatController.o0().F0.K(1);
        }
        pickerChatController.D0.m();
        im imVarRequireActivity = pickerChatController.requireActivity();
        ActChatPickerCompat actChatPickerCompat = imVarRequireActivity instanceof ActChatPickerCompat ? (ActChatPickerCompat) imVarRequireActivity : null;
        if (actChatPickerCompat != null) {
            List<i22> listS0 = o23.s0(((Map) pickerChatController.o0().w0.a.getValue()).values());
            k77 k77Var = PickerChatController.F0[2];
            String str = (String) pickerChatController.X.a(pickerChatController);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (i22 i22Var : listS0) {
                arrayList.add(Long.valueOf(i22Var.a));
                arrayList2.add(Long.valueOf(i22Var.b.a));
            }
            xs7.E(xs7.A(actChatPickerCompat), ((n3a) ((pae) actChatPickerCompat.O0.getValue())).b(), null, new w5(actChatPickerCompat, (t52) tp2.a.getAccessor().c(t52.class), arrayList, arrayList2, str, null), 2);
        } else {
            pickerChatController.getRouter().B(pickerChatController);
        }
        return jue.a;
    }
}
