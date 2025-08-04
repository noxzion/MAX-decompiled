package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.BitSet;
import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class np9 extends ViewGroup implements mhe {
    public final ou7 A0;
    public final t3a B0;
    public final Path a;
    public final Rect b;
    public final LinkedHashMap c;
    public mp9 o;
    public final BitSet w0;
    public final int x0;
    public final int y0;
    public final ou7 z0;

    public np9(Context context) {
        super(context, null);
        this.a = new Path();
        this.b = new Rect();
        this.c = new LinkedHashMap();
        this.o = new mp9(0, false, false, false);
        BitSet bitSet = new BitSet(3);
        this.w0 = bitSet;
        this.x0 = 1;
        this.y0 = 2;
        ou7 ou7Var = new ou7(context);
        ou7Var.setId(qhc.j0);
        ou7Var.setIcon(phc.j1);
        ou7Var.setFocusable(0);
        this.z0 = ou7Var;
        ou7 ou7Var2 = new ou7(context);
        ou7Var2.setId(qhc.k0);
        ou7Var2.setIcon(phc.U);
        ou7Var2.setFocusable(0);
        float f = 20;
        ou7Var2.setLayoutParams(new ViewGroup.MarginLayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)));
        this.A0 = ou7Var2;
        t3a t3aVar = new t3a(context);
        t3aVar.setId(qhc.i0);
        t3aVar.setFocusable(0);
        this.B0 = t3aVar;
        addView(t3aVar);
        addView(ou7Var);
        addView(ou7Var2);
        bitSet.set(0, bitSet.size(), false);
    }

    private final void setupMention(boolean z) {
        BitSet bitSet = this.w0;
        boolean z2 = false;
        bitSet.set(0, z);
        if (!z && this.o.b) {
            z2 = true;
        }
        bitSet.set(this.x0, z2);
        s59 s59Var = km4.y0;
        ou7 ou7Var = this.z0;
        s59Var.r(ou7Var).b().a.getClass();
        ou7Var.setBackgroundColor(-16745729);
        s59Var.r(ou7Var);
        ou7Var.setIconColor(-1);
        requestLayout();
    }

    private final void setupReaction(boolean z) {
        this.w0.set(this.x0, z && !this.o.c);
        boolean z2 = this.o.d;
        s59 s59Var = km4.y0;
        ou7 ou7Var = this.A0;
        int i = z2 ? s59Var.r(ou7Var).getIcon().i : -1;
        boolean z3 = this.o.d;
        pda pdaVarR = s59Var.r(ou7Var);
        ou7Var.setBackgroundColor(z3 ? pdaVarR.b().a.g : pdaVarR.e().a);
        ou7Var.setIconColor(i);
        requestLayout();
    }

    public final void a(View view) {
        Path path = this.a;
        path.reset();
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int bottom = view.getBottom();
        Rect rect = this.b;
        rect.set(left, top, right, bottom);
        if (view instanceof ou7) {
            path.addCircle(rect.exactCenterX(), rect.exactCenterY(), Math.min(rect.width(), rect.height()) / 2.0f, Path.Direction.CCW);
        } else if (view instanceof t3a) {
            float f = rect.left;
            float f2 = rect.top;
            float f3 = rect.right;
            float f4 = rect.bottom;
            Path.Direction direction = Path.Direction.CCW;
            path.addRect(f, f2, f3, f4, direction);
            BitSet bitSet = this.w0;
            ou7 ou7Var = bitSet.get(0) ? this.z0 : bitSet.get(this.x0) ? this.A0 : null;
            if (ou7Var != null) {
                Rect rect2 = new Rect(ou7Var.getLeft(), ou7Var.getTop(), ou7Var.getRight(), ou7Var.getBottom());
                Path path2 = new Path();
                path2.addCircle(rect2.exactCenterX(), rect2.exactCenterY(), (Math.min(rect2.width(), rect2.height()) / 2.0f) + a24.X(2 * dh4.c().getDisplayMetrics().density), direction);
                path.op(path2, Path.Op.DIFFERENCE);
            }
        }
        Path path3 = (Path) this.c.get(view);
        if (path3 != null) {
            path3.set(path);
        }
    }

    public final void b(boolean z, pda pdaVar) {
        int i;
        if (z) {
            i = pdaVar.getIcon().i;
        } else {
            pdaVar.getIcon();
            i = -1;
        }
        int i2 = z ? pdaVar.b().a.g : pdaVar.e().a;
        ou7 ou7Var = this.A0;
        ou7Var.setBackgroundColor(i2);
        ou7Var.setIconColor(i);
        pdaVar.b().a.getClass();
        ou7 ou7Var2 = this.z0;
        ou7Var2.setBackgroundColor(-16745729);
        ou7Var2.setIconColor(-1);
        this.B0.setAppearance(z ? o3a.c : o3a.a);
        invalidate();
    }

    public final void c(boolean z) {
        mp9 mp9Var = this.o;
        boolean z2 = mp9Var.c;
        this.o = mp9.a(mp9Var, 0, false, z, false, 11);
        if (z2 != z) {
            setupMention(z);
        }
    }

    public final void d(boolean z) {
        mp9 mp9Var = this.o;
        boolean z2 = mp9Var.b;
        this.o = mp9.a(mp9Var, 0, z, false, false, 13);
        if (z2 != z) {
            setupReaction(z);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Object obj = this.c.get(view);
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int iSave = canvas.save();
        canvas.clipPath((Path) obj);
        try {
            return super.drawChild(canvas, view, j);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingStart = getPaddingStart();
        BitSet bitSet = this.w0;
        if (bitSet.get(this.x0)) {
            int paddingStart2 = getPaddingStart();
            int paddingTop = getPaddingTop();
            int paddingStart3 = getPaddingStart();
            ou7 ou7Var = this.A0;
            xy6.z(paddingStart2, paddingTop, ou7Var.getMeasuredWidth() + paddingStart3, ou7Var.getMeasuredHeight() + getPaddingTop(), this.A0, this);
            a(ou7Var);
            paddingStart += ou7Var.getMeasuredWidth();
        }
        if (bitSet.get(0)) {
            int paddingStart4 = getPaddingStart();
            int paddingTop2 = getPaddingTop();
            int paddingStart5 = getPaddingStart();
            ou7 ou7Var2 = this.z0;
            xy6.z(paddingStart4, paddingTop2, ou7Var2.getMeasuredWidth() + paddingStart5, ou7Var2.getMeasuredHeight() + getPaddingTop(), this.z0, this);
            a(ou7Var2);
            paddingStart += ou7Var2.getMeasuredWidth();
        }
        int i5 = paddingStart;
        if (bitSet.get(this.y0)) {
            int measuredWidth = getMeasuredWidth() - getPaddingEnd();
            int paddingTop3 = getPaddingTop();
            int paddingTop4 = getPaddingTop();
            t3a t3aVar = this.B0;
            xy6.z(i5, paddingTop3, measuredWidth, t3aVar.getMeasuredHeight() + paddingTop4, this.B0, this);
            a(t3aVar);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        BitSet bitSet = this.w0;
        int i3 = bitSet.get(0) ? 0 : 8;
        ou7 ou7Var = this.z0;
        ou7Var.setVisibility(i3);
        int i4 = bitSet.get(this.x0) ? 0 : 8;
        ou7 ou7Var2 = this.A0;
        ou7Var2.setVisibility(i4);
        int i5 = this.y0;
        int i6 = bitSet.get(i5) ? 0 : 8;
        t3a t3aVar = this.B0;
        t3aVar.setVisibility(i6);
        float f = 20;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        if (bitSet.get(0)) {
            ou7Var.measure(View.MeasureSpec.makeMeasureSpec(a24.X(dh4.c().getDisplayMetrics().density * f), 1073741824), View.MeasureSpec.makeMeasureSpec(a24.X(dh4.c().getDisplayMetrics().density * f), 1073741824));
            measuredWidth = ou7Var.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        if (ou7Var2.getVisibility() == 0) {
            ou7Var2.measure(View.MeasureSpec.makeMeasureSpec(a24.X(dh4.c().getDisplayMetrics().density * f), 1073741824), View.MeasureSpec.makeMeasureSpec(a24.X(dh4.c().getDisplayMetrics().density * f), 1073741824));
            measuredWidth += ou7Var2.getMeasuredWidth();
        }
        if (bitSet.get(i5)) {
            t3aVar.measure(0, View.MeasureSpec.makeMeasureSpec(a24.X(f * dh4.c().getDisplayMetrics().density), 1073741824));
            measuredWidth += t3aVar.getMeasuredWidth();
        }
        setMeasuredDimension(measuredWidth, iX);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        b(this.o.d, pdaVar);
        this.B0.f(pdaVar);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.c.put(view, new Path());
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
