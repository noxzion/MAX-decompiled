package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.picker.chats.PickerChatsListWidget2;

/* loaded from: classes.dex */
public final class zsa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickerChatsListWidget2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zsa(Continuation continuation, PickerChatsListWidget2 pickerChatsListWidget2) {
        super(2, continuation);
        this.Y = pickerChatsListWidget2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zsa zsaVar = (zsa) n((String) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zsaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zsa zsaVar = new zsa(continuation, this.Y);
        zsaVar.X = obj;
        return zsaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String str = (String) this.X;
        PickerChatsListWidget2 pickerChatsListWidget2 = this.Y;
        f6c f6cVar = (f6c) pickerChatsListWidget2.A0.D().get(0);
        boolean zC0 = h0e.c0(str);
        gra graVar = pickerChatsListWidget2.C0;
        gra graVar2 = pickerChatsListWidget2.B0;
        t93 t93Var = pickerChatsListWidget2.A0;
        if (zC0) {
            if (!hhd.f(f6cVar, graVar2)) {
                ibe ibeVar = pickerChatsListWidget2.w0;
                if (ibeVar != null) {
                    ibeVar.B(pickerChatsListWidget2.o0());
                }
                t93Var.F(graVar);
                t93Var.C(graVar2);
                pickerChatsListWidget2.o0().setRefreshingNext(PickerChatsListWidget2.m0(pickerChatsListWidget2));
                pickerChatsListWidget2.w0 = gp0.l(pickerChatsListWidget2.o0());
            }
        } else if (!hhd.f(f6cVar, graVar)) {
            ibe ibeVar2 = pickerChatsListWidget2.w0;
            if (ibeVar2 != null) {
                ibeVar2.B(pickerChatsListWidget2.o0());
            }
            t93Var.F(graVar2);
            t93Var.C(graVar);
            pickerChatsListWidget2.o0().setRefreshingNext(PickerChatsListWidget2.m0(pickerChatsListWidget2));
            pickerChatsListWidget2.w0 = gp0.l(pickerChatsListWidget2.o0());
        }
        return jue.a;
    }
}
