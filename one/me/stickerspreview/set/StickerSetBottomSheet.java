package one.me.stickerspreview.set;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.afa;
import defpackage.aud;
import defpackage.bvd;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.er7;
import defpackage.ez3;
import defpackage.gp0;
import defpackage.gwd;
import defpackage.i87;
import defpackage.inc;
import defpackage.ix0;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.kbb;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mca;
import defpackage.me4;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.p36;
import defpackage.sm4;
import defpackage.sy6;
import defpackage.t0b;
import defpackage.t97;
import defpackage.ttd;
import defpackage.u5b;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wwc;
import defpackage.x4a;
import defpackage.x54;
import defpackage.x9;
import defpackage.ztd;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.stickerspreview.StickerPreviewScreen;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\n"}, d2 = {"Lone/me/stickerspreview/set/StickerSetBottomSheet;", "Lone/me/sdk/bottomsheet/BaseBottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "aud", "stickers-preview_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class StickerSetBottomSheet extends BaseBottomSheetWidget {
    public static final /* synthetic */ k77[] E0;
    public final n0c A0;
    public final cpf B0;
    public final int C0;
    public final nl0 D0;
    public final t97 w0;
    public final jr x0;
    public er7 y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(StickerSetBottomSheet.class, "stickerId", "getStickerId()J", 0);
        n7c n7cVar = m7c.a;
        E0 = new k77[]{khbVar, wn6.e(n7cVar, StickerSetBottomSheet.class, "headerView", "getHeaderView()Lone/me/sdk/stickers/set/StickersSetHeaderView;", 0), wn6.f(StickerSetBottomSheet.class, "stickerSetRecycler", "getStickerSetRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0, n7cVar), wn6.f(StickerSetBottomSheet.class, "loadingView", "getLoadingView()Landroid/view/View;", 0, n7cVar)};
    }

    public StickerSetBottomSheet(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    public static final int w0(StickerSetBottomSheet stickerSetBottomSheet) {
        Object parentController = stickerSetBottomSheet.getParentController();
        aud audVar = parentController instanceof aud ? (aud) parentController : null;
        if (audVar == null) {
            return 0;
        }
        StickerPreviewScreen stickerPreviewScreen = (StickerPreviewScreen) audVar;
        k77[] k77VarArr = StickerPreviewScreen.E0;
        return ((ViewGroup) stickerPreviewScreen.x0.T0(stickerPreviewScreen, k77VarArr[4])).getMeasuredHeight() + ((nea) stickerPreviewScreen.w0.T0(stickerPreviewScreen, k77VarArr[3])).getBottom();
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final boolean handleBack() {
        return false;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final t0b m0() {
        return new x9(this, 5);
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    /* renamed from: n0 */
    public final sy6 getE0() {
        sy6 sy6Var = sy6.c;
        return sy6.c;
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget, defpackage.rr3
    public final void onAttach(View view) {
        ttd ttdVar = (ttd) this.w0.getValue();
        k77 k77Var = E0[0];
        ttdVar.q(Long.valueOf(((Number) this.x0.a(this)).longValue()));
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        a24.Z(view, 300L, new ztd(this, 0));
        ez3.N(new ck5(((ttd) this.w0.getValue()).G0, new kbb(2, this, StickerSetBottomSheet.class, "handleStickerSet", "handleStickerSet(Lone/me/sdk/stickers/model/StickerSetModel;)V", 4, 9), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void s0() {
    }

    @Override // one.me.sdk.bottomsheet.BaseBottomSheetWidget
    public final void v0(FrameLayout frameLayout, LayoutInflater layoutInflater, Bundle bundle) {
        float f = 10;
        float f2 = 12;
        frameLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        gwd gwdVar = new gwd(linearLayout.getContext());
        gwdVar.setId(mca.j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
        float f3 = 4;
        layoutParams.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f3);
        gwdVar.setLayoutParams(layoutParams);
        a24.Z(gwdVar.getHeaderButton(), 300L, new ztd(this, 1));
        linearLayout.addView(gwdVar);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(mca.i);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        int iT = gp0.t(recyclerView.getContext());
        recyclerView.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(iT));
        recyclerView.j(new ix0(iT, a24.X(f3 * dh4.c().getDisplayMetrics().density), 7));
        recyclerView.k(new i87(2, this));
        recyclerView.setAdapter(this.B0);
        afa.a(recyclerView, new p36(recyclerView, recyclerView, this, 22));
        linearLayout.addView(recyclerView);
        k77 k77Var = E0[3];
        linearLayout.addView((View) this.D0.getValue());
        frameLayout.addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        View sm4Var = new sm4(frameLayout.getContext());
        sm4Var.setTranslationY(me4.c(6, dh4.c().getDisplayMetrics().density, -r10));
        frameLayout.addView(sm4Var);
    }

    public StickerSetBottomSheet(Bundle bundle) {
        super(bundle);
        Object objE = ek8.E(bundle, Widget.ARG_SCOPE_ID, inc.class);
        if (objE != null) {
            this.w0 = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, ttd.class, null);
            this.x0 = new jr(Long.class, 0L, "arg_key_sticker_id");
            this.z0 = viewBinding(mca.j);
            this.A0 = viewBinding(mca.i);
            this.B0 = new cpf(((x4a) bvd.a.getAccessor().c(x4a.class)).a(), new wwc(25, this));
            this.C0 = a24.X(183 * dh4.c().getDisplayMetrics().density);
            this.D0 = binding(new u5b(28, this));
            u0(false);
            return;
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_key_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }
}
