package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatsListWidget;

/* loaded from: classes.dex */
public final class ssa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ssa(PickerChatsListWidget pickerChatsListWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = pickerChatsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ssa ssaVar = (ssa) n((tra) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ssaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ssa ssaVar = new ssa(this.Y, continuation);
        ssaVar.X = obj;
        return ssaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        tra traVar = (tra) this.X;
        PickerChatsListWidget pickerChatsListWidget = this.Y;
        f6c f6cVar = (f6c) o23.V(pickerChatsListWidget.x0.D());
        String str = traVar.a;
        gra graVar = pickerChatsListWidget.y0;
        gra graVar2 = pickerChatsListWidget.z0;
        t93 t93Var = pickerChatsListWidget.x0;
        if (str == null || h0e.c0(str)) {
            if (f6cVar != graVar) {
                ibe ibeVar = pickerChatsListWidget.o;
                if (ibeVar != null) {
                    ibeVar.B(pickerChatsListWidget.n0());
                }
                t93Var.F(graVar2);
                t93Var.C(graVar);
                pickerChatsListWidget.o = gp0.l(pickerChatsListWidget.n0());
            }
        } else if (f6cVar != graVar2) {
            ibe ibeVar2 = pickerChatsListWidget.o;
            if (ibeVar2 != null) {
                ibeVar2.B(pickerChatsListWidget.n0());
            }
            t93Var.F(graVar);
            t93Var.C(graVar2);
            pickerChatsListWidget.o = gp0.l(pickerChatsListWidget.n0());
        }
        return jue.a;
    }
}
