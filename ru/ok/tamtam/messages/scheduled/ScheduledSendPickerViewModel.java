package ru.ok.tamtam.messages.scheduled;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import defpackage.am7;
import defpackage.c3d;
import defpackage.cmb;
import defpackage.grd;
import defpackage.hc9;
import defpackage.hrd;
import defpackage.jmc;
import defpackage.k04;
import defpackage.k77;
import defpackage.kmc;
import defpackage.lmc;
import defpackage.m7c;
import defpackage.oi4;
import defpackage.p0e;
import defpackage.r7e;
import defpackage.s04;
import defpackage.t0c;
import defpackage.tkc;
import defpackage.u5b;
import defpackage.udd;
import defpackage.v04;
import defpackage.vfc;
import defpackage.vlc;
import defpackage.whc;
import defpackage.xs7;
import defpackage.z3d;
import defpackage.zie;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lru/ok/tamtam/messages/scheduled/ScheduledSendPickerViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Ls04;", "Landroid/app/Application;", "app", "Ltkc;", "savedStateHandle", "<init>", "(Landroid/app/Application;Ltkc;)V", "scheduled-send-picker-dialog_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class ScheduledSendPickerViewModel extends AndroidViewModel implements s04 {
    public static final /* synthetic */ k77[] p = {new hc9(ScheduledSendPickerViewModel.class, "sendWithNotification", "getSendWithNotification()Z"), c3d.g(m7c.a, ScheduledSendPickerViewModel.class, "allowWorkHours", "getAllowWorkHours()Z")};
    public final grd c;
    public final t0c d;
    public final grd e;
    public final t0c f;
    public final r7e g;
    public final r7e h;
    public final r7e i;
    public final r7e j;
    public final grd k;
    public final t0c l;
    public final grd m;
    public final t0c n;
    public final lmc o;

    public ScheduledSendPickerViewModel(Application application, tkc tkcVar) {
        super(application);
        grd grdVarA = hrd.a(null);
        this.c = grdVarA;
        this.d = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.e = grdVarA2;
        this.f = new t0c(grdVarA2);
        this.g = new r7e(new u5b(16, application));
        this.h = new r7e(new vfc(2));
        this.i = new r7e(new vfc(3));
        this.j = new r7e(new u5b(17, this));
        xs7.E(am7.r(this), oi4.a, null, new jmc(tkcVar, this, null), 2);
        Boolean bool = Boolean.TRUE;
        grd grdVarA3 = hrd.a(bool);
        this.k = grdVarA3;
        this.l = new t0c(grdVarA3);
        grd grdVarA4 = hrd.a(null);
        this.m = grdVarA4;
        this.n = new t0c(grdVarA4);
        this.o = new lmc(9, bool);
    }

    public static final vlc e(ScheduledSendPickerViewModel scheduledSendPickerViewModel) {
        int i;
        int i2;
        zie zieVar;
        zie zieVar2;
        scheduledSendPickerViewModel.getClass();
        Calendar calendar = Calendar.getInstance();
        if (!scheduledSendPickerViewModel.b.getResources().getBoolean(cmb.small_time_offset)) {
            calendar.add(12, 5);
        } else if (calendar.get(13) > 35) {
            calendar.add(12, 2);
        } else {
            calendar.add(12, 1);
        }
        int i3 = calendar.get(11);
        grd grdVar = scheduledSendPickerViewModel.e;
        k04 k04Var = (k04) grdVar.getValue();
        int i4 = 0;
        int i5 = (k04Var == null || (zieVar2 = k04Var.b) == null) ? 0 : zieVar2.a;
        if (i5 < i3) {
            i5 = i3;
        }
        ArrayList arrayListC = z3d.C(i3);
        Iterator it = arrayListC.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((zie) it.next()).a == i5) {
                i = i6;
                break;
            }
            i6++;
        }
        int i7 = calendar.get(12);
        k04 k04Var2 = (k04) grdVar.getValue();
        int i8 = (k04Var2 == null || (zieVar = k04Var2.c) == null) ? 0 : zieVar.a;
        if (i5 == i3) {
            i8 = i7;
        }
        if (i5 != i3) {
            i7 = 0;
        }
        ArrayList arrayListG = z3d.G(i7);
        Iterator it2 = arrayListG.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i2 = -1;
                break;
            }
            if (((zie) it2.next()).a == i8) {
                i2 = i4;
                break;
            }
            i4++;
        }
        return new vlc((List) scheduledSendPickerViewModel.j.getValue(), arrayListC, arrayListG, 0, i, i2);
    }

    public final void f() {
        v04 v04Var;
        zie zieVar;
        zie zieVar2;
        grd grdVar = this.e;
        k04 k04Var = (k04) grdVar.getValue();
        if (k04Var == null || (v04Var = k04Var.a) == null) {
            return;
        }
        Integer num = null;
        if (p0e.M(v04Var.X, this.b.getString(whc.u), true)) {
            xs7.E(am7.r(this), oi4.a, null, new kmc(this, null), 2);
            return;
        }
        k04 k04Var2 = (k04) grdVar.getValue();
        v04 v04Var2 = k04Var2 != null ? k04Var2.a : null;
        r7e r7eVar = this.j;
        if (v04Var2 != null) {
            int iIndexOf = ((List) r7eVar.getValue()).indexOf(v04Var2);
            Integer numValueOf = Integer.valueOf(iIndexOf);
            if (iIndexOf >= 0) {
                num = numValueOf;
            }
        } else {
            num = 0;
        }
        k04 k04Var3 = (k04) grdVar.getValue();
        int i = (k04Var3 == null || (zieVar2 = k04Var3.b) == null) ? 0 : zieVar2.a;
        k04 k04Var4 = (k04) grdVar.getValue();
        g(new vlc((List) r7eVar.getValue(), (List) this.h.getValue(), (List) this.i.getValue(), num != null ? num.intValue() : 0, i, (k04Var4 == null || (zieVar = k04Var4.c) == null) ? 0 : zieVar.a));
    }

    public final void g(vlc vlcVar) {
        udd.p("ScheduledSendPickerViewModel", "setData %s", vlcVar);
        this.c.m(null, vlcVar);
        this.e.m(null, new k04((v04) vlcVar.a.get(vlcVar.d), (zie) vlcVar.b.get(vlcVar.e), (zie) vlcVar.c.get(vlcVar.f)));
        h();
    }

    public final boolean h() {
        udd.q("ScheduledSendPickerViewModel", "validateSelectedTime");
        k04 k04Var = (k04) this.e.getValue();
        if (k04Var == null) {
            return false;
        }
        boolean z = System.currentTimeMillis() < k04Var.b();
        udd.q("ScheduledSendPickerViewModel", "validateSelectedTime: " + z);
        this.k.m(null, Boolean.valueOf(z));
        return z;
    }
}
