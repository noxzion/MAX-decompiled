package one.me.sdk.contextmenu.bottomsheet;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.bg6;
import defpackage.gw2;
import defpackage.hc9;
import defpackage.hq0;
import defpackage.hw4;
import defpackage.jr;
import defpackage.k77;
import defpackage.k96;
import defpackage.khb;
import defpackage.kjd;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.nl1;
import defpackage.nq3;
import defpackage.rf0;
import defpackage.rr3;
import defpackage.s9;
import defpackage.sgc;
import defpackage.smc;
import defpackage.vgc;
import defpackage.x54;
import defpackage.ygc;
import java.util.List;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0007B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lone/me/sdk/contextmenu/bottomsheet/ContextMenuBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Lnq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "sq3", "context-menu_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ContextMenuBottomSheet extends BottomSheetWidget implements nq3 {
    public static final /* synthetic */ k77[] K0 = {new khb(ContextMenuBottomSheet.class, ApiProtocol.PARAM_PAYLOAD, "getPayload()Landroid/os/Bundle;", 0), m4b.g(m7c.a, ContextMenuBottomSheet.class, "anchorViewId", "getAnchorViewId()Ljava/lang/Integer;", 0), new khb(ContextMenuBottomSheet.class, "anchorClass", "getAnchorClass()Ljava/lang/Class;", 0), new khb(ContextMenuBottomSheet.class, "highlightPadding", "getHighlightPadding()Landroid/graphics/Rect;", 0), new khb(ContextMenuBottomSheet.class, "highlightRadius", "getHighlightRadius()Ljava/lang/Float;", 0), new khb(ContextMenuBottomSheet.class, "parentId", "getParentId()Ljava/lang/Integer;", 0), new hc9(ContextMenuBottomSheet.class, "isCallbackSent", "isCallbackSent()Z")};
    public final jr C0;
    public final jr D0;
    public final jr E0;
    public final jr F0;
    public final jr G0;
    public final jr H0;
    public final jr I0;
    public final smc J0;

    public ContextMenuBottomSheet() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.nq3
    public final void dismiss() {
        r0(true);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        hq0 hq0Var = new hq0(this, new nl1(26, this));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 2));
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        k77[] k77VarArr = K0;
        k77 k77Var = k77VarArr[1];
        Integer num = (Integer) this.D0.a(this);
        if (num != null) {
            int iIntValue = num.intValue();
            k77 k77Var2 = k77VarArr[2];
            Class cls = (Class) this.E0.a(this);
            if (cls == null) {
                return;
            }
            k96 k96Var = new k96(cls, iIntValue);
            k96Var.f(this);
            bg6 bg6Var = new bg6(k96Var);
            k77 k77Var3 = k77VarArr[3];
            Rect rect = (Rect) this.F0.a(this);
            k77 k77Var4 = k77VarArr[4];
            Float f = (Float) this.G0.a(this);
            k77 k77Var5 = k77VarArr[5];
            bg6Var.a(view, rect, f, (Integer) this.H0.a(this));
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

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        Context context = layoutInflater.getContext();
        Bundle bundle = getArgs().getBundle("actions");
        List listF = bundle != null ? kjd.f(bundle) : null;
        if (listF == null) {
            listF = hw4.a;
        }
        gw2 gw2Var = new gw2(4, this);
        this.J0.getClass();
        return smc.h(context, listF, gw2Var);
    }

    public ContextMenuBottomSheet(Bundle bundle) {
        super(bundle);
        this.C0 = new jr(Bundle.class, null, ApiProtocol.PARAM_PAYLOAD);
        this.D0 = new jr(Integer.class, "anchor_id");
        this.E0 = new jr(Class.class, "anchor_class");
        this.F0 = new jr(Rect.class, "highlight_padding");
        this.G0 = new jr(Float.class, "highlight_radius");
        this.H0 = new jr(Integer.class, "parent_id");
        this.I0 = new jr(Boolean.class, Boolean.FALSE, "callback_sent");
        this.J0 = new smc(8);
        boolean z = false;
        if (bundle != null) {
            BaseBottomSheetWidget.X.getClass();
            z = bundle.getBoolean(BaseBottomSheetWidget.Z, false);
        }
        u0(z);
    }

    public /* synthetic */ ContextMenuBottomSheet(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }
}
