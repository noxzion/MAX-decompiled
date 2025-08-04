package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.mediatypepicker.MediaTypePickerWidget;

/* loaded from: classes.dex */
public final class gh8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaTypePickerWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh8(Continuation continuation, MediaTypePickerWidget mediaTypePickerWidget) {
        super(2, continuation);
        this.Y = mediaTypePickerWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gh8 gh8Var = (gh8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gh8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gh8 gh8Var = new gh8(continuation, this.Y);
        gh8Var.X = obj;
        return gh8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        eh8 eh8Var = (eh8) this.X;
        k77[] k77VarArr = MediaTypePickerWidget.Y;
        MediaTypePickerWidget mediaTypePickerWidget = this.Y;
        mediaTypePickerWidget.getClass();
        k77 k77Var = MediaTypePickerWidget.Y[2];
        ng8 ng8Var = (ng8) mediaTypePickerWidget.o.getValue();
        eh8Var.getClass();
        ng8Var.setSelected(ah8.a);
        return jue.a;
    }
}
