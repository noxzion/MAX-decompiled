package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.kw0;
import defpackage.wn6;

/* loaded from: classes.dex */
public final class MaterialTextInputPicker<S> extends PickerFragment<S> {
    public int q1;
    public kw0 r1;

    @Override // androidx.fragment.app.a
    public final void M0(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.q1);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.r1);
    }

    @Override // androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        if (bundle == null) {
            bundle = this.Z;
        }
        this.q1 = bundle.getInt("THEME_RES_ID_KEY");
        wn6.n(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.r1 = (kw0) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(e0(), this.q1));
        throw null;
    }
}
