package ru.ok.tamtam.messages.scheduled;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ade;
import defpackage.bje;
import defpackage.brb;
import defpackage.db4;
import defpackage.fja;
import defpackage.j9;
import defpackage.n51;
import defpackage.omb;
import defpackage.qrb;
import defpackage.r7e;
import defpackage.rjd;
import defpackage.s04;
import defpackage.uha;
import defpackage.w04;
import defpackage.wce;
import defpackage.z04;
import kotlin.Metadata;
import ru.ok.tamtam.messages.scheduled.DateTimePicker;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lru/ok/tamtam/messages/scheduled/DateTimePicker;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lade;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ls04;", "listener", "Ljue;", "setListener$scheduled_send_picker_dialog_release", "(Ls04;)V", "setListener", "scheduled-send-picker-dialog_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class DateTimePicker extends ConstraintLayout implements ade {
    public final RecyclerView K0;
    public final RecyclerView L0;
    public final RecyclerView M0;
    public final View N0;
    public final View O0;
    public final TextView P0;
    public s04 Q0;
    public boolean R0;
    public boolean S0;
    public boolean T0;
    public final int U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePicker(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        wce wceVarE;
        super(context, attributeSet);
        final int i = 1;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(omb.date_picker_today_margin_top);
        this.U0 = dimensionPixelSize;
        View.inflate(context, qrb.date_time_picker, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(brb.days_recycler_view);
        this.K0 = recyclerView;
        RecyclerView recyclerView2 = (RecyclerView) findViewById(brb.hours_recycler_view);
        this.L0 = recyclerView2;
        RecyclerView recyclerView3 = (RecyclerView) findViewById(brb.minutes_recycler_view);
        this.M0 = recyclerView3;
        this.N0 = findViewById(brb.top_line);
        this.O0 = findViewById(brb.bottom_line);
        this.P0 = (TextView) findViewById(brb.time_divider);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(omb.date_picker_item_height);
        z04 z04Var = new z04(w04.k);
        z04Var.A(true);
        recyclerView.setAdapter(z04Var);
        recyclerView.setHasFixedSize(true);
        recyclerView.j(new n51(dimensionPixelSize, 2));
        recyclerView.setLayoutManager(new SliderLayoutManager(context, new j9(this, 21, z04Var)));
        recyclerView.setEdgeEffectFactory(new uha(dimensionPixelSize2));
        final bje bjeVar = new bje();
        recyclerView2.setAdapter(bjeVar);
        recyclerView2.setHasFixedSize(true);
        recyclerView2.setItemAnimator(null);
        recyclerView2.j(new n51(dimensionPixelSize, 2));
        final int i2 = 0;
        recyclerView2.setLayoutManager(new SliderLayoutManager(context, new rjd(this) { // from class: p04
            public final /* synthetic */ DateTimePicker b;

            {
                this.b = this;
            }

            @Override // defpackage.rjd
            public final void a(int i3) {
                switch (i2) {
                    case 0:
                        DateTimePicker dateTimePicker = this.b;
                        if (!dateTimePicker.S0) {
                            zie zieVar = (zie) bjeVar.C(i3);
                            s04 s04Var = dateTimePicker.Q0;
                            if (s04Var != null) {
                                ScheduledSendPickerViewModel scheduledSendPickerViewModel = (ScheduledSendPickerViewModel) s04Var;
                                udd.q("ScheduledSendPickerViewModel", "hour = " + zieVar);
                                grd grdVar = scheduledSendPickerViewModel.e;
                                k04 k04Var = (k04) grdVar.getValue();
                                if (k04Var != null && !hhd.f(k04Var.b, zieVar)) {
                                    grdVar.m(null, k04.a(k04Var, null, zieVar, null, 5));
                                    scheduledSendPickerViewModel.f();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        DateTimePicker dateTimePicker2 = this.b;
                        if (!dateTimePicker2.T0) {
                            zie zieVar2 = (zie) bjeVar.C(i3);
                            s04 s04Var2 = dateTimePicker2.Q0;
                            if (s04Var2 != null) {
                                ScheduledSendPickerViewModel scheduledSendPickerViewModel2 = (ScheduledSendPickerViewModel) s04Var2;
                                udd.q("ScheduledSendPickerViewModel", "minute = " + zieVar2);
                                grd grdVar2 = scheduledSendPickerViewModel2.e;
                                k04 k04Var2 = (k04) grdVar2.getValue();
                                if (k04Var2 != null && !hhd.f(k04Var2.c, zieVar2)) {
                                    grdVar2.m(null, k04.a(k04Var2, null, null, zieVar2, 3));
                                    scheduledSendPickerViewModel2.h();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        }));
        recyclerView2.setEdgeEffectFactory(new uha(dimensionPixelSize2));
        final bje bjeVar2 = new bje();
        recyclerView3.setAdapter(bjeVar2);
        recyclerView3.setItemAnimator(null);
        recyclerView3.setHasFixedSize(true);
        recyclerView3.j(new n51(dimensionPixelSize, 2));
        recyclerView3.setLayoutManager(new SliderLayoutManager(context, new rjd(this) { // from class: p04
            public final /* synthetic */ DateTimePicker b;

            {
                this.b = this;
            }

            @Override // defpackage.rjd
            public final void a(int i3) {
                switch (i) {
                    case 0:
                        DateTimePicker dateTimePicker = this.b;
                        if (!dateTimePicker.S0) {
                            zie zieVar = (zie) bjeVar2.C(i3);
                            s04 s04Var = dateTimePicker.Q0;
                            if (s04Var != null) {
                                ScheduledSendPickerViewModel scheduledSendPickerViewModel = (ScheduledSendPickerViewModel) s04Var;
                                udd.q("ScheduledSendPickerViewModel", "hour = " + zieVar);
                                grd grdVar = scheduledSendPickerViewModel.e;
                                k04 k04Var = (k04) grdVar.getValue();
                                if (k04Var != null && !hhd.f(k04Var.b, zieVar)) {
                                    grdVar.m(null, k04.a(k04Var, null, zieVar, null, 5));
                                    scheduledSendPickerViewModel.f();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        DateTimePicker dateTimePicker2 = this.b;
                        if (!dateTimePicker2.T0) {
                            zie zieVar2 = (zie) bjeVar2.C(i3);
                            s04 s04Var2 = dateTimePicker2.Q0;
                            if (s04Var2 != null) {
                                ScheduledSendPickerViewModel scheduledSendPickerViewModel2 = (ScheduledSendPickerViewModel) s04Var2;
                                udd.q("ScheduledSendPickerViewModel", "minute = " + zieVar2);
                                grd grdVar2 = scheduledSendPickerViewModel2.e;
                                k04 k04Var2 = (k04) grdVar2.getValue();
                                if (k04Var2 != null && !hhd.f(k04Var2.c, zieVar2)) {
                                    grdVar2.m(null, k04.a(k04Var2, null, null, zieVar2, 3));
                                    scheduledSendPickerViewModel2.h();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        }));
        recyclerView3.setEdgeEffectFactory(new uha(dimensionPixelSize2));
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context2 = getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context2);
        }
        z(wceVarE);
    }

    public final void setListener$scheduled_send_picker_dialog_release(s04 listener) {
        this.Q0 = listener;
    }

    @Override // defpackage.ade
    public final void z(wce wceVar) {
        setBackgroundColor(wceVar.m);
        View view = this.N0;
        int i = wceVar.k;
        view.setBackgroundColor(i);
        this.O0.setBackgroundColor(i);
        this.P0.setTextColor(wceVar.F);
    }
}
