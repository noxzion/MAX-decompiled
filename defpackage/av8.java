package defpackage;

import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class av8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av8(Continuation continuation, MessageWriteWidget messageWriteWidget) {
        super(2, continuation);
        this.Y = messageWriteWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        av8 av8Var = (av8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        av8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        av8 av8Var = new av8(continuation, this.Y);
        av8Var.X = obj;
        return av8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        x2e x2eVar = (x2e) this.X;
        int i = x2eVar.Z;
        jue jueVar = jue.a;
        jue jueVar2 = null;
        MessageWriteWidget messageWriteWidget = this.Y;
        if (i == 3) {
            k77[] k77VarArr = MessageWriteWidget.J0;
            nu8 nu8VarU0 = messageWriteWidget.u0();
            CharSequence charSequenceK = x2eVar.k();
            k77[] k77VarArr2 = nu8.Z0;
            nu8VarU0.B(charSequenceK, false);
            messageWriteWidget.p0().setText(null);
        } else {
            k77[] k77VarArr3 = MessageWriteWidget.J0;
            e3e e3eVarV0 = messageWriteWidget.v0();
            e3eVarV0.getClass();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(x2eVar.k().toString());
            int i2 = s2e.X;
            z2e z2eVar = new z2e(e3eVarV0, 0);
            spannableStringBuilder.toString();
            spannableStringBuilder.setSpan(new s2e(e3eVarV0.c, x2eVar, z2eVar), 0, spannableStringBuilder.length(), 17);
            CharSequence charSequenceB = ((w6a) e3eVarV0.E0.getValue()).b(spannableStringBuilder, new fp8(x2eVar.a, null, ep8.a, 0, spannableStringBuilder.length(), null), false, true);
            nu7 nu7Var = messageWriteWidget.v0().o;
            jq8 jq8VarP0 = messageWriteWidget.p0();
            nu7Var.getClass();
            int iIntValue = ((Number) jq8VarP0.getMessagePosition().getValue()).intValue();
            CharSequence text = jq8VarP0.getText();
            SpannableString spannableStringValueOf = text != null ? SpannableString.valueOf(text) : null;
            s2e s2eVarQ = spannableStringValueOf != null ? nu7.q(spannableStringValueOf, iIntValue, x2eVar) : null;
            hq8 hq8Var = jq8VarP0.c;
            if (spannableStringValueOf != null && s2eVarQ != null) {
                int spanStart = spannableStringValueOf.getSpanStart(s2eVarQ);
                int spanEnd = spannableStringValueOf.getSpanEnd(s2eVarQ);
                Editable text2 = hq8Var.getText();
                if (text2 != null) {
                    text2.replace(spanStart, spanEnd, charSequenceB, 0, charSequenceB.length());
                }
                Editable text3 = hq8Var.getText();
                if (text3 == null) {
                    jq8VarP0.setText(" ");
                } else {
                    text3.append((CharSequence) " ");
                }
                jueVar2 = jueVar;
            }
            if (jueVar2 == null) {
                int length = x2eVar.X.length();
                Editable text4 = hq8Var.getText();
                if (text4 != null) {
                    int iMax = Math.max(hq8Var.getSelectionStart(), 0);
                    text4.replace(Math.max(iMax - length, 0), iMax, charSequenceB, 0, charSequenceB.length());
                }
                Editable text5 = hq8Var.getText();
                if (text5 == null) {
                    jq8VarP0.setText(" ");
                } else {
                    text5.append((CharSequence) " ");
                }
            }
        }
        return jueVar;
    }
}
