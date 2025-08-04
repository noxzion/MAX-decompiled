package one.me.chats.picker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import defpackage.az1;
import defpackage.bw5;
import defpackage.ck5;
import defpackage.cs;
import defpackage.ez3;
import defpackage.f2a;
import defpackage.h2a;
import defpackage.hc9;
import defpackage.hge;
import defpackage.hhd;
import defpackage.hp0;
import defpackage.i80;
import defpackage.ik5;
import defpackage.iw4;
import defpackage.jc3;
import defpackage.jq8;
import defpackage.jr;
import defpackage.js;
import defpackage.k77;
import defpackage.khb;
import defpackage.kt8;
import defpackage.lc3;
import defpackage.lua;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.od1;
import defpackage.qga;
import defpackage.rf0;
import defpackage.rr3;
import defpackage.sgc;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t68;
import defpackage.t97;
import defpackage.tqa;
import defpackage.u09;
import defpackage.u68;
import defpackage.up0;
import defpackage.v11;
import defpackage.vgc;
import defpackage.vqa;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x2a;
import defpackage.xra;
import defpackage.yb7;
import defpackage.ygc;
import defpackage.z68;
import defpackage.zu4;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/chats/picker/PickerChatController;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Llua;", "purpose", "(Llua;Landroid/os/Bundle;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PickerChatController extends Widget implements lc3 {
    public static final /* synthetic */ k77[] F0 = {new khb(PickerChatController.class, "purpose", "getPurpose()Lone/me/chats/picker/PickerPurpose;", 0), m4b.g(m7c.a, PickerChatController.class, "preselectedChats", "getPreselectedChats()[J", 0), new hc9(PickerChatController.class, "message", "getMessage()Ljava/lang/String;"), new khb(PickerChatController.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0), new khb(PickerChatController.class, "chips", "getChips()Lone/me/sdk/uikit/common/views/OneMeContactsChipGroup;", 0), new khb(PickerChatController.class, "mainContainer", "getMainContainer()Landroid/view/View;", 0)};
    public static final sy6 G0 = new sy6(4, new up0(4, 3, false));
    public final t97 A0;
    public az1 B0;
    public sgc C0;
    public final bw5 D0;
    public z68 E0;
    public final jr X;
    public final t97 Y;
    public final nl0 Z;
    public final String a;
    public final jr b;
    public final jr c;
    public final sy6 o;
    public final nl0 w0;
    public final n0c x0;
    public final nl0 y0;
    public final i80 z0;

    public PickerChatController(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = "PickerChatsController";
        this.b = new jr(lua.class, "picker_chat_controller_purpose");
        this.c = new jr(long[].class, new long[0], "picker_chat_controller_preselected_chats");
        this.o = m0() ? sy6.c : sy6.d;
        this.X = new jr(String.class, null, "picker_chat_controller_message");
        this.Y = createViewModelLazy(xra.class, new wq9(3, new zu4(this, 29, bundle)));
        this.Z = binding(new tqa(this, 1));
        this.w0 = binding(new tqa(this, 2));
        this.x0 = viewBinding(f2a.f0);
        this.y0 = binding(new tqa(this, 3));
        i80 i80Var = new i80();
        i80Var.b(f2a.i0);
        i80Var.b(f2a.d0);
        i80Var.b(f2a.e0);
        i80Var.W(0);
        i80Var.J(100L);
        this.z0 = i80Var;
        this.A0 = createViewModelLazy(u68.class, new wq9(4, new qga(3)));
        this.D0 = new bw5(this, 2);
        ez3.N(new ck5(new u09(wx3.e(o0().G0, this.lifecycleOwner.R(), ob7.o), 15), new vqa(this, null), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.o;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rr3
    public final boolean handleBack() {
        sgc sgcVar = this.C0;
        if (sgcVar != null && sgcVar.n()) {
            o0().F0.K(1);
            return true;
        }
        if (!((Collection) o0().A0.a.getValue()).isEmpty()) {
            Object value = o0().A0.a.getValue();
            k77 k77Var = F0[1];
            if (!hhd.f(value, cs.h0((long[]) this.c.a(this)))) {
                k77[] k77VarArr = BottomSheetWidget.B0;
                jc3 jc3VarC = rf0.c(h2a.T, 6, null);
                jc3VarC.b(f2a.c0, new hge(h2a.S));
                jc3VarC.c(f2a.b0, new hge(h2a.R));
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
        }
        return super.handleBack();
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == f2a.c0) {
            getRouter().B(this);
        }
    }

    public final x2a l0() {
        k77 k77Var = F0[4];
        return (x2a) this.w0.getValue();
    }

    public final boolean m0() {
        k77[] k77VarArr = F0;
        k77 k77Var = k77VarArr[0];
        jr jrVar = this.b;
        if (((lua) jrVar.a(this)) != lua.c) {
            k77 k77Var2 = k77VarArr[0];
            if (((lua) jrVar.a(this)) != lua.b) {
                return false;
            }
        }
        return true;
    }

    public final View n0() {
        return (View) this.x0.T0(this, F0[5]);
    }

    public final xra o0() {
        return (xra) this.Y.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x01d5  */
    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r24, android.view.ViewGroup r25, android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.chats.picker.PickerChatController.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        this.B0 = null;
        this.C0 = null;
        z68 z68Var = this.E0;
        if (z68Var != null) {
            z68Var.a();
        }
        this.E0 = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new v11(iw4.a, o0().y0, new od1(view, this, (Continuation) null, 5)), getViewLifecycleScope());
        if (m0()) {
            sgc sgcVar = this.C0;
            az1 az1Var = this.B0;
            if (sgcVar == null || az1Var == null) {
                return;
            }
            View viewN0 = n0();
            tqa tqaVar = new tqa(this, 4);
            boolean z = js.u(getContext()).b && Build.VERSION.SDK_INT >= 30;
            yb7 viewLifecycleScope = getViewLifecycleScope();
            kt8 kt8Var = (kt8) ((t0c) o0().F0.c).a.getValue();
            this.E0 = new z68(sgcVar, az1Var, viewN0, tqaVar, z, viewLifecycleScope, (kt8Var != null ? kt8Var.a : 0) == 2, new tqa(this, 5));
            new t68((u68) this.A0.getValue(), (jq8) this.y0.getValue()).a(getViewLifecycleScope());
            ez3.N(new ck5(new ik5((t0c) o0().F0.c, 2), new hp0(2, this, PickerChatController.class, "onToggleEmoji", "onToggleEmoji(Lone/me/sdk/messagewrite/MessageWriteEvent$ToggleEmoji;)V", 4, 24), 5), getViewLifecycleScope());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PickerChatController(lua luaVar, Bundle bundle) {
        this(bundle);
        bundle.putSerializable("picker_chat_controller_purpose", luaVar);
    }
}
