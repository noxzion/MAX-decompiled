package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatController;

/* loaded from: classes.dex */
public final class yqa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatController Y;
    public final /* synthetic */ LinearLayout Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqa(PickerChatController pickerChatController, LinearLayout linearLayout, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerChatController;
        this.Z = linearLayout;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yqa yqaVar = (yqa) n((Set) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yqaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yqa yqaVar = new yqa(this.Y, this.Z, continuation);
        yqaVar.X = obj;
        return yqaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int size = ((Set) this.X).size();
        PickerChatController pickerChatController = this.Y;
        boolean z = ((View) pickerChatController.y0.getValue()).getVisibility() == 0;
        nl0 nl0Var = pickerChatController.y0;
        i80 i80Var = pickerChatController.z0;
        LinearLayout linearLayout = this.Z;
        if (!z && size > 0) {
            ire.a(linearLayout, i80Var);
            if (nl0Var.a()) {
                ((View) nl0Var.getValue()).setVisibility(0);
            }
        } else if (z && size == 0) {
            ire.a(linearLayout, i80Var);
            at7.z(nl0Var);
            sgc sgcVar = pickerChatController.C0;
            if (sgcVar == null || !sgcVar.n()) {
                int i = e87.a;
                if (e87.b(e87.c)) {
                    pickerChatController.D0.m();
                }
            } else {
                pickerChatController.o0().F0.K(1);
            }
        }
        return jue.a;
    }
}
