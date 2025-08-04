package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes.dex */
public final class ev4 extends chd {
    public final ShapeDrawable J0;
    public final OneMeDraweeView K0;
    public final ebc L0;
    public final int M0;
    public hx1 N0;

    public ev4(Context context, ShapeDrawable shapeDrawable, gw2 gw2Var) {
        float f = 36;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        frameLayout.setPadding(iX, iX, iX, iX);
        OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(context);
        oneMeDraweeView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        ((y66) oneMeDraweeView.getHierarchy()).h(jlc.h);
        frameLayout.addView(oneMeDraweeView);
        super(frameLayout);
        this.J0 = shapeDrawable;
        View childAt = frameLayout.getChildAt(0);
        Continuation continuation = null;
        this.K0 = childAt instanceof OneMeDraweeView ? (OneMeDraweeView) childAt : null;
        this.L0 = bm3.C(new cc3(context, 3));
        this.M0 = a24.X(24 * dh4.c().getDisplayMetrics().density);
        urd.B(new z9(this, context, continuation, 11), frameLayout);
        a24.Z(frameLayout, 300L, new ub(this, gw2Var, 27));
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) throws InterruptedException, IOException {
        hx1 hx1Var = (hx1) pg7Var;
        this.N0 = hx1Var;
        String str = hx1Var.X;
        ebc ebcVar = this.L0;
        OneMeDraweeView oneMeDraweeView = this.K0;
        if (str != null) {
            if (oneMeDraweeView != null) {
                oneMeDraweeView.setVisibility(0);
            }
            if (oneMeDraweeView != null) {
                tr6 tr6VarB = tr6.b(str);
                int i = OneMeDraweeView.F0;
                oneMeDraweeView.o(tr6VarB, null);
            }
            String str2 = hx1Var.Y;
            if (str2 != null) {
                br7 br7Var = (br7) ebcVar.getValue();
                ek8.d((ViewGroup) this.a, br7Var, -1);
                br7Var.setVisibility(0);
                int i2 = this.M0;
                boolean zF = br7Var.f(i2, i2, str2);
                if (oneMeDraweeView != null) {
                    oneMeDraweeView.setVisibility(zF ? 0 : 8);
                }
                br7Var.setOnFirstFrameListener(new r34(10, this));
            } else if (ebcVar.a()) {
                br7 br7Var2 = (br7) ebcVar.getValue();
                br7Var2.c();
                br7Var2.setVisibility(8);
            }
        } else {
            if (oneMeDraweeView != null) {
                oneMeDraweeView.setVisibility(0);
            }
            if (oneMeDraweeView != null) {
                oneMeDraweeView.setImageResource(hx1Var.w0);
            }
            if (ebcVar.a()) {
                br7 br7Var3 = (br7) ebcVar.getValue();
                br7Var3.c();
                br7Var3.setVisibility(8);
            }
        }
        F(hx1Var.c);
    }

    public final void F(boolean z) {
        View view = this.a;
        ((ViewGroup) view).setBackground(z ? this.J0 : null);
        OneMeDraweeView oneMeDraweeView = this.K0;
        if (oneMeDraweeView != null) {
            s59 s59Var = km4.y0;
            oneMeDraweeView.setImageTintList(ColorStateList.valueOf(z ? s59Var.r(view).getIcon().f : s59Var.r(view).getIcon().i));
        }
    }
}
