package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class lea {
    public final /* synthetic */ nea a;

    public lea(nea neaVar) {
        this.a = neaVar;
    }

    public final void a() {
        nea neaVar = this.a;
        neaVar.J0 = true;
        neaVar.setPadding(0, neaVar.getPaddingTop(), a24.X(12 * dh4.c().getDisplayMetrics().density), neaVar.getPaddingBottom());
        View view = neaVar.G0;
        if (view instanceof raa) {
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginEnd(0);
                view.setLayoutParams(marginLayoutParams);
            }
            View view2 = neaVar.F0;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        neaVar.y0.setVisibility(8);
        t97 t97Var = neaVar.z0;
        if (t97Var.a()) {
            ((ddd) t97Var.getValue()).setVisibility(8);
        }
        t97 t97Var2 = neaVar.A0;
        if (t97Var2.a()) {
            ((mz9) t97Var2.getValue()).setVisibility(8);
        }
        t97 t97Var3 = neaVar.B0;
        if (t97Var3.a()) {
            ((ImageView) t97Var3.getValue()).setVisibility(8);
        }
        OneMeButton oneMeButton = neaVar.E0;
        if (oneMeButton != null) {
            oneMeButton.setVisibility(8);
        }
    }
}
