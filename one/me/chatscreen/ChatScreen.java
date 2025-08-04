package one.me.chatscreen;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.a24;
import defpackage.a3c;
import defpackage.al2;
import defpackage.ax2;
import defpackage.az1;
import defpackage.bl2;
import defpackage.bm3;
import defpackage.ck5;
import defpackage.cl2;
import defpackage.cs;
import defpackage.d8;
import defpackage.dl2;
import defpackage.dx8;
import defpackage.e3e;
import defpackage.e87;
import defpackage.ek8;
import defpackage.el2;
import defpackage.er7;
import defpackage.ez3;
import defpackage.fh;
import defpackage.fl2;
import defpackage.fr7;
import defpackage.gba;
import defpackage.gk2;
import defpackage.gl2;
import defpackage.gy5;
import defpackage.h3c;
import defpackage.hba;
import defpackage.hc9;
import defpackage.hge;
import defpackage.hhd;
import defpackage.hk2;
import defpackage.hl2;
import defpackage.hp0;
import defpackage.hw4;
import defpackage.i05;
import defpackage.i08;
import defpackage.i11;
import defpackage.i22;
import defpackage.ik2;
import defpackage.ik5;
import defpackage.il2;
import defpackage.im2;
import defpackage.iq0;
import defpackage.iq1;
import defpackage.it8;
import defpackage.j2a;
import defpackage.jb5;
import defpackage.jc3;
import defpackage.jj7;
import defpackage.jl2;
import defpackage.jr;
import defpackage.js;
import defpackage.k77;
import defpackage.kb5;
import defpackage.khb;
import defpackage.kk2;
import defpackage.kl2;
import defpackage.kt8;
import defpackage.lc3;
import defpackage.m08;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.mk2;
import defpackage.mm2;
import defpackage.mn2;
import defpackage.mnc;
import defpackage.mp0;
import defpackage.mrc;
import defpackage.n06;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.nk2;
import defpackage.nn2;
import defpackage.nu8;
import defpackage.nx8;
import defpackage.o23;
import defpackage.ob7;
import defpackage.ot8;
import defpackage.p22;
import defpackage.pae;
import defpackage.pba;
import defpackage.pc7;
import defpackage.pk2;
import defpackage.qhc;
import defpackage.qod;
import defpackage.raa;
import defpackage.rf0;
import defpackage.rg9;
import defpackage.rh2;
import defpackage.rhc;
import defpackage.rk2;
import defpackage.rl2;
import defpackage.rnc;
import defpackage.rr3;
import defpackage.ru3;
import defpackage.rua;
import defpackage.s62;
import defpackage.sgc;
import defpackage.sk2;
import defpackage.sl2;
import defpackage.sm2;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.taf;
import defpackage.tge;
import defpackage.tk2;
import defpackage.tq3;
import defpackage.u5;
import defpackage.u68;
import defpackage.udd;
import defpackage.uk2;
import defpackage.ul2;
import defpackage.un2;
import defpackage.up0;
import defpackage.v11;
import defpackage.v6e;
import defpackage.vba;
import defpackage.vgc;
import defpackage.vk2;
import defpackage.vu7;
import defpackage.vua;
import defpackage.w68;
import defpackage.we1;
import defpackage.wk7;
import defpackage.wl2;
import defpackage.wr3;
import defpackage.wx3;
import defpackage.x0b;
import defpackage.x2;
import defpackage.x87;
import defpackage.xg9;
import defpackage.xie;
import defpackage.xr3;
import defpackage.xs7;
import defpackage.yb7;
import defpackage.ygc;
import defpackage.yk2;
import defpackage.yy7;
import defpackage.z68;
import defpackage.z9;
import defpackage.zi1;
import defpackage.zk2;
import defpackage.zu4;
import defpackage.zz7;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.chatstatus.ChatStatusBottomWidget;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.chatscreen.search.SearchMessageBottomWidget;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.pinbars.PinBarsWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.conductor.changehandlers.swipe.SwipeWidget;
import one.me.sdk.messagewrite.MessageWriteWidget;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0011\b\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/chatscreen/ChatScreen;", "Lone/me/sdk/conductor/changehandlers/swipe/SwipeWidget;", "Ltq3;", "Llc3;", "Lgy5;", "Lvua;", "Lm08;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "chat-screen_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ChatScreen extends SwipeWidget implements tq3, lc3, gy5, vua, m08 {
    public static final /* synthetic */ k77[] n1 = {new khb(ChatScreen.class, "unspecifiedChatId", "getUnspecifiedChatId()J", 0), m4b.g(m7c.a, ChatScreen.class, "type", "getType()Lone/me/chatscreen/deeplink/ChatDeepLinkRoutes$Type;", 0), new khb(ChatScreen.class, "openSearchField", "getOpenSearchField()Z", 0), new hc9(ChatScreen.class, "forwardMessageIds", "getForwardMessageIds()[J"), new hc9(ChatScreen.class, "forwardAttachId", "getForwardAttachId()Ljava/lang/Long;"), new hc9(ChatScreen.class, "isForwardAttach", "isForwardAttach()Z"), new khb(ChatScreen.class, "messagesContainer", "getMessagesContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(ChatScreen.class, "messagesRouter", "getMessagesRouter()Lcom/bluelinelabs/conductor/Router;", 0), new khb(ChatScreen.class, "bottomContainer", "getBottomContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(ChatScreen.class, "bottomRouter", "getBottomRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), new khb(ChatScreen.class, "mediaBarContainer", "getMediaBarContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(ChatScreen.class, "mediaBarRouter", "getMediaBarRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), new khb(ChatScreen.class, "mediaKeyboardContainer", "getMediaKeyboardContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(ChatScreen.class, "mediaKeyboardRouter", "getMediaKeyboardRouter()Lcom/bluelinelabs/conductor/Router;", 0), new khb(ChatScreen.class, "chatMainContainer", "getChatMainContainer()Landroid/widget/LinearLayout;", 0), new khb(ChatScreen.class, "videoMsgContainer", "getVideoMsgContainer()Lcom/bluelinelabs/conductor/ChangeHandlerFrameLayout;", 0), new khb(ChatScreen.class, "videoMsgRouter", "getVideoMsgRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0), new khb(ChatScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), new khb(ChatScreen.class, "searchView", "getSearchView()Lone/me/sdk/uikit/common/search/OneMeSearchView;", 0), new khb(ChatScreen.class, "pinbarsContainer", "getPinbarsContainer()Landroid/view/ViewGroup;", 0), new khb(ChatScreen.class, "chatBackground", "getChatBackground()Landroid/view/View;", 0), new khb(ChatScreen.class, "suggestionsContainer", "getSuggestionsContainer()Landroid/view/ViewGroup;", 0), new khb(ChatScreen.class, "suggestionsRouter", "getSuggestionsRouter()Lone/me/sdk/arch/navigation/ChildSlotRouter;", 0)};
    public final jr A0;
    public final jr B0;
    public final jr C0;
    public boolean D0;
    public final t97 E0;
    public final t97 F0;
    public final t97 G0;
    public final t97 H0;
    public final gk2 I0;
    public final t97 J0;
    public final t97 K0;
    public final t97 L0;
    public final t97 M0;
    public final t97 N0;
    public final String O0;
    public final n0c P0;
    public final n0c Q0;
    public final n0c R0;
    public final n0c S0;
    public final n0c T0;
    public final n0c U0;
    public final n0c V0;
    public final n0c W0;
    public final xg9 X;
    public z68 X0;
    public final iq1 Y;
    public final n0c Y0;
    public final t97 Z;
    public final n0c Z0;
    public final n0c a1;
    public final t97 b1;
    public final er7 c1;
    public final n0c d1;
    public final n0c e1;
    public final n0c f1;
    public final n0c g1;
    public final n0c h1;
    public final n0c i1;
    public final t97 j1;
    public final t97 k1;
    public gba l1;
    public Bundle m1;
    public final jj7 o;
    public final u5 w0;
    public final jr x0;
    public final jr y0;
    public final jr z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatScreen(Bundle bundle) {
        super(bundle);
        int i = 11;
        int i2 = 9;
        int i3 = 1;
        int i4 = 0;
        int i5 = 12;
        int i6 = 4;
        this.o = new jj7(new gk2(this, i4), new gk2(this, i5), 4);
        sl2 sl2Var = sl2.a;
        this.X = (xg9) sl2Var.getAccessor().c(xg9.class);
        this.Y = (iq1) sl2Var.getAccessor().c(iq1.class);
        t97 t97Var = rl2.a;
        this.Z = sl2Var.getAccessor().d(jb5.class);
        this.w0 = new u5(i3, this);
        this.x0 = new jr(Long.class, "id");
        this.y0 = new jr(s62.class, "type");
        Boolean bool = Boolean.FALSE;
        this.z0 = new jr(Boolean.class, bool, "open_search_field");
        this.A0 = new jr(long[].class, null, "forward_msg_ids");
        this.B0 = new jr(Long.class, null, "forward_attach_id");
        this.C0 = new jr(Boolean.class, bool, "is_forward_attach");
        this.D0 = true;
        this.E0 = createViewModelLazy(nn2.class, new rh2(i6, new gk2(this, 13)));
        this.F0 = createViewModelLazy(nu8.class, new rh2(5, new gk2(this, 14)));
        this.G0 = createViewModelLazy(i08.class, new rh2(6, new gk2(this, 15)));
        this.H0 = createViewModelLazy(nx8.class, new rh2(7, new p22(28)));
        this.I0 = new gk2(this, i3);
        this.J0 = createViewModelLazy(e3e.class, new rh2(8, new gk2(this, 2)));
        this.K0 = createViewModelLazy(vu7.class, new rh2(i2, new p22(29)));
        this.L0 = createViewModelLazy(u68.class, new rh2(10, new hk2(i4)));
        this.M0 = createViewModelLazy(mrc.class, new rh2(i, new gk2(this, i6)));
        createViewModelLazy(rua.class, new rh2(i5, new gk2(this, i2)));
        int i7 = 3;
        this.N0 = createViewModelLazy(h3c.class, new rh2(i7, new hk2(i7)));
        this.O0 = "ChatScreen";
        int i8 = j2a.k;
        this.P0 = viewBinding(i8);
        this.Q0 = Widget.childRouter$default(this, i8, null, 2, null);
        int i9 = j2a.b;
        this.R0 = viewBinding(i9);
        this.S0 = childSlotRouter(i9);
        int i10 = j2a.i;
        this.T0 = viewBinding(i10);
        this.U0 = childSlotRouter(i10);
        int i11 = j2a.j;
        this.V0 = viewBinding(i11);
        this.W0 = Widget.childRouter$default(this, i11, null, 2, null);
        this.Y0 = viewBinding(j2a.h);
        int i12 = j2a.p;
        this.Z0 = viewBinding(i12);
        this.a1 = childSlotRouter(i12);
        this.b1 = sl2Var.getAccessor().d(fr7.class);
        this.c1 = new er7();
        this.d1 = viewBinding(j2a.o);
        this.e1 = viewBinding(j2a.m);
        this.f1 = viewBinding(j2a.l);
        this.g1 = viewBinding(j2a.a);
        int i13 = j2a.n;
        this.h1 = viewBinding(i13);
        this.i1 = childSlotRouter(i13);
        this.j1 = ez3.O(3, new gk2(this, i));
        this.k1 = ez3.O(3, new hk2(i6));
    }

    public static void P0(ChatScreen chatScreen, Integer num, String str, Integer num2, Integer num3, int i) {
        String strU = null;
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = null;
        }
        chatScreen.getClass();
        if (str == null) {
            if (num != null) {
                str = d8.u(chatScreen.getContext(), num.intValue());
            } else {
                str = null;
            }
            if (str == null) {
                return;
            }
        }
        if (num2 != null) {
            strU = d8.u(chatScreen.getContext(), num2.intValue());
        }
        gba gbaVar = chatScreen.l1;
        if (gbaVar != null) {
            gbaVar.a();
        }
        hba hbaVar = new hba(chatScreen);
        hbaVar.i(str);
        hbaVar.b(strU);
        hbaVar.c(new pba(0, chatScreen.x0().getMeasuredHeight(), 3));
        if (num3 != null) {
            hbaVar.f(new vba(num3.intValue()));
        }
        chatScreen.l1 = hbaVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t0(ChatScreen chatScreen, it8 it8Var) {
        z68 z68Var;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        View view;
        View view2;
        View view3;
        View view4;
        int i2 = 1;
        chatScreen.getClass();
        if (it8Var.a) {
            z68 z68Var2 = chatScreen.X0;
            if (z68Var2 != null) {
                rr3 parentController = chatScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                int bottom = chatScreen.J0().getBottom() + (ygcVar != null ? ygcVar.s() : 0);
                boolean z = z68Var2.e;
                View view5 = z68Var2.b;
                int i3 = z68Var2.k;
                if (!z) {
                    int i4 = view5.getContext().getResources().getDisplayMetrics().heightPixels - (i3 + bottom);
                    MediaKeyboardWidget mediaKeyboardWidgetD = z68Var2.d();
                    if (mediaKeyboardWidgetD != null && (view4 = mediaKeyboardWidgetD.getView()) != null) {
                        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams.height = i4;
                        view4.setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = view5.getLayoutParams();
                    marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    i = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
                    View view6 = z68Var2.c;
                    view6.setPadding(view6.getPaddingLeft(), view6.getPaddingTop(), view6.getPaddingRight(), i4 + i);
                    return;
                }
                int i5 = view5.getContext().getResources().getDisplayMetrics().heightPixels - (i3 + bottom);
                ViewGroup.LayoutParams layoutParams3 = view5.getLayoutParams();
                marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                int i6 = (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) + i5;
                AnimatorSet animatorSet = z68Var2.i;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                ValueAnimator valueAnimatorB = z68Var2.b(i6);
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(z68Var2.c(), i5);
                valueAnimatorOfInt.addUpdateListener(new w68(z68Var2, i2));
                animatorSet2.playTogether(valueAnimatorB, valueAnimatorOfInt);
                animatorSet2.setDuration(200L);
                animatorSet2.start();
                z68Var2.i = animatorSet2;
                return;
            }
            return;
        }
        z68 z68Var3 = chatScreen.X0;
        if (z68Var3 != null) {
            MediaKeyboardWidget mediaKeyboardWidgetD2 = z68Var3.d();
            if (((mediaKeyboardWidgetD2 == null || (view3 = mediaKeyboardWidgetD2.getView()) == null) ? 0 : view3.getHeight()) <= z68Var3.c() || (z68Var = chatScreen.X0) == null) {
                return;
            }
            x2 x2Var = new x2(it8Var, 22, chatScreen);
            boolean z2 = z68Var.e;
            View view7 = z68Var.b;
            if (!z2) {
                int iC = z68Var.c();
                MediaKeyboardWidget mediaKeyboardWidgetD3 = z68Var.d();
                if (mediaKeyboardWidgetD3 != null && (view = mediaKeyboardWidgetD3.getView()) != null) {
                    ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                    if (layoutParams4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams4.height = iC;
                    view.setLayoutParams(layoutParams4);
                }
                ViewGroup.LayoutParams layoutParams5 = view7.getLayoutParams();
                marginLayoutParams = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                i = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
                View view8 = z68Var.c;
                view8.setPadding(view8.getPaddingLeft(), view8.getPaddingTop(), view8.getPaddingRight(), iC + i);
                x2Var.invoke();
                return;
            }
            int iC2 = z68Var.c();
            int iC3 = z68Var.c();
            ViewGroup.LayoutParams layoutParams6 = view7.getLayoutParams();
            marginLayoutParams = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
            int i7 = iC3 + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
            AnimatorSet animatorSet3 = z68Var.i;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            ValueAnimator valueAnimatorB2 = z68Var.b(i7);
            MediaKeyboardWidget mediaKeyboardWidgetD4 = z68Var.d();
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt((mediaKeyboardWidgetD4 == null || (view2 = mediaKeyboardWidgetD4.getView()) == null) ? 0 : view2.getHeight(), iC2);
            valueAnimatorOfInt2.addUpdateListener(new w68(z68Var, i2));
            animatorSet4.playTogether(valueAnimatorB2, valueAnimatorOfInt2);
            animatorSet4.setDuration(200L);
            animatorSet4.addListener(new fh(animatorSet4, new zu4(z68Var, 14, x2Var), 0));
            animatorSet4.start();
            z68Var.i = animatorSet4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void u0(one.me.chatscreen.ChatScreen r3, defpackage.nea r4, boolean r5) {
        /*
            r3.getClass()
            android.widget.TextView r3 = r4.getTitle()
            float r3 = defpackage.tge.e(r3)
            int r3 = defpackage.xy6.C(r3)
            r0 = 0
            if (r5 == 0) goto L23
            android.widget.TextView r1 = r4.getTitle()
            b1f r1 = defpackage.tge.a(r1)
            if (r1 == 0) goto L1f
            int r1 = r1.a
            goto L20
        L1f:
            r1 = r0
        L20:
            if (r1 != r3) goto L23
            goto L4c
        L23:
            if (r5 == 0) goto L44
            android.widget.TextView r5 = r4.getTitle()
            b1f r5 = defpackage.tge.a(r5)
            if (r5 == 0) goto L31
            int r0 = r5.a
        L31:
            if (r0 == r3) goto L44
            b1f r5 = new b1f
            android.content.Context r0 = r4.getContext()
            hd1 r1 = new hd1
            r2 = 20
            r1.<init>(r2)
            r5.<init>(r0, r3, r1)
            goto L45
        L44:
            r5 = 0
        L45:
            android.widget.TextView r3 = r4.getTitle()
            defpackage.tge.d(r3, r5)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.chatscreen.ChatScreen.u0(one.me.chatscreen.ChatScreen, nea, boolean):void");
    }

    public static final void v0(ChatScreen chatScreen, iq0 iq0Var) {
        chatScreen.getClass();
        int iOrdinal = iq0Var.ordinal();
        String str = chatScreen.O0;
        if (iOrdinal == 0) {
            ax2 ax2VarY0 = chatScreen.y0();
            if (hhd.f(ax2VarY0.b(), "write_controller")) {
                return;
            }
            vgc vgcVar = new vgc(new MessageWriteWidget(str, null), null, null, null, false, -1);
            vgcVar.d("write_controller");
            ax2VarY0.a.R(vgcVar);
            return;
        }
        if (iOrdinal == 1) {
            ax2 ax2VarY02 = chatScreen.y0();
            if (hhd.f(ax2VarY02.b(), "search_bar_controller")) {
                return;
            }
            vgc vgcVar2 = new vgc(new SearchMessageBottomWidget(str, null), null, null, null, false, -1);
            vgcVar2.d("search_bar_controller");
            ax2VarY02.a.R(vgcVar2);
            return;
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        un2 un2Var = (un2) chatScreen.L0().e1.a.getValue();
        if (un2Var == null) {
            return;
        }
        if (un2Var == un2.Y) {
            ax2 ax2VarY03 = chatScreen.y0();
            ax2VarY03.a.P(hw4.a, null);
        } else {
            ax2 ax2VarY04 = chatScreen.y0();
            if (hhd.f(ax2VarY04.b(), "unblock_contact_controller_tag")) {
                return;
            }
            vgc vgcVar3 = new vgc(new ChatStatusBottomWidget(str, un2Var, null), null, null, null, false, -1);
            vgcVar3.d("unblock_contact_controller_tag");
            ax2VarY04.a.R(vgcVar3);
        }
    }

    public final mnc A0() {
        vgc vgcVar = (vgc) o23.f0(getRouter().e());
        Object obj = vgcVar != null ? vgcVar.a : null;
        rr3 rr3VarA = ((ax2) this.U0.T0(this, n1[11])).a();
        if (!hhd.f(obj, this) && (obj instanceof rg9)) {
            return ((rg9) obj).o();
        }
        if (rr3VarA instanceof MediaBarWidget) {
            MediaBarWidget mediaBarWidget = (MediaBarWidget) rr3VarA;
            if (mediaBarWidget.w0().getScrollState() != x0b.a) {
                return mediaBarWidget.o();
            }
        }
        return mnc.CHAT;
    }

    public final nu8 B0() {
        return (nu8) this.F0.getValue();
    }

    public final MessageWriteWidget C0() {
        rr3 rr3VarA = y0().a();
        if (rr3VarA instanceof MessageWriteWidget) {
            return (MessageWriteWidget) rr3VarA;
        }
        return null;
    }

    public final nx8 D0() {
        return (nx8) this.H0.getValue();
    }

    public final sgc E0() {
        return (sgc) this.Q0.T0(this, n1[7]);
    }

    public final mrc F0() {
        return (mrc) this.M0.getValue();
    }

    public final raa G0() {
        return (raa) this.e1.T0(this, n1[18]);
    }

    public final ViewGroup H0() {
        return (ViewGroup) this.h1.T0(this, n1[21]);
    }

    public final ax2 I0() {
        return (ax2) this.i1.T0(this, n1[22]);
    }

    public final nea J0() {
        return (nea) this.d1.T0(this, n1[17]);
    }

    public final az1 K0() {
        return (az1) this.Z0.T0(this, n1[15]);
    }

    public final nn2 L0() {
        return (nn2) this.E0.getValue();
    }

    public final boolean M0() {
        return js.u(getContext()).b && Build.VERSION.SDK_INT >= 30;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0(boolean z) {
        k77[] k77VarArr = BottomSheetWidget.B0;
        hge hgeVar = new hge(rhc.l0);
        Bundle bundle = new Bundle();
        bundle.putBoolean("forward_cancel_stay_on_screen", z);
        jc3 jc3VarA = a24.a(hgeVar, bundle, 4);
        jc3VarA.b(qhc.q0, new hge(rhc.k0));
        jc3VarA.c(qhc.p0, new hge(rhc.j0));
        ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
        confirmationBottomSheetE.setTargetController(this);
        rr3 parentController = this;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        confirmationBottomSheetE.y0(this);
        if (sgcVarS != null) {
            vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
            rf0.k(false, vgcVar, true, "BottomSheetWidget");
            sgcVarS.G(vgcVar);
        }
    }

    public final void O0() {
        i22 i22Var = (i22) L0().Z0.a.getValue();
        if (i22Var != null) {
            MessageWriteWidget messageWriteWidgetC0 = C0();
            if (messageWriteWidgetC0 != null) {
                messageWriteWidgetC0.m();
            }
            k77[] k77VarArr = n1;
            ((az1) this.T0.T0(this, k77VarArr[10])).setVisibility(0);
            ax2 ax2Var = (ax2) this.U0.T0(this, k77VarArr[11]);
            if (!hhd.f(ax2Var.b(), "media_bar_controller")) {
                MediaBarWidget mediaBarWidget = new MediaBarWidget(this.O0, i22Var.a, null);
                mediaBarWidget.g1 = this;
                vgc vgcVar = new vgc(mediaBarWidget, null, null, null, false, -1);
                vgcVar.d("media_bar_controller");
                ax2Var.a.R(vgcVar);
            }
            i08 i08Var = (i08) this.G0.getValue();
            Long l = (Long) i08Var.b.invoke();
            if (l == null) {
                i08Var.x0.n(yy7.a);
                return;
            }
            qod qodVarD = xs7.D(i08Var.a, ((n3a) ((pae) i08Var.Y.getValue())).b(), ru3.b, new zz7(i08Var, l, null));
            i08Var.K0.o1(i08Var, i08.M0[0], qodVarD);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    @Override // defpackage.gy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q(int r17, int r18, android.content.Intent r19) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.chatscreen.ChatScreen.Q(int, int, android.content.Intent):void");
    }

    @Override // defpackage.t6e
    public final boolean R() {
        return ((kb5) ((jb5) this.Z.getValue())).t() && this.D0;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getO() {
        return this.O0;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.o;
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget, defpackage.rr3
    public final boolean handleBack() {
        if (getView() != null && J0().b()) {
            nx8 nx8VarD0 = D0();
            taf.o(nx8VarD0.w0, dx8.a);
            return true;
        }
        h3c h3cVar = (h3c) this.N0.getValue();
        if (((Boolean) h3cVar.Y.getValue()).booleanValue()) {
            taf.o(h3cVar.c, a3c.a);
            return true;
        }
        if (B0().v() != null) {
            N0(false);
            return true;
        }
        MessageWriteWidget messageWriteWidgetC0 = C0();
        CharSequence text = null;
        if (messageWriteWidgetC0 != null && messageWriteWidgetC0.getView() != null) {
            text = messageWriteWidgetC0.p0().getText();
        }
        boolean zHandleBack = super.handleBack();
        View view = getView();
        if (view != null) {
            view.requestApplyInsets();
        }
        if (!zHandleBack) {
            L0().z(text, B0().w(), B0().u());
        }
        return zHandleBack;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (z0().g(i)) {
            return;
        }
        nn2 nn2VarL0 = L0();
        nn2VarL0.getClass();
        if (i == j2a.r || i == j2a.s) {
            i22 i22Var = (i22) nn2VarL0.Z0.a.getValue();
            if (i22Var != null) {
                taf.n(nn2VarL0, ((n3a) nn2VarL0.u()).b(), null, new mm2(nn2VarL0, i22Var.a, null), 2);
                return;
            }
            return;
        }
        if (i == qhc.m0 || i == qhc.n0 || i == qhc.l0 || i == qhc.o0) {
            xs7.E(nn2VarL0.a, null, null, new im2(nn2VarL0, i, null), 3);
        } else if (i == qhc.q0) {
            taf.o(nn2VarL0.c1, new wl2(bundle != null ? bundle.getBoolean("forward_cancel_stay_on_screen") : false));
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityPaused(Activity activity) {
        ((fr7) this.b1.getValue()).a(this.c1);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        if (isAttached()) {
            ((fr7) this.b1.getValue()).b(this.c1);
        }
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new mp0(4, this));
        } else if (tge.c(J0().getTitle())) {
            u0(this, J0(), true);
        }
        getRouter().a(this.w0);
        Bundle bundle = this.m1;
        if (bundle == null) {
            return;
        }
        this.m1 = null;
        onUpdateArgs(getArgs().deepCopy(), bundle);
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget, one.me.sdk.arch.Widget, defpackage.rr3
    public final void onChangeStarted(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeStarted(wr3Var, xr3Var);
        xr3 xr3Var2 = xr3.POP_ENTER;
        t97 t97Var = this.b1;
        er7 er7Var = this.c1;
        if (xr3Var == xr3Var2 || xr3Var == xr3.PUSH_ENTER) {
            ((fr7) t97Var.getValue()).b(er7Var);
            return;
        }
        if (xr3Var == xr3.PUSH_EXIT) {
            if (getView() != null) {
                int i = e87.a;
                if (e87.b(e87.c)) {
                    bm3.q(requireActivity());
                }
            }
            F0().q();
            ((fr7) t97Var.getValue()).a(er7Var);
        }
    }

    @Override // defpackage.rr3
    public final void onContextAvailable(Context context) {
        ez3.N(new ck5(L0().f1, new vk2(null, this), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ik2 ik2Var = new ik2(this, 0);
        v6e v6eVar = new v6e(getContext());
        v6eVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ik2Var.invoke(v6eVar);
        return v6eVar;
    }

    @Override // defpackage.rr3
    public final void onDestroy() {
        ((wk7) sl2.a.getAccessor().c(wk7.class)).f.k = null;
        super.onDestroy();
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        Drawable background = ((View) this.g1.T0(this, n1[20])).getBackground();
        if (background != null) {
            background.setCallback(null);
        }
        this.l1 = null;
        z68 z68Var = this.X0;
        if (z68Var != null) {
            z68Var.a();
        }
        this.X0 = null;
        this.c1.b();
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        super.onDetach(view);
        getRouter().K(this.w0);
        if (getView() != null) {
            MessageWriteWidget messageWriteWidgetC0 = C0();
            if ((messageWriteWidgetC0 != null ? messageWriteWidgetC0.getView() : null) != null) {
                nn2 nn2VarL0 = L0();
                MessageWriteWidget messageWriteWidgetC02 = C0();
                nn2VarL0.z(messageWriteWidgetC02 != null ? messageWriteWidgetC02.p0().getText() : null, B0().w(), B0().u());
            }
        }
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        z0().b(i, strArr, iArr);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onUpdateArgs(Bundle bundle, Bundle bundle2) {
        ot8 ot8Var;
        super.onUpdateArgs(bundle, bundle2);
        if (!isAttached()) {
            if (bundle.equals(bundle2)) {
                return;
            }
            this.m1 = bundle2;
            return;
        }
        long[] jArrU0 = x87.u0("forward_msg_ids", bundle2);
        k77[] k77VarArr = n1;
        k77 k77Var = k77VarArr[3];
        jr jrVar = this.A0;
        jrVar.b(this, jArrU0);
        Long lT0 = x87.t0("forward_attach_id", bundle2);
        k77 k77Var2 = k77VarArr[4];
        jr jrVar2 = this.B0;
        jrVar2.b(this, lT0);
        Boolean boolS0 = x87.s0("is_forward_attach", bundle2);
        boolean zBooleanValue = boolS0 != null ? boolS0.booleanValue() : false;
        k77 k77Var3 = k77VarArr[5];
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        jr jrVar3 = this.C0;
        jrVar3.b(this, boolValueOf);
        k77 k77Var4 = k77VarArr[3];
        long[] jArr = (long[]) jrVar.a(this);
        if (jArr != null) {
            Set setH0 = cs.h0(jArr);
            k77 k77Var5 = k77VarArr[4];
            Long l = (Long) jrVar2.a(this);
            k77 k77Var6 = k77VarArr[5];
            ot8Var = new ot8(setH0, l, ((Boolean) jrVar3.a(this)).booleanValue());
        } else {
            ot8Var = null;
        }
        B0().U0.setValue(ot8Var);
        vgc vgcVar = (vgc) o23.f0(E0().e());
        rr3 rr3Var = vgcVar != null ? vgcVar.a : null;
        MessagesListWidget messagesListWidget = rr3Var instanceof MessagesListWidget ? (MessagesListWidget) rr3Var : null;
        if (messagesListWidget != null) {
            Bundle bundleDeepCopy = messagesListWidget.getArgs().deepCopy();
            if (bundle2.containsKey("from_forward")) {
                messagesListWidget.getArgs().putBoolean("ARG_SKIP_UNREAD_DECOR", x87.B0("from_forward", bundle2));
                messagesListWidget.onUpdateArgs(bundleDeepCopy, messagesListWidget.getArgs());
            }
            if (bundle2.containsKey("message_id")) {
                Bundle args = messagesListWidget.getArgs();
                Object obj = bundle2.get("message_id");
                args.putString("ARG_LOAD_MESSAGE_ID", obj != null ? obj.toString() : null);
                messagesListWidget.onUpdateArgs(bundleDeepCopy, messagesListWidget.getArgs());
                return;
            }
            if (bundle2.containsKey("load_mark")) {
                Bundle args2 = messagesListWidget.getArgs();
                Object obj2 = bundle2.get("load_mark");
                args2.putString("ARG_LOAD_MARK", obj2 != null ? obj2.toString() : null);
                messagesListWidget.onUpdateArgs(bundleDeepCopy, messagesListWidget.getArgs());
            }
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        kt8 kt8Var;
        Continuation continuation = null;
        int i = 3;
        xs7.E(getViewLifecycleScope(), null, null, new sk2(null, this), 3);
        k77[] k77VarArr = n1;
        sgc sgcVar = (sgc) this.W0.T0(this, k77VarArr[13]);
        az1 az1Var = (az1) this.V0.T0(this, k77VarArr[12]);
        az1 az1VarX0 = x0();
        gk2 gk2Var = new gk2(this, 5);
        boolean zM0 = M0();
        yb7 viewLifecycleScope = getViewLifecycleScope();
        i05 i05Var = (i05) B0().F0.a.getValue();
        this.X0 = new z68(sgcVar, az1Var, az1VarX0, gk2Var, zM0, viewLifecycleScope, ((i05Var == null || (kt8Var = (kt8) i05Var.a) == null) ? 0 : kt8Var.a) == 2, new gk2(this, 6));
        t97 t97Var = this.L0;
        t0c t0cVar = ((u68) t97Var.getValue()).Z;
        ez3.N(new zi1(new ck5(new ik5(t0cVar, 2), new nk2(t0cVar, null, this), 5), 7), getViewLifecycleScope());
        ez3.N(new ck5(((u68) t97Var.getValue()).X, new hp0(2, this, ChatScreen.class, "handleMediaKeyboardEvents", "handleMediaKeyboardEvents(Lone/me/sdk/arch/event/Event;)V", 4, 8), 5), getViewLifecycleScope());
        t0c t0cVar2 = B0().H0;
        ez3.N(new zi1(new ck5(new ik5(t0cVar2, 2), new pk2(t0cVar2, null, this), 5), 8), getViewLifecycleScope());
        t0c t0cVar3 = B0().F0;
        pc7 pc7VarR = this.lifecycleOwner.R();
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(new ik5(wx3.e(t0cVar3, pc7VarR, ob7Var), 2), new rk2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(F0().Z, new kk2(null, this), 5), getViewLifecycleScope());
        xs7.E(getViewLifecycleScope(), null, null, new mk2(null, this), 3);
        k77 k77Var = k77VarArr[2];
        jr jrVar = this.z0;
        if (((Boolean) jrVar.a(this)).booleanValue()) {
            mrc mrcVarF0 = F0();
            k77 k77Var2 = k77VarArr[2];
            mrcVarF0.r(((Boolean) jrVar.a(this)).booleanValue());
            getArgs().remove("open_search_field");
        }
        ez3.N(new ck5(wx3.e(ez3.z(new v11(L0().d1, F0().Y, new z9(i, continuation, 4), 4)), getViewLifecycleOwner().R(), ob7Var), new uk2(null, this), 5), getViewLifecycleScope());
        udd.q(xie.w(this), "onViewCreated: viewstate=" + getViewLifecycleOwner().R().d);
        ez3.N(new ck5(wx3.e(L0().Y0, getViewLifecycleOwner().R(), ob7Var), new bl2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(L0().a1, getViewLifecycleOwner().R(), ob7Var), new cl2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(L0().c1, getViewLifecycleOwner().R(), ob7.c), new yk2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(L0().b1, getViewLifecycleOwner().R(), ob7Var), new dl2(null, this), 5), getViewLifecycleScope());
        t0c t0cVar4 = B0().L0;
        ez3.N(new zi1(new ck5(new ik5(t0cVar4, 2), new kl2(t0cVar4, null, this), 5), 10), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(B0().X0, getViewLifecycleOwner().R(), ob7Var), new el2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((i08) this.G0.getValue()).A0, getViewLifecycleOwner().R(), ob7Var), new fl2(null, this), 5), getViewLifecycleScope());
        if (L0().v()) {
            ez3.N(new ck5(wx3.e(B0().P0, getViewLifecycleOwner().R(), ob7Var), new gl2(null, this), 5), getViewLifecycleScope());
        }
        ez3.N(new ck5(wx3.e(D0().x0, getViewLifecycleOwner().R(), ob7Var), new hl2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(B0().D0, getViewLifecycleOwner().R(), ob7Var), new il2(null, this), 5), getViewLifecycleScope());
        sgc childRouter = getChildRouter((ViewGroup) this.f1.T0(this, k77VarArr[19]));
        childRouter.e = 1;
        childRouter.Q(false);
        if (!childRouter.n()) {
            childRouter.R(n06.f(new PinBarsWidget(this.O0, null), null, null));
        }
        ez3.N(new ck5(wx3.e(new ik5(D0().Z, 2), getViewLifecycleOwner().R(), ob7Var), new jl2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(new ik5(((vu7) this.K0.getValue()).c, 2), new hp0(2, this, ChatScreen.class, "showAddLinkBottomsheet", "showAddLinkBottomsheet(Lone/me/sdk/messagewrite/markdown/AddLinkState;)V", 4, 9), 5), getViewLifecycleScope());
        t97 t97Var2 = this.N0;
        ez3.N(new ck5(wx3.e(((h3c) t97Var2.getValue()).b, getViewLifecycleOwner().R(), ob7Var), new zk2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((h3c) t97Var2.getValue()).w0, getViewLifecycleOwner().R(), ob7Var), new al2(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(new ik5(((e3e) this.J0.getValue()).H0, 2), new tk2(null, this), 5), getViewLifecycleScope());
        nn2 nn2VarL0 = L0();
        nn2VarL0.getClass();
        udd.q(nn2.class.getName(), "restore draft");
        nn2VarL0.W0.o1(nn2VarL0, nn2.g1[10], xs7.D(nn2VarL0.a, ((n3a) nn2VarL0.u()).b(), ru3.b, new sm2(nn2VarL0, null)));
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final void p0() {
        bm3.p(this);
    }

    @Override // one.me.sdk.conductor.changehandlers.swipe.SwipeWidget
    public final Long r0() {
        return 400L;
    }

    public final void w0() {
        ViewGroup viewGroupH0 = H0();
        int i = 0;
        int i2 = 1;
        if (M0()) {
            ek8.g(viewGroupH0, new sy6(i, new up0(4, 2, true), i2), null);
        }
        az1 az1VarX0 = x0();
        if (M0()) {
            ek8.g(az1VarX0, new sy6(i, new up0(4, 2, true), i2), null);
        }
        az1 az1Var = (az1) this.P0.T0(this, n1[6]);
        if (M0()) {
            ek8.g(az1Var, new sy6(i, new up0(1, 2, true), i2), null);
        }
        az1 az1VarK0 = K0();
        if (M0()) {
            ek8.g(az1VarK0, new sy6(i, new up0(4, 2, true), i2), null);
        }
    }

    public final az1 x0() {
        return (az1) this.R0.T0(this, n1[8]);
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        if (i == qhc.H0) {
            if (bundle != null) {
                long j = bundle.getLong("contact_id");
                z0().l(j, true, new i11(j, 3));
                return;
            }
            return;
        }
        if (i == qhc.G0) {
            G0().d();
            return;
        }
        if (i == qhc.F0) {
            L0().x();
            return;
        }
        if (i == qhc.E0) {
            nn2 nn2VarL0 = L0();
            nn2VarL0.getClass();
            taf.n(nn2VarL0, null, null, new mn2(nn2VarL0, null), 3);
        } else {
            if (i != qhc.D0 || bundle == null) {
                return;
            }
            long j2 = bundle.getLong("chat_server_id");
            ul2.c.P1().b(":settings/folder/by-chat?id=" + j2, null);
        }
    }

    public final ax2 y0() {
        return (ax2) this.S0.T0(this, n1[9]);
    }

    public final we1 z0() {
        return (we1) this.j1.getValue();
    }
}
