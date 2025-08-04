package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import defpackage.bf3;
import defpackage.cxb;
import defpackage.d8;
import defpackage.eaf;
import defpackage.hmb;
import defpackage.kvb;
import defpackage.lob;
import defpackage.u03;
import defpackage.vmb;
import defpackage.wlb;
import defpackage.wrb;
import defpackage.wx3;
import defpackage.x3a;
import defpackage.xe3;
import defpackage.xvb;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class ClockFaceView extends cxb implements u03 {
    public final ClockHandView N0;
    public final Rect O0;
    public final RectF P0;
    public final Rect Q0;
    public final SparseArray R0;
    public final c S0;
    public final int[] T0;
    public final float[] U0;
    public final int V0;
    public final int W0;
    public final int X0;
    public final int Y0;
    public final String[] Z0;
    public float a1;
    public final ColorStateList b1;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClockFaceView(Context context, AttributeSet attributeSet) {
        int i = wlb.materialClockStyle;
        super(context, attributeSet, i);
        this.O0 = new Rect();
        this.P0 = new RectF();
        this.Q0 = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.R0 = sparseArray;
        this.U0 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvb.ClockFaceView, i, kvb.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListI = wx3.i(context, typedArrayObtainStyledAttributes, xvb.ClockFaceView_clockNumberTextColor);
        this.b1 = colorStateListI;
        LayoutInflater.from(context).inflate(wrb.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(lob.material_clock_hand);
        this.N0 = clockHandView;
        this.V0 = resources.getDimensionPixelSize(vmb.material_clock_hand_padding);
        int colorForState = colorStateListI.getColorForState(new int[]{R.attr.state_selected}, colorStateListI.getDefaultColor());
        this.T0 = new int[]{colorForState, colorForState, colorStateListI.getDefaultColor()};
        clockHandView.c.add(this);
        int defaultColor = d8.r(context, hmb.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListI2 = wx3.i(context, typedArrayObtainStyledAttributes, xvb.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListI2 != null ? colorStateListI2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.S0 = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.Z0 = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.Z0.length, size); i2++) {
            TextView textView = (TextView) sparseArray.get(i2);
            if (i2 >= this.Z0.length) {
                removeView(textView);
                sparseArray.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(wrb.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.Z0[i2]);
                textView.setTag(lob.material_value_index, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(lob.material_clock_level, Integer.valueOf(i3));
                z = i3 > 1 ? true : z;
                eaf.j(textView, this.S0);
                textView.setTextColor(this.b1);
            }
        }
        ClockHandView clockHandView2 = this.N0;
        if (clockHandView2.b && !z) {
            clockHandView2.E0 = 1;
        }
        clockHandView2.b = z;
        clockHandView2.invalidate();
        this.W0 = resources.getDimensionPixelSize(vmb.material_time_picker_minimum_screen_height);
        this.X0 = resources.getDimensionPixelSize(vmb.material_time_picker_minimum_screen_width);
        this.Y0 = resources.getDimensionPixelSize(vmb.material_clock_size);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) x3a.D(1, this.Z0.length, 1).b);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        x();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.Y0 / Math.max(Math.max(this.W0 / displayMetrics.heightPixels, this.X0 / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // defpackage.cxb
    public final void w() {
        bf3 bf3Var = new bf3();
        bf3Var.c(this);
        HashMap map = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != lob.circle_center && !"skip".equals(childAt.getTag())) {
                int i2 = (Integer) childAt.getTag(lob.material_clock_level);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!map.containsKey(i2)) {
                    map.put(i2, new ArrayList());
                }
                ((List) map.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.L0 * 0.66f) : this.L0;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                int i3 = lob.circle_center;
                xe3 xe3Var = bf3Var.g(id).d;
                xe3Var.z = i3;
                xe3Var.A = iRound;
                xe3Var.B = size;
                size += 360.0f / list.size();
            }
        }
        bf3Var.a(this);
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.R0;
            if (i4 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i4)).setVisibility(0);
            i4++;
        }
    }

    public final void x() {
        SparseArray sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.N0.y0;
        float f = Float.MAX_VALUE;
        TextView textView = null;
        int i = 0;
        while (true) {
            sparseArray = this.R0;
            int size = sparseArray.size();
            rectF = this.P0;
            rect = this.O0;
            if (i >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f) {
                    textView = textView2;
                    f = fHeight;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            TextView textView3 = (TextView) sparseArray.get(i2);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                textView3.getLineBounds(0, this.Q0);
                rectF.inset(r8.left, r8.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.T0, this.U0, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }
}
