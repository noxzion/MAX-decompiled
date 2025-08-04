package one.me.sdk.bottomsheet;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import defpackage.a24;
import defpackage.cs3;
import defpackage.dh4;
import defpackage.hc9;
import defpackage.hq0;
import defpackage.jr;
import defpackage.k77;
import defpackage.m7c;
import defpackage.me4;
import defpackage.rr3;
import defpackage.s16;
import defpackage.sgc;
import defpackage.sm4;
import defpackage.x54;
import defpackage.ygc;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BottomSheetWidget;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Lone/me/sdk/bottomsheet/BaseBottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "bottom-sheet_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public abstract class BottomSheetWidget extends BaseBottomSheetWidget {
    public static final /* synthetic */ k77[] B0;
    public final cs3 A0;
    public final boolean w0;
    public sm4 x0;
    public View y0;
    public final jr z0;

    static {
        hc9 hc9Var = new hc9(BottomSheetWidget.class, "wasKeyboardOpened", "getWasKeyboardOpened()Z");
        m7c.a.getClass();
        B0 = new k77[]{hc9Var};
    }

    public BottomSheetWidget() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.rr3
    public final void onContextAvailable(Context context) {
        super.onContextAvailable(context);
        getRouter().a(this.A0);
    }

    @Override // defpackage.rr3
    public final void onContextUnavailable() {
        super.onContextUnavailable();
        getRouter().K(this.A0);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public void onDestroyView(View view) {
        this.x0 = null;
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void v0(FrameLayout frameLayout, LayoutInflater layoutInflater, Bundle bundle) {
        float f = 12;
        frameLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(10 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(15 * dh4.c().getDisplayMetrics().density));
        frameLayout.addView(w0(layoutInflater, frameLayout), new ViewGroup.LayoutParams(-1, -2));
        sm4 sm4Var = new sm4(frameLayout.getContext());
        sm4Var.setTranslationY(me4.c(6, dh4.c().getDisplayMetrics().density, -r7));
        this.x0 = sm4Var;
        frameLayout.addView(sm4Var);
    }

    public abstract View w0(LayoutInflater layoutInflater, FrameLayout frameLayout);

    /* renamed from: x0, reason: from getter */
    public boolean getW0() {
        return this.w0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y0(Widget widget) {
        rr3 parentController = widget;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarC = ygcVar != null ? ygcVar.C() : null;
        if (sgcVarC == null) {
            return;
        }
        sgcVarC.a(new hq0(sgcVarC, this));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gq0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [gq0] */
    public BottomSheetWidget(Bundle bundle) {
        super(bundle);
        this.w0 = true;
        this.z0 = new jr(Boolean.class, Boolean.FALSE, "was_keyboard_opened");
        final int i = 0;
        final int i2 = 1;
        this.A0 = new cs3(getInstanceId(), new s16(this) { // from class: gq0
            public final /* synthetic */ BottomSheetWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                Window window;
                View currentFocus;
                jue jueVar = jue.a;
                View view = null;
                BottomSheetWidget bottomSheetWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = BottomSheetWidget.B0;
                        Activity activity = bottomSheetWidget.getActivity();
                        if (activity != null && (window = activity.getWindow()) != null && (currentFocus = window.getCurrentFocus()) != null) {
                            currentFocus.clearFocus();
                            int i3 = e87.a;
                            if (e87.b(e87.c)) {
                                boolean w0 = bottomSheetWidget.getW0();
                                k77 k77Var = BottomSheetWidget.B0[0];
                                bottomSheetWidget.z0.b(bottomSheetWidget, Boolean.valueOf(w0));
                                bm3.r(currentFocus);
                            }
                            view = currentFocus;
                        }
                        bottomSheetWidget.y0 = view;
                        break;
                    default:
                        View view2 = bottomSheetWidget.y0;
                        if (view2 != null) {
                            view2.requestFocus();
                            k77 k77Var2 = BottomSheetWidget.B0[0];
                            if (((Boolean) bottomSheetWidget.z0.a(bottomSheetWidget)).booleanValue()) {
                                bm3.H(view2);
                            }
                        }
                        bottomSheetWidget.y0 = null;
                        break;
                }
                return jueVar;
            }
        }, new s16(this) { // from class: gq0
            public final /* synthetic */ BottomSheetWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                Window window;
                View currentFocus;
                jue jueVar = jue.a;
                View view = null;
                BottomSheetWidget bottomSheetWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = BottomSheetWidget.B0;
                        Activity activity = bottomSheetWidget.getActivity();
                        if (activity != null && (window = activity.getWindow()) != null && (currentFocus = window.getCurrentFocus()) != null) {
                            currentFocus.clearFocus();
                            int i3 = e87.a;
                            if (e87.b(e87.c)) {
                                boolean w0 = bottomSheetWidget.getW0();
                                k77 k77Var = BottomSheetWidget.B0[0];
                                bottomSheetWidget.z0.b(bottomSheetWidget, Boolean.valueOf(w0));
                                bm3.r(currentFocus);
                            }
                            view = currentFocus;
                        }
                        bottomSheetWidget.y0 = view;
                        break;
                    default:
                        View view2 = bottomSheetWidget.y0;
                        if (view2 != null) {
                            view2.requestFocus();
                            k77 k77Var2 = BottomSheetWidget.B0[0];
                            if (((Boolean) bottomSheetWidget.z0.a(bottomSheetWidget)).booleanValue()) {
                                bm3.H(view2);
                            }
                        }
                        bottomSheetWidget.y0 = null;
                        break;
                }
                return jueVar;
            }
        });
    }

    public /* synthetic */ BottomSheetWidget(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }
}
