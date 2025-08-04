package one.me.chatscreen.mediabar;

import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.a18;
import defpackage.aea;
import defpackage.ax2;
import defpackage.az1;
import defpackage.bw5;
import defpackage.cic;
import defpackage.ck5;
import defpackage.cq8;
import defpackage.dea;
import defpackage.dh4;
import defpackage.dq8;
import defpackage.e07;
import defpackage.e87;
import defpackage.ek8;
import defpackage.eq8;
import defpackage.ez3;
import defpackage.f56;
import defpackage.gba;
import defpackage.gea;
import defpackage.grd;
import defpackage.hba;
import defpackage.hhd;
import defpackage.hp0;
import defpackage.hr1;
import defpackage.i08;
import defpackage.i2a;
import defpackage.ib7;
import defpackage.ik5;
import defpackage.im;
import defpackage.inc;
import defpackage.j08;
import defpackage.j2a;
import defpackage.jjd;
import defpackage.jq8;
import defpackage.jr;
import defpackage.jrf;
import defpackage.js;
import defpackage.js5;
import defpackage.jxc;
import defpackage.k34;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.kt1;
import defpackage.kt8;
import defpackage.l08;
import defpackage.lc3;
import defpackage.lme;
import defpackage.lt1;
import defpackage.m08;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mcf;
import defpackage.mnc;
import defpackage.n0c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.o08;
import defpackage.ob7;
import defpackage.os1;
import defpackage.pba;
import defpackage.pk7;
import defpackage.pwc;
import defpackage.pz;
import defpackage.qk7;
import defpackage.qna;
import defpackage.qvc;
import defpackage.qz;
import defpackage.r08;
import defpackage.rg9;
import defpackage.rna;
import defpackage.rr3;
import defpackage.s08;
import defpackage.sgc;
import defpackage.sl2;
import defpackage.sy6;
import defpackage.t08;
import defpackage.t0c;
import defpackage.t62;
import defpackage.t68;
import defpackage.t97;
import defpackage.tk7;
import defpackage.tp0;
import defpackage.u08;
import defpackage.u68;
import defpackage.u9a;
import defpackage.up0;
import defpackage.v08;
import defpackage.vba;
import defpackage.vg8;
import defpackage.vgc;
import defpackage.vkb;
import defpackage.vx3;
import defpackage.vy7;
import defpackage.w08;
import defpackage.wia;
import defpackage.wk7;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x08;
import defpackage.x0b;
import defpackage.x54;
import defpackage.x9;
import defpackage.xg9;
import defpackage.xz7;
import defpackage.y08;
import defpackage.yb7;
import defpackage.yda;
import defpackage.ykb;
import defpackage.yob;
import defpackage.z08;
import defpackage.z0b;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.chatscreen.mediabar.mediatypepicker.MediaTypePickerWidget;
import one.me.chatscreen.mediabar.permission.MediaBarPermissionWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.gallery.selectalbum.SelectAlbumWidget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.messages.media.mediabar.ActLocalMedias;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u000e\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\r¨\u0006\u0010"}, d2 = {"Lone/me/chatscreen/mediabar/MediaBarWidget;", "Lone/me/sdk/arch/Widget;", "Lrg9;", "Llc3;", "Lkt1;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "", ApiProtocol.PARAM_CHAT_ID, "(Ljava/lang/String;JLx54;)V", "m08", "x9", "chat-screen_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class MediaBarWidget extends Widget implements rg9, lc3, kt1 {
    public static final /* synthetic */ k77[] h1 = {new khb(MediaBarWidget.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0), m4b.g(m7c.a, MediaBarWidget.class, "selectMediaTypeRouter", "getSelectMediaTypeRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), new khb(MediaBarWidget.class, "primaryRouter", "getPrimaryRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), new khb(MediaBarWidget.class, "popupLayout", "getPopupLayout()Lone/me/sdk/uikit/common/views/PopupLayout;", 0), new khb(MediaBarWidget.class, "closeDragView", "getCloseDragView()Landroid/widget/FrameLayout;", 0), new khb(MediaBarWidget.class, "closeDragElement", "getCloseDragElement()Landroid/widget/FrameLayout;", 0), new khb(MediaBarWidget.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), new khb(MediaBarWidget.class, "primaryContainer", "getPrimaryContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(MediaBarWidget.class, "partialMediaAccessRouter", "getPartialMediaAccessRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), new khb(MediaBarWidget.class, "partialMediaAccessContainer", "getPartialMediaAccessContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(MediaBarWidget.class, "cameraContainerView", "getCameraContainerView()Lone/me/sdk/gallery/view/CameraContainerView;", 0), new khb(MediaBarWidget.class, "selectedMediaAdapter", "getSelectedMediaAdapter()Lone/me/chatscreen/mediabar/SelectedMediaAdapter;", 0), new khb(MediaBarWidget.class, "selectedMediaRecycler", "getSelectedMediaRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0), new khb(MediaBarWidget.class, "selectedMediaContent", "getSelectedMediaContent()Landroid/widget/LinearLayout;", 0), new khb(MediaBarWidget.class, "messageContent", "getMessageContent()Lone/me/sdk/uikit/common/chat/MessageInputView;", 0), new khb(MediaBarWidget.class, "draggableContainer", "getDraggableContainer()Landroid/widget/LinearLayout;", 0), new khb(MediaBarWidget.class, "selectMediaTypeContainer", "getSelectMediaTypeContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(MediaBarWidget.class, "bottomContainer", "getBottomContainer()Landroid/widget/LinearLayout;", 0), new khb(MediaBarWidget.class, "selectedAlbumRouter", "getSelectedAlbumRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), new khb(MediaBarWidget.class, "selectedAlbumContainer", "getSelectedAlbumContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(MediaBarWidget.class, "mediaKeyboardContainer", "getMediaKeyboardContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(MediaBarWidget.class, "mediaKeyboardRouter", "getMediaKeyboardRouter()Lcom/bluelinelabs/conductor/Router;", 0)};
    public static final sy6 i1 = new sy6(0, new up0(4, 3, true), 1);
    public final nl0 A0;
    public final nl0 B0;
    public final nl0 C0;
    public final t97 D0;
    public final n0c E0;
    public final nl0 F0;
    public final ColorDrawable G0;
    public final nl0 H0;
    public float I0;
    public float J0;
    public int K0;
    public final nl0 L0;
    public final nl0 M0;
    public final nl0 N0;
    public final nl0 O0;
    public final tp0 P0;
    public final ColorDrawable Q0;
    public ValueAnimator R0;
    public final nl0 S0;
    public final nl0 T0;
    public final nl0 U0;
    public final t97 V0;
    public final t97 W0;
    public final wk7 X;
    public final t97 X0;
    public final IntEvaluator Y;
    public final t97 Y0;
    public final n0c Z;
    public final n0c Z0;
    public final String a;
    public final nl0 a1;
    public final jr b;
    public final t97 b1;
    public final t97 c;
    public final n0c c1;
    public final n0c d1;
    public final bw5 e1;
    public z68 f1;
    public m08 g1;
    public final xg9 o;
    public final n0c w0;
    public final n0c x0;
    public gba y0;
    public final nl0 z0;

    public MediaBarWidget(String str, long j, x54 x54Var) {
        this(jjd.j(new wia("scope_id", new inc(str)), new wia("chat_id", Long.valueOf(j))));
    }

    public static final void l0(MediaBarWidget mediaBarWidget, int i, int i2) {
        gba gbaVar = mediaBarWidget.y0;
        if (gbaVar != null) {
            gbaVar.a();
        }
        hba hbaVar = new hba(mediaBarWidget.w0());
        hbaVar.c(new pba(0, mediaBarWidget.q0().getHeight(), 3));
        hbaVar.f(new vba(i));
        hbaVar.i(mediaBarWidget.getContext().getString(i2));
        mediaBarWidget.y0 = hbaVar.j();
    }

    public static final void m0(MediaBarWidget mediaBarWidget, int i) throws Resources.NotFoundException {
        gba gbaVar = mediaBarWidget.y0;
        if (gbaVar != null) {
            gbaVar.a();
        }
        String quantityString = mediaBarWidget.getContext().getResources().getQuantityString(u9a.a, i, Integer.valueOf(i));
        hba hbaVar = new hba(mediaBarWidget.w0());
        hbaVar.c(new pba(0, mediaBarWidget.q0().getHeight(), 3));
        hbaVar.i(quantityString);
        mediaBarWidget.y0 = hbaVar.j();
    }

    public static final void n0(MediaBarWidget mediaBarWidget) {
        mediaBarWidget.getClass();
        k77[] k77VarArr = h1;
        k77 k77Var = k77VarArr[5];
        int paddingTop = mediaBarWidget.s0().getPaddingTop() + mediaBarWidget.z0().getMeasuredHeight() + ((FrameLayout) mediaBarWidget.A0.getValue()).getMeasuredHeight();
        k77 k77Var2 = k77VarArr[9];
        float measuredHeight = mediaBarWidget.J0 + mediaBarWidget.I0 + ((az1) mediaBarWidget.F0.getValue()).getMeasuredHeight() + paddingTop;
        LinearLayout linearLayoutQ0 = mediaBarWidget.q0();
        Rect rect = mcf.a;
        mcf.d(rect, linearLayoutQ0);
        int height = (mediaBarWidget.r0().getHeight() + ((int) measuredHeight)) - rect.top;
        if (height < 0) {
            height = 0;
        }
        lt1 lt1VarR0 = mediaBarWidget.r0();
        int i = (-((int) mediaBarWidget.I0)) + mediaBarWidget.K0;
        lt1VarR0.z0 = i;
        lt1VarR0.A0 = height;
        if (!lt1VarR0.D0) {
            lme lmeVar = lt1VarR0.B0;
            lmeVar.a = i;
            lmeVar.b = height;
            lt1VarR0.invalidateOutline();
        }
        mediaBarWidget.r0().setPreviewTranslationY(measuredHeight);
    }

    public final i08 A0() {
        return (i08) this.X0.getValue();
    }

    public final void B0(tk7 tk7Var, int i, String str) {
        im imVarRequireActivity = requireActivity();
        boolean zS = A0().s();
        pk7 pk7Var = new pk7();
        pk7Var.a = true;
        pk7Var.b = false;
        pk7Var.c = str;
        pk7Var.e = i;
        pk7Var.d = tk7Var.a();
        pk7Var.f = 0;
        pk7Var.g = 0;
        pk7Var.a = true;
        pk7Var.b = zS;
        int i2 = ActLocalMedias.w1;
        Intent intent = new Intent(imVarRequireActivity, (Class<?>) ActLocalMedias.class);
        intent.putExtra("ru.ok.tamtam.extra.PROFILE_CREATION", false);
        intent.putExtra("ru.ok.tamtam.extra.OPTIONS", new qk7(pk7Var));
        Pair pairCreate = Pair.create(intent, null);
        startActivityForResult((Intent) pairCreate.first, 39393, (Bundle) pairCreate.second);
    }

    public final void C0(jxc jxcVar) {
        int iOrdinal = jxcVar.ordinal();
        if (iOrdinal == 0) {
            v0().setRightOuterIconActionState(dq8.a);
        } else if (iOrdinal == 1) {
            v0().setRightOuterIconActionState(cq8.a);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            v0().setRightOuterIconActionState(eq8.a);
        }
    }

    public final void D0(qz qzVar) {
        int i;
        dea aeaVar;
        nea neaVarZ0 = z0();
        if (A0().s()) {
            aeaVar = yda.a;
        } else {
            int iOrdinal = qzVar.ordinal();
            if (iOrdinal == 0) {
                i = i2a.i;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i = i2a.h;
            }
            aeaVar = new aea(null, new gea(i, new l08(this, 0)));
        }
        neaVarZ0.setRightActions(aeaVar);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getX() {
        return this.a;
    }

    @Override // defpackage.rr3
    public final boolean handleBack() {
        if (r0().D0) {
            r0().a(false, true);
            xg9.g(this.o, mnc.CHAT_ATTACH_PICKER);
            return true;
        }
        x0b scrollState = w0().getScrollState();
        scrollState.getClass();
        if (scrollState == x0b.a) {
            return false;
        }
        if (u0().n()) {
            A0().z0.K(1);
            return true;
        }
        if (!A0().u()) {
            return true;
        }
        w0().j(true);
        return true;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i != 1) {
            return;
        }
        i08 i08VarA0 = A0();
        i08VarA0.getClass();
        i08VarA0.x0.n(new vy7(false));
    }

    @Override // defpackage.rg9
    public final mnc o() {
        return r0().D0 ? mnc.CHAT_ATTACH_PICKER_CAMERA : mnc.CHAT_ATTACH_PICKER;
    }

    public final void o0() {
        vkb vkbVar = r0().a;
        if (vkbVar != null) {
            if (vkbVar == null) {
                vkbVar = null;
            }
            vkbVar.getCameraApi().h();
        }
        rr3 rr3VarA = x0().a();
        if (rr3VarA instanceof MediaBarPermissionWidget) {
            nl0 nl0Var = ((MediaBarPermissionWidget) rr3VarA).o;
            if (nl0Var.a()) {
                ((os1) nl0Var.getValue()).h();
            }
        }
        rr3 rr3VarA2 = ((ax2) this.Z0.T0(this, h1[18])).a();
        SelectAlbumWidget selectAlbumWidget = rr3VarA2 instanceof SelectAlbumWidget ? (SelectAlbumWidget) rr3VarA2 : null;
        if (selectAlbumWidget != null) {
            selectAlbumWidget.m0().j(false);
        }
        z0().setDropdownRotationProgress(0.0f);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityPaused(Activity activity) {
        if (getView() != null) {
            o0();
        }
        super.onActivityPaused(activity);
    }

    @Override // defpackage.rr3
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        i08 i08VarA0 = A0();
        int i3 = i08VarA0.r().l;
        int i4 = i3 == 0 ? -1 : xz7.$EnumSwitchMapping$2[hr1.t(i3)];
        int i5 = 3;
        grd grdVar = i08VarA0.w0;
        if (i4 == 1 || i4 == 2) {
            grdVar.m(null, qz.a);
            pwc pwcVarR = i08VarA0.r();
            int i6 = pz.$EnumSwitchMapping$0[0];
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i5 = 2;
            }
            pwcVarR.p(i5);
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            grdVar.m(null, qz.b);
            pwc pwcVarR2 = i08VarA0.r();
            int i7 = pz.$EnumSwitchMapping$0[1];
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i5 = 2;
            }
            pwcVarR2.p(i5);
        }
        if (i == 39393) {
            r0().a(false, false);
            if (i2 == -1) {
                A0().t(true);
            }
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        if (getView() != null) {
            if (w0().getScrollState() != x0b.a) {
                p0();
            }
            v0().setText(this.X.f.k);
        }
        i08 i08VarA0 = A0();
        i08VarA0.C0.e();
        i08VarA0.D0.e();
        ykb ykbVar = (ykb) this.D0.getValue();
        ykbVar.B0.e();
        ykbVar.C0.e();
        super.onActivityResumed(activity);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        z0b z0bVar = new z0b(getContext());
        z0bVar.setId(yob.media_bar__popup_layout);
        km4.y0.r(z0bVar);
        z0bVar.setBackground(new ColorDrawable(-1728053248));
        z0bVar.addView(s0());
        z0bVar.addView(q0());
        z0bVar.addView(r0());
        View az1Var = new az1(z0bVar.getContext());
        az1Var.setId(j2a.w);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        az1Var.setLayoutParams(layoutParams);
        int i = e87.a;
        az1Var.setTranslationY(e87.a(az1Var.getContext()));
        ek8.g(az1Var, new sy6(0, new up0(5, 1, false), 1), null);
        z0bVar.addView(az1Var);
        z0bVar.setCallback(new x9(this, 2));
        e07.B(new ck5(e87.f, new o08(this, z0bVar, null), 5), getViewLifecycleScope());
        return z0bVar;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        z0b z0bVarW0 = w0();
        ValueAnimator valueAnimator = z0bVarW0.w0;
        if (valueAnimator != null) {
            vx3.f(valueAnimator);
        }
        z0bVarW0.w0 = null;
        vkb vkbVar = r0().a;
        if (vkbVar != null) {
            if (vkbVar == null) {
                vkbVar = null;
            }
            vkbVar.getCameraApi().c();
        }
        z68 z68Var = this.f1;
        if (z68Var != null) {
            z68Var.a();
        }
        this.f1 = null;
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        t97 t97Var = this.c;
        if (i == 159) {
            qna.l((qna) t97Var.getValue(), new jrf(this, 1), strArr, iArr, qna.l, cic.S1, cic.T1);
        } else {
            if (i != 171) {
                return;
            }
            qna.l((qna) t97Var.getValue(), new jrf(this, 1), strArr, iArr, qna.h, cic.Q1, cic.P1);
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        k77[] k77VarArr = h1;
        ax2 ax2Var = (ax2) this.Z.T0(this, k77VarArr[1]);
        if (!hhd.f(ax2Var.b(), "media_type_picker_widget")) {
            k77 k77Var = k77VarArr[0];
            vgc vgcVar = new vgc(new MediaTypePickerWidget(this.a, ((Number) this.b.a(this)).longValue(), null), null, null, null, false, -1);
            vgcVar.d("media_type_picker_widget");
            ax2Var.a.R(vgcVar);
        }
        grd grdVar = A0().w0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(grdVar, getViewLifecycleOwner().R(), ob7Var), new v08(null, this), 5), getViewLifecycleScope());
        e07.B(new ck5(A0().E0, new z08(null, this), 5), getViewLifecycleScope());
        e07.B(new ck5(ez3.V(A0().x0), new a18(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(A0().J0, getViewLifecycleOwner().R(), ob7Var), new w08(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(A0().H0, getViewLifecycleOwner().R(), ob7Var), new x08(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(A0().F0, getViewLifecycleOwner().R(), ob7Var), new y08(null, this), 5), getViewLifecycleScope());
        e07.B(new ck5(t0().c, new t08(null, this), 5), getViewLifecycleScope());
        e07.B(new ck5(((vg8) this.W0.getValue()).b, new u08(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((ykb) this.D0.getValue()).A0, getViewLifecycleOwner().R(), ob7Var), new s08(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((qvc) this.Y0.getValue()).o, getViewLifecycleOwner().R(), ob7Var), new r08(null, this), 5), getViewLifecycleScope());
        sgc sgcVarU0 = u0();
        az1 az1Var = (az1) this.c1.T0(this, k77VarArr[20]);
        LinearLayout linearLayoutQ0 = q0();
        j08 j08Var = new j08(this, 15);
        boolean z = js.u(getContext()).b && Build.VERSION.SDK_INT >= 30;
        yb7 viewLifecycleScope = getViewLifecycleScope();
        kt8 kt8Var = (kt8) ((t0c) A0().z0.c).a.getValue();
        this.f1 = new z68(sgcVarU0, az1Var, linearLayoutQ0, j08Var, z, viewLifecycleScope, (kt8Var != null ? kt8Var.a : 0) == 2, new j08(this, 16));
        new t68((u68) this.b1.getValue(), v0()).a(getViewLifecycleScope());
        ez3.N(new ck5(new ik5((t0c) A0().z0.c, 2), new hp0(2, this, MediaBarWidget.class, "onToggleEmoji", "onToggleEmoji(Lone/me/sdk/messagewrite/MessageWriteEvent$ToggleEmoji;)V", 4, 17), 5), getViewLifecycleScope());
    }

    public final void p0() {
        vkb vkbVar = r0().a;
        if (vkbVar != null) {
            if (vkbVar == null) {
                vkbVar = null;
            }
            vkbVar.getCameraApi().e();
        }
        rr3 rr3VarA = x0().a();
        if (rr3VarA instanceof MediaBarPermissionWidget) {
            nl0 nl0Var = ((MediaBarPermissionWidget) rr3VarA).o;
            if (nl0Var.a()) {
                ((os1) nl0Var.getValue()).e();
            }
        }
    }

    public final LinearLayout q0() {
        k77 k77Var = h1[17];
        return (LinearLayout) this.U0.getValue();
    }

    public final lt1 r0() {
        k77 k77Var = h1[10];
        return (lt1) this.H0.getValue();
    }

    public final LinearLayout s0() {
        k77 k77Var = h1[15];
        return (LinearLayout) this.S0.getValue();
    }

    public final f56 t0() {
        return (f56) this.V0.getValue();
    }

    public final sgc u0() {
        return (sgc) this.d1.T0(this, h1[21]);
    }

    public final jq8 v0() {
        k77 k77Var = h1[14];
        return (jq8) this.O0.getValue();
    }

    public final z0b w0() {
        return (z0b) this.x0.T0(this, h1[3]);
    }

    public final ax2 x0() {
        return (ax2) this.w0.T0(this, h1[2]);
    }

    public final az1 y0() {
        k77 k77Var = h1[19];
        return (az1) this.a1.getValue();
    }

    public final nea z0() {
        k77 k77Var = h1[6];
        return (nea) this.B0.getValue();
    }

    public MediaBarWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        t62.b.getClass();
        this.a = k34.a(t62.c.a);
        this.b = new jr(Long.class, "chat_id");
        this.c = rna.a.b();
        sl2 sl2Var = sl2.a;
        this.o = (xg9) sl2Var.getAccessor().c(xg9.class);
        this.X = (wk7) sl2Var.getAccessor().c(wk7.class);
        this.Y = new IntEvaluator();
        this.Z = childSlotRouter(yob.media_bar__bottom_container);
        this.w0 = childSlotRouter(yob.media_bar__primary_container);
        this.x0 = viewBinding(yob.media_bar__popup_layout);
        this.z0 = binding(new j08(this, 0));
        this.A0 = binding(new j08(this, 1));
        this.B0 = binding(new j08(this, 2));
        this.C0 = binding(new j08(this, 3));
        this.D0 = createViewModelLazy(ykb.class, new js5(15, new ib7(14)));
        this.E0 = childSlotRouter(yob.media_bar__partial_media_access_container);
        this.F0 = binding(new j08(this, 4));
        ColorDrawable colorDrawable = new ColorDrawable(-16777216);
        colorDrawable.setAlpha(0);
        this.G0 = colorDrawable;
        this.H0 = binding(new j08(this, 5));
        this.L0 = binding(new j08(this, 6));
        this.M0 = binding(new j08(this, 7));
        this.N0 = binding(new j08(this, 8));
        this.O0 = binding(new j08(this, 9));
        this.P0 = new tp0(1, dh4.c().getDisplayMetrics().density * 12.0f);
        ColorDrawable colorDrawable2 = new ColorDrawable(-16777216);
        colorDrawable2.setAlpha(0);
        this.Q0 = colorDrawable2;
        this.S0 = binding(new j08(this, 14));
        this.T0 = binding(new j08(this, 17));
        this.U0 = binding(new j08(this, 18));
        ez3.O(3, new j08(this, 19));
        this.V0 = createViewModelLazy(f56.class, new js5(16, new j08(this, 20)));
        this.W0 = createViewModelLazy(vg8.class, new js5(17, new ib7(15)));
        Object objE = ek8.E(bundle, "scope_id", inc.class);
        if (objE != null) {
            this.X0 = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, i08.class, null);
            this.Y0 = createViewModelLazy(qvc.class, new js5(18, new ib7(16)));
            this.Z0 = childSlotRouter(j2a.y);
            this.a1 = binding(new j08(this, 21));
            Object objE2 = ek8.E(bundle, "scope_id", inc.class);
            if (objE2 != null) {
                this.b1 = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE2)).a, u68.class, null);
                int i = j2a.w;
                this.c1 = viewBinding(i);
                this.d1 = Widget.childRouter$default(this, i, null, 2, null);
                this.e1 = new bw5(this, 1);
                return;
            }
            throw new IllegalArgumentException(wn6.i("No value passed for key scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }
}
