package one.me.messages.list.ui.contextmenu;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.a7a;
import defpackage.bg6;
import defpackage.bl8;
import defpackage.c3;
import defpackage.c7a;
import defpackage.ck5;
import defpackage.cl8;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.eu5;
import defpackage.ez3;
import defpackage.fea;
import defpackage.h87;
import defpackage.h9a;
import defpackage.hc9;
import defpackage.hj2;
import defpackage.hpc;
import defpackage.hq0;
import defpackage.hw4;
import defpackage.inc;
import defpackage.io8;
import defpackage.j1c;
import defpackage.jo8;
import defpackage.jr;
import defpackage.js5;
import defpackage.k0c;
import defpackage.k77;
import defpackage.k96;
import defpackage.ka;
import defpackage.khb;
import defpackage.kjd;
import defpackage.km4;
import defpackage.lg7;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.me4;
import defpackage.mo8;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.no8;
import defpackage.nq3;
import defpackage.ob7;
import defpackage.oi8;
import defpackage.qzb;
import defpackage.rb;
import defpackage.rf0;
import defpackage.rr3;
import defpackage.ryd;
import defpackage.rzb;
import defpackage.s0c;
import defpackage.s16;
import defpackage.s9;
import defpackage.sgc;
import defpackage.smc;
import defpackage.sy6;
import defpackage.t0b;
import defpackage.t0c;
import defpackage.t97;
import defpackage.tp0;
import defpackage.tq3;
import defpackage.tw8;
import defpackage.up0;
import defpackage.ur5;
import defpackage.urd;
import defpackage.vgc;
import defpackage.vk8;
import defpackage.wda;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.x54;
import defpackage.x9;
import defpackage.xs7;
import defpackage.xv8;
import defpackage.ygc;
import defpackage.zz8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.onechat.reactions.ReactionsViewModel;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\bB\u0013\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lone/me/messages/list/ui/contextmenu/MessageContextMenuBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Lnq3;", "Lqzb;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "lo8", "message-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class MessageContextMenuBottomSheet extends BottomSheetWidget implements nq3, qzb {
    public static final /* synthetic */ k77[] d1 = {new khb(MessageContextMenuBottomSheet.class, "anchorViewId", "getAnchorViewId()Ljava/lang/Integer;", 0), m4b.g(m7c.a, MessageContextMenuBottomSheet.class, "anchorClass", "getAnchorClass()Ljava/lang/Class;", 0), new khb(MessageContextMenuBottomSheet.class, "highlightPadding", "getHighlightPadding()Landroid/graphics/Rect;", 0), new khb(MessageContextMenuBottomSheet.class, "highlightRadius", "getHighlightRadius()Ljava/lang/Float;", 0), new khb(MessageContextMenuBottomSheet.class, "parentId", "getParentId()Ljava/lang/Integer;", 0), new khb(MessageContextMenuBottomSheet.class, "showReactionsSelector", "getShowReactionsSelector()Z", 0), new khb(MessageContextMenuBottomSheet.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0), new khb(MessageContextMenuBottomSheet.class, "messageId", "getMessageId()J", 0), new khb(MessageContextMenuBottomSheet.class, "messageServerId", "getMessageServerId()J", 0), new hc9(MessageContextMenuBottomSheet.class, "isCallbackSent", "isCallbackSent()Z"), new khb(MessageContextMenuBottomSheet.class, "contentContainer", "getContentContainer()Landroid/view/ViewGroup;", 0)};
    public final sy6 C0;
    public final sy6 D0;
    public final sy6 E0;
    public final jr F0;
    public final jr G0;
    public final jr H0;
    public final jr I0;
    public final jr J0;
    public final jr K0;
    public final jr L0;
    public final jr M0;
    public final jr N0;
    public final jr O0;
    public final ColorDrawable P0;
    public final n0c Q0;
    public ViewGroup R0;
    public RecyclerView S0;
    public rzb T0;
    public final t97 U0;
    public final t97 V0;
    public final t97 W0;
    public final t97 X0;
    public final smc Y0;
    public s16 Z0;
    public final ur5 a1;
    public final tp0 b1;
    public final int c1;

    public MessageContextMenuBottomSheet() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final ViewGroup A0() {
        return (ViewGroup) this.Q0.T0(this, d1[10]);
    }

    public final MessageModel B0() {
        tw8 tw8Var = (tw8) ((zz8) this.V0.getValue()).t1.a.getValue();
        k77 k77Var = d1[7];
        return tw8Var.e(((Number) this.M0.a(this)).longValue());
    }

    public final boolean C0() {
        return ((Boolean) this.X0.getValue()).booleanValue();
    }

    public final cl8 D0() {
        return (cl8) this.W0.getValue();
    }

    @Override // defpackage.nq3
    public final void dismiss() {
        r0(true);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final FrameLayout l0(LayoutInflater layoutInflater, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(h9a.b);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setClipToPadding(false);
        a24.Z(frameLayout, 300L, new eu5(15, this));
        FrameLayout frameLayout2 = new FrameLayout(frameLayout.getContext());
        frameLayout2.setId(a7a.I);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        float f = 10;
        layoutParams.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
        frameLayout2.setLayoutParams(layoutParams);
        ReactionsViewModel reactionsViewModelQ = ((k0c) this.U0.getValue()).q();
        MessageModel messageModelB0 = B0();
        Continuation continuation = null;
        lg7 lg7VarJ = reactionsViewModelQ.j(messageModelB0 != null ? messageModelB0.E0 : null, true);
        k77 k77Var = d1[5];
        if (((Boolean) this.K0.a(this)).booleanValue() && (!lg7VarJ.isEmpty())) {
            rzb rzbVar = new rzb(frameLayout2.getContext(), ((x4a) xv8.a.getAccessor().c(x4a.class)).a());
            rzbVar.a(lg7VarJ, 0);
            rzbVar.b = this;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            float f2 = 6;
            layoutParams2.leftMargin = a24.X(dh4.c().getDisplayMetrics().density * f2);
            layoutParams2.rightMargin = a24.X(f2 * dh4.c().getDisplayMetrics().density);
            MessageModel messageModelB02 = B0();
            layoutParams2.gravity = (messageModelB02 == null || !messageModelB02.G0) ? 21 : 19;
            frameLayout2.addView(rzbVar.d, layoutParams2);
            frameLayout2.setVisibility(0);
            this.T0 = rzbVar;
        }
        frameLayout.addView(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(frameLayout.getContext());
        frameLayout3.setId(a7a.E);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.topMargin = this.c1;
        frameLayout3.setLayoutParams(layoutParams3);
        frameLayout3.setClipToPadding(false);
        frameLayout3.setOutlineProvider(this.b1);
        v0(frameLayout3, layoutInflater, bundle);
        if (C0()) {
            frameLayout3.setPadding(0, a24.X(f * dh4.c().getDisplayMetrics().density), 0, 0);
        } else {
            ek8.g(frameLayout3, this.D0, null);
        }
        urd.B(new c3(this, continuation, 18), frameLayout3);
        frameLayout.addView(frameLayout3);
        return frameLayout;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final t0b m0() {
        return new x9(this, 3);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    /* renamed from: n0, reason: from getter */
    public final sy6 getE0() {
        return this.E0;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        hq0 hq0Var = new hq0(this, new jo8(this, 0));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 8));
        }
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget, one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onDestroyView(View view) {
        this.S0 = null;
        this.R0 = null;
        this.T0 = null;
        this.Z0 = null;
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        k77[] k77VarArr = d1;
        k77 k77Var = k77VarArr[0];
        Integer num = (Integer) this.F0.a(this);
        if (num != null) {
            int iIntValue = num.intValue();
            k77 k77Var2 = k77VarArr[1];
            Class cls = (Class) this.G0.a(this);
            if (cls == null) {
                return;
            }
            k96 k96Var = new k96(cls, iIntValue);
            this.Z0 = k96Var.f(this);
            ((ArrayList) k96Var.c).add(new hpc(new j1c(k96Var, o0()), new Rect(), new Rect(), new Rect(), a24.X(12 * dh4.c().getDisplayMetrics().density)));
            k96 k96Var2 = new k96(cls, iIntValue);
            k96Var2.f(this);
            bg6 bg6Var = new bg6(k96Var2);
            k77 k77Var3 = k77VarArr[2];
            Rect rect = (Rect) this.H0.a(this);
            k77 k77Var4 = k77VarArr[3];
            Float f = (Float) this.I0.a(this);
            k77 k77Var5 = k77VarArr[4];
            bg6Var.a(view, rect, f, (Integer) this.J0.a(this));
            if (C0()) {
                cl8 cl8VarD0 = D0();
                t97 t97Var = this.U0;
                cl8VarD0.F0.o1(cl8VarD0, cl8.O0[0], xs7.E(cl8VarD0.a, ((n3a) cl8VarD0.Z).a(), null, new vk8(cl8VarD0, ((k0c) t97Var.getValue()).q().h(), null), 2));
                cl8 cl8VarD02 = D0();
                ez3.N(new ck5(new s0c(cl8VarD02.E0.d), new bl8(cl8VarD02, ((k0c) t97Var.getValue()).q().h(), null), 5), cl8VarD02.a);
                t0c t0cVar = D0().K0;
                ob7 ob7Var = ob7.o;
                ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new mo8(null, this), 5), getViewLifecycleScope());
                ez3.N(new ck5(wx3.e(D0().L0, getViewLifecycleOwner().R(), ob7Var), new no8(null, this), 5), getViewLifecycleScope());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nq3
    public final void q(Widget widget) {
        setTargetController(widget);
        rr3 parentController = widget;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        y0(widget);
        if (sgcVarS != null) {
            vgc vgcVar = new vgc(this, null, null, null, false, -1);
            rf0.k(false, vgcVar, true, "BottomSheetWidget");
            sgcVarS.G(vgcVar);
        }
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void t0() {
        s16 s16Var = this.Z0;
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        LinearLayout linearLayoutH;
        boolean z = false;
        if (C0()) {
            ?? frameLayout2 = new FrameLayout(getContext());
            nea neaVar = new nea(frameLayout2.getContext(), 6);
            neaVar.setId(h9a.c);
            neaVar.setForm(fea.a);
            neaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            neaVar.setAlpha(0.0f);
            neaVar.setTitle(c7a.K);
            neaVar.setLeftActions(new wda(new io8(this, 0)));
            ek8.g(neaVar, this.C0, null);
            frameLayout2.addView(neaVar);
            RecyclerView recyclerView = new RecyclerView(layoutInflater.getContext(), null);
            recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            recyclerView.setClipToPadding(false);
            ur5 ur5Var = this.a1;
            recyclerView.setAdapter(ur5Var);
            recyclerView.getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager());
            recyclerView.setItemAnimator(null);
            int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
            recyclerView.setPadding(iX, recyclerView.getPaddingTop(), iX, recyclerView.getPaddingBottom());
            ryd rydVar = new ryd(recyclerView, ur5Var, new hj2(5, new ka(this, 21, recyclerView)));
            recyclerView.j(rydVar);
            recyclerView.j(new oi8(0, km4.y0.r(recyclerView)));
            ek8.g(recyclerView, this.D0, null);
            urd.B(new rb(rydVar, z ? 1 : 0, 1), recyclerView);
            frameLayout2.addView(recyclerView);
            this.S0 = recyclerView;
            linearLayoutH = frameLayout2;
        } else {
            Context context = layoutInflater.getContext();
            Bundle bundle = getArgs().getBundle("actions");
            List listF = bundle != null ? kjd.f(bundle) : null;
            if (listF == null) {
                listF = hw4.a;
            }
            io8 io8Var = new io8(this, 1);
            this.Y0.getClass();
            linearLayoutH = smc.h(context, listF, io8Var);
        }
        this.R0 = linearLayoutH;
        return linearLayoutH;
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    /* renamed from: x0 */
    public final boolean getW0() {
        return false;
    }

    public final void z0(int i) {
        k77[] k77VarArr = d1;
        k77 k77Var = k77VarArr[9];
        jr jrVar = this.O0;
        if (!((Boolean) jrVar.a(this)).booleanValue()) {
            k77 k77Var2 = k77VarArr[9];
            jrVar.b(this, Boolean.TRUE);
            Object targetController = getTargetController();
            tq3 tq3Var = targetController instanceof tq3 ? (tq3) targetController : null;
            if (tq3Var != null) {
                tq3Var.y(i, null);
            }
        }
        r0(true);
    }

    public /* synthetic */ MessageContextMenuBottomSheet(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }

    public MessageContextMenuBottomSheet(Bundle bundle) {
        super(bundle);
        this.C0 = new sy6(4, null, 2);
        this.D0 = new sy6(0, new up0(3, 3, false), 1);
        this.E0 = sy6.c;
        Class<Integer> cls = Integer.class;
        this.F0 = new jr(cls, "anchor_id");
        this.G0 = new jr(Class.class, "anchor_class");
        this.H0 = new jr(Rect.class, "highlight_padding");
        this.I0 = new jr(Float.class, "highlight_radius");
        this.J0 = new jr(cls, "parent_id");
        Boolean bool = Boolean.FALSE;
        jr jrVar = new jr(Boolean.class, bool, "show_reactions_selector");
        this.K0 = jrVar;
        this.L0 = new jr(Long.class, 0L, "chat_id");
        this.M0 = new jr(Long.class, 0L, "message_id");
        this.N0 = new jr(Long.class, 0L, "message_server_id");
        this.O0 = new jr(Boolean.class, bool, "callback_sent");
        this.P0 = new ColorDrawable();
        this.Q0 = viewBinding(a7a.E);
        inc incVar = (inc) ((Parcelable) ek8.E(getArgs(), Widget.ARG_SCOPE_ID, inc.class));
        String str = incVar != null ? incVar.a : null;
        this.U0 = m40getSharedViewModelcp94BC8(str == null ? getA() : str, k0c.class, null);
        inc incVar2 = (inc) ((Parcelable) ek8.E(getArgs(), Widget.ARG_SCOPE_ID, inc.class));
        String str2 = incVar2 != null ? incVar2.a : null;
        this.V0 = m40getSharedViewModelcp94BC8(str2 == null ? getA() : str2, zz8.class, null);
        this.W0 = createViewModelLazy(cl8.class, new js5(25, new jo8(this, 1)));
        this.X0 = ez3.O(3, new jo8(this, 2));
        smc smcVar = new smc(8);
        this.Y0 = smcVar;
        this.a1 = new ur5(((x4a) xv8.a.getAccessor().c(x4a.class)).a(), smcVar, new h87(1, D0(), cl8.class, "onMemberClicked", "onMemberClicked$message_list_release(J)V", 0, 4), new io8(this, 2));
        this.b1 = new tp0(1, dh4.c().getDisplayMetrics().density * 20.0f);
        k77 k77Var = d1[5];
        this.c1 = ((Boolean) jrVar.a(this)).booleanValue() ? me4.c(10, dh4.c().getDisplayMetrics().density, me4.c(32, dh4.c().getDisplayMetrics().density, a24.X(12 * dh4.c().getDisplayMetrics().density) * 2)) : 0;
        u0(false);
    }
}
