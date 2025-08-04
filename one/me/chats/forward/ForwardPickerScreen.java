package one.me.chats.forward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.a24;
import defpackage.aea;
import defpackage.ap3;
import defpackage.aw5;
import defpackage.az1;
import defpackage.b01;
import defpackage.b0d;
import defpackage.bc;
import defpackage.bv2;
import defpackage.bw5;
import defpackage.c2a;
import defpackage.c3d;
import defpackage.ck5;
import defpackage.cs;
import defpackage.dh4;
import defpackage.dv5;
import defpackage.e87;
import defpackage.ek8;
import defpackage.et0;
import defpackage.ew5;
import defpackage.ez3;
import defpackage.f03;
import defpackage.f2a;
import defpackage.f6;
import defpackage.f6c;
import defpackage.fea;
import defpackage.flb;
import defpackage.fs5;
import defpackage.gea;
import defpackage.gw5;
import defpackage.h2a;
import defpackage.hba;
import defpackage.hc9;
import defpackage.hcd;
import defpackage.hge;
import defpackage.hq0;
import defpackage.hw5;
import defpackage.iea;
import defpackage.ik5;
import defpackage.iv5;
import defpackage.j54;
import defpackage.jc3;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jme;
import defpackage.jq8;
import defpackage.jr;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.kt8;
import defpackage.kv5;
import defpackage.lc3;
import defpackage.lta;
import defpackage.lw5;
import defpackage.m7c;
import defpackage.me4;
import defpackage.mua;
import defpackage.n0c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.o23;
import defpackage.ob7;
import defpackage.p23;
import defpackage.pae;
import defpackage.phc;
import defpackage.pv5;
import defpackage.q72;
import defpackage.qhc;
import defpackage.qw4;
import defpackage.rf0;
import defpackage.rhc;
import defpackage.rnc;
import defpackage.rr3;
import defpackage.rv5;
import defpackage.s16;
import defpackage.s9;
import defpackage.sgc;
import defpackage.sma;
import defpackage.sp2;
import defpackage.sv5;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t68;
import defpackage.t97;
import defpackage.tq3;
import defpackage.tw2;
import defpackage.u68;
import defpackage.up0;
import defpackage.urd;
import defpackage.vda;
import defpackage.vgc;
import defpackage.vv5;
import defpackage.wia;
import defpackage.wv5;
import defpackage.wx3;
import defpackage.x2a;
import defpackage.x54;
import defpackage.xzc;
import defpackage.yb7;
import defpackage.ygc;
import defpackage.yv5;
import defpackage.z68;
import defpackage.z9;
import defpackage.zqd;
import defpackage.zu4;
import defpackage.zu5;
import defpackage.zv5;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.picker.chats.PickerChatsListWidget2;
import one.me.chats.picker.chats.PickerChatsTabWidget2;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0011\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB1\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, d2 = {"Lone/me/chats/forward/ForwardPickerScreen;", "Lone/me/chats/picker/AbstractPickerScreen;", "Lpv5;", "Llc3;", "Ltq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "messagesIds", "", "attachId", "", "isForwardAttach", "showExternalSharing", "([JLjava/lang/Long;ZZ)V", "forward-message_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ForwardPickerScreen extends AbstractPickerScreen<pv5> implements lc3, tq3 {
    public static final /* synthetic */ k77[] M0 = {new hc9(ForwardPickerScreen.class, "messagesIds", "getMessagesIds()[J"), c3d.g(m7c.a, ForwardPickerScreen.class, "attachId", "getAttachId()J"), new hc9(ForwardPickerScreen.class, "isForwardAttach", "isForwardAttach()Z"), new khb(ForwardPickerScreen.class, "showExternalSharing", "getShowExternalSharing()Z", 0), new hc9(ForwardPickerScreen.class, "isInMultiSelect", "isInMultiSelect()Z"), new khb(ForwardPickerScreen.class, "inputView", "getInputView()Lone/me/sdk/uikit/common/chat/MessageInputView;", 0), new khb(ForwardPickerScreen.class, "quoteView", "getQuoteView()Lone/me/sdk/uikit/common/chat/QuoteView;", 0)};
    public static final sy6 N0 = new sy6(4, new up0(4, 3, false));
    public final jr A0;
    public final jr B0;
    public s16 C0;
    public final AutoTransition D0;
    public final nl0 E0;
    public final n0c F0;
    public final t97 G0;
    public az1 H0;
    public sgc I0;
    public final bw5 J0;
    public z68 K0;
    public jme L0;
    public final jj7 x0;
    public final sy6 y0;
    public final j54 z0;

    public ForwardPickerScreen(long[] jArr, Long l, boolean z, boolean z2) {
        this(jjd.j(new wia("messages_to_forward", jArr), new wia("attach_to_forward", l), new wia("is_forward_attach", Boolean.valueOf(z)), new wia("show_external_sharing", Boolean.valueOf(z2))));
    }

    public static final void w0(ForwardPickerScreen forwardPickerScreen, View view, hge hgeVar, boolean z) {
        forwardPickerScreen.getClass();
        float f = 6;
        Point point = new Point(a24.X(dh4.c().getDisplayMetrics().density * f), me4.p(f, dh4.c().getDisplayMetrics().density, forwardPickerScreen.requireView().getBottom() - forwardPickerScreen.y0().getTop()));
        jme jmeVar = forwardPickerScreen.L0;
        if (jmeVar != null) {
            jmeVar.dismiss();
        }
        jme jmeVar2 = new jme(forwardPickerScreen.getContext(), view, new fs5(2), (s16) null, 0, 1, 56);
        jmeVar2.d(hgeVar);
        jmeVar2.e(point, 8388691, z ? 2500L : 800L);
        jmeVar2.setOnDismissListener(new b01(4, forwardPickerScreen));
        forwardPickerScreen.L0 = jmeVar2;
    }

    public final boolean A0() {
        k77 k77Var = M0[4];
        return ((Boolean) this.B0.a(this)).booleanValue();
    }

    public final void B0(boolean z) {
        vgc vgcVar;
        k77 k77Var = M0[4];
        this.B0.b(this, Boolean.valueOf(z));
        vgc vgcVar2 = (vgc) o23.X(getChildRouter((ViewGroup) this.Z.T0(this, AbstractPickerScreen.w0[3])).e());
        rr3 rr3Var = vgcVar2 != null ? vgcVar2.a : null;
        Widget widget = rr3Var instanceof Widget ? (Widget) rr3Var : null;
        PickerChatsTabWidget2 pickerChatsTabWidget2 = widget instanceof PickerChatsTabWidget2 ? (PickerChatsTabWidget2) widget : null;
        if (pickerChatsTabWidget2 != null) {
            k77 k77Var2 = PickerChatsTabWidget2.C0[1];
            pickerChatsTabWidget2.b.b(pickerChatsTabWidget2, Boolean.valueOf(z));
            f6c adapter = pickerChatsTabWidget2.m0().getAdapter();
            if (adapter != null) {
                int iJ = adapter.j();
                for (int i = 0; i < iJ; i++) {
                    sgc sgcVar = (sgc) pickerChatsTabWidget2.A0.w0.get(i);
                    rr3 rr3Var2 = (sgcVar == null || (vgcVar = (vgc) o23.X(sgcVar.e())) == null) ? null : vgcVar.a;
                    PickerChatsListWidget2 pickerChatsListWidget2 = rr3Var2 instanceof PickerChatsListWidget2 ? (PickerChatsListWidget2) rr3Var2 : null;
                    if (pickerChatsListWidget2 != null) {
                        k77[] k77VarArr = PickerChatsListWidget2.G0;
                        k77 k77Var3 = k77VarArr[2];
                        Boolean boolValueOf = Boolean.valueOf(z);
                        jr jrVar = pickerChatsListWidget2.X;
                        jrVar.b(pickerChatsListWidget2, boolValueOf);
                        k77 k77Var4 = k77VarArr[2];
                        boolean zBooleanValue = ((Boolean) jrVar.a(pickerChatsListWidget2)).booleanValue();
                        t97 t97Var = pickerChatsListWidget2.F0;
                        if (zBooleanValue) {
                            pickerChatsListWidget2.o0().j((tw2) t97Var.getValue());
                        } else {
                            pickerChatsListWidget2.o0().p0((tw2) t97Var.getValue());
                        }
                    }
                }
            }
        }
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getC() {
        return this.y0;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.x0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rr3
    public final boolean handleBack() {
        sgc sgcVar = this.I0;
        if (sgcVar != null && sgcVar.n()) {
            ((pv5) u0().c).r.K(1);
            return true;
        }
        if (!(!((Collection) u0().Z.a.getValue()).isEmpty())) {
            return super.handleBack();
        }
        k77[] k77VarArr = BottomSheetWidget.B0;
        jc3 jc3VarC = rf0.c(rhc.l0, 6, null);
        jc3VarC.b(qhc.q0, new hge(rhc.k0));
        jc3VarC.c(qhc.p0, new hge(rhc.j0));
        ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
        confirmationBottomSheetE.setTargetController(this);
        rr3 parentController = this;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        confirmationBottomSheetE.y0(this);
        if (sgcVarS == null) {
            return true;
        }
        vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
        rf0.k(false, vgcVar, true, "BottomSheetWidget");
        sgcVarS.G(vgcVar);
        return true;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == qhc.q0) {
            kv5.c.P1().d();
        }
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Iterable l0() {
        flb flbVar = new flb(getContext());
        flbVar.setId(c2a.c);
        urd.B(new z9(3, (Continuation) null, 15), flbVar);
        flbVar.setLayoutParams(new LinearLayout.LayoutParams(-1, a24.X(52 * dh4.c().getDisplayMetrics().density)));
        ez3.N(new ck5(((pv5) u0().c).n, new yv5(flbVar, this, null), 5), getViewLifecycleScope());
        return p23.B(flbVar, x0());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final lta m0() {
        dv5 dv5Var = dv5.a;
        return new b0d(this.z0, new sp2(dv5Var.getAccessor().d(bv2.class)), dv5Var.getAccessor().d(ap3.class), dv5Var.getAccessor().d(f03.class), 11);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Widget n0(String str) {
        return new PickerChatsTabWidget2(str, A0(), new vv5(this, 0), q72.b, null);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final nea o0(Context context) {
        nea neaVar = new nea(context, 6);
        neaVar.setId(c2a.d);
        neaVar.setTransitionName(context.getString(h2a.q));
        neaVar.setTitle(h2a.X);
        float f = 4;
        neaVar.setActionsHorizontalPadding(new wia(Integer.valueOf(a24.X(dh4.c().getDisplayMetrics().density * f)), Integer.valueOf(a24.X(f * dh4.c().getDisplayMetrics().density))));
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new vv5(this, 1)));
        neaVar.setRightActions(new aea(new iea(new zv5(this, 0)), new gea(phc.t0, new vv5(this, 2))));
        return neaVar;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.H0 = null;
        this.I0 = null;
        z68 z68Var = this.K0;
        if (z68Var != null) {
            z68Var.a();
        }
        this.K0 = null;
        jme jmeVar = this.L0;
        if (jmeVar != null) {
            jmeVar.dismiss();
        }
        this.L0 = null;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        int i = 0;
        super.onViewCreated(view);
        ViewGroup viewGroup = (ViewGroup) view;
        ek8.g(s0(), N0, null);
        az1 az1Var = new az1(viewGroup.getContext());
        az1Var.setId(c2a.b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        az1Var.setLayoutParams(layoutParams);
        int i2 = e87.a;
        az1Var.setTranslationY(e87.a(az1Var.getContext()));
        ek8.g(az1Var, new sy6(0, new up0(5, 1, false), 1), null);
        this.H0 = az1Var;
        this.I0 = getChildRouter(az1Var);
        viewGroup.addView(az1Var);
        ez3.N(new ck5(u0().Z, new gw5(this, view, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new bc(((pv5) u0().c).t, 23, this), getViewLifecycleOwner().R(), ob7.o), new ew5(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(((pv5) u0().c).q, new hw5(null, this), 5), getViewLifecycleScope());
        ViewGroup viewGroupS0 = s0();
        sgc sgcVar = this.I0;
        az1 az1Var2 = this.H0;
        if (sgcVar == null || az1Var2 == null) {
            return;
        }
        wv5 wv5Var = new wv5(this, i);
        boolean z = ((sma) dv5.a.getAccessor().c(sma.class)).b && Build.VERSION.SDK_INT >= 30;
        yb7 viewLifecycleScope = getViewLifecycleScope();
        kt8 kt8Var = (kt8) ((t0c) ((pv5) u0().c).r.c).a.getValue();
        this.K0 = new z68(sgcVar, az1Var2, viewGroupS0, wv5Var, z, viewLifecycleScope, (kt8Var != null ? kt8Var.a : 0) == 2, new zu4(this, 10, viewGroupS0));
        new t68((u68) this.G0.getValue(), x0()).a(getViewLifecycleScope());
        ez3.N(new ck5(new ik5((t0c) ((pv5) u0().c).r.c, 2), new aw5(this, viewGroupS0, null), 5), getViewLifecycleScope());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final mua p0() {
        Long lValueOf = getArgs().getLong("attach_to_forward") == 0 ? null : Long.valueOf(getArgs().getLong("attach_to_forward"));
        long[] longArray = getArgs().getLongArray("messages_to_forward");
        Set setH0 = longArray != null ? cs.h0(longArray) : null;
        Set set = setH0 == null ? qw4.a : setH0;
        dv5 dv5Var = dv5.a;
        return new pv5(set, (lw5) dv5Var.getAccessor().c(lw5.class), this.z0, lValueOf, z0(), (Context) dv5Var.getAccessor().c(Context.class), dv5Var.getAccessor().d(pae.class), dv5Var.getAccessor().d(et0.class), dv5Var.getAccessor().d(zu5.class), dv5Var.getAccessor().d(iv5.class), dv5Var.getAccessor().d(hba.class), dv5Var.getAccessor().d(f03.class));
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final x2a q0() {
        return null;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final zqd r0() {
        return null;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Set v0(Bundle bundle) {
        return qw4.a;
    }

    public final jq8 x0() {
        k77 k77Var = M0[5];
        return (jq8) this.E0.getValue();
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        pv5 pv5Var = (pv5) u0().c;
        pv5Var.getClass();
        int i2 = c2a.f;
        hcd hcdVar = pv5Var.p;
        if (i == i2) {
            hcdVar.g(new sv5());
        } else if (i == c2a.e) {
            hcdVar.g(rv5.a);
        }
    }

    public final flb y0() {
        return (flb) this.F0.T0(this, M0[6]);
    }

    public final boolean z0() {
        k77 k77Var = M0[2];
        return ((Boolean) this.A0.a(this)).booleanValue();
    }

    public ForwardPickerScreen(Bundle bundle) {
        super(bundle);
        this.x0 = new jj7(new fs5(3), (s16) null, 6);
        this.y0 = sy6.c;
        dv5 dv5Var = dv5.a;
        this.z0 = new j54(dv5Var.getAccessor().d(f03.class), dv5Var.getAccessor().d(pae.class), dv5Var.getAccessor().d(bv2.class), 8);
        Boolean bool = Boolean.FALSE;
        this.A0 = new jr(Boolean.class, bool, "is_forward_attach");
        this.B0 = new jr(Boolean.class, bool, "is_in_multiselect");
        this.C0 = new fs5(4);
        AutoTransition autoTransition = new AutoTransition();
        int i = c2a.c;
        autoTransition.addTarget(i);
        autoTransition.addTarget(f2a.f0);
        autoTransition.addTarget(c2a.a);
        autoTransition.setOrdering(0);
        autoTransition.setDuration(100L);
        autoTransition.addListener((Transition.TransitionListener) new f6(1, this));
        this.D0 = autoTransition;
        this.E0 = binding(new wv5(this, 1));
        this.F0 = viewBinding(i);
        this.G0 = createViewModelLazy(u68.class, new js5(2, new fs5(5)));
        this.J0 = new bw5(this, 0);
        dv5Var.getAccessor().d(xzc.class);
        hq0 hq0Var = new hq0(this, new wv5(this, 2));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 6));
        }
    }

    public /* synthetic */ ForwardPickerScreen(long[] jArr, Long l, boolean z, boolean z2, int i, x54 x54Var) {
        this(jArr, (i & 2) != 0 ? null : l, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }
}
