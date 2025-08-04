package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ri2 extends w9b {
    public final mda J0;
    public final t97 K0;

    public ri2(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        super(linearLayout);
        mda mdaVar = new mda(context);
        mdaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        mdaVar.setBackgroundColorAttr(Integer.valueOf(j9a.b));
        mdaVar.setHintColorAttr(j9a.M);
        mdaVar.setClipToOutline(true);
        mdaVar.setOutlineProvider(new eu3(a24.X(16 * dh4.c().getDisplayMetrics().density)));
        this.J0 = mdaVar;
        this.K0 = ez3.O(3, new b5(context, 28));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(mdaVar);
        linearLayout.setBackground(null);
        urd.B(new z9(this, (Continuation) null, 3), linearLayout);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        qi2 qi2Var = (qi2) pg7Var;
        mge mgeVar = qi2Var.b;
        mgeVar.getClass();
        CharSequence charSequenceB = mgeVar.b(this.a.getContext().getResources());
        if (charSequenceB == null) {
            charSequenceB = "";
        }
        String string = charSequenceB.toString();
        mda mdaVar = this.J0;
        mdaVar.setHint(string);
        mdaVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(qi2Var.o)});
        String str = qi2Var.a;
        if (str != null) {
            mdaVar.setText(str);
        }
        F(qi2Var.c);
    }

    public final void F(r33 r33Var) {
        t97 t97Var = this.K0;
        if (t97Var.a() || r33Var != null) {
            TextView textView = (TextView) t97Var.getValue();
            textView.setVisibility(r33Var != null ? 0 : 8);
            textView.setText(r33Var != null ? r33Var.a(textView.getContext()) : null);
            jjd.f((ViewGroup) this.a, textView, -1);
        }
    }
}
