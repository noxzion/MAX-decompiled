package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import one.me.sdk.richvector.EnhancedVectorDrawable;

/* loaded from: classes2.dex */
public final class x2a extends ChipGroup implements mhe {
    public v2a D0;
    public final Rect E0;
    public final Rect F0;
    public final EditText G0;
    public final LinkedHashMap H0;
    public final LinkedHashMap I0;
    public final t97 J0;
    public final t97 K0;

    public x2a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.E0 = new Rect();
        this.F0 = new Rect();
        EditText editText = new EditText(context);
        editText.setMinHeight(a24.X(32 * dh4.c().getDisplayMetrics().density));
        nte.m.a(editText.getPaint(), editText.getResources().getDisplayMetrics(), yq4.b);
        s59 s59Var = km4.y0;
        editText.setTextColor(s59Var.r(editText).getText().e);
        editText.setHintTextColor(s59Var.r(editText).getText().h);
        editText.setBackgroundColor(0);
        editText.setFallbackLineSpacing(false);
        editText.setGravity(16);
        fx2 fx2Var = new fx2(-2, -2);
        editText.setGravity(16);
        float f = 4;
        editText.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(6 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f));
        editText.setLayoutParams(fx2Var);
        editText.setMaxLines(1);
        this.G0 = editText;
        this.H0 = new LinkedHashMap();
        this.I0 = new LinkedHashMap();
        this.J0 = ez3.O(3, new t2a(context, 0));
        this.K0 = ez3.O(3, new zu4(context, 22, this));
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setChipSpacing(a24.X(f * dh4.c().getDisplayMetrics().density));
        setSingleLine(false);
        setSingleSelection(true);
        addView(editText);
        float f2 = 12;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(0 * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density));
        editText.setKeyListener(new w2a(this));
        d();
    }

    private final EnhancedVectorDrawable getCancelChipDrawable() {
        return (EnhancedVectorDrawable) this.K0.getValue();
    }

    private final ContextThemeWrapper getMaterialThemeWrapper() {
        return (ContextThemeWrapper) this.J0.getValue();
    }

    private final void setChipStyle(Chip chip) {
        boolean zIsChecked = chip.isChecked();
        s59 s59Var = km4.y0;
        if (!zIsChecked) {
            chip.setChipBackgroundColor(ColorStateList.valueOf(s59Var.r(chip).b().k));
            chip.setTextColor(s59Var.r(chip).getText().e);
        } else {
            s59Var.r(chip).b().a.getClass();
            chip.setChipBackgroundColor(ColorStateList.valueOf(-16745729));
            s59Var.r(chip);
            chip.setTextColor(-1);
        }
    }

    public final void a(final long j, final long j2, final CharSequence charSequence, String str, final String str2) {
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = this.H0;
        if (linkedHashMap.containsKey(lValueOf)) {
            return;
        }
        final Chip chip = new Chip(getMaterialThemeWrapper(), null);
        chip.setId(Long.hashCode(j));
        chip.setText(str);
        nte.m.a(chip.getPaint(), chip.getResources().getDisplayMetrics(), yq4.b);
        chip.setClickable(true);
        chip.setCheckable(true);
        chip.setChecked(false);
        chip.setCheckedIcon(null);
        chip.setFallbackLineSpacing(false);
        chip.setEnsureMinTouchTargetSize(false);
        b(chip, chip.isChecked(), j, j2, charSequence, str2);
        chip.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: s2a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws NumberFormatException {
                this.a.b(chip, z, j, j2, charSequence, str2);
            }
        });
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((Chip) ((Map.Entry) it.next()).getValue()).setChecked(false);
        }
        linkedHashMap.put(Long.valueOf(j), chip);
        addView(chip, getChildCount() - 1);
        d();
        v2a v2aVar = this.D0;
        if (v2aVar != null) {
            v2aVar.f();
        }
    }

    public final void b(final Chip chip, boolean z, final long j, long j2, CharSequence charSequence, String str) throws NumberFormatException {
        if (z) {
            chip.setChipIcon(getCancelChipDrawable());
            chip.setOnTouchListener(new wd1(chip, 3, new s16() { // from class: u2a
                @Override // defpackage.s16
                public final Object invoke() {
                    x2a x2aVar = this.a;
                    v2a v2aVar = x2aVar.D0;
                    if (v2aVar != null) {
                        v2aVar.q(j);
                    }
                    x2aVar.removeView(chip);
                    return jue.a;
                }
            }));
        } else {
            Long lValueOf = Long.valueOf(j2);
            LinkedHashMap linkedHashMap = this.I0;
            if (!linkedHashMap.containsKey(lValueOf)) {
                linkedHashMap.put(Long.valueOf(j2), new az9(getContext()));
            }
            az9 az9Var = (az9) linkedHashMap.get(Long.valueOf(j2));
            az9Var.b(new ub0(charSequence, j2));
            az9Var.c(str);
            chip.setChipIcon(az9Var);
            chip.setOnTouchListener(null);
        }
        setChipStyle(chip);
    }

    public final void c(long j) {
        LinkedHashMap linkedHashMap = this.H0;
        Chip chip = (Chip) linkedHashMap.get(Long.valueOf(j));
        if (chip == null) {
            return;
        }
        linkedHashMap.remove(Long.valueOf(j));
        removeView(chip);
        d();
    }

    public final void d() {
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new mp0(7, this));
            return;
        }
        EditText editText = getEditText();
        Rect rect = this.E0;
        editText.getHitRect(rect);
        Rect rect2 = this.F0;
        rect2.set(rect);
        rect2.left = rect2.right;
        rect2.right = getRight();
    }

    public final v2a getCallback() {
        return this.D0;
    }

    public final EditText getEditText() {
        return this.G0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.I0.clear();
        this.H0.clear();
        super.onDetachedFromWindow();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        EnhancedVectorDrawable enhancedVectorDrawable;
        EditText editText = this.G0;
        editText.setTextColor(pdaVar.getText().e);
        editText.setHintTextColor(pdaVar.getText().h);
        Iterator it = this.H0.entrySet().iterator();
        while (it.hasNext()) {
            setChipStyle((Chip) ((Map.Entry) it.next()).getValue());
        }
        t97 t97Var = this.K0;
        if (!t97Var.a()) {
            t97Var = null;
        }
        if (t97Var == null || (enhancedVectorDrawable = (EnhancedVectorDrawable) t97Var.getValue()) == null) {
            return;
        }
        xs7.P(enhancedVectorDrawable, "circle_background", -1);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.F0.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        Rect rect = this.E0;
        motionEvent.setLocation(rect.right, rect.bottom / 2.0f);
        return this.G0.dispatchTouchEvent(motionEvent);
    }

    public final void setCallback(v2a v2aVar) {
        this.D0 = v2aVar;
    }
}
