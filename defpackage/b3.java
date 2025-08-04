package defpackage;

import android.widget.EditText;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.AbstractPickerScreen;

/* loaded from: classes.dex */
public final class b3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ AbstractPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(Continuation continuation, AbstractPickerScreen abstractPickerScreen) {
        super(2, continuation);
        this.Y = abstractPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        b3 b3Var = (b3) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        b3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        b3 b3Var = new b3(continuation, this.Y);
        b3Var.X = obj;
        return b3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        EditText editText;
        wx3.H(obj);
        if (!hhd.f((yra) this.X, yra.a)) {
            throw new NoWhenBranchMatchedException();
        }
        x2a x2aVarQ0 = this.Y.q0();
        if (x2aVarQ0 != null && (editText = x2aVarQ0.getEditText()) != null) {
            editText.setText((CharSequence) null);
        }
        return jue.a;
    }
}
