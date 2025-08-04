package defpackage;

import android.text.SpannableString;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class ck3 implements i26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ck3(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        s2e s2eVarQ;
        jue jueVar = jue.a;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (this.a) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                View view = (View) obj2;
                dk3 dk3Var = (dk3) ((cpf) obj3).Y;
                lk3 lk3Var = (lk3) obj4;
                if (!lk3Var.z0) {
                    if (lk3Var.Y == null) {
                        dk3Var.k(jLongValue, view);
                        break;
                    } else {
                        dk3Var.e(jLongValue);
                        break;
                    }
                } else {
                    dk3Var.M();
                    break;
                }
            case 1:
                List list = (List) obj;
                List list2 = (List) obj2;
                k77[] k77VarArr = MediaBarWidget.h1;
                if (list2.size() > list.size()) {
                    ((RecyclerView) obj4).x0(list2.size() - 1);
                }
                if (list.isEmpty() && (!list2.isEmpty())) {
                    MediaBarWidget mediaBarWidget = (MediaBarWidget) obj3;
                    LinearLayout linearLayoutQ0 = mediaBarWidget.q0();
                    if (linearLayoutQ0.isLaidOut() && !linearLayoutQ0.isLayoutRequested()) {
                        MediaBarWidget.n0(mediaBarWidget);
                        break;
                    } else {
                        linearLayoutQ0.addOnLayoutChangeListener(new d18(mediaBarWidget, 0));
                        break;
                    }
                }
                break;
            case 2:
                View view2 = (View) obj;
                x2e x2eVar = (x2e) obj2;
                k77[] k77VarArr2 = MessageWriteWidget.J0;
                jq8 jq8VarP0 = ((MessageWriteWidget) obj3).p0();
                e3e e3eVar = (e3e) obj4;
                e3eVar.o.getClass();
                CharSequence text = jq8VarP0.getText();
                SpannableString spannableStringValueOf = text != null ? SpannableString.valueOf(text) : null;
                int iIntValue = ((Number) jq8VarP0.getMessagePosition().getValue()).intValue();
                if (spannableStringValueOf != null && (s2eVarQ = nu7.q(spannableStringValueOf, iIntValue, x2eVar)) != null) {
                    k77[] k77VarArr3 = MessageWriteWidget.J0;
                    e3eVar.O0.setValue(new r2e(view2, x2eVar));
                    jq8VarP0.post(new n30(spannableStringValueOf.getSpanEnd(s2eVarQ), 12, jq8VarP0));
                    break;
                }
                break;
            default:
                ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                yof yofVar = ((apf) obj4).J0;
                wof wofVar = yofVar instanceof wof ? (wof) yofVar : null;
                if (wofVar != null) {
                    ((zof) obj3).b(wofVar, zBooleanValue);
                    break;
                }
                break;
        }
        return jueVar;
    }
}
