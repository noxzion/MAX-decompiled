package defpackage;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* loaded from: classes.dex */
public final class owa implements rwa {
    public float X;
    public qwa Y = qwa.e;
    public final View a;
    public final af1 b;
    public final l81 c;
    public float o;

    public owa(View view, mv4 mv4Var, l81 l81Var) {
        this.a = view;
        this.b = mv4Var;
        this.c = l81Var;
    }

    public final void a() {
        View view = this.a;
        float translationX = view.getTranslationX();
        float translationX2 = this.Y.a;
        if (translationX >= translationX2) {
            float translationX3 = view.getTranslationX();
            translationX2 = this.Y.b;
            if (translationX3 <= translationX2) {
                translationX2 = view.getTranslationX();
            }
        }
        float translationY = view.getTranslationY();
        float translationY2 = this.Y.c;
        if (translationY >= translationY2) {
            float translationY3 = view.getTranslationY();
            translationY2 = this.Y.d;
            if (translationY3 <= translationY2) {
                translationY2 = view.getTranslationY();
            }
        }
        if (translationX2 == view.getTranslationX() && translationY2 == view.getTranslationY()) {
            c();
        } else {
            view.animate().setDuration(200L).translationX(translationX2).translationY(translationY2).setListener(new mf(5, this)).start();
        }
    }

    @Override // defpackage.rwa
    public final boolean b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        View view = this.a;
        if (action == 0) {
            this.o = motionEvent.getRawX();
            this.X = motionEvent.getRawY();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        int action2 = motionEvent.getAction();
        if (action2 == 1) {
            a();
            return motionEvent.getAction() == 1 && motionEvent.getEventTime() - motionEvent.getDownTime() < 100;
        }
        if (action2 != 2) {
            if (action2 != 3) {
                return true;
            }
            a();
            return true;
        }
        view.setTranslationX((motionEvent.getRawX() - this.o) + view.getTranslationX());
        view.setTranslationY((motionEvent.getRawY() - this.X) + view.getTranslationY());
        this.o = motionEvent.getRawX();
        this.X = motionEvent.getRawY();
        this.b.x(view.getX(), view.getY());
        return true;
    }

    public final void c() {
        View view = this.a;
        float x = view.getX();
        float y = view.getY();
        PointF pointF = ((m81) this.c).b;
        pointF.x = x;
        pointF.y = y;
    }

    @Override // defpackage.rwa
    public final void j(float f, float f2) {
        View view = this.a;
        view.setTranslationX(f);
        view.setTranslationY(f2);
        a();
    }

    @Override // defpackage.rwa
    public final void q(float f, float f2, int i, int i2, ewa ewaVar) {
        this.Y = mt0.d(this.a.getContext(), f, f2, i, i2, ewaVar);
    }
}
