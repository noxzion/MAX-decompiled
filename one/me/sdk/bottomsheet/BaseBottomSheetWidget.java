package one.me.sdk.bottomsheet;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.afa;
import defpackage.bqc;
import defpackage.c3;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.h9a;
import defpackage.hc9;
import defpackage.jr;
import defpackage.k77;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.pda;
import defpackage.re;
import defpackage.sy6;
import defpackage.t0b;
import defpackage.tp0;
import defpackage.up0;
import defpackage.urd;
import defpackage.vx3;
import defpackage.x0b;
import defpackage.x54;
import defpackage.x9;
import defpackage.z0b;
import defpackage.z9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.webapp.rootscreen.WebAppRootScreen;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lone/me/sdk/bottomsheet/BaseBottomSheetWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "bqc", "x9", "bottom-sheet_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public abstract class BaseBottomSheetWidget extends Widget {
    public z0b a;
    public final jr b;
    public final n0c c;
    public final sy6 o;
    public static final /* synthetic */ k77[] Y = {new hc9(BaseBottomSheetWidget.class, "needDim", "getNeedDim()Z"), m4b.g(m7c.a, BaseBottomSheetWidget.class, "cardView", "getCardView()Landroid/view/View;", 0)};
    public static final bqc X = new bqc();
    public static final String Z = "need_dim";

    public BaseBottomSheetWidget() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.rr3
    public boolean handleBack() {
        r0(true);
        return true;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: isDialog */
    public boolean getA0() {
        return !(this instanceof WebAppRootScreen);
    }

    public FrameLayout l0(LayoutInflater layoutInflater, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(h9a.b);
        frameLayout.setClipToPadding(false);
        frameLayout.setOutlineProvider(new tp0(1, dh4.c().getDisplayMetrics().density * 20.0f));
        v0(frameLayout, layoutInflater, bundle);
        urd.B(new z9(this, (Continuation) null, 1), frameLayout);
        return frameLayout;
    }

    public t0b m0() {
        return new x9(this, 1);
    }

    /* renamed from: n0, reason: from getter */
    public sy6 getO() {
        return this.o;
    }

    public final View o0() {
        return (View) this.c.T0(this, Y[1]);
    }

    @Override // defpackage.rr3
    public void onAttach(View view) {
        super.onAttach(view);
        z0b z0bVar = this.a;
        if (z0bVar == null || z0bVar.getScrollState() != x0b.a) {
            return;
        }
        afa.a(z0bVar, new re(4, z0bVar, z0bVar));
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        z0b z0bVar = new z0b(layoutInflater.getContext());
        z0bVar.setId(h9a.a);
        FrameLayout frameLayoutL0 = l0(layoutInflater, bundle);
        ViewGroup.LayoutParams layoutParams = frameLayoutL0.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        z0bVar.addView(frameLayoutL0, layoutParams);
        z0bVar.setCallback(m0());
        ek8.g(frameLayoutL0, getO(), null);
        urd.B(new c3(this, null, 2), z0bVar);
        this.a = z0bVar;
        return z0bVar;
    }

    @Override // defpackage.rr3
    public void onDestroyView(View view) {
        z0b z0bVar = this.a;
        if (z0bVar != null) {
            z0bVar.setCallback(null);
        }
        z0b z0bVar2 = this.a;
        if (z0bVar2 != null) {
            ValueAnimator valueAnimator = z0bVar2.w0;
            if (valueAnimator != null) {
                vx3.f(valueAnimator);
            }
            z0bVar2.w0 = null;
        }
        this.a = null;
        super.onDestroyView(view);
    }

    public pda p0() {
        return null;
    }

    public boolean q0() {
        return true;
    }

    public final void r0(boolean z) {
        z0b z0bVar = this.a;
        if (z0bVar == null) {
            s0();
        } else {
            if (z0bVar.getScrollState() == x0b.a) {
                return;
            }
            t0();
            z0bVar.j(z);
        }
    }

    public void s0() {
        t0();
        getRouter().B(this);
    }

    public void t0() {
    }

    public final void u0(boolean z) {
        k77 k77Var = Y[0];
        this.b.b(this, Boolean.valueOf(z));
    }

    public abstract void v0(FrameLayout frameLayout, LayoutInflater layoutInflater, Bundle bundle);

    public BaseBottomSheetWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.b = new jr(Boolean.class, Boolean.TRUE, Z);
        this.c = viewBinding(h9a.b);
        this.o = new sy6(5, new up0(3, 3, false));
    }

    public /* synthetic */ BaseBottomSheetWidget(Bundle bundle, int i, x54 x54Var) {
        this((i & 1) != 0 ? null : bundle);
    }
}
