package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class jca extends ViewGroup {
    public int a;
    public int b;
    public int c;
    public final Paint o;
    public final t97 w0;
    public final pf x0;
    public final ArrayList y0;

    public jca(Context context) {
        super(context);
        this.a = a24.X(28 * dh4.c().getDisplayMetrics().density);
        this.b = a24.X(10 * dh4.c().getDisplayMetrics().density);
        this.c = a24.X(2 * dh4.c().getDisplayMetrics().density);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.o = paint;
        this.w0 = ez3.O(3, new t2a(context, 7));
        this.x0 = new pf(3, this);
        this.y0 = new ArrayList();
    }

    private final int getAvatarsWidth() {
        return (this.y0.size() * this.a) - ((r1.size() - 1) * this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.a / 2.0f;
        float measuredHeight = (getMeasuredHeight() / 2.0f) - f;
        float f2 = dh4.c().getDisplayMetrics().density * 0.0f;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        ArrayList arrayList = this.y0;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            Drawable drawable = (Drawable) next;
            int iSave = canvas.save();
            canvas.translate(f2, measuredHeight);
            try {
                int i3 = this.a;
                int i4 = i3 - this.b;
                float f3 = i3 / 2.0f;
                float f4 = i4;
                f2 += f4;
                drawable.draw(canvas);
                if (i != p23.A(arrayList)) {
                    canvas.drawCircle(f4 + f, f3, this.c + f, this.o);
                }
                canvas.restoreToCount(iSave);
                i = i2;
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
        canvas.restoreToCount(iSaveLayer);
        super.dispatchDraw(canvas);
    }

    public final int getAvatarOffset() {
        return this.b;
    }

    public final int getAvatarSize() {
        return this.a;
    }

    public final int getStrokeWidth() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View viewB = ek8.B(this.w0);
        if (viewB == null) {
            return;
        }
        int iC = me4.c(8, dh4.c().getDisplayMetrics().density, getAvatarsWidth());
        viewB.layout(iC, (getMeasuredHeight() / 2) - (viewB.getMeasuredHeight() / 2), viewB.getMeasuredWidth() + iC, (viewB.getMeasuredHeight() / 2) + (getMeasuredHeight() / 2));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int avatarsWidth = getAvatarsWidth();
        int iMax = this.a;
        View viewB = ek8.B(this.w0);
        if (viewB != null) {
            float f = 8;
            int iP = me4.p(f, dh4.c().getDisplayMetrics().density, size - avatarsWidth);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i3 = iP - (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0);
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int i4 = i3 - (marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0);
            if (i4 < 0) {
                i4 = 0;
            }
            viewB.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            avatarsWidth = rf0.b(f, dh4.c().getDisplayMetrics().density, viewB.getMeasuredWidth(), avatarsWidth);
            iMax = Math.max(this.a, viewB.getMeasuredHeight());
        }
        setMeasuredDimension(avatarsWidth, iMax);
    }

    public final void setAvatarOffset(int i) {
        this.b = i;
        requestLayout();
        invalidate();
    }

    public final void setAvatarSize(int i) {
        this.a = i;
        requestLayout();
        invalidate();
    }

    public final void setAvatars(List<wia> list) throws NumberFormatException {
        ArrayList arrayList = this.y0;
        arrayList.clear();
        if (list == null) {
            requestLayout();
            invalidate();
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            wia wiaVar = (wia) obj;
            az9 az9Var = new az9(getContext());
            az9Var.setCallback(this.x0);
            int i3 = this.a;
            az9Var.setBounds(0, 0, i3, i3);
            Object obj2 = wiaVar.b;
            if (obj2 == null) {
                az9Var.b((ub0) wiaVar.a);
            } else {
                az9Var.c((String) obj2);
            }
            arrayList.add(az9Var);
            i = i2;
        }
        requestLayout();
        invalidate();
    }

    public final void setStrokeWidth(int i) {
        this.c = i;
        requestLayout();
        invalidate();
    }

    public final void setTitle(mge mgeVar) {
        t97 t97Var = this.w0;
        if (mgeVar == null) {
            ((TextView) t97Var.getValue()).setText((CharSequence) null);
            ((TextView) t97Var.getValue()).setVisibility(8);
        } else {
            jjd.f(this, (View) t97Var.getValue(), -1);
            ((TextView) t97Var.getValue()).setText(mgeVar.a(getContext()));
            ((TextView) t97Var.getValue()).setVisibility(0);
        }
    }
}
