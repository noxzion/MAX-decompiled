package one.me.stickerspreview;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import defpackage.aud;
import defpackage.bm3;
import defpackage.bvd;
import defpackage.ck5;
import defpackage.e87;
import defpackage.ebc;
import defpackage.er7;
import defpackage.ez3;
import defpackage.fr7;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.kbb;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mca;
import defpackage.n06;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n7c;
import defpackage.nea;
import defpackage.ntd;
import defpackage.qod;
import defpackage.ru3;
import defpackage.s16;
import defpackage.sgc;
import defpackage.smc;
import defpackage.sy6;
import defpackage.t97;
import defpackage.ttd;
import defpackage.up0;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wr3;
import defpackage.xr3;
import defpackage.xs7;
import defpackage.ypd;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.stickerspreview.StickerPreviewScreen;
import one.me.stickerspreview.set.StickerSetBottomSheet;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lone/me/stickerspreview/StickerPreviewScreen;", "Lone/me/sdk/arch/Widget;", "Laud;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "stickerId", ApiProtocol.PARAM_CHAT_ID, "forwardId", "(JJJ)V", "stickers-preview_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class StickerPreviewScreen extends Widget implements aud {
    public static final /* synthetic */ k77[] E0;
    public final n0c A0;
    public final ebc B0;
    public final ebc C0;
    public final ebc D0;
    public final t97 X;
    public final t97 Y;
    public final er7 Z;
    public final jr a;
    public final jr b;
    public final sy6 c;
    public final String o;
    public final n0c w0;
    public final n0c x0;
    public final n0c y0;
    public final n0c z0;

    static {
        khb khbVar = new khb(StickerPreviewScreen.class, "stickerId", "getStickerId()J", 0);
        n7c n7cVar = m7c.a;
        E0 = new k77[]{khbVar, wn6.e(n7cVar, StickerPreviewScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0), wn6.f(StickerPreviewScreen.class, "forwardId", "getForwardId()J", 0, n7cVar), wn6.f(StickerPreviewScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(StickerPreviewScreen.class, "contentContainer", "getContentContainer()Landroid/view/ViewGroup;", 0, n7cVar), wn6.f(StickerPreviewScreen.class, "stickerContainer", "getStickerContainer()Landroid/widget/FrameLayout;", 0, n7cVar), wn6.f(StickerPreviewScreen.class, "favoriteButton", "getFavoriteButton()Lone/me/stickerspreview/IconButtonWithLabel;", 0, n7cVar), wn6.f(StickerPreviewScreen.class, "stickerSetSheetRouter", "getStickerSetSheetRouter()Lcom/bluelinelabs/conductor/Router;", 0, n7cVar)};
    }

    public StickerPreviewScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(Long.class, 0L, "arg_key_sticker_id");
        this.a = new jr(Long.class, 0L, "arg_key_chat_id");
        this.b = new jr(Long.class, 0L, "arg_key_forward_id");
        this.c = new sy6(3, new up0(3, 1, false));
        this.o = "StickerPreviewScreen";
        final int i = 0;
        this.X = createViewModelLazy(ttd.class, new ypd(3, new s16(this) { // from class: mtd
            public final /* synthetic */ StickerPreviewScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickerPreviewScreen stickerPreviewScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = StickerPreviewScreen.E0;
                        stickerPreviewScreen.getClass();
                        k77 k77Var = StickerPreviewScreen.E0[1];
                        long jLongValue = ((Number) stickerPreviewScreen.a.a(stickerPreviewScreen)).longValue();
                        bvd bvdVar = bvd.a;
                        pae paeVar = (pae) bvdVar.getAccessor().c(pae.class);
                        bvdVar.getAccessor().d(zsd.class);
                        return new ttd(jLongValue, paeVar, bvdVar.getAccessor().d(kvd.class), bvdVar.getAccessor().d(lud.class), bvdVar.getAccessor().d(fa5.class), bvdVar.getAccessor().d(l95.class), bvdVar.getAccessor().d(bv2.class), bvdVar.getAccessor().d(luf.class), bvdVar.getAccessor().d(jb5.class));
                    case 1:
                        k77[] k77VarArr2 = StickerPreviewScreen.E0;
                        tsd tsdVar = new tsd(stickerPreviewScreen.getContext());
                        tsdVar.setId(mca.f);
                        int iX = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 17;
                        tsdVar.setLayoutParams(layoutParams);
                        return tsdVar;
                    case 2:
                        k77[] k77VarArr3 = StickerPreviewScreen.E0;
                        gr7 gr7Var = new gr7(stickerPreviewScreen.getContext());
                        gr7Var.setId(mca.e);
                        int iX2 = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iX2, iX2);
                        layoutParams2.gravity = 17;
                        gr7Var.setLayoutParams(layoutParams2);
                        return gr7Var;
                    default:
                        k77[] k77VarArr4 = StickerPreviewScreen.E0;
                        cqf cqfVar = new cqf(stickerPreviewScreen.getContext());
                        cqfVar.setId(mca.l);
                        int iX3 = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX3, iX3);
                        layoutParams3.gravity = 17;
                        cqfVar.setLayoutParams(layoutParams3);
                        return cqfVar;
                }
            }
        }));
        this.Y = bvd.a.getAccessor().d(fr7.class);
        this.Z = new er7();
        this.w0 = viewBinding(mca.k);
        this.x0 = viewBinding(mca.d);
        this.y0 = viewBinding(mca.g);
        this.z0 = viewBinding(mca.a);
        this.A0 = Widget.childRouter$default(this, mca.h, null, 2, null);
        final int i2 = 1;
        this.B0 = bm3.C(new s16(this) { // from class: mtd
            public final /* synthetic */ StickerPreviewScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickerPreviewScreen stickerPreviewScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = StickerPreviewScreen.E0;
                        stickerPreviewScreen.getClass();
                        k77 k77Var = StickerPreviewScreen.E0[1];
                        long jLongValue = ((Number) stickerPreviewScreen.a.a(stickerPreviewScreen)).longValue();
                        bvd bvdVar = bvd.a;
                        pae paeVar = (pae) bvdVar.getAccessor().c(pae.class);
                        bvdVar.getAccessor().d(zsd.class);
                        return new ttd(jLongValue, paeVar, bvdVar.getAccessor().d(kvd.class), bvdVar.getAccessor().d(lud.class), bvdVar.getAccessor().d(fa5.class), bvdVar.getAccessor().d(l95.class), bvdVar.getAccessor().d(bv2.class), bvdVar.getAccessor().d(luf.class), bvdVar.getAccessor().d(jb5.class));
                    case 1:
                        k77[] k77VarArr2 = StickerPreviewScreen.E0;
                        tsd tsdVar = new tsd(stickerPreviewScreen.getContext());
                        tsdVar.setId(mca.f);
                        int iX = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 17;
                        tsdVar.setLayoutParams(layoutParams);
                        return tsdVar;
                    case 2:
                        k77[] k77VarArr3 = StickerPreviewScreen.E0;
                        gr7 gr7Var = new gr7(stickerPreviewScreen.getContext());
                        gr7Var.setId(mca.e);
                        int iX2 = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iX2, iX2);
                        layoutParams2.gravity = 17;
                        gr7Var.setLayoutParams(layoutParams2);
                        return gr7Var;
                    default:
                        k77[] k77VarArr4 = StickerPreviewScreen.E0;
                        cqf cqfVar = new cqf(stickerPreviewScreen.getContext());
                        cqfVar.setId(mca.l);
                        int iX3 = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX3, iX3);
                        layoutParams3.gravity = 17;
                        cqfVar.setLayoutParams(layoutParams3);
                        return cqfVar;
                }
            }
        });
        final int i3 = 2;
        this.C0 = bm3.C(new s16(this) { // from class: mtd
            public final /* synthetic */ StickerPreviewScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickerPreviewScreen stickerPreviewScreen = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = StickerPreviewScreen.E0;
                        stickerPreviewScreen.getClass();
                        k77 k77Var = StickerPreviewScreen.E0[1];
                        long jLongValue = ((Number) stickerPreviewScreen.a.a(stickerPreviewScreen)).longValue();
                        bvd bvdVar = bvd.a;
                        pae paeVar = (pae) bvdVar.getAccessor().c(pae.class);
                        bvdVar.getAccessor().d(zsd.class);
                        return new ttd(jLongValue, paeVar, bvdVar.getAccessor().d(kvd.class), bvdVar.getAccessor().d(lud.class), bvdVar.getAccessor().d(fa5.class), bvdVar.getAccessor().d(l95.class), bvdVar.getAccessor().d(bv2.class), bvdVar.getAccessor().d(luf.class), bvdVar.getAccessor().d(jb5.class));
                    case 1:
                        k77[] k77VarArr2 = StickerPreviewScreen.E0;
                        tsd tsdVar = new tsd(stickerPreviewScreen.getContext());
                        tsdVar.setId(mca.f);
                        int iX = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 17;
                        tsdVar.setLayoutParams(layoutParams);
                        return tsdVar;
                    case 2:
                        k77[] k77VarArr3 = StickerPreviewScreen.E0;
                        gr7 gr7Var = new gr7(stickerPreviewScreen.getContext());
                        gr7Var.setId(mca.e);
                        int iX2 = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iX2, iX2);
                        layoutParams2.gravity = 17;
                        gr7Var.setLayoutParams(layoutParams2);
                        return gr7Var;
                    default:
                        k77[] k77VarArr4 = StickerPreviewScreen.E0;
                        cqf cqfVar = new cqf(stickerPreviewScreen.getContext());
                        cqfVar.setId(mca.l);
                        int iX3 = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX3, iX3);
                        layoutParams3.gravity = 17;
                        cqfVar.setLayoutParams(layoutParams3);
                        return cqfVar;
                }
            }
        });
        final int i4 = 3;
        this.D0 = bm3.C(new s16(this) { // from class: mtd
            public final /* synthetic */ StickerPreviewScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                StickerPreviewScreen stickerPreviewScreen = this.b;
                switch (i4) {
                    case 0:
                        k77[] k77VarArr = StickerPreviewScreen.E0;
                        stickerPreviewScreen.getClass();
                        k77 k77Var = StickerPreviewScreen.E0[1];
                        long jLongValue = ((Number) stickerPreviewScreen.a.a(stickerPreviewScreen)).longValue();
                        bvd bvdVar = bvd.a;
                        pae paeVar = (pae) bvdVar.getAccessor().c(pae.class);
                        bvdVar.getAccessor().d(zsd.class);
                        return new ttd(jLongValue, paeVar, bvdVar.getAccessor().d(kvd.class), bvdVar.getAccessor().d(lud.class), bvdVar.getAccessor().d(fa5.class), bvdVar.getAccessor().d(l95.class), bvdVar.getAccessor().d(bv2.class), bvdVar.getAccessor().d(luf.class), bvdVar.getAccessor().d(jb5.class));
                    case 1:
                        k77[] k77VarArr2 = StickerPreviewScreen.E0;
                        tsd tsdVar = new tsd(stickerPreviewScreen.getContext());
                        tsdVar.setId(mca.f);
                        int iX = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iX, iX);
                        layoutParams.gravity = 17;
                        tsdVar.setLayoutParams(layoutParams);
                        return tsdVar;
                    case 2:
                        k77[] k77VarArr3 = StickerPreviewScreen.E0;
                        gr7 gr7Var = new gr7(stickerPreviewScreen.getContext());
                        gr7Var.setId(mca.e);
                        int iX2 = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iX2, iX2);
                        layoutParams2.gravity = 17;
                        gr7Var.setLayoutParams(layoutParams2);
                        return gr7Var;
                    default:
                        k77[] k77VarArr4 = StickerPreviewScreen.E0;
                        cqf cqfVar = new cqf(stickerPreviewScreen.getContext());
                        cqfVar.setId(mca.l);
                        int iX3 = a24.X(160 * dh4.c().getDisplayMetrics().density);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iX3, iX3);
                        layoutParams3.gravity = 17;
                        cqfVar.setLayoutParams(layoutParams3);
                        return cqfVar;
                }
            }
        });
        ttd ttdVarM0 = m0();
        k77 k77Var = E0[0];
        ttdVarM0.s(((Number) jrVar.a(this)).longValue());
        ttd ttdVarM02 = m0();
        if (ttdVarM02.b == 0) {
            return;
        }
        qod qodVarD = xs7.D(ttdVarM02.a, ((n3a) ttdVarM02.c).b(), ru3.b, new ntd(ttdVarM02, null));
        ttdVarM02.I0.o1(ttdVarM02, ttd.L0[1], qodVarD);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.c;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getScopeId-IluPPks, reason: from getter */
    public final String getO0() {
        return this.o;
    }

    public final fr7 l0() {
        return (fr7) this.Y.getValue();
    }

    public final ttd m0() {
        return (ttd) this.X.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityPaused(Activity activity) {
        l0().b = null;
        l0().a(this.Z);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        WeakReference weakReference;
        if (isAttached()) {
            fr7 fr7VarL0 = l0();
            er7 er7Var = this.Z;
            if (er7Var == null) {
                weakReference = null;
            } else {
                fr7VarL0.getClass();
                weakReference = new WeakReference(er7Var);
            }
            fr7VarL0.b = weakReference;
            l0().b(er7Var);
        }
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        Window window;
        View currentFocus;
        Activity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null || (currentFocus = window.getCurrentFocus()) == null) {
            return;
        }
        currentFocus.clearFocus();
        int i = e87.a;
        if (e87.b(e87.c)) {
            bm3.r(currentFocus);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onChangeStarted(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeStarted(wr3Var, xr3Var);
        xr3 xr3Var2 = xr3.POP_ENTER;
        WeakReference weakReference = null;
        er7 er7Var = this.Z;
        if (xr3Var != xr3Var2 && xr3Var != xr3.PUSH_ENTER) {
            if (xr3Var == xr3.PUSH_EXIT || xr3Var == xr3.POP_EXIT) {
                l0().b = null;
                l0().a(er7Var);
                return;
            }
            return;
        }
        fr7 fr7VarL0 = l0();
        if (er7Var != null) {
            fr7VarL0.getClass();
            weakReference = new WeakReference(er7Var);
        }
        fr7VarL0.b = weakReference;
        l0().b(er7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x01e0  */
    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r23, android.view.ViewGroup r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.stickerspreview.StickerPreviewScreen.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        l0().b = null;
        this.Z.b();
        smc smcVar = smc.Y;
        this.B0.b = smcVar;
        this.C0.b = smcVar;
        this.D0.b = smcVar;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        k77[] k77VarArr = E0;
        k77 k77Var = k77VarArr[7];
        n0c n0cVar = this.A0;
        if (!((sgc) n0cVar.T0(this, k77Var)).n()) {
            sgc sgcVar = (sgc) n0cVar.T0(this, k77VarArr[7]);
            StickerSetBottomSheet stickerSetBottomSheet = new StickerSetBottomSheet(this.o, null);
            stickerSetBottomSheet.y0 = this.Z;
            sgcVar.R(n06.f(stickerSetBottomSheet, null, null));
        }
        ez3.N(new ck5(m0().C0, new kbb(2, this, StickerPreviewScreen.class, "handleNewSticker", "handleNewSticker(Lone/me/sdk/stickers/model/StickerModel;)V", 4, 5), 5), getViewLifecycleScope());
        int i = 2;
        Class<nea> cls = nea.class;
        String str = "setTitle";
        ez3.N(new ck5(m0().E0, new kbb(i, (nea) this.w0.T0(this, k77VarArr[3]), cls, str, "setTitle(Ljava/lang/CharSequence;)V", 4, 6), 5), getViewLifecycleScope());
        ez3.N(new ck5(m0().z0, new kbb(2, this, StickerPreviewScreen.class, "handleNavEvent", "handleNavEvent(Lone/me/sdk/arch/event/NavigationEvent;)V", 4, 7), 5), getViewLifecycleScope());
        ez3.N(new ck5(m0().A0, new kbb(2, this, StickerPreviewScreen.class, "handleEvent", "handleEvent(Lone/me/sdk/arch/event/Event;)V", 4, 8), 5), getViewLifecycleScope());
    }

    public StickerPreviewScreen(long j, long j2, long j3) {
        this(jjd.j(new wia("arg_key_sticker_id", Long.valueOf(j)), new wia("arg_key_chat_id", Long.valueOf(j2)), new wia("arg_key_forward_id", Long.valueOf(j3))));
    }
}
