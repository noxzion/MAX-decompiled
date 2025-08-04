package defpackage;

import android.view.GestureDetector;
import one.me.chats.picker.PickerChatController;

/* loaded from: classes.dex */
public final /* synthetic */ class tqa implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PickerChatController b;

    public /* synthetic */ tqa(PickerChatController pickerChatController, int i) {
        this.a = i;
        this.b = pickerChatController;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        int i = 0;
        PickerChatController pickerChatController = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = PickerChatController.F0;
                xra xraVarO0 = pickerChatController.o0();
                tra traVar = xra.J0;
                xraVarO0.F0.K(0);
                return jueVar;
            case 1:
                k77[] k77VarArr2 = PickerChatController.F0;
                nea neaVar = new nea(pickerChatController.getContext(), 6);
                neaVar.setId(f2a.j);
                neaVar.setTransitionName(neaVar.getContext().getString(h2a.q));
                neaVar.setTitle(h2a.b0);
                neaVar.setForm(fea.a);
                neaVar.setLeftActions(new vda(new e98(14, pickerChatController)));
                return neaVar;
            case 2:
                k77[] k77VarArr3 = PickerChatController.F0;
                x2a x2aVar = new x2a(pickerChatController.getContext(), null);
                x2aVar.getEditText().setHint(h2a.a0);
                x2aVar.setCallback(new b2b(pickerChatController, x2aVar, false, 29));
                x2aVar.getEditText().addTextChangedListener(new z2(8, pickerChatController));
                return x2aVar;
            case 3:
                k77[] k77VarArr4 = PickerChatController.F0;
                jq8 jq8Var = new jq8(pickerChatController.getContext());
                jq8Var.setId(f2a.e0);
                g33 g33Var = new g33(pickerChatController, 4, jq8Var);
                jq8Var.setInputHint(h2a.Z);
                GestureDetector gestureDetector = new GestureDetector(jq8Var.getContext(), g33Var);
                jq8Var.setRightOuterIconActionState(cq8.a);
                jq8Var.setRightOuterIconTouchListener(new cg3(gestureDetector, 7));
                jq8Var.setLeftInnerIconTouchListener(xie.a(jq8Var.getContext(), new tqa(pickerChatController, i)));
                return jq8Var;
            case 4:
                return pickerChatController.D0;
            default:
                k77[] k77VarArr5 = PickerChatController.F0;
                pickerChatController.o0().F0.K(4);
                ek8.g(pickerChatController.n0(), PickerChatController.G0, null);
                ((jq8) pickerChatController.y0.getValue()).setLeftIcon(phc.Z0);
                return jueVar;
        }
    }
}
