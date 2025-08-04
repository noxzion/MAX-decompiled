package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class xud extends jgd {
    public final Executor X;
    public final k87 Y;
    public er7 Z;
    public final lhd w0;
    public final mod x0;

    public xud(ExecutorService executorService, k87 k87Var) {
        super(executorService);
        this.X = executorService;
        this.Y = k87Var;
        this.w0 = new lhd(29, new gvf(27, this));
        this.x0 = new mod(27, this);
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        return ((pg7) C(i)).getL0();
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int i2 = 16;
        if (i != x5a.r) {
            if (i == gaa.k) {
                return new fx1(viewGroup.getContext(), new e78(0, this.Y, k87.class, "onRecentClearClick", "onRecentClearClick()V", 0, 13));
            }
            if (i != gaa.l) {
                return lhd.o(this.w0, viewGroup.getContext(), i);
            }
            return new rq3(viewGroup.getContext(), this.Z, (ExecutorService) this.X, this.x0);
        }
        Context context = viewGroup.getContext();
        e78 e78Var = new e78(0, this.Y, k87.class, "onFakeSearchClick", "onFakeSearchClick()V", 0, 12);
        TextView textView = new TextView(context);
        textView.setId(x5a.e);
        int iX = a24.X(10 * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(12 * dh4.c().getDisplayMetrics().density);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        layoutParams.topMargin = a24.X(2 * dh4.c().getDisplayMetrics().density);
        textView.setLayoutParams(layoutParams);
        textView.setClipToOutline(true);
        textView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 10.0f));
        textView.setText(context.getString(rhc.v0));
        Drawable drawableB = gq3.b(context, l9a.s);
        ArrayList arrayList = tge.a;
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB, (Drawable) null, (Drawable) null, (Drawable) null);
        textView.setCompoundDrawablePadding(a24.X(8 * dh4.c().getDisplayMetrics().density));
        textView.setPadding(iX2, iX, iX2, iX);
        nte.k.b(textView, yq4.b);
        urd.B(new y9(3, null, 25), textView);
        a24.Z(textView, 300L, new q6(26, e78Var));
        return new rx0(textView, i2);
    }
}
