package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class cxb extends ConstraintLayout {
    public final eq6 K0;
    public int L0;
    public final lw7 M0;

    public cxb(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(wrb.material_radial_view_group, this);
        lw7 lw7Var = new lw7();
        this.M0 = lw7Var;
        m8c m8cVar = new m8c(0.5f);
        buf bufVarE = lw7Var.a.a.e();
        bufVarE.e = m8cVar;
        bufVarE.f = m8cVar;
        bufVarE.g = m8cVar;
        bufVarE.h = m8cVar;
        lw7Var.setShapeAppearanceModel(bufVarE.c());
        this.M0.l(ColorStateList.valueOf(-1));
        lw7 lw7Var2 = this.M0;
        WeakHashMap weakHashMap = eaf.a;
        setBackground(lw7Var2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvb.RadialViewGroup, i, 0);
        this.L0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.RadialViewGroup_materialCircleRadius, 0);
        this.K0 = new eq6(29, this);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = eaf.a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            eq6 eq6Var = this.K0;
            handler.removeCallbacks(eq6Var);
            handler.post(eq6Var);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            eq6 eq6Var = this.K0;
            handler.removeCallbacks(eq6Var);
            handler.post(eq6Var);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.M0.l(ColorStateList.valueOf(i));
    }

    public abstract void w();
}
