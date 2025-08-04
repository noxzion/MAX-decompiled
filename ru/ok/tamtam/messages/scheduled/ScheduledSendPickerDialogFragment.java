package ru.ok.tamtam.messages.scheduled;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.a24;
import defpackage.ae6;
import defpackage.bmc;
import defpackage.c14;
import defpackage.ck5;
import defpackage.cmc;
import defpackage.d6c;
import defpackage.dmc;
import defpackage.emc;
import defpackage.ez3;
import defpackage.fae;
import defpackage.fmc;
import defpackage.fy5;
import defpackage.gae;
import defpackage.gmc;
import defpackage.hmc;
import defpackage.ik5;
import defpackage.imc;
import defpackage.jjd;
import defpackage.k77;
import defpackage.ka;
import defpackage.ke;
import defpackage.m7c;
import defpackage.nc7;
import defpackage.nw2;
import defpackage.pvb;
import defpackage.pxa;
import defpackage.qf3;
import defpackage.qrb;
import defpackage.rx5;
import defpackage.s16;
import defpackage.t97;
import defpackage.vfc;
import defpackage.vx3;
import defpackage.vx5;
import defpackage.wce;
import defpackage.wia;
import defpackage.wn6;
import defpackage.xaf;
import defpackage.xp;
import defpackage.xs7;
import java.io.Serializable;
import kotlin.Metadata;
import ru.ok.TamBottomSheetDialogFragment;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerDialogFragment;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lru/ok/tamtam/messages/scheduled/ScheduledSendPickerDialogFragment;", "Lru/ok/TamBottomSheetDialogFragment;", "<init>", "()V", "dmc", "bmc", "cmc", "scheduled-send-picker-dialog_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class ScheduledSendPickerDialogFragment extends TamBottomSheetDialogFragment {
    public final t97 H1;
    public final t97 I1;
    public final t97 J1;
    public final xaf K1;
    public final t97 L1;

    public ScheduledSendPickerDialogFragment() {
        super(qrb.scheduled_send_picker_fragment);
        final int i = 0;
        this.H1 = ez3.O(2, new s16(this) { // from class: wlc
            public final /* synthetic */ ScheduledSendPickerDialogFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        Bundle bundleU0 = this.b.U0();
                        Serializable serializable = bundleU0.getSerializable("ScheduledSendPickerViewModel:delayed_attrs");
                        nd4 nd4Var = serializable instanceof nd4 ? (nd4) serializable : null;
                        return Boolean.valueOf(nd4Var != null ? nd4Var.b : bundleU0.getBoolean("ScheduledSendPickerDialogFragment:send_with_notification"));
                    case 1:
                        return this.b.U0().getString("ScheduledSendPickerDialogFragment:who", null);
                    default:
                        return this.b.U0().getParcelable("ScheduledSendPickerDialogFragment:arg_input");
                }
            }
        });
        final int i2 = 1;
        this.I1 = ez3.O(2, new s16(this) { // from class: wlc
            public final /* synthetic */ ScheduledSendPickerDialogFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        Bundle bundleU0 = this.b.U0();
                        Serializable serializable = bundleU0.getSerializable("ScheduledSendPickerViewModel:delayed_attrs");
                        nd4 nd4Var = serializable instanceof nd4 ? (nd4) serializable : null;
                        return Boolean.valueOf(nd4Var != null ? nd4Var.b : bundleU0.getBoolean("ScheduledSendPickerDialogFragment:send_with_notification"));
                    case 1:
                        return this.b.U0().getString("ScheduledSendPickerDialogFragment:who", null);
                    default:
                        return this.b.U0().getParcelable("ScheduledSendPickerDialogFragment:arg_input");
                }
            }
        });
        final int i3 = 2;
        this.J1 = ez3.O(2, new s16(this) { // from class: wlc
            public final /* synthetic */ ScheduledSendPickerDialogFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        Bundle bundleU0 = this.b.U0();
                        Serializable serializable = bundleU0.getSerializable("ScheduledSendPickerViewModel:delayed_attrs");
                        nd4 nd4Var = serializable instanceof nd4 ? (nd4) serializable : null;
                        return Boolean.valueOf(nd4Var != null ? nd4Var.b : bundleU0.getBoolean("ScheduledSendPickerDialogFragment:send_with_notification"));
                    case 1:
                        return this.b.U0().getString("ScheduledSendPickerDialogFragment:who", null);
                    default:
                        return this.b.U0().getParcelable("ScheduledSendPickerDialogFragment:arg_input");
                }
            }
        });
        t97 t97VarO = ez3.O(3, new ae6(1, new ke(5, this)));
        this.K1 = new xaf(m7c.a(ScheduledSendPickerViewModel.class), new imc(0, t97VarO), new pxa(this, 2, t97VarO), new imc(1, t97VarO));
        this.L1 = ez3.O(2, new vfc(this));
    }

    public static final void q1(String str, vx5 vx5Var, nc7 nc7Var, qf3 qf3Var) {
        ka kaVar = new ka(null, 27, qf3Var);
        String strI = wn6.i("ScheduledSendPickerDialogFragment:", str, ":result");
        rx5 rx5Var = (rx5) vx5Var.m.remove(strI);
        if (rx5Var != null) {
            rx5Var.a.f(rx5Var.c);
        }
        vx5Var.f0(strI, nc7Var, new xp(7, kaVar));
    }

    public static final void r1(String str, vx5 vx5Var) {
        ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment = new ScheduledSendPickerDialogFragment();
        scheduledSendPickerDialogFragment.Y0(jjd.j(new wia("ScheduledSendPickerDialogFragment:who", str), new wia("ScheduledSendPickerDialogFragment:send_with_notification", Boolean.TRUE), new wia("ScheduledSendPickerDialogFragment:arg_input", null), new wia("ScheduledSendPickerViewModel:delayed_attrs", null)));
        scheduledSendPickerDialogFragment.l1(vx5Var, "ScheduledSendPickerDialogFragment");
    }

    @Override // androidx.fragment.app.a
    public final void P0(View view, Bundle bundle) {
        dmc dmcVarN1 = n1();
        nc7 nc7VarM0 = m0();
        dmcVarN1.a = view;
        fy5 fy5Var = (fy5) nc7VarM0;
        fy5Var.b();
        fy5Var.X.a(new d6c(3, dmcVarN1));
        ez3.N(new ck5(ez3.x(new ik5(new ck5(wce.d0, new fae(2, null)), 2), 100L), new gae(this, null), 5), xs7.A(m0()));
        ez3.N(new ck5(new ik5(o1().d, 2), new emc(this, null), 5), xs7.A(m0()));
        ez3.N(new ck5(o1().l, new fmc(view, this, null), 5), xs7.A(m0()));
        ez3.N(new ck5(new ik5(new ik5(o1().n, 2), 12), new gmc(this, null), 5), xs7.A(m0()));
        n1().b().setListener$scheduled_send_picker_dialog_release(o1());
        final int i = 0;
        a24.Z(n1().c(), 300L, new View.OnClickListener(this) { // from class: ylc
            public final /* synthetic */ ScheduledSendPickerDialogFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                switch (i) {
                    case 0:
                        ScheduledSendPickerViewModel scheduledSendPickerViewModelO1 = this.b.o1();
                        scheduledSendPickerViewModelO1.getClass();
                        udd.q("ScheduledSendPickerViewModel", "onSendClick");
                        if (scheduledSendPickerViewModelO1.h()) {
                            scheduledSendPickerViewModelO1.m.m(null, new pg9());
                            break;
                        }
                        break;
                    default:
                        udd.q("ScheduledSendPickerDialogFragment", "handle nav click");
                        ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment = this.b;
                        scheduledSendPickerDialogFragment.p1(new zlc((Parcelable) scheduledSendPickerDialogFragment.J1.getValue()));
                        scheduledSendPickerDialogFragment.f1();
                        break;
                }
            }
        });
        dmc dmcVarN12 = n1();
        dmcVarN12.getClass();
        k77[] k77VarArr = dmc.x0;
        MaterialToolbar materialToolbar = (MaterialToolbar) dmcVarN12.c.T0(dmcVarN12, k77VarArr[0]);
        materialToolbar.setBackground(null);
        final int i2 = 1;
        materialToolbar.setNavigationOnClickListener(new c14(new View.OnClickListener(this) { // from class: ylc
            public final /* synthetic */ ScheduledSendPickerDialogFragment b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                switch (i2) {
                    case 0:
                        ScheduledSendPickerViewModel scheduledSendPickerViewModelO1 = this.b.o1();
                        scheduledSendPickerViewModelO1.getClass();
                        udd.q("ScheduledSendPickerViewModel", "onSendClick");
                        if (scheduledSendPickerViewModelO1.h()) {
                            scheduledSendPickerViewModelO1.m.m(null, new pg9());
                            break;
                        }
                        break;
                    default:
                        udd.q("ScheduledSendPickerDialogFragment", "handle nav click");
                        ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment = this.b;
                        scheduledSendPickerDialogFragment.p1(new zlc((Parcelable) scheduledSendPickerDialogFragment.J1.getValue()));
                        scheduledSendPickerDialogFragment.f1();
                        break;
                }
            }
        }, 0));
        dmc dmcVarN13 = n1();
        dmcVarN13.getClass();
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) dmcVarN13.Y.T0(dmcVarN13, k77VarArr[3]);
        appCompatCheckBox.setVisibility(((Boolean) this.H1.getValue()).booleanValue() ? 0 : 8);
        appCompatCheckBox.setOnCheckedChangeListener(new nw2(3, this));
        ez3.N(new ck5(new ik5(o1().f, 2), new hmc(this, null), 5), xs7.A(m0()));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog i1() throws Resources.NotFoundException {
        cmc cmcVar = new cmc(V0(), pvb.UiUtils_LightBottomSheetDialog);
        cmcVar.y0 = true;
        cmcVar.h().K(3);
        cmcVar.h().I(true);
        cmcVar.h().J = true;
        BottomSheetBehavior bottomSheetBehaviorH = cmcVar.h();
        bottomSheetBehaviorH.K = false;
        bottomSheetBehaviorH.H(true);
        cmcVar.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: xlc
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                ScheduledSendPickerDialogFragment scheduledSendPickerDialogFragment = this.a;
                scheduledSendPickerDialogFragment.p1(new zlc((Parcelable) scheduledSendPickerDialogFragment.J1.getValue()));
                return false;
            }
        });
        return cmcVar;
    }

    public final dmc n1() {
        return (dmc) this.L1.getValue();
    }

    public final ScheduledSendPickerViewModel o1() {
        return (ScheduledSendPickerViewModel) this.K1.getValue();
    }

    public final void p1(bmc bmcVar) {
        t97 t97Var = this.I1;
        g0().e0(wn6.i("ScheduledSendPickerDialogFragment:", (String) t97Var.getValue(), ":result"), jjd.j(new wia(wn6.i("ScheduledSendPickerDialogFragment:", (String) t97Var.getValue(), ":result"), bmcVar)));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        vx3.y(T0());
    }

    @Override // defpackage.ade
    public final void z(wce wceVar) {
        n1().z(wceVar);
    }
}
