package defpackage;

import android.view.ViewStub;
import androidx.recyclerview.widget.b;
import androidx.viewpager2.widget.ViewPager2;
import one.me.calls.ui.ui.call.CallScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class hg1 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallScreen b;

    public /* synthetic */ hg1(CallScreen callScreen, int i) {
        this.a = i;
        this.b = callScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i = 1;
        int i2 = 0;
        CallScreen callScreen = this.b;
        switch (this.a) {
            case 0:
                smc smcVar = CallScreen.T0;
                return new og1(callScreen);
            case 1:
                smc smcVar2 = CallScreen.T0;
                return udd.C(callScreen.getContext());
            case 2:
                smc smcVar3 = CallScreen.T0;
                return new l11(callScreen.getContext());
            case 3:
                smc smcVar4 = CallScreen.T0;
                fna fnaVar = (fna) callScreen.X.getValue();
                bh1 bh1Var = bh1.a;
                r7e r7eVarD = bh1Var.getAccessor().d(iq1.class);
                po1 po1VarB = bh1Var.b();
                t97 t97Var = mqc.a;
                r7e r7eVarD2 = bh1Var.getAccessor().d(xk1.class);
                r7e r7eVar = callScreen.c;
                tz0 tz0Var = new tz0(r7eVarD2, (ync) r7eVar.getValue());
                fna fnaVar2 = (fna) callScreen.X.getValue();
                r7e r7eVar2 = callScreen.o;
                l11 l11Var = (l11) r7eVar2.getValue();
                kv2 kv2Var = new kv2();
                kv2Var.a = fnaVar2;
                kv2Var.b = l11Var;
                kv2Var.c = zw3.k;
                kv2Var.o = new bka(qja.c);
                kv2Var.X = k11.g;
                kv2Var.Z = ea.h;
                xk1 xk1Var = new xk1(callScreen.getContext());
                bh1Var.getAccessor().d(f03.class);
                r7e r7eVarD3 = bh1Var.getAccessor().d(jb5.class);
                ync yncVar = (ync) r7eVar.getValue();
                po1 po1VarB2 = bh1Var.b();
                r7e r7eVarD4 = bh1Var.getAccessor().d(vx0.class);
                return new aj1(r7eVarD, fnaVar, po1VarB, tz0Var, kv2Var, xk1Var, new yl1(new hg1(callScreen, 10), po1VarB2, bh1Var.getAccessor().d(iq1.class), r7eVarD4, nqc.a.getAccessor().d(jb5.class)), (l11) r7eVar2.getValue(), yncVar, r7eVarD3);
            case 4:
                smc smcVar5 = CallScreen.T0;
                rs3 rs3Var = new rs3();
                rs3Var.h = new ig1(callScreen, i);
                rs3Var.i = new ig1(callScreen, 2);
                return rs3Var;
            case 5:
                smc smcVar6 = CallScreen.T0;
                ViewStub viewStub = new ViewStub(callScreen.getContext());
                viewStub.setId(uob.call_bottom_unavailable_control);
                return viewStub;
            case 6:
                smc smcVar7 = CallScreen.T0;
                return new pg1(callScreen);
            case 7:
                smc smcVar8 = CallScreen.T0;
                c11 c11Var = new c11(callScreen.getContext(), null);
                c11Var.setLayoutParams(new re3(-1, 0));
                c11Var.setVisibility(8);
                return c11Var;
            case 8:
                smc smcVar9 = CallScreen.T0;
                return new yg1(callScreen);
            case 9:
                smc smcVar10 = CallScreen.T0;
                return Integer.valueOf(((ync) callScreen.c.getValue()).a);
            case 10:
                smc smcVar11 = CallScreen.T0;
                return callScreen.getViewLifecycleScope();
            case 11:
                smc smcVar12 = CallScreen.T0;
                return new xg1(callScreen);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                smc smcVar13 = CallScreen.T0;
                return new jg1(0, callScreen);
            case 13:
                yg1 yg1Var = (yg1) callScreen.F0.getValue();
                pg1 pg1Var = (pg1) callScreen.G0.getValue();
                t97 t97Var2 = callScreen.I0;
                t97 t97Var3 = callScreen.C0;
                return new bc1(callScreen.B0, yg1Var, pg1Var, (xg1) callScreen.H0.getValue(), (bk1) callScreen.Y.getValue(), t97Var2, t97Var3, (al1) callScreen.z0().T0.getValue(), (f5f) callScreen.z0().P0.getValue(), (b) callScreen.z0().S0.getValue());
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                smc smcVar14 = CallScreen.T0;
                ViewPager2 viewPager2 = new ViewPager2(callScreen.getContext());
                viewPager2.setId(uob.call_modes_view_pager);
                viewPager2.setAdapter((bc1) callScreen.J0.getValue());
                viewPager2.setLayoutParams(new re3(-1, -1));
                viewPager2.setOrientation(1);
                return viewPager2;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                smc smcVar15 = CallScreen.T0;
                ViewStub viewStub2 = new ViewStub(callScreen.getContext());
                viewStub2.setId(uob.call_user_talking_view_label);
                return viewStub2;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                smc smcVar16 = CallScreen.T0;
                zj1 zj1Var = new zj1(callScreen.getContext(), null);
                zj1Var.setLayoutParams(new re3(-1, -2));
                zj1Var.setVisibility(8);
                boolean zIsLaidOut = zj1Var.isLaidOut();
                dwa dwaVar = callScreen.B0;
                if (!zIsLaidOut || zj1Var.isLayoutRequested()) {
                    zj1Var.addOnLayoutChangeListener(new ng1(callScreen, i2));
                } else {
                    dwaVar.c();
                }
                zj1Var.setControlsMediator(callScreen.u0());
                zj1Var.setCallSpeakerMediator((bk1) callScreen.Y.getValue());
                zj1Var.setPipBoundariesController(dwaVar);
                callScreen.u0().a.add(zj1Var);
                dwaVar.a(zj1Var, cwa.a);
                return zj1Var;
            case LangUtils.HASH_SEED /* 17 */:
                smc smcVar17 = CallScreen.T0;
                ViewStub viewStub3 = new ViewStub(callScreen.getContext());
                viewStub3.setId(uob.call_change_mode_tip_view);
                return viewStub3;
            default:
                smc smcVar18 = CallScreen.T0;
                g11 g11Var = new g11(callScreen.getContext());
                g11Var.setVisibility(8);
                g11Var.setTranslationY(dh4.c().getDisplayMetrics().density * (-50.0f));
                return g11Var;
        }
    }
}
