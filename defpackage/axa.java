package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class axa extends w9b {
    public final /* synthetic */ int J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ axa(View view) {
        super(view);
        this.J0 = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.CharSequence] */
    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        Continuation continuation = null;
        View view = this.a;
        switch (this.J0) {
            case 0:
                TextView textView = (TextView) view;
                ?? A = ((hxa) pg7Var).a.a(textView.getContext());
                textView.setText(A != 0 ? A : "");
                urd.B(new y9(3, null, 20), textView);
                break;
            case 1:
                xsc xscVar = (xsc) pg7Var;
                TextView textView2 = (TextView) view;
                ?? A2 = xscVar.a.a(textView2.getContext());
                textView2.setText(A2 != 0 ? A2 : "");
                urd.B(new f5c(xscVar, continuation, 1), textView2);
                nge ngeVar = nte.a;
                xscVar.c.b(textView2, yq4.b);
                break;
            default:
                break;
        }
    }

    public axa(Context context, int i) {
        this.J0 = i;
        switch (i) {
            case 2:
                n7d n7dVar = new n7d(context, null);
                super(n7dVar);
                n7dVar.setModelItem(new o7d(8, 0, new hge(i8a.D0), null, new hge(i8a.A0), null, null, null, null, 0, null, 1864));
                break;
            default:
                TextView textView = new TextView(context);
                super(textView);
                textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                break;
        }
    }
}
