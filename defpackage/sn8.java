package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class sn8 extends ViewGroup {
    public final t97 A0;
    public long B0;
    public final RectF C0;
    public u16 D0;
    public boolean a;
    public final int b;
    public final int c;
    public final int o;
    public final int w0;
    public final int x0;
    public View y0;
    public View z0;

    public sn8(Context context) {
        super(context);
        this.b = a24.X(32 * dh4.c().getDisplayMetrics().density);
        float f = 6;
        this.c = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.o = a24.X(f * dh4.c().getDisplayMetrics().density);
        this.w0 = a24.X(38 * dh4.c().getDisplayMetrics().density);
        this.x0 = a24.X(2 * dh4.c().getDisplayMetrics().density);
        this.A0 = xv8.a.getAccessor().d(jr0.class);
        setClipToPadding(false);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setWillNotDraw(false);
        this.C0 = new RectF();
    }

    private final jr0 getBubbleUiOptions() {
        return (jr0) this.A0.getValue();
    }

    public final int a(int i, rn8 rn8Var) {
        if (this.a) {
            i -= this.w0;
        }
        return i - (rn8Var.getMarginEnd() + (getPaddingEnd() + (getPaddingStart() + rn8Var.getMarginStart())));
    }

    public final long getAvatarId() {
        return this.B0;
    }

    public final View getContentView$message_list_release() {
        return this.y0;
    }

    public final int getContentViewTopMargin() {
        View view = this.y0;
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    public final int getMaxAvailableWidth$message_list_release() {
        View view = this.z0;
        View view2 = this.y0;
        if (view != null && view.getVisibility() == 0) {
            return a(getMeasuredWidth(), (rn8) view.getLayoutParams());
        }
        if (view2 == null) {
            return getMeasuredWidth();
        }
        return a(getMeasuredWidth(), (rn8) view2.getLayoutParams());
    }

    public final boolean getOffsetBubbleByAvatar() {
        return this.a;
    }

    public final u16 getOnAvatarClickListener$message_list_release() {
        return this.D0;
    }

    public final View getOutsideBubbleView$message_list_release() {
        return this.z0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int marginEnd;
        View view = this.y0;
        if (view != null) {
            int paddingStart = getPaddingStart();
            rn8 rn8Var = (rn8) view.getLayoutParams();
            if (rn8Var.a) {
                if (this.a) {
                    paddingStart += this.b + this.o;
                }
                marginEnd = rn8Var.getMarginStart() + paddingStart;
            } else {
                int measuredWidth = i3 - view.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                marginEnd = (measuredWidth - (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd() : 0)) - getPaddingEnd();
            }
            int i5 = ((ViewGroup.MarginLayoutParams) rn8Var).topMargin;
            n1g.D(view, marginEnd, i5, 0, 12);
            View view2 = this.z0;
            if (view2 == null || view2.getVisibility() != 0) {
                return;
            }
            n1g.D(view2, marginEnd, view.getMeasuredHeight() + i5 + this.x0, 0, 12);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int iMax;
        if (this.a) {
            int i4 = this.b;
            i3 = this.c;
            iMax = i4 + i3;
        } else {
            i3 = 0;
            iMax = 0;
        }
        int defaultSize = View.getDefaultSize(getSuggestedMinimumWidth(), i);
        View view = this.y0;
        if (view != null) {
            View view2 = this.z0;
            int i5 = (view2 == null || view2.getVisibility() != 0) ? Integer.MIN_VALUE : 1073741824;
            rn8 rn8Var = (rn8) view.getLayoutParams();
            int iA = a(defaultSize, rn8Var);
            int iIntValue = ((Number) ((p0a) getBubbleUiOptions()).d.getValue()).intValue();
            if (iIntValue <= iA) {
                iA = iIntValue;
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(iA, i5), i2);
            iMax = Math.max(iMax + i3, view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) rn8Var).topMargin + ((ViewGroup.MarginLayoutParams) rn8Var).bottomMargin);
            if (view2 != null && view2.getVisibility() == 0) {
                rn8 rn8Var2 = (rn8) view2.getLayoutParams();
                int iA2 = a(defaultSize, rn8Var2);
                int iIntValue2 = ((Number) ((p0a) getBubbleUiOptions()).d.getValue()).intValue();
                if (iIntValue2 <= iA2) {
                    iA2 = iIntValue2;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(iA2, 1073741824), i2);
                iMax = view2.getMeasuredHeight() + this.x0 + ((ViewGroup.MarginLayoutParams) rn8Var2).topMargin + ((ViewGroup.MarginLayoutParams) rn8Var2).bottomMargin + iMax;
            }
        }
        setMeasuredDimension(defaultSize, iMax);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u16 u16Var;
        RectF rectF = this.C0;
        if (rectF.isEmpty() || this.B0 <= 0 || !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 1 && (u16Var = this.D0) != null) {
            u16Var.invoke(Long.valueOf(this.B0));
        }
        return true;
    }

    public final void setAvatarId(long j) {
        this.B0 = j;
    }

    public final void setListener(qn8 qn8Var) {
    }

    public final void setOffsetBubbleByAvatar(boolean z) {
        this.a = z;
    }

    public final void setOnAvatarClickListener$message_list_release(u16 u16Var) {
        this.D0 = u16Var;
    }
}
