package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.am7;
import defpackage.bm3;
import defpackage.bob;
import defpackage.e69;
import defpackage.eaf;
import defpackage.eu5;
import defpackage.gt0;
import defpackage.hw9;
import defpackage.js;
import defpackage.jw0;
import defpackage.jze;
import defpackage.kvb;
import defpackage.kw0;
import defpackage.lob;
import defpackage.lw7;
import defpackage.mod;
import defpackage.osf;
import defpackage.oy6;
import defpackage.psf;
import defpackage.t04;
import defpackage.t9f;
import defpackage.vmb;
import defpackage.vx3;
import defpackage.wlb;
import defpackage.wn6;
import defpackage.wrb;
import defpackage.wsb;
import defpackage.xvb;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class MaterialDatePicker<S> extends DialogFragment {
    public final LinkedHashSet F1;
    public final LinkedHashSet G1;
    public int H1;
    public PickerFragment I1;
    public kw0 J1;
    public MaterialCalendar K1;
    public int L1;
    public CharSequence M1;
    public boolean N1;
    public int O1;
    public int P1;
    public CharSequence Q1;
    public int R1;
    public CharSequence S1;
    public int T1;
    public CharSequence U1;
    public int V1;
    public CharSequence W1;
    public TextView X1;
    public CheckableImageButton Y1;
    public lw7 Z1;
    public boolean a2;
    public CharSequence b2;
    public CharSequence c2;

    public MaterialDatePicker() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.F1 = new LinkedHashSet();
        this.G1 = new LinkedHashSet();
    }

    public static int n1(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(vmb.mtrl_calendar_content_padding);
        Calendar calendarC = jze.c();
        calendarC.set(5, 1);
        Calendar calendarB = jze.b(calendarC);
        calendarB.get(2);
        calendarB.get(1);
        int maximum = calendarB.getMaximum(7);
        calendarB.getActualMaximum(5);
        calendarB.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(vmb.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(vmb.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean o1(Context context, int i) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(bm3.F(wlb.materialCalendarStyle, context, MaterialCalendar.class.getCanonicalName()).data, new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.H1);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        kw0 kw0Var = this.J1;
        jw0 jw0Var = new jw0();
        int i = jw0.b;
        int i2 = jw0.b;
        long j = kw0Var.a.Y;
        long j2 = kw0Var.b.Y;
        jw0Var.a = Long.valueOf(kw0Var.o.Y);
        MaterialCalendar materialCalendar = this.K1;
        e69 e69Var = materialCalendar == null ? null : materialCalendar.s1;
        if (e69Var != null) {
            jw0Var.a = Long.valueOf(e69Var.Y);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", kw0Var.c);
        e69 e69VarB = e69.b(j);
        e69 e69VarB2 = e69.b(j2);
        t04 t04Var = (t04) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = jw0Var.a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new kw0(e69VarB, e69VarB2, t04Var, l == null ? null : e69.b(l.longValue()), kw0Var.X));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.L1);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.M1);
        bundle.putInt("INPUT_MODE_KEY", this.O1);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.P1);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.Q1);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.R1);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.S1);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.T1);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.U1);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.V1);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.W1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.a
    public final void N0() throws Resources.NotFoundException {
        osf osfVar;
        osf osfVar2;
        super.N0();
        Window window = j1().getWindow();
        if (this.N1) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.Z1);
            if (!this.a2) {
                View viewFindViewById = W0().findViewById(lob.fullscreen_header);
                ColorStateList colorStateListN = js.n(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListN != null ? Integer.valueOf(colorStateListN.getDefaultColor()) : null;
                boolean z = numValueOf == null || numValueOf.intValue() == 0;
                int iP = vx3.p(R.attr.colorBackground, -16777216, window.getContext());
                if (z) {
                    numValueOf = Integer.valueOf(iP);
                }
                gt0.J(window, false);
                window.getContext();
                window.getContext();
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                boolean z2 = vx3.z(0) || vx3.z(numValueOf.intValue());
                mod modVar = new mod(window.getDecorView());
                if (Build.VERSION.SDK_INT >= 30) {
                    psf psfVar = new psf(window.getInsetsController(), modVar);
                    psfVar.l = window;
                    osfVar = psfVar;
                } else {
                    osfVar = new osf(window, modVar);
                }
                osfVar.H(z2);
                boolean z3 = vx3.z(0) || vx3.z(iP);
                mod modVar2 = new mod(window.getDecorView());
                if (Build.VERSION.SDK_INT >= 30) {
                    psf psfVar2 = new psf(window.getInsetsController(), modVar2);
                    psfVar2.l = window;
                    osfVar2 = psfVar2;
                } else {
                    osfVar2 = new osf(window, modVar2);
                }
                osfVar2.G(z3);
                hw9 hw9Var = new hw9(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop(), 7);
                WeakHashMap weakHashMap = eaf.a;
                t9f.u(viewFindViewById, hw9Var);
                this.a2 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = h0().getDimensionPixelOffset(vmb.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.Z1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new oy6(j1(), rect));
        }
        V0();
        int i = this.H1;
        if (i == 0) {
            m1();
            throw null;
        }
        m1();
        kw0 kw0Var = this.J1;
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", kw0Var);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", kw0Var.o);
        materialCalendar.Y0(bundle);
        this.K1 = materialCalendar;
        PickerFragment pickerFragment = materialCalendar;
        if (this.O1 == 1) {
            m1();
            kw0 kw0Var2 = this.J1;
            PickerFragment materialTextInputPicker = new MaterialTextInputPicker();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", kw0Var2);
            materialTextInputPicker.Y0(bundle2);
            pickerFragment = materialTextInputPicker;
        }
        this.I1 = pickerFragment;
        this.X1.setText((this.O1 == 1 && h0().getConfiguration().orientation == 2) ? this.c2 : this.b2);
        m1();
        e0();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.a
    public final void O0() {
        this.I1.p1.clear();
        super.O0();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog i1() {
        Context contextV0 = V0();
        V0();
        int i = this.H1;
        if (i == 0) {
            m1();
            throw null;
        }
        Dialog dialog = new Dialog(contextV0, i);
        Context context = dialog.getContext();
        this.N1 = o1(context, R.attr.windowFullscreen);
        this.Z1 = new lw7(context, null, wlb.materialCalendarStyle, kvb.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, xvb.MaterialCalendar, wlb.materialCalendarStyle, kvb.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(xvb.MaterialCalendar_backgroundTint, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.Z1.j(context);
        this.Z1.l(ColorStateList.valueOf(color));
        lw7 lw7Var = this.Z1;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = eaf.a;
        lw7Var.k(t9f.i(decorView));
        return dialog;
    }

    public final void m1() {
        wn6.n(this.Z.getParcelable("DATE_SELECTOR_KEY"));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.F1.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.G1.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.Y0;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.a
    public final void w0(Bundle bundle) throws Resources.NotFoundException {
        super.w0(bundle);
        if (bundle == null) {
            bundle = this.Z;
        }
        this.H1 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        wn6.n(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.J1 = (kw0) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        wn6.n(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.L1 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.M1 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.O1 = bundle.getInt("INPUT_MODE_KEY");
        this.P1 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.Q1 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.R1 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.S1 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.T1 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.U1 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.V1 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.W1 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.M1;
        if (text == null) {
            text = V0().getResources().getText(this.L1);
        }
        this.b2 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.c2 = text;
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.N1 ? wrb.mtrl_picker_fullscreen : wrb.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.N1) {
            viewInflate.findViewById(lob.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(n1(context), -2));
        } else {
            viewInflate.findViewById(lob.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(n1(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(lob.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = eaf.a;
        textView.setAccessibilityLiveRegion(1);
        this.Y1 = (CheckableImageButton) viewInflate.findViewById(lob.mtrl_picker_header_toggle);
        this.X1 = (TextView) viewInflate.findViewById(lob.mtrl_picker_title_text);
        this.Y1.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.Y1;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, am7.n(context, bob.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], am7.n(context, bob.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.Y1.setChecked(this.O1 != 0);
        eaf.j(this.Y1, null);
        CheckableImageButton checkableImageButton2 = this.Y1;
        this.Y1.setContentDescription(this.O1 == 1 ? checkableImageButton2.getContext().getString(wsb.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(wsb.mtrl_picker_toggle_to_text_input_mode));
        this.Y1.setOnClickListener(new eu5(9, this));
        m1();
        throw null;
    }
}
