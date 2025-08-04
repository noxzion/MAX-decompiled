package one.me.webapp.rootscreen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.system.ErrnoException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.b0d;
import defpackage.bff;
import defpackage.bmf;
import defpackage.c3d;
import defpackage.cjf;
import defpackage.ck5;
import defpackage.cmf;
import defpackage.dcd;
import defpackage.dy;
import defpackage.e3;
import defpackage.e57;
import defpackage.e78;
import defpackage.ez3;
import defpackage.flf;
import defpackage.g37;
import defpackage.gy5;
import defpackage.hc9;
import defpackage.hgf;
import defpackage.hlf;
import defpackage.hnf;
import defpackage.hr1;
import defpackage.hwf;
import defpackage.iff;
import defpackage.ilf;
import defpackage.jff;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.kcc;
import defpackage.khb;
import defpackage.klf;
import defpackage.kmf;
import defpackage.l05;
import defpackage.l57;
import defpackage.lb2;
import defpackage.lc3;
import defpackage.lpc;
import defpackage.m7c;
import defpackage.mcc;
import defpackage.mg5;
import defpackage.mif;
import defpackage.mp0;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.ou3;
import defpackage.qod;
import defpackage.rf0;
import defpackage.rnc;
import defpackage.ru3;
import defpackage.s0;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t0b;
import defpackage.t97;
import defpackage.taf;
import defpackage.tge;
import defpackage.tq3;
import defpackage.uif;
import defpackage.vda;
import defpackage.vea;
import defpackage.vgc;
import defpackage.vif;
import defpackage.vlf;
import defpackage.wda;
import defpackage.wia;
import defpackage.wx3;
import defpackage.x54;
import defpackage.xs7;
import defpackage.ypd;
import defpackage.zgf;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.webapp.rootscreen.WebAppRootScreen;
import org.apache.http.protocol.HTTP;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\b\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007BE\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, d2 = {"Lone/me/webapp/rootscreen/WebAppRootScreen;", "Lone/me/sdk/bottomsheet/BaseBottomSheetWidget;", "Llc3;", "Ltq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "botId", "Lbff;", "entryPoint", ApiProtocol.PARAM_CHAT_ID, "", "startParam", "", "isFullscreen", "", "requestCode", "(JLbff;Ljava/lang/Long;Ljava/lang/String;ZI)V", "web-app_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController", "SetJavaScriptEnabled"})
/* loaded from: classes2.dex */
public final class WebAppRootScreen extends BaseBottomSheetWidget implements lc3, tq3 {
    public static final /* synthetic */ k77[] K0 = {new hc9(WebAppRootScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()Ljava/lang/Long;"), c3d.g(m7c.a, WebAppRootScreen.class, "botId", "getBotId()J"), new hc9(WebAppRootScreen.class, "entryPoint", "getEntryPoint()Lone/me/sdk/statistics/webapps/WebAppActionsStats$EntryPoint;"), new hc9(WebAppRootScreen.class, "startParam", "getStartParam()Ljava/lang/String;"), new hc9(WebAppRootScreen.class, "isFullscreen", "isFullscreen()Z"), new khb(WebAppRootScreen.class, "requestCode", "getRequestCode()I", 0), new hc9(WebAppRootScreen.class, "shareDialogJob", "getShareDialogJob()Lkotlinx/coroutines/Job;"), new khb(WebAppRootScreen.class, "webView", "getWebView()Lone/me/webapp/rootscreen/ScrollTrackingWebView;", 0), new khb(WebAppRootScreen.class, "webViewEventSender", "getWebViewEventSender()Lone/me/webapp/rootscreen/WebViewEventSender;", 0), new khb(WebAppRootScreen.class, "toolbarView", "getToolbarView()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0)};
    public final jr A0;
    public final jr B0;
    public final t97 C0;
    public mif D0;
    public final jj7 E0;
    public final t97 F0;
    public final e3 G0;
    public final n0c H0;
    public final nl0 I0;
    public final n0c J0;
    public final jr w0;
    public final jr x0;
    public final jr y0;
    public final jr z0;

    public WebAppRootScreen() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void C0(defpackage.nea r4, boolean r5) {
        /*
            android.widget.TextView r0 = r4.getTitle()
            float r0 = defpackage.tge.e(r0)
            int r0 = defpackage.xy6.C(r0)
            r1 = 0
            if (r5 == 0) goto L20
            android.widget.TextView r2 = r4.getTitle()
            b1f r2 = defpackage.tge.a(r2)
            if (r2 == 0) goto L1c
            int r2 = r2.a
            goto L1d
        L1c:
            r2 = r1
        L1d:
            if (r2 != r0) goto L20
            return
        L20:
            if (r5 == 0) goto L41
            android.widget.TextView r5 = r4.getTitle()
            b1f r5 = defpackage.tge.a(r5)
            if (r5 == 0) goto L2e
            int r1 = r5.a
        L2e:
            if (r1 == r0) goto L41
            b1f r5 = new b1f
            android.content.Context r1 = r4.getContext()
            u1c r2 = new u1c
            r3 = 29
            r2.<init>(r3)
            r5.<init>(r1, r0, r2)
            goto L42
        L41:
            r5 = 0
        L42:
            android.widget.TextView r4 = r4.getTitle()
            defpackage.tge.d(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.webapp.rootscreen.WebAppRootScreen.C0(nea, boolean):void");
    }

    public static final void w0(WebAppRootScreen webAppRootScreen, Intent intent, hnf hnfVar) throws IOException, ErrnoException {
        t97 t97Var;
        Object kccVar;
        webAppRootScreen.getClass();
        byte[] bArr = hnfVar.a;
        String str = HTTP.PLAIN_TEXT_TYPE;
        if (bArr == null) {
            intent.setType(HTTP.PLAIN_TEXT_TYPE);
            return;
        }
        String str2 = hnfVar.b;
        String str3 = str2 == null ? "file" : str2;
        int i = 0;
        File fileI = null;
        while (true) {
            t97Var = webAppRootScreen.F0;
            if (fileI != null && !fileI.exists()) {
                break;
            }
            if (i == 100) {
                fileI = null;
                break;
            } else {
                fileI = ((mg5) t97Var.getValue()).i(hr1.g(str3, i > 0 ? rf0.f(i, " (", ")") : ""));
                i++;
            }
        }
        if (fileI == null) {
            return;
        }
        dy dyVar = new dy(fileI, null);
        FileOutputStream fileOutputStreamF = dyVar.f();
        if (fileOutputStreamF != null) {
            try {
                fileOutputStreamF.write(bArr);
                dyVar.b(fileOutputStreamF);
            } catch (Throwable th) {
                dyVar.a(fileOutputStreamF);
                throw th;
            }
        }
        String str4 = hnfVar.c;
        if (str4 != null) {
            str = str4;
        }
        try {
            intent.setType(str);
            if (str2 != null) {
                intent.putExtra("android.intent.extra.TITLE", str2);
            }
            intent.putExtra("android.intent.extra.STREAM", ((mg5) t97Var.getValue()).f(webAppRootScreen.getContext(), fileI));
            kccVar = intent.addFlags(1);
        } catch (Throwable th2) {
            kccVar = new kcc(th2);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            thA.toString();
        }
    }

    public final boolean A0() {
        k77 k77Var = K0[4];
        return ((Boolean) this.A0.a(this)).booleanValue();
    }

    public final void B0(boolean z) {
        Object objPrevious;
        ArrayList arrayListE = getRouter().e();
        ListIterator listIterator = arrayListE.listIterator(arrayListE.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (((vgc) objPrevious).a instanceof gy5) {
                    break;
                }
            }
        }
        vgc vgcVar = (vgc) objPrevious;
        Object obj = vgcVar != null ? vgcVar.a : null;
        gy5 gy5Var = obj instanceof gy5 ? (gy5) obj : null;
        if (gy5Var != null) {
            k77[] k77VarArr = K0;
            k77 k77Var = k77VarArr[5];
            jr jrVar = this.B0;
            if (((Number) jrVar.a(this)).intValue() == 0) {
                return;
            }
            int i = z ? -1 : 0;
            k77 k77Var2 = k77VarArr[5];
            gy5Var.Q(((Number) jrVar.a(this)).intValue(), i, null);
        }
    }

    public final void D0(boolean z) {
        x0().setLeftActions(z ? new vda(new flf(this, 2)) : new wda(new flf(this, 3)));
    }

    @Override // defpackage.lc3
    public final void E(Bundle bundle) {
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("dialog_id")) : null;
        if (numValueOf != null && numValueOf.intValue() == 5) {
            y0().t(false);
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            y0().u(false);
        }
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScreenDelegate */
    public final rnc getJ0() {
        return this.E0;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final boolean handleBack() {
        kmf kmfVarY0 = y0();
        if (!((Boolean) kmfVarY0.I0.getValue()).booleanValue()) {
            taf.n(kmfVarY0, null, null, new bmf(kmfVarY0, null), 3);
            return true;
        }
        b0d b0dVar = kmfVarY0.G0;
        b0dVar.getClass();
        xs7.E((ou3) b0dVar.b, null, null, new l57(b0dVar, null), 3);
        return true;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("dialog_id")) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            if (i != 1) {
                return;
            }
            kmf kmfVarY0 = y0();
            kmfVarY0.getClass();
            taf.o(kmfVarY0.O0, new klf(false));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            if (i == 1) {
                y0().v(true);
                return;
            } else {
                if (i != 2) {
                    return;
                }
                y0().v(false);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            if (i == 1) {
                y0().u(true);
                return;
            } else {
                if (i != 2) {
                    return;
                }
                y0().u(false);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 4) {
            if (i == 1) {
                zgf zgfVarS = y0().s();
                xs7.E(zgfVarS.c, ((n3a) zgfVarS.e()).a(), null, new hgf(zgfVarS, null, true), 2);
                return;
            } else {
                if (i != 2) {
                    return;
                }
                zgf zgfVarS2 = y0().s();
                xs7.E(zgfVarS2.c, ((n3a) zgfVarS2.e()).a(), null, new hgf(zgfVarS2, null, false), 2);
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            if (i == 1) {
                y0().t(true);
            } else {
                if (i != 2) {
                    return;
                }
                y0().t(false);
            }
        }
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final t0b m0() {
        return new lb2(this, 1);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    /* renamed from: n0 */
    public final sy6 getE0() {
        if (!A0()) {
            return this.o;
        }
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1013 || z0().getFilePathCallback() == null) {
            return;
        }
        String dataString = null;
        if (i2 == -1) {
            if ((intent != null ? intent.getDataString() : null) != null) {
                dataString = intent.getDataString();
            }
        }
        kmf kmfVarY0 = y0();
        kmfVarY0.getClass();
        taf.o(kmfVarY0.O0, new vlf(dataString));
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new mp0(15, this));
        } else if (tge.c(x0().getTitle())) {
            C0(x0(), true);
        }
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.D0 = null;
    }

    @Override // defpackage.tq3
    public final void onDismiss() {
        k77[] k77VarArr = K0;
        k77 k77Var = k77VarArr[6];
        e3 e3Var = this.G0;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[6], null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        String string = getArgs().getString("web_root_screen:url");
        if (string != null) {
            z0().loadUrl(string);
        }
        this.D0 = new mif(requireActivity(), new e78(0, y0(), kmf.class, "onBiometrySuccess", "onBiometrySuccess()V", 0, 17), new e78(0, y0(), kmf.class, "onBiometryFail", "onBiometryFail()V", 0, 18));
        l05 l05Var = y0().O0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new hlf(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e((dcd) y0().Q0.getValue(), getViewLifecycleOwner().R(), ob7Var), new ilf(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final boolean q0() {
        kmf kmfVarY0 = y0();
        if (!((Boolean) kmfVarY0.J0.getValue()).booleanValue()) {
            return true;
        }
        taf.n(kmfVarY0, null, null, new bmf(kmfVarY0, null), 3);
        return false;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void t0() {
        kmf kmfVarY0 = y0();
        if (!kmfVarY0.L0) {
            e57 e57Var = kmfVarY0.R0;
            if (e57Var != null) {
                e57Var.b(new s0());
            }
            kmfVarY0.R0 = null;
            kmfVarY0.S0 = null;
            ConcurrentHashMap concurrentHashMap = kmfVarY0.T0;
            concurrentHashMap.size();
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                ((Number) entry.getKey()).longValue();
                ((e57) entry.getValue()).b(new cjf());
            }
            concurrentHashMap.clear();
            qod qodVar = kmfVarY0.U0;
            if (qodVar != null) {
                qodVar.cancel((CancellationException) null);
            }
            kmfVarY0.U0 = null;
            k77[] k77VarArr = kmf.V0;
            k77 k77Var = k77VarArr[0];
            e3 e3Var = kmfVarY0.F0;
            g37 g37Var = (g37) e3Var.T0(kmfVarY0, k77Var);
            if (g37Var != null) {
                g37Var.cancel(null);
            }
            e3Var.o1(kmfVarY0, k77VarArr[0], null);
        }
        kmf kmfVarY02 = y0();
        if (kmfVarY02.L0) {
            return;
        }
        kmfVarY02.L0 = true;
        iff iffVar = (iff) kmfVarY02.B0.getValue();
        jff jffVar = kmfVarY02.E0;
        if (jffVar != null) {
            iffVar.a(2, jffVar.a, jffVar.b, jffVar.c, jffVar.d, null);
        }
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void v0(FrameLayout frameLayout, LayoutInflater layoutInflater, Bundle bundle) {
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        flf flfVar = new flf(this, 1);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(vea.c);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        flfVar.invoke(linearLayout);
        frameLayout.addView(linearLayout);
    }

    public final nea x0() {
        return (nea) this.J0.T0(this, K0[9]);
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        if (i == 1) {
            kmf kmfVarY0 = y0();
            kmfVarY0.getClass();
            qod qodVarN = taf.n(kmfVarY0, null, ru3.b, new cmf(kmfVarY0, null), 1);
            kmfVarY0.F0.o1(kmfVarY0, kmf.V0[0], qodVarN);
        }
    }

    public final kmf y0() {
        return (kmf) this.C0.getValue();
    }

    public final lpc z0() {
        return (lpc) this.H0.T0(this, K0[7]);
    }

    public /* synthetic */ WebAppRootScreen(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }

    public WebAppRootScreen(Bundle bundle) {
        super(bundle);
        Class<Long> cls = Long.class;
        this.w0 = new jr(cls, "web_root_screen:chat_id");
        this.x0 = new jr(cls, "web_root_screen:bot_id");
        this.y0 = new jr(bff.class, "web_root_screen:entry_point");
        this.z0 = new jr(String.class, "web_root_screen:start_param");
        this.A0 = new jr(Boolean.class, Boolean.FALSE, "web_root_screen:is_fullscreen");
        this.B0 = new jr(Integer.class, 0, "web_root_screen.request_code.key");
        final int i = 0;
        this.C0 = createViewModelLazy(kmf.class, new ypd(9, new s16(this) { // from class: elf
            public final /* synthetic */ WebAppRootScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                WebAppRootScreen webAppRootScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = WebAppRootScreen.K0;
                        webAppRootScreen.getClass();
                        k77[] k77VarArr2 = WebAppRootScreen.K0;
                        k77 k77Var = k77VarArr2[1];
                        long jLongValue = ((Number) webAppRootScreen.x0.a(webAppRootScreen)).longValue();
                        k77 k77Var2 = k77VarArr2[2];
                        bff bffVar = (bff) webAppRootScreen.y0.a(webAppRootScreen);
                        k77 k77Var3 = k77VarArr2[0];
                        Long l = (Long) webAppRootScreen.w0.a(webAppRootScreen);
                        k77 k77Var4 = k77VarArr2[3];
                        return new kmf(jLongValue, bffVar, l, (String) webAppRootScreen.z0.a(webAppRootScreen));
                    default:
                        k77[] k77VarArr3 = WebAppRootScreen.K0;
                        return new vpf(webAppRootScreen.z0());
                }
            }
        }));
        this.E0 = new jj7(new vif(4), new e78(0, this, WebAppRootScreen.class, "buildScreenParams", "buildScreenParams()Lone/me/sdk/statistics/params/Params;", 0, 19), 4);
        this.F0 = uif.a.getAccessor().d(mg5.class);
        this.G0 = hwf.t();
        this.H0 = viewBinding(vea.j);
        final int i2 = 1;
        this.I0 = binding(new s16(this) { // from class: elf
            public final /* synthetic */ WebAppRootScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                WebAppRootScreen webAppRootScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = WebAppRootScreen.K0;
                        webAppRootScreen.getClass();
                        k77[] k77VarArr2 = WebAppRootScreen.K0;
                        k77 k77Var = k77VarArr2[1];
                        long jLongValue = ((Number) webAppRootScreen.x0.a(webAppRootScreen)).longValue();
                        k77 k77Var2 = k77VarArr2[2];
                        bff bffVar = (bff) webAppRootScreen.y0.a(webAppRootScreen);
                        k77 k77Var3 = k77VarArr2[0];
                        Long l = (Long) webAppRootScreen.w0.a(webAppRootScreen);
                        k77 k77Var4 = k77VarArr2[3];
                        return new kmf(jLongValue, bffVar, l, (String) webAppRootScreen.z0.a(webAppRootScreen));
                    default:
                        k77[] k77VarArr3 = WebAppRootScreen.K0;
                        return new vpf(webAppRootScreen.z0());
                }
            }
        });
        this.J0 = viewBinding(vea.i);
    }

    public /* synthetic */ WebAppRootScreen(long j, bff bffVar, Long l, String str, boolean z, int i, int i2, x54 x54Var) {
        this(j, bffVar, (i2 & 4) != 0 ? null : l, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? 0 : i);
    }

    public WebAppRootScreen(long j, bff bffVar, Long l, String str, boolean z, int i) {
        this(jjd.j(new wia("web_root_screen:bot_id", Long.valueOf(j)), new wia("web_root_screen:entry_point", bffVar), new wia("web_root_screen:chat_id", l), new wia("web_root_screen:start_param", str), new wia("web_root_screen:is_fullscreen", Boolean.valueOf(z)), new wia("web_root_screen.request_code.key", Integer.valueOf(i))));
    }
}
