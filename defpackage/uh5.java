package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uh5 extends w9b {
    public final AppCompatEditText J0;
    public final t97 K0;

    public uh5(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        super(linearLayout);
        AppCompatEditText appCompatEditText = new AppCompatEditText(context, null);
        appCompatEditText.setId(tpb.profile_edit_first_name_field);
        appCompatEditText.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        float f = 12;
        float f2 = 16;
        appCompatEditText.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f2));
        appCompatEditText.setSingleLine(true);
        nte.k.b(appCompatEditText, yq4.b);
        appCompatEditText.setHint(appCompatEditText.getResources().getText(i8a.g0));
        appCompatEditText.setClipToOutline(true);
        appCompatEditText.setOutlineProvider(new eu3(a24.X(f2 * dh4.c().getDisplayMetrics().density)));
        appCompatEditText.setInputType(appCompatEditText.getInputType() | 16384);
        this.J0 = appCompatEditText;
        this.K0 = ez3.O(3, new cc3(context, 8));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(appCompatEditText);
        urd.B(new z9(this, (Continuation) null, 12), linearLayout);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        th5 th5Var = (th5) pg7Var;
        String str = th5Var.a;
        if (str != null) {
            this.J0.setText(str);
        }
        F(th5Var.b);
    }

    public final void F(r33 r33Var) {
        t97 t97Var = this.K0;
        if (t97Var.a() || r33Var != null) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) t97Var.getValue();
            appCompatTextView.setVisibility(r33Var != null ? 0 : 8);
            appCompatTextView.setText(r33Var != null ? r33Var.a(appCompatTextView.getContext()) : null);
            jjd.f((ViewGroup) this.a, appCompatTextView, null);
        }
    }
}
