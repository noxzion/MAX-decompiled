package ru.ok.messages.video.widgets.doubleTap;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.dh4;
import defpackage.id9;
import defpackage.o23;
import defpackage.oe9;
import defpackage.rj4;
import defpackage.wj4;
import defpackage.yj4;
import defpackage.yqb;
import defpackage.zg4;
import java.util.Set;

/* loaded from: classes2.dex */
public class DoubleTapVideoViewWrapper extends FrameLayout {
    public wj4 a;

    public DoubleTapVideoViewWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        getContext();
        zg4 zg4VarB = zg4.b();
        View rj4Var = new rj4(getContext(), 1);
        rj4Var.setId(yqb.double_tap_video_view_wrapper__arrows_view_left);
        rj4Var.setVisibility(8);
        int i = zg4VarB.E;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i * 2);
        layoutParams.gravity = 8388627;
        super.addView(rj4Var, layoutParams);
        View rj4Var2 = new rj4(getContext(), 2);
        rj4Var2.setId(yqb.double_tap_video_view_wrapper__arrows_view_right);
        rj4Var2.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dh4.b((int) 100.0f), dh4.b((int) 200.0f));
        layoutParams2.gravity = 8388629;
        super.addView(rj4Var2, layoutParams2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view, getChildCount() - 2);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getPointerCount() <= 1;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        oe9 oe9Var = (oe9) this.a;
        id9 id9Var = (id9) o23.W((Set) oe9Var.a);
        if (id9Var != null) {
            View view = (View) oe9Var.c;
            Rect rect = id9Var.Z;
            view.getHitRect(rect);
            int x = (int) motionEvent.getX();
            int i = rect.right;
            int i2 = rect.left;
            int i3 = (i - i2) / 6;
            if (x >= i2 && x <= rect.centerX() - i3) {
                yj4 yj4Var = id9Var.c;
                yj4Var.b.onTouchEvent(motionEvent);
                if (yj4Var.c > 0) {
                    return true;
                }
            } else if (x < rect.centerX() + i3 || x > rect.right) {
                id9Var.X.onTouchEvent(motionEvent);
            } else {
                yj4 yj4Var2 = id9Var.o;
                yj4Var2.b.onTouchEvent(motionEvent);
                if (yj4Var2.c > 0) {
                    return true;
                }
            }
        }
        getChildAt(0).dispatchTouchEvent(motionEvent);
        return true;
    }

    public void setTouchEventListener(wj4 wj4Var) {
        this.a = wj4Var;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, getChildCount() - 2, layoutParams);
    }
}
