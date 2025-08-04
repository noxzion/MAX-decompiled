package one.me.calls.ui.ui.call;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.a01;
import defpackage.ah1;
import defpackage.aj1;
import defpackage.al1;
import defpackage.ax2;
import defpackage.b;
import defpackage.b7c;
import defpackage.bc1;
import defpackage.bh1;
import defpackage.bk1;
import defpackage.bpd;
import defpackage.c11;
import defpackage.c3;
import defpackage.c9;
import defpackage.cj1;
import defpackage.ck1;
import defpackage.ck5;
import defpackage.cpd;
import defpackage.dj1;
import defpackage.dk9;
import defpackage.dpd;
import defpackage.dwa;
import defpackage.e3;
import defpackage.ep1;
import defpackage.ex9;
import defpackage.ez3;
import defpackage.f5f;
import defpackage.fna;
import defpackage.g11;
import defpackage.g37;
import defpackage.gpd;
import defpackage.grd;
import defpackage.hg1;
import defpackage.hhd;
import defpackage.hy7;
import defpackage.ig1;
import defpackage.ik1;
import defpackage.im;
import defpackage.iq1;
import defpackage.jj7;
import defpackage.k77;
import defpackage.khb;
import defpackage.kjd;
import defpackage.kl1;
import defpackage.ko1;
import defpackage.lc9;
import defpackage.lg1;
import defpackage.m7c;
import defpackage.mib;
import defpackage.n0c;
import defpackage.n21;
import defpackage.n7c;
import defpackage.nl0;
import defpackage.o1a;
import defpackage.o21;
import defpackage.o3b;
import defpackage.ob7;
import defpackage.oed;
import defpackage.og1;
import defpackage.or3;
import defpackage.p21;
import defpackage.po1;
import defpackage.q21;
import defpackage.qg1;
import defpackage.qna;
import defpackage.r21;
import defpackage.r7e;
import defpackage.raf;
import defpackage.rg1;
import defpackage.rnc;
import defpackage.rr3;
import defpackage.rs3;
import defpackage.rz0;
import defpackage.s;
import defpackage.s16;
import defpackage.sg1;
import defpackage.sgc;
import defpackage.smc;
import defpackage.t97;
import defpackage.tb1;
import defpackage.tg1;
import defpackage.tk1;
import defpackage.tq3;
import defpackage.u1;
import defpackage.u81;
import defpackage.udd;
import defpackage.uob;
import defpackage.uv;
import defpackage.v11;
import defpackage.vgc;
import defpackage.vk1;
import defpackage.w55;
import defpackage.wn6;
import defpackage.wr3;
import defpackage.wx3;
import defpackage.x3a;
import defpackage.xr3;
import defpackage.ygc;
import defpackage.yl1;
import defpackage.zg1;
import defpackage.zj1;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.calls.impl.service.CallServiceImpl;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.AudioLevelListener;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.video.CameraManager;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lone/me/calls/ui/ui/call/CallScreen;", "Lone/me/sdk/arch/Widget;", "Ltq3;", "Ldk9;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "smc", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallScreen extends Widget implements tq3, dk9 {
    public static final smc T0;
    public static final /* synthetic */ k77[] U0;
    public final n0c A0;
    public final dwa B0;
    public final t97 C0;
    public final nl0 D0;
    public final nl0 E0;
    public final t97 F0;
    public final t97 G0;
    public final t97 H0;
    public final t97 I0;
    public final t97 J0;
    public final nl0 K0;
    public final nl0 L0;
    public final nl0 M0;
    public final nl0 N0;
    public final nl0 O0;
    public final t97 P0;
    public tb1 Q0;
    public final t97 R0;
    public final jj7 S0;
    public final r7e X;
    public final r7e Y;
    public final t97 Z;
    public final t97 a;
    public final r7e b;
    public final r7e c;
    public final r7e o;
    public final String w0;
    public boolean x0;
    public final n0c y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(CallScreen.class, "callTopPanelRouter", "getCallTopPanelRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0);
        n7c n7cVar = m7c.a;
        U0 = new k77[]{khbVar, wn6.e(n7cVar, CallScreen.class, "callBottomPanelRouter", "getCallBottomPanelRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), wn6.f(CallScreen.class, "callEventsRouter", "getCallEventsRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0, n7cVar), wn6.f(CallScreen.class, "stubCallBottomUnavailablePanel", "getStubCallBottomUnavailablePanel()Landroid/view/ViewStub;", 0, n7cVar), wn6.f(CallScreen.class, "callBottomUnavailablePanel", "getCallBottomUnavailablePanel()Lone/me/calls/ui/view/controls/CallBottomUnavailableView;", 0, n7cVar), wn6.f(CallScreen.class, "viewPager", "getViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0, n7cVar), wn6.f(CallScreen.class, "stubCallSpeakerLabel", "getStubCallSpeakerLabel()Landroid/view/ViewStub;", 0, n7cVar), wn6.f(CallScreen.class, "callSpeakerLabel", "getCallSpeakerLabel()Lone/me/calls/ui/view/CallSpeakerLabel;", 0, n7cVar), wn6.f(CallScreen.class, "stubCallChangeModeHint", "getStubCallChangeModeHint()Landroid/view/ViewStub;", 0, n7cVar), wn6.f(CallScreen.class, "callChangeModeHint", "getCallChangeModeHint()Lone/me/calls/ui/view/CallChangeModeHintView;", 0, n7cVar)};
        T0 = new smc(7);
    }

    public CallScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = bh1.a.getAccessor().d(iq1.class);
        this.b = new r7e(new a01(24));
        this.c = new r7e(new hg1(this, 1));
        this.o = new r7e(new hg1(this, 2));
        this.X = new r7e(new a01(27));
        this.Y = new r7e(new a01(28));
        this.Z = createViewModelLazy(aj1.class, new s(18, new hg1(this, 3)));
        this.w0 = "CALL_SCREEN_SCOPE_ID";
        this.y0 = childSlotRouter(o1a.s1);
        this.z0 = childSlotRouter(o1a.o);
        this.A0 = childSlotRouter(uob.call_events_view);
        this.B0 = new dwa();
        this.C0 = ez3.O(3, new hg1(this, 4));
        this.D0 = binding(new hg1(this, 5));
        this.E0 = binding(new hg1(this, 7));
        this.F0 = ez3.O(3, new hg1(this, 8));
        this.G0 = ez3.O(3, new hg1(this, 6));
        this.H0 = ez3.O(3, new hg1(this, 11));
        this.I0 = ez3.O(3, new hg1(this, 12));
        this.J0 = ez3.O(3, new hg1(this, 13));
        this.K0 = binding(new hg1(this, 14));
        this.L0 = binding(new hg1(this, 15));
        this.M0 = binding(new hg1(this, 16));
        this.N0 = binding(new hg1(this, 17));
        this.O0 = binding(new hg1(this, 18));
        this.P0 = ez3.O(3, new hg1(this, 0));
        this.R0 = ez3.O(3, new a01(25));
        this.S0 = new jj7(new a01(26), (s16) null, 6);
    }

    public static final boolean l0(CallScreen callScreen, int i, String str) {
        tb1 tb1Var = callScreen.Q0;
        if (tb1Var != null && tb1Var.g && callScreen.A0().getCurrentItem() != i && callScreen.A0().getChildCount() != 0) {
            callScreen.A0().setUserInputEnabled(false);
            callScreen.A0().e(i, false);
            udd.q("CallModeScrollTag", "changeViewPagerPosition from=" + str + " newPos=" + i);
            return true;
        }
        udd.q("CallModeScrollTag", "skip changeViewPagerPosition from=" + str + " currentPos=" + callScreen.A0().getCurrentItem() + " newPos=" + i + " isUserInputEnabled=" + callScreen.A0().J0);
        return false;
    }

    public static final ik1 m0(CallScreen callScreen) {
        View childAt = callScreen.A0().getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null) {
            return null;
        }
        b7c b7cVarM = recyclerView.M(callScreen.A0().getCurrentItem());
        View view = b7cVarM != null ? b7cVarM.a : null;
        if (view instanceof ik1) {
            return (ik1) view;
        }
        return null;
    }

    public static void o0(CallScreen callScreen) {
        callScreen.n0(!callScreen.u0().g);
    }

    public final ViewPager2 A0() {
        k77 k77Var = U0[5];
        return (ViewPager2) this.K0.getValue();
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getO() {
        return this.w0;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.S0;
    }

    public final void n0(boolean z) {
        u0().a(z);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityPaused(Activity activity) {
        super.onActivityPaused(activity);
        z0().c.j.b();
    }

    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            z0().w(true, intent);
            dj1 dj1Var = (dj1) this.b.getValue();
            im imVarRequireActivity = requireActivity();
            dj1Var.getClass();
            Intent intent2 = new Intent(imVarRequireActivity, (Class<?>) CallServiceImpl.class);
            cj1 cj1Var = cj1.a;
            dj1.b(imVarRequireActivity, intent2.putExtra("ACTION", 5));
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        z0().c.j.a();
    }

    @Override // defpackage.rr3
    public final void onChangeEnded(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeEnded(wr3Var, xr3Var);
        boolean z = false;
        this.x0 = false;
        if (xr3Var.b) {
            aj1 aj1VarZ0 = z0();
            rs3 rs3VarU0 = u0();
            if (rs3VarU0.g && rs3VarU0.b == null) {
                z = true;
            }
            aj1VarZ0.t(z);
        }
        if (xr3Var == xr3.POP_EXIT) {
            v0().getClass();
            oed.a();
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onChangeStarted(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeStarted(wr3Var, xr3Var);
        this.x0 = true;
        z0().t(false);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Object next;
        Object value;
        Object value2;
        Object value3;
        boolean z;
        Object value4;
        r21 o21Var;
        boolean z2 = z0().s().e instanceof w55;
        r21 p21Var = n21.a;
        if (z2) {
            String string = getArgs().getString("type");
            Iterator it = lg1.b.iterator();
            while (true) {
                u1 u1Var = (u1) it;
                if (!u1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = u1Var.next();
                if (hhd.f(((lg1) next).name(), string)) {
                    break;
                }
            }
            lg1 lg1Var = (lg1) next;
            if (lg1Var == null) {
                throw new IllegalStateException(("Unknown open type=" + string).toString());
            }
            int iOrdinal = lg1Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    o21Var = new o21(getArgs().getLong("chat_id", -1L), getArgs().getBoolean("video_enabled"), getArgs().getBoolean("microphone_enabled"));
                } else if (iOrdinal == 2) {
                    o21Var = new q21(getArgs().getLong("opponent_id", -1L), getArgs().getBoolean("video_enabled"), getArgs().getBoolean("microphone_enabled"));
                } else if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                p21Var = o21Var;
            } else {
                String string2 = getArgs().getString("link");
                if (string2 == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                p21Var = new p21(string2, getArgs().getBoolean("is_new"), getArgs().getBoolean("front_camera_enabled"), getArgs().getBoolean("video_enabled"), getArgs().getBoolean("microphone_enabled"));
            }
            getArgs().putString("type", "ACTIVE");
            final aj1 aj1VarZ0 = z0();
            aj1VarZ0.getClass();
            boolean zB = p21Var.b();
            fna fnaVar = aj1VarZ0.b;
            boolean zB2 = fnaVar.a().b(qna.h);
            final hy7 hy7Var = hy7.a;
            hy7 hy7Var2 = hy7.X;
            hy7 hy7Var3 = hy7.b;
            final hy7 hy7Var4 = !zB2 ? hy7Var2 : zB ? hy7Var3 : hy7Var;
            boolean zA = p21Var.a();
            if (!fnaVar.a().b(qna.l)) {
                hy7Var = hy7Var2;
            } else if (zA) {
                hy7Var = hy7Var3;
            }
            boolean z3 = p21Var instanceof q21;
            grd grdVar = aj1VarZ0.B0;
            po1 po1Var = aj1VarZ0.c;
            if (z3) {
                vk1 vk1Var = new vk1(((q21) p21Var).a, hy7Var == hy7Var3);
                po1Var.a(raf.a);
                do {
                    value4 = grdVar.getValue();
                } while (!grdVar.b(value4, u81.a((u81) value4, null, null, null, false, hy7Var, hy7Var4, hy7Var == hy7Var3, 327615)));
                boolean z4 = hy7Var == hy7Var3;
                z = hy7Var4 == hy7Var3;
                final int i = 0;
                ((ep1) po1Var.a).A(new gpd(new dpd(vk1Var), z4, z, new s16() { // from class: ei1
                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i) {
                            case 0:
                                hy7 hy7Var5 = hy7.b;
                                boolean z5 = hy7Var4 == hy7Var5;
                                boolean z6 = hy7Var == hy7Var5;
                                po1 po1Var2 = aj1VarZ0.c;
                                MicrophoneManager microphoneManagerC = ((rz0) po1Var2.b).c();
                                if (microphoneManagerC != null) {
                                    microphoneManagerC.setMicEnabled(z5);
                                }
                                if (z5) {
                                    ((lc9) po1Var2.r.getValue()).g(Boolean.FALSE);
                                }
                                po1Var2.g(z6);
                                break;
                            default:
                                hy7 hy7Var6 = hy7.b;
                                boolean z7 = hy7Var4 == hy7Var6;
                                boolean z8 = hy7Var == hy7Var6;
                                po1 po1Var3 = aj1VarZ0.c;
                                MicrophoneManager microphoneManagerC2 = ((rz0) po1Var3.b).c();
                                if (microphoneManagerC2 != null) {
                                    microphoneManagerC2.setMicEnabled(z7);
                                }
                                if (z7) {
                                    ((lc9) po1Var3.r.getValue()).g(Boolean.FALSE);
                                }
                                po1Var3.g(z8);
                                break;
                        }
                        return jue.a;
                    }
                }));
            } else {
                boolean z5 = p21Var instanceof o21;
                raf rafVar = raf.c;
                if (z5) {
                    tk1 tk1Var = new tk1(((o21) p21Var).a, hy7Var == hy7Var3);
                    po1Var.a(rafVar);
                    do {
                        value3 = grdVar.getValue();
                    } while (!grdVar.b(value3, u81.a((u81) value3, null, null, null, true, hy7Var, hy7Var4, false, 851903)));
                    boolean z6 = hy7Var == hy7Var3;
                    z = hy7Var4 == hy7Var3;
                    final int i2 = 1;
                    ((ep1) po1Var.a).A(new gpd(new bpd(tk1Var), z6, z, new s16() { // from class: ei1
                        @Override // defpackage.s16
                        public final Object invoke() {
                            switch (i2) {
                                case 0:
                                    hy7 hy7Var5 = hy7.b;
                                    boolean z52 = hy7Var4 == hy7Var5;
                                    boolean z62 = hy7Var == hy7Var5;
                                    po1 po1Var2 = aj1VarZ0.c;
                                    MicrophoneManager microphoneManagerC = ((rz0) po1Var2.b).c();
                                    if (microphoneManagerC != null) {
                                        microphoneManagerC.setMicEnabled(z52);
                                    }
                                    if (z52) {
                                        ((lc9) po1Var2.r.getValue()).g(Boolean.FALSE);
                                    }
                                    po1Var2.g(z62);
                                    break;
                                default:
                                    hy7 hy7Var6 = hy7.b;
                                    boolean z7 = hy7Var4 == hy7Var6;
                                    boolean z8 = hy7Var == hy7Var6;
                                    po1 po1Var3 = aj1VarZ0.c;
                                    MicrophoneManager microphoneManagerC2 = ((rz0) po1Var3.b).c();
                                    if (microphoneManagerC2 != null) {
                                        microphoneManagerC2.setMicEnabled(z7);
                                    }
                                    if (z7) {
                                        ((lc9) po1Var3.r.getValue()).g(Boolean.FALSE);
                                    }
                                    po1Var3.g(z8);
                                    break;
                            }
                            return jue.a;
                        }
                    }));
                } else if (p21Var instanceof p21) {
                    p21 p21Var2 = (p21) p21Var;
                    po1Var.a(rafVar);
                    do {
                        value2 = grdVar.getValue();
                    } while (!grdVar.b(value2, u81.a((u81) value2, null, null, null, true, hy7Var, hy7Var4, false, 851903)));
                    boolean z7 = hy7Var == hy7Var3;
                    boolean z8 = hy7Var4 == hy7Var3;
                    final boolean z9 = p21Var2.c;
                    s16 s16Var = new s16() { // from class: fi1
                        @Override // defpackage.s16
                        public final Object invoke() {
                            hy7 hy7Var5 = hy7.b;
                            boolean z10 = hy7Var4 == hy7Var5;
                            boolean z11 = hy7Var == hy7Var5;
                            aj1 aj1Var = aj1VarZ0;
                            po1 po1Var2 = aj1Var.c;
                            MicrophoneManager microphoneManagerC = ((rz0) po1Var2.b).c();
                            if (microphoneManagerC != null) {
                                microphoneManagerC.setMicEnabled(z10);
                            }
                            if (z10) {
                                ((lc9) po1Var2.r.getValue()).g(Boolean.FALSE);
                            }
                            po1Var2.g(z11);
                            po1 po1Var3 = aj1Var.c;
                            po1Var3.getClass();
                            int i3 = z9 ? 1 : 2;
                            CameraManager cameraManagerA = po1Var3.e.a();
                            if (cameraManagerA != null) {
                                cameraManagerA.switchCamera(new qu1(i3));
                            }
                            return jue.a;
                        }
                    };
                    boolean z10 = !p21Var2.b;
                    String str = p21Var2.a;
                    if (str.length() == 0) {
                        throw new IllegalArgumentException("unknown target to call");
                    }
                    ((ep1) po1Var.a).A(new gpd(new cpd(str, z10), z7, z8, s16Var));
                } else {
                    if (!(p21Var instanceof n21)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (po1Var.c().a == null) {
                        o3b o3bVar = po1Var.c().i;
                        if (o3bVar == null) {
                            o3bVar = o3b.e;
                        }
                        do {
                            value = grdVar.getValue();
                        } while (!grdVar.b(value, u81.a((u81) value, o3bVar.b, o3bVar.c, aj1VarZ0.w0.a(o3bVar.d), false, null, null, false, 1048523)));
                    }
                }
            }
        }
        return new qg1(this, getContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        kjd.B(requireActivity(), false);
        super.onDestroyView(view);
        if (!requireActivity().isChangingConfigurations()) {
            rs3 rs3VarU0 = u0();
            rs3VarU0.a.clear();
            View view2 = rs3VarU0.c;
            if (view2 != null) {
                view2.removeOnLayoutChangeListener((View.OnLayoutChangeListener) rs3VarU0.e.getValue());
            }
            View view3 = rs3VarU0.d;
            if (view3 != null) {
                view3.removeOnLayoutChangeListener((View.OnLayoutChangeListener) rs3VarU0.f.getValue());
            }
            rs3VarU0.c = null;
            rs3VarU0.d = null;
            ((ck1) ((bk1) this.Y.getValue())).a.clear();
            aj1 aj1VarZ0 = z0();
            po1 po1Var = aj1VarZ0.c;
            ((lc9) po1Var.r.getValue()).g(Boolean.FALSE);
            mib mibVar = po1Var.j;
            mibVar.b();
            rz0 rz0Var = (rz0) po1Var.b;
            CallsAudioManager callsAudioManager = (CallsAudioManager) rz0Var.c.get();
            if (callsAudioManager != null) {
                callsAudioManager.setOnAudioDeviceChangeListener(null);
            }
            AudioLevelListener audioLevelListener = (AudioLevelListener) po1Var.u.getValue();
            try {
                MicrophoneManager microphoneManagerC = rz0Var.c();
                if (microphoneManagerC != null) {
                    microphoneManagerC.removeAudioSampleCallback(audioLevelListener);
                }
            } catch (Exception e) {
                udd.S("CallAudioController", "CallAudioController can't unregister mic audio listener due to: " + e.getMessage() + ".", e);
            }
            mibVar.h.remove((ko1) po1Var.x.getValue());
            mibVar.g = null;
            g37 g37Var = (g37) po1Var.v.T0(po1Var, po1.y[0]);
            if (g37Var != null) {
                g37Var.cancel(null);
            }
            ((f5f) aj1VarZ0.P0.getValue()).b();
            ((al1) aj1VarZ0.T0.getValue()).a.clear();
            yl1 yl1Var = aj1VarZ0.Z;
            yl1Var.getClass();
            g37 g37Var2 = (g37) yl1Var.h.T0(yl1Var, yl1.k[0]);
            if (g37Var2 != null) {
                g37Var2.cancel(null);
            }
        }
        dwa dwaVar = this.B0;
        dwaVar.b.clear();
        dwaVar.a.clear();
        u0().a(true);
        tb1 tb1Var = this.Q0;
        if (tb1Var != null) {
            A0().g(tb1Var);
        }
        rr3 parentController = this;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        if (sgcVarS != null) {
            sgcVarS.K((og1) this.P0.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        rr3 parentController = this;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        Continuation continuation = null;
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        if (sgcVarS != null) {
            sgcVarS.a((og1) this.P0.getValue());
        }
        kjd.B(requireActivity(), true);
        po1 po1Var = z0().c;
        po1Var.l();
        po1Var.k();
        mib mibVar = po1Var.j;
        mibVar.a();
        mibVar.h.add((ko1) po1Var.x.getValue());
        mibVar.g = new c9(4, po1Var);
        po1Var.v.o1(po1Var, po1.y[0], ez3.N(po1Var.w, po1Var.k));
        k77[] k77VarArr = U0;
        ax2 ax2Var = (ax2) this.z0.T0(this, k77VarArr[1]);
        boolean zF = hhd.f(ax2Var.b(), "call_bottom_panel_widget_tag");
        String str = this.w0;
        if (!zF) {
            vgc vgcVar = new vgc(new CallBottomPanelWidget(str, null), null, null, null, false, -1);
            vgcVar.d("call_bottom_panel_widget_tag");
            ax2Var.a.R(vgcVar);
        }
        ax2 ax2Var2 = (ax2) this.y0.T0(this, k77VarArr[0]);
        if (!hhd.f(ax2Var2.b(), "call_top_panel_widget_tag")) {
            vgc vgcVar2 = new vgc(new CallTopPanelWidget(str, null), null, null, null, false, -1);
            vgcVar2.d("call_top_panel_widget_tag");
            ax2Var2.a.R(vgcVar2);
        }
        kl1 kl1VarS0 = s0();
        if (kl1VarS0 != null) {
            al1 al1Var = (al1) z0().T0.getValue();
            al1Var.a.add(kl1VarS0);
            ((CallTopPanelWidget) kl1VarS0).x(al1Var.b);
        }
        ex9 ex9VarH = getRouter().h();
        if (ex9VarH != null) {
            ex9VarH.a(getViewLifecycleOwner(), new or3(3, this));
        }
        ViewPager2 viewPager2A0 = A0();
        ViewStub viewStubX0 = x0();
        k77 k77Var = k77VarArr[9];
        tb1 tb1Var = new tb1(viewPager2A0, viewStubX0, (g11) this.O0.getValue(), (bc1) this.J0.getValue(), new ig1(this, 0), new hg1(this, 9));
        A0().b(tb1Var);
        this.Q0 = tb1Var;
        r0().setListener(new e3(this));
        q0().setClickListener(new x3a(6, this));
        ez3.N(new v11(z0().R0, new uv(new uv(z0().J0, 22), 23), new c3(this, continuation, 4), 4), getViewLifecycleScope());
        grd grdVar = z0().J0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(grdVar, getViewLifecycleOwner().R(), ob7Var), new rg1(null, this), 5), getViewLifecycleScope());
        if (!z0().u()) {
            ez3.N(new ck5(wx3.e(z0().O0, getViewLifecycleOwner().R(), ob7Var), new sg1(null, this), 5), getViewLifecycleScope());
        }
        ez3.N(new ck5(wx3.e(z0().Q0, getViewLifecycleOwner().R(), ob7Var), new tg1(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(ez3.z(new v11(z0().K0, z0().L0, new ah1(3, continuation, 0), 4)), getViewLifecycleOwner().R(), ob7Var), new zg1(null, this), 5), getViewLifecycleScope());
    }

    public final void p0(boolean z) {
        if (z) {
            ((ep1) z0().c.a).v();
        }
        View viewRequireView = requireView();
        if (viewRequireView.getMeasuredWidth() == 0 || viewRequireView.getMeasuredHeight() == 0) {
            requireView().post(new b(21, this));
        } else {
            getRouter().B(this);
        }
    }

    public final c11 q0() {
        k77 k77Var = U0[4];
        return (c11) this.E0.getValue();
    }

    public final zj1 r0() {
        k77 k77Var = U0[7];
        return (zj1) this.M0.getValue();
    }

    public final kl1 s0() {
        Object objA = ((ax2) this.y0.T0(this, U0[0])).a();
        if (objA instanceof kl1) {
            return (kl1) objA;
        }
        return null;
    }

    public final iq1 t0() {
        return (iq1) this.a.getValue();
    }

    public final rs3 u0() {
        return (rs3) this.C0.getValue();
    }

    public final oed v0() {
        return (oed) this.R0.getValue();
    }

    public final ViewStub w0() {
        k77 k77Var = U0[3];
        return (ViewStub) this.D0.getValue();
    }

    public final ViewStub x0() {
        k77 k77Var = U0[8];
        return (ViewStub) this.N0.getValue();
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        z0().Z.b(i, bundle);
    }

    public final ViewStub y0() {
        k77 k77Var = U0[6];
        return (ViewStub) this.L0.getValue();
    }

    public final aj1 z0() {
        return (aj1) this.Z.getValue();
    }
}
