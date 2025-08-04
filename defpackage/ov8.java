package defpackage;

import android.content.Context;
import android.text.Editable;
import android.widget.EditText;
import java.util.NoSuchElementException;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class ov8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ov8 ov8Var = (ov8) n((aa) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ov8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ov8 ov8Var = new ov8(continuation, this.Y);
        ov8Var.X = obj;
        return ov8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        EditText editText;
        Editable text;
        wce wceVarE;
        wce wceVarE2;
        wx3.H(obj);
        aa aaVar = (aa) this.X;
        k77[] k77VarArr = MessageWriteWidget.J0;
        MessageWriteWidget messageWriteWidget = this.Y;
        messageWriteWidget.p0().requestFocus();
        tu7 tu7Var = messageWriteWidget.E0;
        if (tu7Var != null) {
            int i = aaVar.a;
            String str = aaVar.c;
            if (str != null && (text = (editText = tu7Var.a).getText()) != null && text.length() != 0) {
                int i2 = aaVar.b;
                lf7[] lf7VarArr = (lf7[]) text.getSpans(i, i2, lf7.class);
                if (lf7VarArr != null && lf7VarArr.length != 0) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= lf7VarArr.length) {
                            break;
                        }
                        int i4 = i3 + 1;
                        try {
                            lf7 lf7Var = lf7VarArr[i3];
                            int spanStart = text.getSpanStart(lf7Var);
                            int spanEnd = text.getSpanEnd(lf7Var);
                            if (spanStart == i && spanEnd == i2) {
                                text.removeSpan(lf7Var);
                                if (editText.isInEditMode()) {
                                    wceVarE2 = db4.e0;
                                } else {
                                    Context context = editText.getContext();
                                    r7e r7eVar = wce.a0;
                                    wceVarE2 = fja.E(context);
                                }
                                lf7 lf7Var2 = new lf7(str, wceVarE2.k);
                                lf7Var2.c = null;
                                pa2.L(text, lf7Var2, i, i2);
                            } else {
                                i3 = i4;
                            }
                        } catch (ArrayIndexOutOfBoundsException e) {
                            throw new NoSuchElementException(e.getMessage());
                        }
                    }
                } else {
                    if (editText.isInEditMode()) {
                        wceVarE = db4.e0;
                    } else {
                        Context context2 = editText.getContext();
                        r7e r7eVar2 = wce.a0;
                        wceVarE = fja.E(context2);
                    }
                    lf7 lf7Var3 = new lf7(str, wceVarE.k);
                    lf7Var3.c = null;
                    pa2.L(text, lf7Var3, i, i2);
                }
            }
        }
        return jue.a;
    }
}
