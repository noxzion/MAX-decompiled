package com.google.android.material.datepicker;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.b7c;
import defpackage.e69;
import defpackage.f69;
import defpackage.f6c;
import defpackage.jze;
import defpackage.kw0;
import defpackage.lob;
import defpackage.n6c;
import defpackage.nfc;
import defpackage.vmb;
import defpackage.wrb;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class c extends f6c {
    public final nfc X;
    public final int Y;
    public final kw0 o;

    public c(ContextThemeWrapper contextThemeWrapper, kw0 kw0Var, nfc nfcVar) {
        e69 e69Var = kw0Var.a;
        e69 e69Var2 = kw0Var.o;
        if (e69Var.a.compareTo(e69Var2.a) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (e69Var2.a.compareTo(kw0Var.b.a) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.Y = (contextThemeWrapper.getResources().getDimensionPixelSize(vmb.mtrl_calendar_day_height) * f69.o) + (MaterialDatePicker.o1(contextThemeWrapper, R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(vmb.mtrl_calendar_day_height) : 0);
        this.o = kw0Var;
        this.X = nfcVar;
        A(true);
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.o.Z;
    }

    @Override // defpackage.f6c
    public final long k(int i) {
        Calendar calendarB = jze.b(this.o.a.a);
        calendarB.add(2, i);
        return new e69(calendarB).a.getTimeInMillis();
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        b bVar = (b) b7cVar;
        kw0 kw0Var = this.o;
        Calendar calendarB = jze.b(kw0Var.a.a);
        calendarB.add(2, i);
        e69 e69Var = new e69(calendarB);
        bVar.J0.setText(e69Var.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.K0.findViewById(lob.month_grid);
        if (materialCalendarGridView.a() == null || !e69Var.equals(materialCalendarGridView.a().a)) {
            new f69(e69Var, kw0Var);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(wrb.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.o1(viewGroup.getContext(), R.attr.windowFullscreen)) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new n6c(-1, this.Y));
        return new b(linearLayout, true);
    }
}
