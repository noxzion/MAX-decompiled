package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class yz2 extends LinkMovementMethod {
    public static final String m = m7c.a(yz2.class).b();
    public final xz2 a;
    public final RectF b = new RectF();
    public String c;
    public afc d;
    public Spannable e;
    public ClickableSpan f;
    public boolean g;
    public s16 h;
    public boolean i;
    public Runnable j;
    public final tz k;
    public final GestureDetector l;

    public yz2(Context context, xz2 xz2Var) {
        this.a = xz2Var;
        tz tzVar = new tz(5, this);
        this.k = tzVar;
        this.l = new GestureDetector(context, tzVar);
    }

    public static final ClickableSpan a(yz2 yz2Var, afc afcVar, Spannable spannable, MotionEvent motionEvent) {
        WeakReference weakReference;
        View view;
        Layout layout;
        Object kccVar;
        yz2Var.getClass();
        if (afcVar == null || (weakReference = (WeakReference) afcVar.a) == null || (view = (View) weakReference.get()) == null || (layout = (Layout) afcVar.b) == null) {
            return null;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int paddingLeft = x - view.getPaddingLeft();
        int paddingTop = y - view.getPaddingTop();
        int scrollX = view.getScrollX() + paddingLeft;
        int scrollY = view.getScrollY() + paddingTop;
        int lineForVertical = layout.getLineForVertical(scrollY);
        float f = scrollX;
        try {
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
            RectF rectF = yz2Var.b;
            rectF.left = layout.getLineLeft(lineForVertical);
            rectF.top = layout.getLineTop(lineForVertical);
            rectF.right = layout.getLineMax(lineForVertical) + rectF.left;
            rectF.bottom = layout.getLineBottom(lineForVertical);
            kccVar = rectF.contains(f, (float) scrollY) ? (ClickableSpan) cs.Y(spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class)) : null;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s(m, "findClickableSpanUnderTouch failed:", thA);
        }
        return (ClickableSpan) (kccVar instanceof kcc ? null : kccVar);
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.d = new afc(new WeakReference(textView), textView.getLayout());
            this.e = spannable;
        }
        return this.l.onTouchEvent(motionEvent);
    }
}
