package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class op5 extends jgd {
    public final np5 X;

    public op5(ExecutorService executorService, np5 np5Var) {
        super(executorService);
        this.X = np5Var;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: H */
    public final void r(chd chdVar, int i) {
        int iL = l(i) & 536870911;
        boolean zG = x87.G(iL, 1);
        np5 np5Var = this.X;
        if (zG) {
            xp5 xp5Var = (xp5) chdVar;
            xp5Var.A((wp5) ((pg7) C(i)));
            xp5Var.K0 = np5Var;
        } else if (x87.G(iL, 8)) {
            a24.Z(((qp5) chdVar).a, 300L, new d5(27, np5Var));
        } else {
            if (!x87.G(iL, 4)) {
                super.r(chdVar, i);
                return;
            }
            zq5 zq5Var = (zq5) chdVar;
            tq5 tq5Var = (tq5) ((pg7) C(i));
            zq5Var.A(tq5Var);
            ((hy1) zq5Var.a).setOnTrailClick(new ub(np5Var, 28, tq5Var));
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int i2 = 536870911 & i;
        if (x87.G(i2, 1)) {
            return new xp5(viewGroup);
        }
        if (x87.G(i2, 4)) {
            hy1 hy1Var = new hy1(viewGroup.getContext());
            zq5 zq5Var = new zq5(hy1Var);
            hy1Var.setTrail(phc.x);
            return zq5Var;
        }
        Continuation continuation = null;
        if (!x87.G(i2, 2)) {
            if (!x87.G(i2, 8)) {
                throw new IllegalArgumentException(rf0.f(i, "Unknown view type ", "!"));
            }
            OneMeButton oneMeButton = new OneMeButton(viewGroup.getContext(), null);
            qp5 qp5Var = new qp5(oneMeButton);
            oneMeButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            oneMeButton.setGravity(17);
            oneMeButton.setSize(v0a.c);
            oneMeButton.setMode(u0a.c);
            oneMeButton.setAppearance(s0a.b);
            oneMeButton.setText(f5a.i);
            return qp5Var;
        }
        vz0 vz0Var = new vz0(0, this.X, np5.class, "onAddChatsClick", "onAddChatsClick()V", 0, 25);
        Context context = viewGroup.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setImageResource(zhc.g);
        TextView textView = new TextView(context);
        nte.i.b(textView, yq4.b);
        textView.setText(f5a.g);
        urd.B(new od1(appCompatImageView, textView, continuation, 3), frameLayout);
        float f = 24;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), 8388627);
        float f2 = 18;
        layoutParams2.leftMargin = a24.X(dh4.c().getDisplayMetrics().density * f2);
        layoutParams2.rightMargin = a24.X(dh4.c().getDisplayMetrics().density * f2);
        float f3 = 12;
        layoutParams2.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
        layoutParams2.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
        frameLayout.addView(appCompatImageView, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2, 8388627);
        layoutParams3.leftMargin = me4.c(f, dh4.c().getDisplayMetrics().density, a24.X(f2 * dh4.c().getDisplayMetrics().density) * 2);
        layoutParams3.rightMargin = a24.X(f3 * dh4.c().getDisplayMetrics().density);
        frameLayout.addView(textView, layoutParams3);
        fp5 fp5Var = new fp5(frameLayout);
        a24.Z(frameLayout, 300L, new q6(10, vz0Var));
        return fp5Var;
    }
}
