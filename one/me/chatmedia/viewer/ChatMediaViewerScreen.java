package one.me.chatmedia.viewer;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.a24;
import defpackage.a2a;
import defpackage.aea;
import defpackage.ah2;
import defpackage.ck5;
import defpackage.cw6;
import defpackage.dbc;
import defpackage.dh4;
import defpackage.djc;
import defpackage.eid;
import defpackage.ek8;
import defpackage.eq4;
import defpackage.ez3;
import defpackage.f;
import defpackage.fb2;
import defpackage.fea;
import defpackage.gba;
import defpackage.hba;
import defpackage.hea;
import defpackage.hg0;
import defpackage.hoc;
import defpackage.htb;
import defpackage.hwf;
import defpackage.i9f;
import defpackage.jb5;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.k7f;
import defpackage.kb5;
import defpackage.kf2;
import defpackage.khb;
import defpackage.km4;
import defpackage.l7f;
import defpackage.l9a;
import defpackage.lf2;
import defpackage.lg7;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mf2;
import defpackage.mt0;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n45;
import defpackage.nea;
import defpackage.nf2;
import defpackage.ob7;
import defpackage.of2;
import defpackage.p22;
import defpackage.pba;
import defpackage.pf2;
import defpackage.phc;
import defpackage.qda;
import defpackage.qf2;
import defpackage.qg2;
import defpackage.qod;
import defpackage.qsf;
import defpackage.rnc;
import defpackage.ru3;
import defpackage.s;
import defpackage.s16;
import defpackage.sd2;
import defpackage.sf2;
import defpackage.sf8;
import defpackage.sg2;
import defpackage.sk9;
import defpackage.swb;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.tf2;
import defpackage.tpa;
import defpackage.tq3;
import defpackage.u16;
import defpackage.udd;
import defpackage.up0;
import defpackage.v6e;
import defpackage.vba;
import defpackage.vda;
import defpackage.wia;
import defpackage.wr3;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xr3;
import defpackage.xs7;
import defpackage.za6;
import defpackage.zp4;
import kotlin.Metadata;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.sdk.conductor.changehandlers.swipe.SwipeWidget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB1\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\b\u0010\u0012¨\u0006\u0013"}, d2 = {"Lone/me/chatmedia/viewer/ChatMediaViewerScreen;", "Lone/me/sdk/conductor/changehandlers/swipe/SwipeWidget;", "Ltpa;", "Li9f;", "Lhoc;", "Ltq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "", "attachId", "msgId", "", "singleMode", "descOrder", "(JLjava/lang/String;JZZ)V", "chat-media-viewer_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ChatMediaViewerScreen extends SwipeWidget implements tpa, i9f, hoc, tq3 {
    public static final /* synthetic */ k77[] O0 = {new khb(ChatMediaViewerScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0), m4b.g(m7c.a, ChatMediaViewerScreen.class, "attachId", "getAttachId()Ljava/lang/String;", 0), new khb(ChatMediaViewerScreen.class, "msgId", "getMsgId()J", 0), new khb(ChatMediaViewerScreen.class, "descOrder", "getDescOrder()Z", 0), new khb(ChatMediaViewerScreen.class, "singleMode", "getSingleMode()Z", 0), new khb(ChatMediaViewerScreen.class, "viewPager", "getViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0), new khb(ChatMediaViewerScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), new khb(ChatMediaViewerScreen.class, "infoPanel", "getInfoPanel()Lone/me/chatmedia/viewer/InformationPanelView;", 0)};
    public static final sy6 P0 = new sy6(5, null, 2);
    public static final sy6 Q0 = new sy6(0, new up0(5, 1, false), 1);
    public final t97 A0;
    public final n0c B0;
    public final n0c C0;
    public final n0c D0;
    public sf8 E0;
    public qsf F0;
    public AnimatorSet G0;
    public final sd2 H0;
    public final t97 I0;
    public final t97 J0;
    public float K0;
    public boolean L0;
    public qod M0;
    public gba N0;
    public final jr X;
    public final jr Y;
    public final jr Z;
    public final jr o;
    public final jr w0;
    public final t97 x0;
    public final jj7 y0;
    public final boolean z0;

    public ChatMediaViewerScreen(Bundle bundle) {
        super(bundle);
        this.o = new jr(Long.class, 0L, "chat.media.viewer.chat_id");
        this.X = new jr(String.class, "", "chat.media.viewer.attach_id");
        this.Y = new jr(Long.class, 0L, "chat.media.viewer.message_id");
        Boolean bool = Boolean.FALSE;
        this.Z = new jr(Boolean.class, bool, "chat.media.viewer.desc_order");
        this.w0 = new jr(Boolean.class, bool, "chat.media.viewer.single_mode");
        fb2 fb2Var = fb2.a;
        this.x0 = fb2Var.getAccessor().d(jb5.class);
        this.y0 = new jj7(new p22(16), (s16) null, 6);
        this.z0 = true;
        final int i = 0;
        this.A0 = createViewModelLazy(ah2.class, new s(27, new s16(this) { // from class: if2
            public final /* synthetic */ ChatMediaViewerScreen b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
            @Override // defpackage.s16
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instructions count: 406
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.if2.invoke():java.lang.Object");
            }
        }));
        this.B0 = viewBinding(a2a.e);
        this.C0 = viewBinding(a2a.i);
        this.D0 = viewBinding(a2a.d);
        this.H0 = new sd2(this, ((x4a) fb2Var.getAccessor().c(x4a.class)).a());
        this.I0 = fb2Var.getAccessor().d(eid.class);
        final int i2 = 1;
        this.J0 = ez3.O(3, new s16(this) { // from class: if2
            public final /* synthetic */ ChatMediaViewerScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                /*
                    Method dump skipped, instructions count: 406
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.if2.invoke():java.lang.Object");
            }
        });
        this.K0 = -1.0f;
    }

    public static final boolean t0(ChatMediaViewerScreen chatMediaViewerScreen) {
        qod qodVar;
        return chatMediaViewerScreen.J0.a() && (qodVar = chatMediaViewerScreen.M0) != null && qodVar.isActive();
    }

    public final nea A0() {
        return (nea) this.C0.T0(this, O0[6]);
    }

    public final ah2 B0() {
        return (ah2) this.A0.getValue();
    }

    public final void C0(boolean z) {
        gba gbaVar = this.N0;
        if (gbaVar != null) {
            gbaVar.a();
        }
        String string = getContext().getString(z ? htb.oneme_chatmedia_viewer_load_video_fail : htb.oneme_chatmedia_viewer_load_photo_fail);
        hba hbaVar = new hba(this);
        hbaVar.i(string);
        hbaVar.c(new pba(0, u0(), 3));
        hbaVar.f(new vba(phc.J));
        this.N0 = hbaVar.j();
    }

    public final void D0() {
        k7f k7fVarZ0 = z0();
        int i = zp4.o;
        this.M0 = ez3.N(wx3.e(new ck5(ez3.z(new djc(new l7f(k7fVarZ0, mt0.P(50, eq4.MILLISECONDS), null))), new sf2(null, this), 5), getViewLifecycleOwner().R(), ob7.o), getViewLifecycleScope());
    }

    public final void E0(boolean z) {
        AnimatorSet animatorSet = this.G0;
        if ((animatorSet == null || !animatorSet.isRunning()) && getView() != null) {
            float f = (A0().getVisibility() == 0 || y0().getVisibility() == 0) ? 0.0f : 1.0f;
            lg7 lg7VarC = hwf.c();
            nea neaVarA0 = A0();
            Property property = View.ALPHA;
            lg7VarC.add(ObjectAnimator.ofFloat(neaVarA0, (Property<nea, Float>) property, A0().getAlpha(), f));
            lg7VarC.add(ObjectAnimator.ofFloat(y0(), (Property<cw6, Float>) property, y0().getAlpha(), f));
            sf8 sf8Var = this.E0;
            ObjectAnimator objectAnimatorOfFloat = sf8Var != null ? ObjectAnimator.ofFloat(sf8Var.a(), (Property<ImageView, Float>) property, sf8Var.a().getAlpha(), f) : null;
            if (z && objectAnimatorOfFloat != null) {
                lg7VarC.add(objectAnimatorOfFloat);
            }
            lg7 lg7VarA = hwf.a(lg7VarC);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(lg7VarA);
            animatorSet2.setDuration(200L);
            animatorSet2.addListener(new tf2(this, z, f));
            animatorSet2.addListener(new tf2(f, this, z));
            animatorSet2.start();
            this.G0 = animatorSet2;
        }
    }

    @Override // defpackage.hoc
    /* renamed from: O, reason: from getter */
    public final boolean getZ0() {
        return this.z0;
    }

    @Override // defpackage.t6e
    public final boolean R() {
        return ((kb5) ((jb5) this.x0.getValue())).t();
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks */
    public final String getY() {
        return "chatMediaViewer";
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.y0;
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget, defpackage.rr3
    public final boolean handleBack() {
        x0();
        gba gbaVar = this.N0;
        if (gbaVar != null) {
            gbaVar.a();
        }
        return super.handleBack();
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final void n0() {
        Window window;
        Window window2;
        View view = getView();
        if (view != null) {
            view.setBackgroundColor(-15263716);
        }
        Activity activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null) {
            window2.setStatusBarColor(-15263716);
        }
        Activity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            window.setNavigationBarColor(-15263716);
        }
        w0(true);
        v0(false);
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final void o0() {
        Window window;
        Window window2;
        View view = getView();
        if (view != null) {
            view.setBackgroundColor(0);
        }
        Activity activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null) {
            window2.setStatusBarColor(0);
        }
        Activity activity2 = getActivity();
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        window.setNavigationBarColor(0);
    }

    @Override // defpackage.rr3
    public final void onActivityStarted(Activity activity) {
        super.onActivityStarted(activity);
        if (getView() == null || y0().getVisibility() != 0) {
            return;
        }
        activity.getWindow().setStatusBarColor(-15263716);
        activity.getWindow().setNavigationBarColor(-15263716);
        w0(true);
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget, one.me.sdk.arch.Widget, defpackage.rr3
    public final void onChangeStarted(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeStarted(wr3Var, xr3Var);
        if (!xr3Var.b) {
            x0();
        }
        if (xr3Var == xr3.POP_EXIT && this.J0.a()) {
            ah2 ah2VarB0 = B0();
            long jF0 = z0().F0();
            ah2VarB0.getClass();
            sk9 sk9Var = sk9.a;
            sg2 sg2Var = new sg2(ah2VarB0, jF0, null);
            xs7.D(ah2VarB0.a, sk9Var, ru3.c, sg2Var);
            z0().Y = null;
            dbc dbcVar = ((eid) this.I0.getValue()).g;
            if (dbcVar.a()) {
                k7f k7fVar = (k7f) dbcVar.getValue();
                udd.q(k7fVar.c, "Player. Release");
                n45 n45Var = k7fVar.o;
                n45Var.w2();
                n45Var.H0.Y.e(k7fVar);
                n45Var.r0(k7fVar);
                n45Var.w2();
                n45Var.p2(null);
                n45Var.k2(0, 0);
                n45Var.release();
                k7fVar.X.o();
                dbcVar.b();
            }
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v6e v6eVar = new v6e(getContext());
        v6eVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewPager2 viewPager2 = new ViewPager2(v6eVar.getContext());
        viewPager2.setId(a2a.e);
        viewPager2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.setAdapter(this.H0);
        swb.r(viewPager2);
        v6eVar.addView(viewPager2);
        nea neaVar = new nea(v6eVar.getContext(), 6);
        neaVar.setId(a2a.i);
        neaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, a24.X(64 * dh4.c().getDisplayMetrics().density)));
        neaVar.setForm(fea.a);
        neaVar.setCustomTheme(qda.a);
        final int i = 0;
        neaVar.setLeftActions(new vda(new u16(this) { // from class: jf2
            public final /* synthetic */ ChatMediaViewerScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                jue jueVar = jue.a;
                ChatMediaViewerScreen chatMediaViewerScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = ChatMediaViewerScreen.O0;
                        ex9 onBackPressedDispatcher = chatMediaViewerScreen.getOnBackPressedDispatcher();
                        if (onBackPressedDispatcher != null) {
                            onBackPressedDispatcher.d();
                            break;
                        }
                        break;
                    default:
                        k77[] k77VarArr2 = ChatMediaViewerScreen.O0;
                        chatMediaViewerScreen.B0().E(a2a.l);
                        break;
                }
                return jueVar;
            }
        }));
        hea heaVar = new hea(phc.t0, 0, new f(1, this, ChatMediaViewerScreen.class, "showDropdownMenu", "showDropdownMenu(Landroid/view/View;)V", 0, 13), 14);
        k77 k77Var = O0[4];
        if (((Boolean) this.w0.a(this)).booleanValue()) {
            neaVar.setRightActions(new aea(null, heaVar));
        } else {
            final int i2 = 1;
            neaVar.setRightActions(new aea(new hea(l9a.f, 0, new u16(this) { // from class: jf2
                public final /* synthetic */ ChatMediaViewerScreen b;

                {
                    this.b = this;
                }

                @Override // defpackage.u16
                public final Object invoke(Object obj) {
                    jue jueVar = jue.a;
                    ChatMediaViewerScreen chatMediaViewerScreen = this.b;
                    switch (i2) {
                        case 0:
                            k77[] k77VarArr = ChatMediaViewerScreen.O0;
                            ex9 onBackPressedDispatcher = chatMediaViewerScreen.getOnBackPressedDispatcher();
                            if (onBackPressedDispatcher != null) {
                                onBackPressedDispatcher.d();
                                break;
                            }
                            break;
                        default:
                            k77[] k77VarArr2 = ChatMediaViewerScreen.O0;
                            chatMediaViewerScreen.B0().E(a2a.l);
                            break;
                    }
                    return jueVar;
                }
            }, 14), heaVar));
        }
        neaVar.setBackgroundColor(-15263716);
        ek8.g(neaVar, P0, null);
        v6eVar.addView(neaVar);
        v6eVar.setClipChildren(false);
        v6eVar.setClipToPadding(false);
        cw6 cw6Var = new cw6(v6eVar.getContext());
        cw6Var.setId(a2a.d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        cw6Var.setLayoutParams(layoutParams);
        cw6Var.setClipChildren(false);
        cw6Var.setClipToPadding(false);
        float f = 9;
        cw6Var.setPadding(cw6Var.getPaddingLeft(), a24.X(dh4.c().getDisplayMetrics().density * f), cw6Var.getPaddingRight(), a24.X(f * dh4.c().getDisplayMetrics().density));
        cw6Var.setBackgroundColor(-15263716);
        ek8.g(cw6Var, Q0, null);
        v6eVar.addView(cw6Var);
        Activity activity = getActivity();
        if (activity != null) {
            activity.getWindow().setStatusBarColor(-15263716);
            activity.getWindow().setNavigationBarColor(-15263716);
            qsf qsfVar = new qsf(activity.getWindow(), activity.getWindow().getDecorView());
            qsfVar.a.J();
            this.F0 = qsfVar;
        }
        w0(true);
        v6eVar.setBackgroundColor(-15263716);
        this.E0 = new sf8(v6eVar, new za6(this));
        return v6eVar;
    }

    @Override // defpackage.rr3
    public final void onDestroy() {
        super.onDestroy();
        t97 t97Var = this.J0;
        if (t97Var.a()) {
            ((eid) this.I0.getValue()).a((k7f) t97Var.getValue());
        }
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.F0 = null;
        this.E0 = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t0c t0cVar = B0().U0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new kf2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(B0().Y0, getViewLifecycleOwner().R(), ob7Var), new lf2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(B0().W0, getViewLifecycleOwner().R(), ob7Var), new mf2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(B0().R0, getViewLifecycleOwner().R(), ob7Var), new nf2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(B0().S0, getViewLifecycleOwner().R(), ob7Var), new of2(null, this), 5), getViewLifecycleScope());
        ((ViewPager2) this.B0.T0(this, O0[5])).b(new hg0(3, this));
        ez3.N(new ck5(wx3.e(y0().getEvents(), getViewLifecycleOwner().R(), ob7Var), new pf2(null, this), 5), getViewLifecycleScope());
        ah2 ah2VarB0 = B0();
        taf.n(ah2VarB0, ((n3a) ah2VarB0.x0).b(), null, new qg2(ah2VarB0, null), 2);
        ez3.N(new ck5(wx3.e(B0().c1, getViewLifecycleOwner().R(), ob7Var), new qf2(null, this), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final void p0() {
        if (getView() != null) {
            if (A0().getVisibility() != 0) {
                x0();
                return;
            }
            A0().setVisibility(8);
            y0().setVisibility(8);
            sf8 sf8Var = this.E0;
            if (sf8Var != null) {
                sf8Var.c(false);
            }
        }
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final Long r0() {
        return 1000L;
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final Integer s0() {
        return -15263716;
    }

    public final int u0() {
        Integer numX;
        View view = getView();
        int i = 0;
        int iIntValue = (view == null || (numX = ek8.x(view)) == null) ? 0 : numX.intValue();
        int measuredHeight = y0().getMeasuredHeight();
        if (iIntValue == 0) {
            ViewGroup.LayoutParams layoutParams = y0().getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                i = marginLayoutParams.bottomMargin;
            }
        }
        return measuredHeight + i;
    }

    public final void v0(boolean z) {
        if (z) {
            qsf qsfVar = this.F0;
            if (qsfVar != null) {
                qsfVar.a.K(1);
                return;
            }
            return;
        }
        qsf qsfVar2 = this.F0;
        if (qsfVar2 != null) {
            qsfVar2.a.r(1);
        }
    }

    public final void w0(boolean z) {
        Window window;
        Activity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        boolean z2 = km4.y0.r(window.getDecorView()).getName().equals("one.me.sdk.design.OneMeThemeLight") && !z;
        qsf qsfVar = this.F0;
        if (qsfVar != null) {
            qsfVar.b(z2);
        }
        qsf qsfVar2 = this.F0;
        if (qsfVar2 != null) {
            qsfVar2.a(z2);
        }
    }

    public final void x0() {
        Window window;
        Window window2;
        Activity activity = getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null) {
            window2.setStatusBarColor(0);
        }
        Activity activity2 = getActivity();
        if (activity2 != null && (window = activity2.getWindow()) != null) {
            window.setNavigationBarColor(0);
        }
        w0(false);
        v0(true);
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        B0().E(i);
    }

    public final cw6 y0() {
        return (cw6) this.D0.T0(this, O0[7]);
    }

    public final k7f z0() {
        return (k7f) this.J0.getValue();
    }

    public ChatMediaViewerScreen(long j, String str, long j2, boolean z, boolean z2) {
        this(jjd.j(new wia("chat.media.viewer.chat_id", Long.valueOf(j)), new wia("chat.media.viewer.attach_id", str), new wia("chat.media.viewer.message_id", Long.valueOf(j2)), new wia("chat.media.viewer.single_mode", Boolean.valueOf(z)), new wia("chat.media.viewer.desc_order", Boolean.valueOf(z2))));
    }
}
