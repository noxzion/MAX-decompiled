package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import one.me.calls.ui.bottomsheet.ratecall.CallRateBottomSheet;

/* loaded from: classes.dex */
public final class xxb extends ChipGroup implements mhe {
    public wxb D0;
    public final LinkedHashMap E0;
    public final t97 F0;

    public xxb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.E0 = new LinkedHashMap();
        this.F0 = ez3.O(3, new t2a(context, 20));
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        setChipSpacingVertical(a24.X(10 * dh4.c().getDisplayMetrics().density));
        setSingleLine(false);
        setSingleSelection(false);
        setPaddingRelative(0, 0, 0, a24.X(8 * dh4.c().getDisplayMetrics().density));
    }

    private final ContextThemeWrapper getMaterialThemeWrapper() {
        return (ContextThemeWrapper) this.F0.getValue();
    }

    private final void setChipStyle(Chip chip) {
        boolean zIsChecked = chip.isChecked();
        s59 s59Var = km4.y0;
        if (zIsChecked) {
            chip.setChipBackgroundColor(ColorStateList.valueOf(s59Var.r(chip).b().a.f));
            chip.setTextColor(s59Var.r(chip).getText().a);
        } else {
            chip.setChipBackgroundColor(ColorStateList.valueOf(s59Var.r(chip).b().k));
            chip.setTextColor(s59Var.r(chip).getText().e);
        }
    }

    public final void a(final int i, String str) {
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.E0;
        if (linkedHashMap.containsKey(numValueOf)) {
            return;
        }
        final Chip chip = new Chip(getMaterialThemeWrapper(), null);
        chip.setId(Integer.hashCode(i));
        chip.setText(str);
        chip.setLayoutParams(new fx2(-2, -2));
        chip.setTextAlignment(4);
        nte.k.a(chip.getPaint(), chip.getResources().getDisplayMetrics(), yq4.b);
        chip.setClickable(true);
        chip.setCheckable(true);
        chip.setChecked(false);
        chip.setCheckedIcon(null);
        chip.setEnsureMinTouchTargetSize(false);
        b(chip, chip.isChecked(), i);
        chip.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: vxb
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.b(chip, z, i);
            }
        });
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((Chip) ((Map.Entry) it.next()).getValue()).setChecked(false);
        }
        linkedHashMap.put(Integer.valueOf(i), chip);
        addView(chip);
    }

    public final void b(Chip chip, boolean z, int i) {
        if (z) {
            wxb wxbVar = this.D0;
            if (wxbVar != null) {
                qf1 qf1VarA0 = ((CallRateBottomSheet) wxbVar).A0();
                grd grdVar = qf1VarA0.Z;
                ub9 ub9Var = ((of1) grdVar.getValue()).b;
                ub9 ub9Var2 = new ub9();
                ub9Var2.b(ub9Var);
                ub9Var2.a(i);
                grdVar.m(null, of1.a((of1) grdVar.getValue(), null, ub9Var2, null, 5));
                uxb.b.getClass();
                if (smc.o(i) == uxb.B0) {
                    taf.o(qf1VarA0.D0, lf1.a);
                    qf1VarA0.w0.m(null, new hge(r1a.m0));
                }
            }
        } else {
            wxb wxbVar2 = this.D0;
            if (wxbVar2 != null) {
                grd grdVar2 = ((CallRateBottomSheet) wxbVar2).A0().Z;
                ub9 ub9Var3 = ((of1) grdVar2.getValue()).b;
                ub9 ub9Var4 = new ub9();
                ub9Var4.b(ub9Var3);
                ub9Var4.h(i);
                grdVar2.m(null, of1.a((of1) grdVar2.getValue(), null, ub9Var4, null, 5));
            }
            chip.setOnTouchListener(null);
        }
        setChipStyle(chip);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.E0.clear();
        super.onDetachedFromWindow();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        Iterator it = this.E0.entrySet().iterator();
        while (it.hasNext()) {
            setChipStyle((Chip) ((Map.Entry) it.next()).getValue());
        }
    }

    public final void setListener(wxb wxbVar) {
        this.D0 = wxbVar;
    }
}
