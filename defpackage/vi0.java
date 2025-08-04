package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class vi0 extends k55 {
    public final xi0 q;
    public final Rect r;

    public vi0(pjd pjdVar) {
        super(pjdVar);
        this.r = new Rect();
        this.q = pjdVar;
    }

    @Override // defpackage.k55
    public final int n(float f, float f2) {
        int i = 0;
        while (true) {
            xi0 xi0Var = this.q;
            if (i >= xi0Var.getValues().size()) {
                return -1;
            }
            Rect rect = this.r;
            xi0Var.u(i, rect);
            if (rect.contains((int) f, (int) f2)) {
                return i;
            }
            i++;
        }
    }

    @Override // defpackage.k55
    public final void o(ArrayList arrayList) {
        for (int i = 0; i < this.q.getValues().size(); i++) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    @Override // defpackage.k55
    public final boolean s(int i, int i2, Bundle bundle) {
        xi0 xi0Var = this.q;
        if (!xi0Var.isEnabled()) {
            return false;
        }
        if (i2 != 4096 && i2 != 8192) {
            if (i2 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || !xi0Var.s(i, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                return false;
            }
            xi0Var.v();
            xi0Var.postInvalidate();
            p(i);
            return true;
        }
        float fRound = xi0Var.n1;
        if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        if ((xi0Var.j1 - xi0Var.i1) / fRound > 20) {
            fRound *= Math.round(r1 / r5);
        }
        if (i2 == 8192) {
            fRound = -fRound;
        }
        if (xi0Var.k()) {
            fRound = -fRound;
        }
        if (!xi0Var.s(i, xy6.i(xi0Var.getValues().get(i).floatValue() + fRound, xi0Var.getValueFrom(), xi0Var.getValueTo()))) {
            return false;
        }
        xi0Var.v();
        xi0Var.postInvalidate();
        p(i);
        return true;
    }

    @Override // defpackage.k55
    public final void u(int i, l4 l4Var) {
        l4Var.b(g4.m);
        xi0 xi0Var = this.q;
        List<Float> values = xi0Var.getValues();
        Float f = values.get(i);
        float fFloatValue = f.floatValue();
        float valueFrom = xi0Var.getValueFrom();
        float valueTo = xi0Var.getValueTo();
        if (xi0Var.isEnabled()) {
            if (fFloatValue > valueFrom) {
                l4Var.a(8192);
            }
            if (fFloatValue < valueTo) {
                l4Var.a(4096);
            }
        }
        AccessibilityNodeInfo.RangeInfo rangeInfoObtain = AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue);
        AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
        accessibilityNodeInfo.setRangeInfo(rangeInfoObtain);
        l4Var.h(SeekBar.class.getName());
        StringBuilder sb = new StringBuilder();
        if (xi0Var.getContentDescription() != null) {
            sb.append(xi0Var.getContentDescription());
            sb.append(",");
        }
        String str = String.format(((float) ((int) fFloatValue)) == fFloatValue ? "%.0f" : "%.2f", f);
        String string = xi0Var.getContext().getString(wsb.material_slider_value);
        if (values.size() > 1) {
            string = i == xi0Var.getValues().size() - 1 ? xi0Var.getContext().getString(wsb.material_slider_range_end) : i == 0 ? xi0Var.getContext().getString(wsb.material_slider_range_start) : "";
        }
        Locale locale = Locale.US;
        sb.append(string + ", " + str);
        accessibilityNodeInfo.setContentDescription(sb.toString());
        Rect rect = this.r;
        xi0Var.u(i, rect);
        accessibilityNodeInfo.setBoundsInParent(rect);
    }
}
