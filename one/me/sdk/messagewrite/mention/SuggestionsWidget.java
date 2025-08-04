package one.me.sdk.messagewrite.mention;

import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.a06;
import defpackage.a24;
import defpackage.bf3;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.e3e;
import defpackage.ez3;
import defpackage.g3e;
import defpackage.grd;
import defpackage.hc9;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nl0;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t0b;
import defpackage.t97;
import defpackage.ty4;
import defpackage.u2e;
import defpackage.up0;
import defpackage.urd;
import defpackage.v2e;
import defpackage.wia;
import defpackage.wua;
import defpackage.x54;
import defpackage.x9;
import defpackage.y9a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/sdk/messagewrite/mention/SuggestionsWidget;", "Lone/me/sdk/bottomsheet/BaseBottomSheetWidget;", "Lu2e;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "message-write-widget_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class SuggestionsWidget extends BaseBottomSheetWidget implements u2e {
    public static final /* synthetic */ k77[] F0 = {new hc9(SuggestionsWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;"), m4b.g(m7c.a, SuggestionsWidget.class, "suggestionsContainer", "getSuggestionsContainer()Landroidx/constraintlayout/widget/ConstraintLayout;", 0), new khb(SuggestionsWidget.class, "dragView", "getDragView()Landroid/widget/FrameLayout;", 0), new khb(SuggestionsWidget.class, "suggestionsRecyclerView", "getSuggestionsRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView;", 0), new khb(SuggestionsWidget.class, "closeView", "getCloseView()Landroidx/appcompat/widget/AppCompatImageView;", 0), new khb(SuggestionsWidget.class, "titleView", "getTitleView()Landroidx/appcompat/widget/AppCompatTextView;", 0), new khb(SuggestionsWidget.class, "closePanelView", "getClosePanelView()Landroid/widget/FrameLayout;", 0), new khb(SuggestionsWidget.class, "notFoundView", "getNotFoundView()Landroidx/appcompat/widget/AppCompatTextView;", 0)};
    public final nl0 A0;
    public final nl0 B0;
    public final nl0 C0;
    public final nl0 D0;
    public final nl0 E0;
    public final t97 w0;
    public final n0c x0;
    public final t97 y0;
    public final nl0 z0;

    public SuggestionsWidget(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    public final e3e A0() {
        return (e3e) this.w0.getValue();
    }

    public final void B0() {
        Object value;
        grd grdVar = A0().M0;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, null));
        r0(true);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final boolean handleBack() {
        B0();
        return true;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final t0b m0() {
        return new x9(this, 6);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    /* renamed from: n0 */
    public final sy6 getE0() {
        return new sy6(0, new up0(1, 3, false), 1);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        z0().setAdapter(null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        z0().setAdapter((v2e) this.y0.getValue());
        ez3.N(new ck5(A0().H0, new g3e(this, null), 5), getViewLifecycleScope());
        urd.B(new wua(this, (Continuation) null, 18), view);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void v0(FrameLayout frameLayout, LayoutInflater layoutInflater, Bundle bundle) {
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(x0());
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        constraintLayout.setId(y9a.E);
        constraintLayout.addView(w0(), -1, -2);
        constraintLayout.addView(z0());
        constraintLayout.addView(y0());
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = x0().getId();
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 7, 0, 7);
        int id2 = w0().getId();
        bf3VarP.d(id2, 3, 0, 3);
        bf3VarP.d(id2, 7, 0, 7);
        float f = 8;
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id2, 4));
        bf3VarP.d(id2, 6, 0, 6);
        new hw9(bf3VarP, 6, id2, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        int id3 = y0().getId();
        bf3VarP.d(id3, 3, w0().getId(), 4);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id3, 4));
        bf3VarP.d(id3, 6, 0, 6);
        int id4 = z0().getId();
        bf3VarP.d(id4, 3, w0().getId(), 4);
        hr1.q(20, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 3, id4, 4));
        bf3VarP.d(id4, 7, 0, 7);
        bf3VarP.d(id4, 6, 0, 6);
        bf3VarP.d(id4, 4, 0, 4);
        bf3VarP.g(id4).d.m0 = true;
        bf3VarP.g(id4).d.x = 0.0f;
        bf3VarP.a(constraintLayout);
        frameLayout.addView(constraintLayout, -1, -1);
    }

    public final FrameLayout w0() {
        k77 k77Var = F0[6];
        return (FrameLayout) this.D0.getValue();
    }

    public final FrameLayout x0() {
        k77 k77Var = F0[2];
        return (FrameLayout) this.z0.getValue();
    }

    public final AppCompatTextView y0() {
        k77 k77Var = F0[7];
        return (AppCompatTextView) this.E0.getValue();
    }

    public final ty4 z0() {
        k77 k77Var = F0[3];
        return (ty4) this.A0.getValue();
    }

    public SuggestionsWidget(Bundle bundle) {
        super(bundle);
        jr jrVar = new jr(inc.class, Widget.ARG_SCOPE_ID);
        k77 k77Var = F0[0];
        this.w0 = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, e3e.class, null);
        this.x0 = viewBinding(y9a.E);
        final int i = 0;
        this.y0 = ez3.O(3, new s16(this) { // from class: f3e
            public final /* synthetic */ SuggestionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i2 = 8;
                s59 s59Var = km4.y0;
                SuggestionsWidget suggestionsWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = SuggestionsWidget.F0;
                        return new v2e(suggestionsWidget, ((x4a) xuf.a.getAccessor().d(x4a.class).getValue()).b());
                    case 1:
                        k77[] k77VarArr2 = SuggestionsWidget.F0;
                        View frameLayout = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout.setId(y9a.D);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
                        layoutParams.gravity = 49;
                        layoutParams.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        frameLayout.setLayoutParams(layoutParams);
                        frameLayout.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
                        frameLayout.setBackgroundColor(s59Var.r(frameLayout).getIcon().g);
                        return frameLayout;
                    case 2:
                        k77[] k77VarArr3 = SuggestionsWidget.F0;
                        ty4 ty4Var = new ty4(suggestionsWidget.getContext(), null);
                        ty4Var.setId(y9a.F);
                        ty4Var.setClipToPadding(false);
                        ty4Var.setLayoutParams(new re3(-1, -2));
                        ty4Var.getContext();
                        ty4Var.setLayoutManager(new LinearLayoutManager());
                        ty4Var.setPager(new t61(suggestionsWidget, 11));
                        ty4Var.setThreshold(3);
                        return ty4Var;
                    case 3:
                        k77[] k77VarArr4 = SuggestionsWidget.F0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(suggestionsWidget.getContext(), null);
                        appCompatImageView.setId(y9a.z);
                        float f = 44;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams2.gravity = 19;
                        appCompatImageView.setLayoutParams(layoutParams2);
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        appCompatImageView.setImageResource(l9a.c);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).getIcon().f));
                        a24.Z(appCompatImageView, 300L, new wfc(i2, suggestionsWidget));
                        int i3 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i3), null, shapeDrawable));
                        return appCompatImageView;
                    case 4:
                        k77[] k77VarArr5 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView.setId(y9a.G);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, a24.X(44 * dh4.c().getDisplayMetrics().density));
                        layoutParams3.gravity = 17;
                        appCompatTextView.setLayoutParams(layoutParams3);
                        nte.z.b(appCompatTextView, yq4.b);
                        appCompatTextView.setGravity(17);
                        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
                        appCompatTextView.setText(z9a.r);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        return appCompatTextView;
                    case 5:
                        k77[] k77VarArr6 = SuggestionsWidget.F0;
                        FrameLayout frameLayout2 = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout2.setId(y9a.A);
                        k77[] k77VarArr7 = SuggestionsWidget.F0;
                        k77 k77Var2 = k77VarArr7[4];
                        frameLayout2.addView((AppCompatImageView) suggestionsWidget.B0.getValue());
                        k77 k77Var3 = k77VarArr7[5];
                        frameLayout2.addView((AppCompatTextView) suggestionsWidget.C0.getValue());
                        frameLayout2.setVisibility(8);
                        ek8.h(frameLayout2);
                        return frameLayout2;
                    default:
                        k77[] k77VarArr8 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView2.setId(y9a.C);
                        appCompatTextView2.setLayoutParams(new re3(-2, -2));
                        nte.m.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setTextColor(s59Var.r(appCompatTextView2).getText().g);
                        appCompatTextView2.setText(z9a.q);
                        appCompatTextView2.setMaxLines(1);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setVisibility(8);
                        float f2 = 16;
                        appCompatTextView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
                        ek8.h(appCompatTextView2);
                        return appCompatTextView2;
                }
            }
        });
        final int i2 = 1;
        this.z0 = binding(new s16(this) { // from class: f3e
            public final /* synthetic */ SuggestionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 8;
                s59 s59Var = km4.y0;
                SuggestionsWidget suggestionsWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = SuggestionsWidget.F0;
                        return new v2e(suggestionsWidget, ((x4a) xuf.a.getAccessor().d(x4a.class).getValue()).b());
                    case 1:
                        k77[] k77VarArr2 = SuggestionsWidget.F0;
                        View frameLayout = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout.setId(y9a.D);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
                        layoutParams.gravity = 49;
                        layoutParams.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        frameLayout.setLayoutParams(layoutParams);
                        frameLayout.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
                        frameLayout.setBackgroundColor(s59Var.r(frameLayout).getIcon().g);
                        return frameLayout;
                    case 2:
                        k77[] k77VarArr3 = SuggestionsWidget.F0;
                        ty4 ty4Var = new ty4(suggestionsWidget.getContext(), null);
                        ty4Var.setId(y9a.F);
                        ty4Var.setClipToPadding(false);
                        ty4Var.setLayoutParams(new re3(-1, -2));
                        ty4Var.getContext();
                        ty4Var.setLayoutManager(new LinearLayoutManager());
                        ty4Var.setPager(new t61(suggestionsWidget, 11));
                        ty4Var.setThreshold(3);
                        return ty4Var;
                    case 3:
                        k77[] k77VarArr4 = SuggestionsWidget.F0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(suggestionsWidget.getContext(), null);
                        appCompatImageView.setId(y9a.z);
                        float f = 44;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams2.gravity = 19;
                        appCompatImageView.setLayoutParams(layoutParams2);
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        appCompatImageView.setImageResource(l9a.c);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).getIcon().f));
                        a24.Z(appCompatImageView, 300L, new wfc(i22, suggestionsWidget));
                        int i3 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i3), null, shapeDrawable));
                        return appCompatImageView;
                    case 4:
                        k77[] k77VarArr5 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView.setId(y9a.G);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, a24.X(44 * dh4.c().getDisplayMetrics().density));
                        layoutParams3.gravity = 17;
                        appCompatTextView.setLayoutParams(layoutParams3);
                        nte.z.b(appCompatTextView, yq4.b);
                        appCompatTextView.setGravity(17);
                        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
                        appCompatTextView.setText(z9a.r);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        return appCompatTextView;
                    case 5:
                        k77[] k77VarArr6 = SuggestionsWidget.F0;
                        FrameLayout frameLayout2 = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout2.setId(y9a.A);
                        k77[] k77VarArr7 = SuggestionsWidget.F0;
                        k77 k77Var2 = k77VarArr7[4];
                        frameLayout2.addView((AppCompatImageView) suggestionsWidget.B0.getValue());
                        k77 k77Var3 = k77VarArr7[5];
                        frameLayout2.addView((AppCompatTextView) suggestionsWidget.C0.getValue());
                        frameLayout2.setVisibility(8);
                        ek8.h(frameLayout2);
                        return frameLayout2;
                    default:
                        k77[] k77VarArr8 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView2.setId(y9a.C);
                        appCompatTextView2.setLayoutParams(new re3(-2, -2));
                        nte.m.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setTextColor(s59Var.r(appCompatTextView2).getText().g);
                        appCompatTextView2.setText(z9a.q);
                        appCompatTextView2.setMaxLines(1);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setVisibility(8);
                        float f2 = 16;
                        appCompatTextView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
                        ek8.h(appCompatTextView2);
                        return appCompatTextView2;
                }
            }
        });
        final int i3 = 2;
        this.A0 = binding(new s16(this) { // from class: f3e
            public final /* synthetic */ SuggestionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 8;
                s59 s59Var = km4.y0;
                SuggestionsWidget suggestionsWidget = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = SuggestionsWidget.F0;
                        return new v2e(suggestionsWidget, ((x4a) xuf.a.getAccessor().d(x4a.class).getValue()).b());
                    case 1:
                        k77[] k77VarArr2 = SuggestionsWidget.F0;
                        View frameLayout = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout.setId(y9a.D);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
                        layoutParams.gravity = 49;
                        layoutParams.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        frameLayout.setLayoutParams(layoutParams);
                        frameLayout.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
                        frameLayout.setBackgroundColor(s59Var.r(frameLayout).getIcon().g);
                        return frameLayout;
                    case 2:
                        k77[] k77VarArr3 = SuggestionsWidget.F0;
                        ty4 ty4Var = new ty4(suggestionsWidget.getContext(), null);
                        ty4Var.setId(y9a.F);
                        ty4Var.setClipToPadding(false);
                        ty4Var.setLayoutParams(new re3(-1, -2));
                        ty4Var.getContext();
                        ty4Var.setLayoutManager(new LinearLayoutManager());
                        ty4Var.setPager(new t61(suggestionsWidget, 11));
                        ty4Var.setThreshold(3);
                        return ty4Var;
                    case 3:
                        k77[] k77VarArr4 = SuggestionsWidget.F0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(suggestionsWidget.getContext(), null);
                        appCompatImageView.setId(y9a.z);
                        float f = 44;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams2.gravity = 19;
                        appCompatImageView.setLayoutParams(layoutParams2);
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        appCompatImageView.setImageResource(l9a.c);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).getIcon().f));
                        a24.Z(appCompatImageView, 300L, new wfc(i22, suggestionsWidget));
                        int i32 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable));
                        return appCompatImageView;
                    case 4:
                        k77[] k77VarArr5 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView.setId(y9a.G);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, a24.X(44 * dh4.c().getDisplayMetrics().density));
                        layoutParams3.gravity = 17;
                        appCompatTextView.setLayoutParams(layoutParams3);
                        nte.z.b(appCompatTextView, yq4.b);
                        appCompatTextView.setGravity(17);
                        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
                        appCompatTextView.setText(z9a.r);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        return appCompatTextView;
                    case 5:
                        k77[] k77VarArr6 = SuggestionsWidget.F0;
                        FrameLayout frameLayout2 = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout2.setId(y9a.A);
                        k77[] k77VarArr7 = SuggestionsWidget.F0;
                        k77 k77Var2 = k77VarArr7[4];
                        frameLayout2.addView((AppCompatImageView) suggestionsWidget.B0.getValue());
                        k77 k77Var3 = k77VarArr7[5];
                        frameLayout2.addView((AppCompatTextView) suggestionsWidget.C0.getValue());
                        frameLayout2.setVisibility(8);
                        ek8.h(frameLayout2);
                        return frameLayout2;
                    default:
                        k77[] k77VarArr8 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView2.setId(y9a.C);
                        appCompatTextView2.setLayoutParams(new re3(-2, -2));
                        nte.m.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setTextColor(s59Var.r(appCompatTextView2).getText().g);
                        appCompatTextView2.setText(z9a.q);
                        appCompatTextView2.setMaxLines(1);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setVisibility(8);
                        float f2 = 16;
                        appCompatTextView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
                        ek8.h(appCompatTextView2);
                        return appCompatTextView2;
                }
            }
        });
        final int i4 = 3;
        this.B0 = binding(new s16(this) { // from class: f3e
            public final /* synthetic */ SuggestionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 8;
                s59 s59Var = km4.y0;
                SuggestionsWidget suggestionsWidget = this.b;
                switch (i4) {
                    case 0:
                        k77[] k77VarArr = SuggestionsWidget.F0;
                        return new v2e(suggestionsWidget, ((x4a) xuf.a.getAccessor().d(x4a.class).getValue()).b());
                    case 1:
                        k77[] k77VarArr2 = SuggestionsWidget.F0;
                        View frameLayout = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout.setId(y9a.D);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
                        layoutParams.gravity = 49;
                        layoutParams.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        frameLayout.setLayoutParams(layoutParams);
                        frameLayout.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
                        frameLayout.setBackgroundColor(s59Var.r(frameLayout).getIcon().g);
                        return frameLayout;
                    case 2:
                        k77[] k77VarArr3 = SuggestionsWidget.F0;
                        ty4 ty4Var = new ty4(suggestionsWidget.getContext(), null);
                        ty4Var.setId(y9a.F);
                        ty4Var.setClipToPadding(false);
                        ty4Var.setLayoutParams(new re3(-1, -2));
                        ty4Var.getContext();
                        ty4Var.setLayoutManager(new LinearLayoutManager());
                        ty4Var.setPager(new t61(suggestionsWidget, 11));
                        ty4Var.setThreshold(3);
                        return ty4Var;
                    case 3:
                        k77[] k77VarArr4 = SuggestionsWidget.F0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(suggestionsWidget.getContext(), null);
                        appCompatImageView.setId(y9a.z);
                        float f = 44;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams2.gravity = 19;
                        appCompatImageView.setLayoutParams(layoutParams2);
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        appCompatImageView.setImageResource(l9a.c);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).getIcon().f));
                        a24.Z(appCompatImageView, 300L, new wfc(i22, suggestionsWidget));
                        int i32 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable));
                        return appCompatImageView;
                    case 4:
                        k77[] k77VarArr5 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView.setId(y9a.G);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, a24.X(44 * dh4.c().getDisplayMetrics().density));
                        layoutParams3.gravity = 17;
                        appCompatTextView.setLayoutParams(layoutParams3);
                        nte.z.b(appCompatTextView, yq4.b);
                        appCompatTextView.setGravity(17);
                        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
                        appCompatTextView.setText(z9a.r);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        return appCompatTextView;
                    case 5:
                        k77[] k77VarArr6 = SuggestionsWidget.F0;
                        FrameLayout frameLayout2 = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout2.setId(y9a.A);
                        k77[] k77VarArr7 = SuggestionsWidget.F0;
                        k77 k77Var2 = k77VarArr7[4];
                        frameLayout2.addView((AppCompatImageView) suggestionsWidget.B0.getValue());
                        k77 k77Var3 = k77VarArr7[5];
                        frameLayout2.addView((AppCompatTextView) suggestionsWidget.C0.getValue());
                        frameLayout2.setVisibility(8);
                        ek8.h(frameLayout2);
                        return frameLayout2;
                    default:
                        k77[] k77VarArr8 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView2.setId(y9a.C);
                        appCompatTextView2.setLayoutParams(new re3(-2, -2));
                        nte.m.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setTextColor(s59Var.r(appCompatTextView2).getText().g);
                        appCompatTextView2.setText(z9a.q);
                        appCompatTextView2.setMaxLines(1);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setVisibility(8);
                        float f2 = 16;
                        appCompatTextView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
                        ek8.h(appCompatTextView2);
                        return appCompatTextView2;
                }
            }
        });
        final int i5 = 4;
        this.C0 = binding(new s16(this) { // from class: f3e
            public final /* synthetic */ SuggestionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 8;
                s59 s59Var = km4.y0;
                SuggestionsWidget suggestionsWidget = this.b;
                switch (i5) {
                    case 0:
                        k77[] k77VarArr = SuggestionsWidget.F0;
                        return new v2e(suggestionsWidget, ((x4a) xuf.a.getAccessor().d(x4a.class).getValue()).b());
                    case 1:
                        k77[] k77VarArr2 = SuggestionsWidget.F0;
                        View frameLayout = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout.setId(y9a.D);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
                        layoutParams.gravity = 49;
                        layoutParams.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        frameLayout.setLayoutParams(layoutParams);
                        frameLayout.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
                        frameLayout.setBackgroundColor(s59Var.r(frameLayout).getIcon().g);
                        return frameLayout;
                    case 2:
                        k77[] k77VarArr3 = SuggestionsWidget.F0;
                        ty4 ty4Var = new ty4(suggestionsWidget.getContext(), null);
                        ty4Var.setId(y9a.F);
                        ty4Var.setClipToPadding(false);
                        ty4Var.setLayoutParams(new re3(-1, -2));
                        ty4Var.getContext();
                        ty4Var.setLayoutManager(new LinearLayoutManager());
                        ty4Var.setPager(new t61(suggestionsWidget, 11));
                        ty4Var.setThreshold(3);
                        return ty4Var;
                    case 3:
                        k77[] k77VarArr4 = SuggestionsWidget.F0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(suggestionsWidget.getContext(), null);
                        appCompatImageView.setId(y9a.z);
                        float f = 44;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams2.gravity = 19;
                        appCompatImageView.setLayoutParams(layoutParams2);
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        appCompatImageView.setImageResource(l9a.c);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).getIcon().f));
                        a24.Z(appCompatImageView, 300L, new wfc(i22, suggestionsWidget));
                        int i32 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable));
                        return appCompatImageView;
                    case 4:
                        k77[] k77VarArr5 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView.setId(y9a.G);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, a24.X(44 * dh4.c().getDisplayMetrics().density));
                        layoutParams3.gravity = 17;
                        appCompatTextView.setLayoutParams(layoutParams3);
                        nte.z.b(appCompatTextView, yq4.b);
                        appCompatTextView.setGravity(17);
                        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
                        appCompatTextView.setText(z9a.r);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        return appCompatTextView;
                    case 5:
                        k77[] k77VarArr6 = SuggestionsWidget.F0;
                        FrameLayout frameLayout2 = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout2.setId(y9a.A);
                        k77[] k77VarArr7 = SuggestionsWidget.F0;
                        k77 k77Var2 = k77VarArr7[4];
                        frameLayout2.addView((AppCompatImageView) suggestionsWidget.B0.getValue());
                        k77 k77Var3 = k77VarArr7[5];
                        frameLayout2.addView((AppCompatTextView) suggestionsWidget.C0.getValue());
                        frameLayout2.setVisibility(8);
                        ek8.h(frameLayout2);
                        return frameLayout2;
                    default:
                        k77[] k77VarArr8 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView2.setId(y9a.C);
                        appCompatTextView2.setLayoutParams(new re3(-2, -2));
                        nte.m.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setTextColor(s59Var.r(appCompatTextView2).getText().g);
                        appCompatTextView2.setText(z9a.q);
                        appCompatTextView2.setMaxLines(1);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setVisibility(8);
                        float f2 = 16;
                        appCompatTextView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
                        ek8.h(appCompatTextView2);
                        return appCompatTextView2;
                }
            }
        });
        final int i6 = 5;
        this.D0 = binding(new s16(this) { // from class: f3e
            public final /* synthetic */ SuggestionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 8;
                s59 s59Var = km4.y0;
                SuggestionsWidget suggestionsWidget = this.b;
                switch (i6) {
                    case 0:
                        k77[] k77VarArr = SuggestionsWidget.F0;
                        return new v2e(suggestionsWidget, ((x4a) xuf.a.getAccessor().d(x4a.class).getValue()).b());
                    case 1:
                        k77[] k77VarArr2 = SuggestionsWidget.F0;
                        View frameLayout = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout.setId(y9a.D);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
                        layoutParams.gravity = 49;
                        layoutParams.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        frameLayout.setLayoutParams(layoutParams);
                        frameLayout.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
                        frameLayout.setBackgroundColor(s59Var.r(frameLayout).getIcon().g);
                        return frameLayout;
                    case 2:
                        k77[] k77VarArr3 = SuggestionsWidget.F0;
                        ty4 ty4Var = new ty4(suggestionsWidget.getContext(), null);
                        ty4Var.setId(y9a.F);
                        ty4Var.setClipToPadding(false);
                        ty4Var.setLayoutParams(new re3(-1, -2));
                        ty4Var.getContext();
                        ty4Var.setLayoutManager(new LinearLayoutManager());
                        ty4Var.setPager(new t61(suggestionsWidget, 11));
                        ty4Var.setThreshold(3);
                        return ty4Var;
                    case 3:
                        k77[] k77VarArr4 = SuggestionsWidget.F0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(suggestionsWidget.getContext(), null);
                        appCompatImageView.setId(y9a.z);
                        float f = 44;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams2.gravity = 19;
                        appCompatImageView.setLayoutParams(layoutParams2);
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        appCompatImageView.setImageResource(l9a.c);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).getIcon().f));
                        a24.Z(appCompatImageView, 300L, new wfc(i22, suggestionsWidget));
                        int i32 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable));
                        return appCompatImageView;
                    case 4:
                        k77[] k77VarArr5 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView.setId(y9a.G);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, a24.X(44 * dh4.c().getDisplayMetrics().density));
                        layoutParams3.gravity = 17;
                        appCompatTextView.setLayoutParams(layoutParams3);
                        nte.z.b(appCompatTextView, yq4.b);
                        appCompatTextView.setGravity(17);
                        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
                        appCompatTextView.setText(z9a.r);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        return appCompatTextView;
                    case 5:
                        k77[] k77VarArr6 = SuggestionsWidget.F0;
                        FrameLayout frameLayout2 = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout2.setId(y9a.A);
                        k77[] k77VarArr7 = SuggestionsWidget.F0;
                        k77 k77Var2 = k77VarArr7[4];
                        frameLayout2.addView((AppCompatImageView) suggestionsWidget.B0.getValue());
                        k77 k77Var3 = k77VarArr7[5];
                        frameLayout2.addView((AppCompatTextView) suggestionsWidget.C0.getValue());
                        frameLayout2.setVisibility(8);
                        ek8.h(frameLayout2);
                        return frameLayout2;
                    default:
                        k77[] k77VarArr8 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView2.setId(y9a.C);
                        appCompatTextView2.setLayoutParams(new re3(-2, -2));
                        nte.m.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setTextColor(s59Var.r(appCompatTextView2).getText().g);
                        appCompatTextView2.setText(z9a.q);
                        appCompatTextView2.setMaxLines(1);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setVisibility(8);
                        float f2 = 16;
                        appCompatTextView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
                        ek8.h(appCompatTextView2);
                        return appCompatTextView2;
                }
            }
        });
        final int i7 = 6;
        this.E0 = binding(new s16(this) { // from class: f3e
            public final /* synthetic */ SuggestionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 8;
                s59 s59Var = km4.y0;
                SuggestionsWidget suggestionsWidget = this.b;
                switch (i7) {
                    case 0:
                        k77[] k77VarArr = SuggestionsWidget.F0;
                        return new v2e(suggestionsWidget, ((x4a) xuf.a.getAccessor().d(x4a.class).getValue()).b());
                    case 1:
                        k77[] k77VarArr2 = SuggestionsWidget.F0;
                        View frameLayout = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout.setId(y9a.D);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(36 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
                        layoutParams.gravity = 49;
                        layoutParams.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        frameLayout.setLayoutParams(layoutParams);
                        frameLayout.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 40.0f));
                        frameLayout.setBackgroundColor(s59Var.r(frameLayout).getIcon().g);
                        return frameLayout;
                    case 2:
                        k77[] k77VarArr3 = SuggestionsWidget.F0;
                        ty4 ty4Var = new ty4(suggestionsWidget.getContext(), null);
                        ty4Var.setId(y9a.F);
                        ty4Var.setClipToPadding(false);
                        ty4Var.setLayoutParams(new re3(-1, -2));
                        ty4Var.getContext();
                        ty4Var.setLayoutManager(new LinearLayoutManager());
                        ty4Var.setPager(new t61(suggestionsWidget, 11));
                        ty4Var.setThreshold(3);
                        return ty4Var;
                    case 3:
                        k77[] k77VarArr4 = SuggestionsWidget.F0;
                        AppCompatImageView appCompatImageView = new AppCompatImageView(suggestionsWidget.getContext(), null);
                        appCompatImageView.setId(y9a.z);
                        float f = 44;
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        layoutParams2.gravity = 19;
                        appCompatImageView.setLayoutParams(layoutParams2);
                        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
                        appCompatImageView.setPadding(iX, iX, iX, iX);
                        appCompatImageView.setImageResource(l9a.c);
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).getIcon().f));
                        a24.Z(appCompatImageView, 300L, new wfc(i22, suggestionsWidget));
                        int i32 = s59Var.r(appCompatImageView).c().a.f;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(-1);
                        appCompatImageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i32), null, shapeDrawable));
                        return appCompatImageView;
                    case 4:
                        k77[] k77VarArr5 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView.setId(y9a.G);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, a24.X(44 * dh4.c().getDisplayMetrics().density));
                        layoutParams3.gravity = 17;
                        appCompatTextView.setLayoutParams(layoutParams3);
                        nte.z.b(appCompatTextView, yq4.b);
                        appCompatTextView.setGravity(17);
                        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
                        appCompatTextView.setText(z9a.r);
                        appCompatTextView.setMaxLines(1);
                        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                        return appCompatTextView;
                    case 5:
                        k77[] k77VarArr6 = SuggestionsWidget.F0;
                        FrameLayout frameLayout2 = new FrameLayout(suggestionsWidget.getContext());
                        frameLayout2.setId(y9a.A);
                        k77[] k77VarArr7 = SuggestionsWidget.F0;
                        k77 k77Var2 = k77VarArr7[4];
                        frameLayout2.addView((AppCompatImageView) suggestionsWidget.B0.getValue());
                        k77 k77Var3 = k77VarArr7[5];
                        frameLayout2.addView((AppCompatTextView) suggestionsWidget.C0.getValue());
                        frameLayout2.setVisibility(8);
                        ek8.h(frameLayout2);
                        return frameLayout2;
                    default:
                        k77[] k77VarArr8 = SuggestionsWidget.F0;
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(suggestionsWidget.getContext(), null);
                        appCompatTextView2.setId(y9a.C);
                        appCompatTextView2.setLayoutParams(new re3(-2, -2));
                        nte.m.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setTextColor(s59Var.r(appCompatTextView2).getText().g);
                        appCompatTextView2.setText(z9a.q);
                        appCompatTextView2.setMaxLines(1);
                        appCompatTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        appCompatTextView2.setVisibility(8);
                        float f2 = 16;
                        appCompatTextView2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
                        ek8.h(appCompatTextView2);
                        return appCompatTextView2;
                }
            }
        });
        u0(false);
    }
}
