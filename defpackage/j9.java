package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import androidx.media3.common.PlaybackException;
import java.io.File;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.messages.scheduled.DateTimePicker;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class j9 implements m9e, of3, tbf, j26, e21, agc, au, tn1, i83, rjd, lh7, nh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j9(hda hdaVar, mv4 mv4Var) {
        this.a = 18;
        this.c = hdaVar;
        this.b = mv4Var;
    }

    @Override // defpackage.rjd
    public void a(int i) {
        DateTimePicker dateTimePicker = (DateTimePicker) this.b;
        if (dateTimePicker.R0) {
            return;
        }
        v04 v04Var = (v04) ((z04) this.c).C(i);
        s04 s04Var = dateTimePicker.Q0;
        if (s04Var != null) {
            ScheduledSendPickerViewModel scheduledSendPickerViewModel = (ScheduledSendPickerViewModel) s04Var;
            udd.q("ScheduledSendPickerViewModel", "day = " + v04Var);
            grd grdVar = scheduledSendPickerViewModel.e;
            k04 k04Var = (k04) grdVar.getValue();
            if (k04Var == null || hhd.f(k04Var.a, v04Var)) {
                return;
            }
            grdVar.m(null, k04.a(k04Var, v04Var, null, null, 6));
            scheduledSendPickerViewModel.f();
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 1:
                udd.q("oz", "Attach downloaded");
                oz ozVar = (oz) obj3;
                ozVar.b.o((mz) obj2, (File) obj);
                ozVar.a.C(false);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                y52 y52Var = (y52) obj;
                ((t52) obj3).getClass();
                y52Var.c = (m62) obj2;
                t52.q(y52Var);
                y52Var.x = 0L;
                y52Var.m = 0;
                break;
            case LangUtils.HASH_SEED /* 17 */:
                y52 y52Var2 = (y52) obj;
                t52 t52Var = (t52) obj3;
                t52Var.getClass();
                Map mapD = y52Var2.d();
                j2b j2bVar = (j2b) t52Var.n;
                mapD.remove(Long.valueOf(j2bVar.a.s()));
                if (((i22) obj2).Y()) {
                    Iterator it = Collections.singletonList(Long.valueOf(j2bVar.a.s())).iterator();
                    while (it.hasNext()) {
                        y52Var2.R.remove((Long) it.next());
                    }
                }
                t52.q(y52Var2);
                y52Var2.x = 0L;
                break;
            default:
                gi3 gi3Var = (gi3) obj;
                gi3Var.k = (mi3) obj3;
                gi3Var.i = (li3) obj2;
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        xo0 xo0Var = (xo0) obj;
        gvf gvfVar = (gvf) this.b;
        gvfVar.getClass();
        uj3 uj3Var = (uj3) ((Map) this.c).get(Long.valueOf(xo0Var.a));
        if (uj3Var == null) {
            udd.p("gvf", "prepareBotCommandItems, contactInfo is null, botId: %d", Long.valueOf(xo0Var.a));
            return new ep0(null, xo0Var.a, gvfVar.d(xo0Var, null), xo0Var.c);
        }
        return new ep0(ehe.c(uj3Var.A0), xo0Var.a, gvfVar.d(xo0Var, uj3Var), xo0Var.c);
    }

    @Override // defpackage.agc
    public void b() {
        e01 e01Var;
        gl1 gl1Var;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 6:
                zz0 zz0Var = (zz0) obj2;
                if (zz0Var.T0 != null && (e01Var = zz0Var.Q0) != null) {
                    ((lv1) e01Var).w((dgc) obj);
                    break;
                }
                break;
            default:
                hl1 hl1Var = (hl1) obj2;
                if (hhd.f(hl1Var.L0, Boolean.TRUE) && (gl1Var = hl1Var.K0) != null) {
                    k77[] k77VarArr = CallTopPanelWidget.o;
                    CallTopPanelWidget callTopPanelWidget = (CallTopPanelWidget) ((lhd) gl1Var).b;
                    if (!((aj1) callTopPanelWidget.a.getValue()).u()) {
                        mq3 mq3VarB = pfa.a(1).d().j((dgc) obj).b();
                        u81 u81Var = (u81) callTopPanelWidget.m0().b.G0.a.getValue();
                        pq3 pq3Var = bja.a;
                        boolean z = !u81Var.g;
                        y11 y11Var = u81Var.f;
                        boolean z2 = (y11Var != null ? y11Var.a : null) != null;
                        lg7 lg7VarC = hwf.c();
                        if (z) {
                            lg7VarC.add(bja.a);
                        }
                        if (z2) {
                            lg7VarC.add(bja.b);
                        }
                        mq3VarB.e(hwf.a(lg7VarC)).build().q(callTopPanelWidget);
                        break;
                    } else {
                        taf.o(callTopPanelWidget.m0().b.Q0, kh1.C);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.m9e
    public void c(j9e j9eVar, int i) {
        String strU;
        switch (this.a) {
            case 0:
                List list = (List) ((u5g) this.b).b;
                if (list.isEmpty()) {
                    return;
                }
                View view = j9eVar.e;
                gda gdaVar = view instanceof gda ? (gda) view : null;
                k9 k9Var = (k9) list.get(i);
                hda hdaVar = (hda) this.c;
                sz9 sz9Var = new sz9(String.valueOf(k9Var.a), i == hdaVar.getSelectedTabPosition() ? 1 : 2, 56, hdaVar.getContext().getString(k9Var.b));
                if (gdaVar != null) {
                    gdaVar.setTabItem(sz9Var);
                    return;
                }
                gda gdaVar2 = new gda(hdaVar.getContext());
                gdaVar2.setTabItem(sz9Var);
                j9eVar.e = gdaVar2;
                l9e l9eVar = j9eVar.g;
                if (l9eVar != null) {
                    l9eVar.e();
                    return;
                }
                return;
            case 7:
                f71 f71Var = (f71) this.b;
                if (f71Var.a.isEmpty()) {
                    return;
                }
                View view2 = j9eVar.e;
                gda gdaVar3 = view2 instanceof gda ? (gda) view2 : null;
                h71 h71Var = (h71) f71Var.a.get(i);
                hda hdaVar2 = (hda) this.c;
                sz9 sz9Var2 = new sz9(String.valueOf(h71Var.a), hdaVar2.getContext().getString(h71Var.b), i == hdaVar2.getSelectedTabPosition() ? 1 : 2, new pz9(0), null, null);
                if (gdaVar3 != null) {
                    gdaVar3.setTabItem(sz9Var2);
                    return;
                }
                gda gdaVar4 = new gda(hdaVar2.getContext());
                gdaVar4.setTabItem(sz9Var2);
                j9eVar.e = gdaVar4;
                l9e l9eVar2 = j9eVar.g;
                if (l9eVar2 != null) {
                    l9eVar2.e();
                    return;
                }
                return;
            default:
                hda hdaVar3 = (hda) this.c;
                int selectedTabPosition = hdaVar3.getSelectedTabPosition();
                View view3 = j9eVar.e;
                gda gdaVar5 = view3 instanceof gda ? (gda) view3 : null;
                ie2 ie2Var = (ie2) ((List) ((mv4) this.b).b).get(i);
                boolean z = i == selectedTabPosition;
                Context context = hdaVar3.getContext();
                int iOrdinal = ie2Var.ordinal();
                if (iOrdinal == 0) {
                    strU = d8.u(context, l8a.u0);
                } else if (iOrdinal == 1) {
                    strU = d8.u(context, l8a.s0);
                } else if (iOrdinal == 2) {
                    strU = d8.u(context, l8a.t0);
                } else {
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strU = d8.u(context, l8a.r0);
                }
                sz9 sz9Var3 = new sz9(String.valueOf(ie2Var.ordinal()), z ? 1 : 2, 8, strU);
                if (gdaVar5 != null) {
                    gdaVar5.setTabItem(sz9Var3);
                    return;
                }
                gda gdaVar6 = new gda(hdaVar3.getContext());
                gdaVar6.setTabItem(sz9Var3);
                j9eVar.e = gdaVar6;
                l9e l9eVar3 = j9eVar.g;
                if (l9eVar3 != null) {
                    l9eVar3.e();
                    return;
                }
                return;
        }
    }

    @Override // defpackage.nh7
    public void d(Object obj, wi5 wi5Var) {
        ((hd) obj).u((kya) this.c, new b2b(wi5Var, ((g44) this.b).X));
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        String str = (String) this.b;
        t73 t73Var = (t73) this.c;
        try {
            Trace.beginSection(str);
            return t73Var.f.h(uwbVar);
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.e21
    public void i(q7 q7Var) {
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 5:
                w6 w6Var = (w6) q7Var;
                f21 f21Var = (f21) obj2;
                zz0 zz0Var = (zz0) obj;
                if (w6Var instanceof t6) {
                    f21Var.getClass();
                    e01 e01Var = zz0Var.Q0;
                    if (e01Var != null) {
                        ((lv1) e01Var).A(true);
                    }
                    zq3 zq3Var = f21Var.a;
                    if (zq3Var != null) {
                        zq3Var.dismiss();
                    }
                    f21Var.a = null;
                    return;
                }
                if (w6Var instanceof u6) {
                    f21Var.getClass();
                    e01 e01Var2 = zz0Var.Q0;
                    if (e01Var2 != null) {
                        ((lv1) e01Var2).A(false);
                    }
                    zq3 zq3Var2 = f21Var.a;
                    if (zq3Var2 != null) {
                        zq3Var2.dismiss();
                    }
                    f21Var.a = null;
                    return;
                }
                if (w6Var instanceof v6) {
                    f21Var.getClass();
                    e01 e01Var3 = zz0Var.Q0;
                    if (e01Var3 != null) {
                        k77[] k77VarArr = CallBottomPanelWidget.w0;
                        taf.o(((CallBottomPanelWidget) ((lv1) e01Var3).b).m0().c.Q0, ih1.C);
                    }
                    zq3 zq3Var3 = f21Var.a;
                    if (zq3Var3 != null) {
                        zq3Var3.dismiss();
                    }
                    f21Var.a = null;
                    return;
                }
                if (!(w6Var instanceof s6)) {
                    throw new NoWhenBranchMatchedException();
                }
                f21Var.getClass();
                e01 e01Var4 = zz0Var.Q0;
                if (e01Var4 != null) {
                    k77[] k77VarArr2 = CallBottomPanelWidget.w0;
                    taf.o(((CallBottomPanelWidget) ((lv1) e01Var4).b).m0().c.Q0, jh1.C);
                }
                zq3 zq3Var4 = f21Var.a;
                if (zq3Var4 != null) {
                    zq3Var4.dismiss();
                }
                f21Var.a = null;
                return;
            default:
                z6 z6Var = (z6) q7Var;
                f21 f21Var2 = (f21) obj2;
                el1 el1Var = (el1) obj;
                if (z6Var instanceof y6) {
                    f21Var2.getClass();
                    gl1 gl1Var = el1Var.P0;
                    if (gl1Var != null) {
                        ((lhd) gl1Var).A(raf.a);
                    }
                    zq3 zq3Var5 = f21Var2.a;
                    if (zq3Var5 != null) {
                        zq3Var5.dismiss();
                    }
                    f21Var2.a = null;
                    return;
                }
                if (!(z6Var instanceof x6)) {
                    throw new NoWhenBranchMatchedException();
                }
                f21Var2.getClass();
                gl1 gl1Var2 = el1Var.P0;
                if (gl1Var2 != null) {
                    ((lhd) gl1Var2).A(raf.c);
                }
                zq3 zq3Var6 = f21Var2.a;
                if (zq3Var6 != null) {
                    zq3Var6.dismiss();
                }
                f21Var2.a = null;
                return;
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        hd hdVar = (hd) obj;
        switch (this.a) {
            case 22:
                hdVar.C((gd) this.b, (wxa) this.c);
                break;
            case 23:
            default:
                gd gdVar = (gd) this.b;
                r8f r8fVar = (r8f) this.c;
                hdVar.T(gdVar, r8fVar);
                int i = r8fVar.a;
                break;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                hdVar.E((gd) this.b, (a39) this.c);
                break;
            case 25:
                hdVar.A0((gd) this.b, (spe) this.c);
                break;
            case 26:
                hdVar.m0((gd) this.b, (PlaybackException) this.c);
                break;
            case 27:
                hdVar.K((gd) this.b, (l24) this.c);
                break;
            case 28:
                hdVar.N((gd) this.b, (k20) this.c);
                break;
        }
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case 11:
                ((yr1) this.b).getClass();
                ((w30) this.c).b(new xr1(sn1Var, 0));
                return "submitStillCapture";
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                es1 es1Var = (es1) this.b;
                es1Var.getClass();
                pa2.A().execute(new g5(es1Var, (AtomicReference) this.c, sn1Var, 13));
                return "OnScreenFlashStart";
            default:
                hv1 hv1Var = (hv1) this.b;
                hv1Var.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Context context = (Context) this.c;
                Executor executor = hv1Var.d;
                executor.execute(new gv1(hv1Var, context, executor, 1, sn1Var, jElapsedRealtime));
                return "CameraX initInternal";
        }
    }

    public /* synthetic */ j9(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public ch7 mo45apply(Object obj) {
        switch (this.a) {
            case 10:
                ww1 ww1Var = (ww1) this.b;
                ww1Var.a();
                ((xc4) this.c).a();
                return ww1Var.m();
            default:
                es1 es1Var = (es1) this.b;
                es1Var.getClass();
                return hwf.f(new vd4((vn1) ((ch7) this.c), es1Var.c, TimeUnit.SECONDS.toMillis(3L)));
        }
    }
}
