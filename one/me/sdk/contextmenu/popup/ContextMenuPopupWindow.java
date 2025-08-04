package one.me.sdk.contextmenu.popup;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.a24;
import defpackage.bg6;
import defpackage.dh4;
import defpackage.h1b;
import defpackage.hc9;
import defpackage.hq0;
import defpackage.jr;
import defpackage.k77;
import defpackage.k96;
import defpackage.khb;
import defpackage.km4;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nl1;
import defpackage.nq3;
import defpackage.pda;
import defpackage.pi4;
import defpackage.qda;
import defpackage.rf0;
import defpackage.rr3;
import defpackage.s9;
import defpackage.sgc;
import defpackage.sy6;
import defpackage.vgc;
import defpackage.x54;
import defpackage.ygc;
import defpackage.yq3;
import defpackage.zpb;
import java.util.ArrayList;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0007B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lone/me/sdk/contextmenu/popup/ContextMenuPopupWindow;", "Lone/me/sdk/arch/Widget;", "Lnq3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "wq3", "context-menu_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ContextMenuPopupWindow extends Widget implements nq3 {
    public static final /* synthetic */ k77[] y0 = {new khb(ContextMenuPopupWindow.class, ApiProtocol.PARAM_PAYLOAD, "getPayload()Landroid/os/Bundle;", 0), m4b.g(m7c.a, ContextMenuPopupWindow.class, "highlightPadding", "getHighlightPadding()Landroid/graphics/Rect;", 0), new khb(ContextMenuPopupWindow.class, "highlightRadius", "getHighlightRadius()Ljava/lang/Float;", 0), new khb(ContextMenuPopupWindow.class, "anchorViewId", "getAnchorViewId()I", 0), new khb(ContextMenuPopupWindow.class, "anchorClass", "getAnchorClass()Ljava/lang/Class;", 0), new khb(ContextMenuPopupWindow.class, "parentViewId", "getParentViewId()Ljava/lang/Integer;", 0), new hc9(ContextMenuPopupWindow.class, "isCallbackSent", "isCallbackSent()Z"), new khb(ContextMenuPopupWindow.class, "cardView", "getCardView()Landroid/view/View;", 0), new khb(ContextMenuPopupWindow.class, "useDarkTheme", "getUseDarkTheme()Z", 0)};
    public static final int z0 = zpb.context_menu_card_id;
    public final jr X;
    public final jr Y;
    public final jr Z;
    public final jr a;
    public final jr b;
    public final jr c;
    public final jr o;
    public final n0c w0;
    public final jr x0;

    public ContextMenuPopupWindow() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static final pda l0(ContextMenuPopupWindow contextMenuPopupWindow) {
        return contextMenuPopupWindow.m0() ? qda.a : km4.y0.n(contextMenuPopupWindow.getContext()).g();
    }

    @Override // defpackage.nq3
    public final void dismiss() {
        getRouter().B(this);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getA() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // defpackage.rr3
    public final boolean handleBack() {
        dismiss();
        return true;
    }

    public final boolean m0() {
        k77 k77Var = y0[8];
        return ((Boolean) this.x0.a(this)).booleanValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        hq0 hq0Var = new hq0(this, new nl1(27, this));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 3));
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return new yq3(this, layoutInflater, layoutInflater.getContext());
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        k77[] k77VarArr = y0;
        k77 k77Var = k77VarArr[3];
        int iIntValue = ((Number) this.o.a(this)).intValue();
        if (iIntValue != -1) {
            k77 k77Var2 = k77VarArr[4];
            k96 k96Var = new k96((Class) this.X.a(this), iIntValue);
            k96Var.f(this);
            bg6 bg6Var = new bg6(k96Var);
            k77 k77Var3 = k77VarArr[1];
            Rect rect = (Rect) this.b.a(this);
            k77 k77Var4 = k77VarArr[2];
            Float f = (Float) this.c.a(this);
            k77 k77Var5 = k77VarArr[5];
            bg6Var.a(view, rect, f, (Integer) this.Y.a(this));
            ((ArrayList) k96Var.c).add(new pi4(new Rect(), (View) this.w0.T0(this, k77VarArr[7]), view, new Rect(), iX, iX2));
        }
        float f2 = getArgs().getFloat("x", -1.0f);
        float f3 = getArgs().getFloat("y", -1.0f);
        View viewFindViewById = view.findViewById(z0);
        if (f2 <= 0.0f || f3 <= 0.0f) {
            return;
        }
        viewFindViewById.addOnLayoutChangeListener(new h1b(viewFindViewById, f2, f3));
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
        if (sgcVarS == null) {
            return;
        }
        vgc vgcVar = new vgc(this, null, null, null, false, -1);
        rf0.k(false, vgcVar, true, "BottomSheetWidget");
        sgcVarS.G(vgcVar);
    }

    public ContextMenuPopupWindow(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(Bundle.class, null, ApiProtocol.PARAM_PAYLOAD);
        this.b = new jr(Rect.class, "highlight_padding");
        this.c = new jr(Float.class, "highlight_radius");
        this.o = new jr(Integer.class, -1, "anchor_id");
        this.X = new jr(Class.class, "anchor_class");
        this.Y = new jr(Integer.class, "parent_id");
        Boolean bool = Boolean.FALSE;
        this.Z = new jr(Boolean.class, bool, "callback_sent");
        this.w0 = viewBinding(z0);
        this.x0 = new jr(Boolean.class, bool, "dark_theme");
    }

    public /* synthetic */ ContextMenuPopupWindow(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }
}
