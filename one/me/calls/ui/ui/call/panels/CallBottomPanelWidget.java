package one.me.calls.ui.ui.call.panels;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.aj1;
import defpackage.bc;
import defpackage.c3d;
import defpackage.c6;
import defpackage.ck5;
import defpackage.dj1;
import defpackage.e3;
import defpackage.ez3;
import defpackage.h01;
import defpackage.hwf;
import defpackage.hy7;
import defpackage.im;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.l31;
import defpackage.lv1;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nq3;
import defpackage.ob7;
import defpackage.qna;
import defpackage.s;
import defpackage.t97;
import defpackage.tq3;
import defpackage.u01;
import defpackage.uob;
import defpackage.w01;
import defpackage.wia;
import defpackage.wx3;
import defpackage.x01;
import defpackage.x54;
import defpackage.y01;
import defpackage.z01;
import defpackage.z11;
import java.util.Iterator;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/calls/ui/ui/call/panels/CallBottomPanelWidget;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class CallBottomPanelWidget extends Widget implements tq3 {
    public static final /* synthetic */ k77[] w0 = {new khb(CallBottomPanelWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;", 0), c3d.g(m7c.a, CallBottomPanelWidget.class, "audioLevelJob", "getAudioLevelJob()Lkotlinx/coroutines/Job;"), new khb(CallBottomPanelWidget.class, "callBottomPanel", "getCallBottomPanel()Lone/me/calls/ui/view/controls/CallBottomControlViewWrapper;", 0)};
    public final e3 X;
    public nq3 Y;
    public final n0c Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;

    public CallBottomPanelWidget(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    public final h01 l0() {
        return (h01) this.Z.T0(this, w0[2]);
    }

    public final u01 m0() {
        return (u01) this.o.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        bc bcVar = m0().Z;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(bcVar, getViewLifecycleOwner().R(), ob7Var), new w01(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(m0().w0, getViewLifecycleOwner().R(), ob7Var), new x01(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(m0().y0, getViewLifecycleOwner().R(), ob7Var), new y01(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(m0().z0, getViewLifecycleOwner().R(), ob7Var), new z01(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        h01 h01Var = new h01(getContext());
        h01Var.setId(uob.call_bottom_control);
        h01Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return h01Var;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.X.o1(this, w0[1], null);
        l0().a();
        nq3 nq3Var = this.Y;
        if (nq3Var != null) {
            nq3Var.dismiss();
        }
        this.Y = null;
    }

    @Override // defpackage.tq3
    public final void onDismiss() {
        this.Y = null;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        t97 t97Var = this.a;
        boolean z = false;
        boolean z2 = i == 159 && ((qna) t97Var.getValue()).b(qna.l);
        if (i == 160 && ((qna) t97Var.getValue()).b(qna.h)) {
            z = true;
        }
        hy7 hy7Var = hy7.b;
        if (z2) {
            m0().u(hy7Var);
        } else if (z) {
            m0().s(hy7Var);
        }
        if (z2 || z) {
            dj1 dj1Var = (dj1) this.b.getValue();
            im imVarRequireActivity = requireActivity();
            dj1Var.getClass();
            dj1.d(imVarRequireActivity);
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        l0().setClickListener(new lv1(5, this));
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        Object next;
        CallsAudioDeviceInfo callsAudioDeviceInfoB;
        u01 u01VarM0 = m0();
        Iterator it = u01VarM0.q().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((l31) next).getId() == i) {
                    break;
                }
            }
        }
        l31 l31Var = (l31) next;
        if (l31Var == null || (callsAudioDeviceInfoB = l31Var.b()) == null) {
            return;
        }
        u01VarM0.r().j(callsAudioDeviceInfoB);
    }

    public CallBottomPanelWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(inc.class, new inc("default"), Widget.ARG_SCOPE_ID);
        z11 z11Var = z11.a;
        this.a = z11Var.getAccessor().d(qna.class);
        this.b = z11Var.getAccessor().d(dj1.class);
        k77 k77Var = w0[0];
        this.c = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, aj1.class, null);
        this.o = createViewModelLazy(u01.class, new s(7, new c6(16, this)));
        this.X = hwf.t();
        this.Z = viewBinding(uob.call_bottom_control);
    }
}
