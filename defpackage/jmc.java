package defpackage;

import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;

/* loaded from: classes2.dex */
public final class jmc extends l5e implements i26 {
    public final /* synthetic */ tkc X;
    public final /* synthetic */ ScheduledSendPickerViewModel Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jmc(tkc tkcVar, ScheduledSendPickerViewModel scheduledSendPickerViewModel, Continuation continuation) {
        super(2, continuation);
        this.X = tkcVar;
        this.Y = scheduledSendPickerViewModel;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jmc jmcVar = (jmc) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jmcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jmc(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object obj2;
        vlc vlcVarE;
        int i;
        wx3.H(obj);
        tkc tkcVar = this.X;
        LinkedHashMap linkedHashMap = tkcVar.a;
        try {
            obj2 = linkedHashMap.get("ScheduledSendPickerViewModel:delayed_attrs");
        } catch (ClassCastException unused) {
            linkedHashMap.remove("ScheduledSendPickerViewModel:delayed_attrs");
            hr1.r(tkcVar.c.remove("ScheduledSendPickerViewModel:delayed_attrs"));
            tkcVar.d.remove("ScheduledSendPickerViewModel:delayed_attrs");
            obj2 = null;
        }
        nd4 nd4Var = obj2 instanceof nd4 ? (nd4) obj2 : null;
        ScheduledSendPickerViewModel scheduledSendPickerViewModel = this.Y;
        if (nd4Var != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(nd4Var.a);
            int i2 = calendar.get(5);
            int i3 = calendar.get(2);
            int i4 = calendar.get(1);
            int i5 = calendar.get(11);
            int i6 = calendar.get(12);
            vlc vlcVarE2 = ScheduledSendPickerViewModel.e(scheduledSendPickerViewModel);
            vlc vlcVarE3 = ScheduledSendPickerViewModel.e(scheduledSendPickerViewModel);
            vlc vlcVarE4 = ScheduledSendPickerViewModel.e(scheduledSendPickerViewModel);
            List list = vlcVarE2.a;
            Iterator it = list.iterator();
            int i7 = 0;
            while (true) {
                i = -1;
                if (!it.hasNext()) {
                    i7 = -1;
                    break;
                }
                v04 v04Var = (v04) it.next();
                if (v04Var.o == i4 && v04Var.c == i3 && v04Var.b == i2) {
                    break;
                }
                i7++;
            }
            int i8 = i7 < 0 ? 0 : i7;
            List list2 = vlcVarE3.b;
            Iterator it2 = list2.iterator();
            int i9 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i9 = -1;
                    break;
                }
                if (((zie) it2.next()).a == i5) {
                    break;
                }
                i9++;
            }
            int i10 = i9 < 0 ? 0 : i9;
            List list3 = vlcVarE4.c;
            Iterator it3 = list3.iterator();
            int i11 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (((zie) it3.next()).a == i6) {
                    i = i11;
                    break;
                }
                i11++;
            }
            vlcVarE = new vlc(list, list2, list3, i8, i10, i < 0 ? 0 : i);
        } else {
            vlcVarE = ScheduledSendPickerViewModel.e(scheduledSendPickerViewModel);
        }
        scheduledSendPickerViewModel.e.m(null, new k04((v04) vlcVarE.a.get(vlcVarE.d), (zie) vlcVarE.b.get(vlcVarE.e), (zie) vlcVarE.c.get(vlcVarE.f)));
        scheduledSendPickerViewModel.c.m(null, vlcVarE);
        return jue.a;
    }
}
