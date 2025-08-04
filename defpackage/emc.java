package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.messages.scheduled.DateTimePicker;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.tamtam.messages.scheduled.SliderLayoutManager;

/* loaded from: classes2.dex */
public final class emc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ScheduledSendPickerDialogFragment Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emc(ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment, Continuation continuation) {
        super(2, continuation);
        this.Y = scheduledSendPickerDialogFragment;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        emc emcVar = (emc) n((vlc) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        emcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        emc emcVar = new emc(this.Y, continuation);
        emcVar.X = obj;
        return emcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        vlc vlcVar = (vlc) this.X;
        udd.q("ScheduledSendPickerDialogFragment", "new data " + vlcVar);
        ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment = this.Y;
        final DateTimePicker dateTimePickerB = scheduledSendPickerDialogFragment.n1().b();
        List list = vlcVar.a;
        dateTimePickerB.R0 = true;
        f6c adapter = dateTimePickerB.K0.getAdapter();
        z04 z04Var = adapter instanceof z04 ? (z04) adapter : null;
        if (z04Var != null) {
            final int i = vlcVar.d;
            final int i2 = 0;
            z04Var.F(list, new Runnable() { // from class: q04
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            final DateTimePicker dateTimePicker = dateTimePickerB;
                            RecyclerView recyclerView = dateTimePicker.K0;
                            ((SliderLayoutManager) recyclerView.getLayoutManager()).n1(i, dateTimePicker.U0);
                            final int i3 = 0;
                            recyclerView.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i4 = i3;
                                    DateTimePicker dateTimePicker2 = dateTimePicker;
                                    switch (i4) {
                                        case 0:
                                            dateTimePicker2.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker2.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker2.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                        case 1:
                            final DateTimePicker dateTimePicker2 = dateTimePickerB;
                            RecyclerView recyclerView2 = dateTimePicker2.M0;
                            ((SliderLayoutManager) recyclerView2.getLayoutManager()).n1(i, dateTimePicker2.U0);
                            final int i4 = 2;
                            recyclerView2.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i42 = i4;
                                    DateTimePicker dateTimePicker22 = dateTimePicker2;
                                    switch (i42) {
                                        case 0:
                                            dateTimePicker22.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker22.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker22.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final DateTimePicker dateTimePicker3 = dateTimePickerB;
                            RecyclerView recyclerView3 = dateTimePicker3.L0;
                            ((SliderLayoutManager) recyclerView3.getLayoutManager()).n1(i, dateTimePicker3.U0);
                            final int i5 = 1;
                            recyclerView3.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i42 = i5;
                                    DateTimePicker dateTimePicker22 = dateTimePicker3;
                                    switch (i42) {
                                        case 0:
                                            dateTimePicker22.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker22.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker22.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
        final DateTimePicker dateTimePickerB2 = scheduledSendPickerDialogFragment.n1().b();
        dateTimePickerB2.S0 = true;
        f6c adapter2 = dateTimePickerB2.L0.getAdapter();
        bje bjeVar = adapter2 instanceof bje ? (bje) adapter2 : null;
        if (bjeVar != null) {
            final int i3 = vlcVar.e;
            final int i4 = 2;
            bjeVar.F(vlcVar.b, new Runnable() { // from class: q04
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i4) {
                        case 0:
                            final DateTimePicker dateTimePicker = dateTimePickerB2;
                            RecyclerView recyclerView = dateTimePicker.K0;
                            ((SliderLayoutManager) recyclerView.getLayoutManager()).n1(i3, dateTimePicker.U0);
                            final int i32 = 0;
                            recyclerView.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i42 = i32;
                                    DateTimePicker dateTimePicker22 = dateTimePicker;
                                    switch (i42) {
                                        case 0:
                                            dateTimePicker22.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker22.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker22.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                        case 1:
                            final DateTimePicker dateTimePicker2 = dateTimePickerB2;
                            RecyclerView recyclerView2 = dateTimePicker2.M0;
                            ((SliderLayoutManager) recyclerView2.getLayoutManager()).n1(i3, dateTimePicker2.U0);
                            final int i42 = 2;
                            recyclerView2.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i422 = i42;
                                    DateTimePicker dateTimePicker22 = dateTimePicker2;
                                    switch (i422) {
                                        case 0:
                                            dateTimePicker22.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker22.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker22.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final DateTimePicker dateTimePicker3 = dateTimePickerB2;
                            RecyclerView recyclerView3 = dateTimePicker3.L0;
                            ((SliderLayoutManager) recyclerView3.getLayoutManager()).n1(i3, dateTimePicker3.U0);
                            final int i5 = 1;
                            recyclerView3.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i422 = i5;
                                    DateTimePicker dateTimePicker22 = dateTimePicker3;
                                    switch (i422) {
                                        case 0:
                                            dateTimePicker22.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker22.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker22.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
        final DateTimePicker dateTimePickerB3 = scheduledSendPickerDialogFragment.n1().b();
        dateTimePickerB3.T0 = true;
        f6c adapter3 = dateTimePickerB3.M0.getAdapter();
        bje bjeVar2 = adapter3 instanceof bje ? (bje) adapter3 : null;
        if (bjeVar2 != null) {
            final int i5 = vlcVar.f;
            final int i6 = 1;
            bjeVar2.F(vlcVar.c, new Runnable() { // from class: q04
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i6) {
                        case 0:
                            final DateTimePicker dateTimePicker = dateTimePickerB3;
                            RecyclerView recyclerView = dateTimePicker.K0;
                            ((SliderLayoutManager) recyclerView.getLayoutManager()).n1(i5, dateTimePicker.U0);
                            final int i32 = 0;
                            recyclerView.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i422 = i32;
                                    DateTimePicker dateTimePicker22 = dateTimePicker;
                                    switch (i422) {
                                        case 0:
                                            dateTimePicker22.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker22.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker22.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                        case 1:
                            final DateTimePicker dateTimePicker2 = dateTimePickerB3;
                            RecyclerView recyclerView2 = dateTimePicker2.M0;
                            ((SliderLayoutManager) recyclerView2.getLayoutManager()).n1(i5, dateTimePicker2.U0);
                            final int i42 = 2;
                            recyclerView2.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i422 = i42;
                                    DateTimePicker dateTimePicker22 = dateTimePicker2;
                                    switch (i422) {
                                        case 0:
                                            dateTimePicker22.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker22.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker22.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            final DateTimePicker dateTimePicker3 = dateTimePickerB3;
                            RecyclerView recyclerView3 = dateTimePicker3.L0;
                            ((SliderLayoutManager) recyclerView3.getLayoutManager()).n1(i5, dateTimePicker3.U0);
                            final int i52 = 1;
                            recyclerView3.post(new Runnable() { // from class: r04
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i422 = i52;
                                    DateTimePicker dateTimePicker22 = dateTimePicker3;
                                    switch (i422) {
                                        case 0:
                                            dateTimePicker22.R0 = false;
                                            break;
                                        case 1:
                                            dateTimePicker22.S0 = false;
                                            break;
                                        default:
                                            dateTimePicker22.T0 = false;
                                            break;
                                    }
                                }
                            });
                            break;
                    }
                }
            });
        }
        return jue.a;
    }
}
