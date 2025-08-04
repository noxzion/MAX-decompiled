package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class v6e extends FrameLayout implements d7e {
    public final /* synthetic */ e7e a;

    public v6e(Context context) {
        super(context);
        this.a = new e7e();
    }

    @Override // defpackage.d7e
    public final void a() {
        this.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // defpackage.d7e
    public s16 getOnRequestInterceptTouchEvent() {
        return this.a.b;
    }

    @Override // defpackage.d7e
    public u16 getOnTouch() {
        return this.a.a;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        u16 onTouch = this.a.getOnTouch();
        return (onTouch != null ? ((Boolean) onTouch.invoke(motionEvent)).booleanValue() : false) || Boolean.valueOf(super.onInterceptTouchEvent(motionEvent)).booleanValue();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u16 onTouch = this.a.getOnTouch();
        return (onTouch != null ? ((Boolean) onTouch.invoke(motionEvent)).booleanValue() : false) || Boolean.valueOf(super.onTouchEvent(motionEvent)).booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        a();
    }

    @Override // defpackage.d7e
    public void setOnRequestInterceptTouchEvent(s16 s16Var) {
        this.a.b = s16Var;
    }

    @Override // defpackage.d7e
    public void setOnTouch(u16 u16Var) {
        this.a.a = u16Var;
    }
}
