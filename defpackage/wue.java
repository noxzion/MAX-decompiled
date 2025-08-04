package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import one.me.messages.list.loader.MessageModel;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class wue extends l6c implements mhe {
    public FrameLayout Y;
    public final uw8 a;
    public final RecyclerView b;
    public long c;
    public final x3a o = new x3a(16);
    public final Rect X = new Rect();
    public yq4 Z = yq4.b;

    public wue(uw8 uw8Var, EndlessRecyclerView2 endlessRecyclerView2) {
        this.a = uw8Var;
        this.b = endlessRecyclerView2;
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        super.f(rect, view, recyclerView, x6cVar);
        recyclerView.getClass();
        int iR = RecyclerView.R(view);
        x3a x3aVar = this.o;
        if (iR >= 0) {
            uw8 uw8Var = this.a;
            if (iR < uw8Var.o.f.size()) {
                long j = this.c;
                if (j != 0) {
                    int iJ = uw8Var.J(j);
                    MessageModel messageModelK = uw8Var.K(iJ);
                    Long lValueOf = messageModelK != null ? Long.valueOf(messageModelK.c) : null;
                    if (iJ == iR && (lValueOf == null || lValueOf.longValue() != j)) {
                        rect.top = i().getMeasuredHeight() + rect.top;
                    }
                }
                x3aVar.E(rect, view, recyclerView);
                return;
            }
        }
        x3aVar.E(rect, view, recyclerView);
    }

    @Override // defpackage.l6c
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        int iJ;
        MessageModel messageModelK;
        if (recyclerView.getChildCount() <= 0) {
            return;
        }
        uw8 uw8Var = this.a;
        if (uw8Var.j() <= 0) {
            return;
        }
        long j = this.c;
        if (j == 0 || (iJ = uw8Var.J(j)) == -1) {
            return;
        }
        int i = 0;
        while (true) {
            if (!(i < recyclerView.getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = recyclerView.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            int iR = RecyclerView.R(childAt);
            if (iR == iJ && (messageModelK = uw8Var.K(iR)) != null) {
                if (messageModelK.c != this.c) {
                    View viewI = i();
                    x3a x3aVar = this.o;
                    Rect rect = this.X;
                    x3aVar.x(rect, childAt, iR);
                    int i3 = rect.top;
                    ViewGroup.LayoutParams layoutParams = viewI.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    int i4 = ((marginLayoutParams != null ? marginLayoutParams.topMargin : 0) / 2) + i3;
                    canvas.save();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewI.getLayoutParams();
                    int i5 = marginLayoutParams2.leftMargin;
                    xy6.z(i5, marginLayoutParams2.topMargin, (viewI.getMeasuredWidth() + i5) - marginLayoutParams2.rightMargin, (viewI.getMeasuredHeight() + marginLayoutParams2.topMargin) - marginLayoutParams2.bottomMargin, viewI, this.b);
                    canvas.translate(0.0f, i4);
                    viewI.draw(canvas);
                    canvas.restore();
                }
            }
            i = i2;
        }
    }

    public final View i() {
        FrameLayout frameLayout = this.Y;
        if (frameLayout != null) {
            return frameLayout;
        }
        RecyclerView recyclerView = this.b;
        int measuredWidth = recyclerView.getMeasuredWidth();
        int measuredHeight = recyclerView.getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            return new Space(recyclerView.getContext());
        }
        FrameLayout frameLayout2 = new FrameLayout(recyclerView.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        float f = 8;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        layoutParams.topMargin = iX;
        layoutParams.bottomMargin = iX;
        frameLayout2.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        s59 s59Var = km4.y0;
        gradientDrawable.setColors(s59Var.r(frameLayout2).a().o().a.k);
        frameLayout2.setBackground(gradientDrawable);
        TextView textView = new TextView(recyclerView.getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 17);
        int iX2 = a24.X(f * dh4.c().getDisplayMetrics().density);
        layoutParams2.topMargin = iX2;
        layoutParams2.bottomMargin = iX2;
        textView.setLayoutParams(layoutParams2);
        textView.setTextAlignment(4);
        textView.setTextColor(s59Var.r(textView).a().o().b.b);
        textView.setText(textView.getContext().getString(c7a.k0));
        jp2.f.b(textView, this.Z);
        frameLayout2.addView(textView);
        frameLayout2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), ViewGroup.getChildMeasureSpec(recyclerView.getMeasuredHeight(), 0, frameLayout2.getLayoutParams().height));
        this.Y = frameLayout2;
        return frameLayout2;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        FrameLayout frameLayout = this.Y;
        if (frameLayout != null) {
            Drawable background = frameLayout.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColors(pdaVar.a().o().a.k);
            }
            ((TextView) frameLayout.getChildAt(0)).setTextColor(pdaVar.a().o().b.b);
        }
    }
}
