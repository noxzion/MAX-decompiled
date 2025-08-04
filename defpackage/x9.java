package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import one.me.chatscreen.ChatScreen;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;
import one.me.sdk.arch.Widget;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.sdk.gallery.MediaGalleryWidget;
import one.me.sdk.gallery.selectalbum.SelectAlbumWidget;
import one.me.sdk.messagewrite.markdown.AddLinkBottomSheet;
import one.me.sdk.messagewrite.mention.SuggestionsWidget;
import one.me.stickerspreview.StickerPreviewScreen;
import one.me.stickerspreview.set.StickerSetBottomSheet;
import org.apache.http.HttpStatus;

/* loaded from: classes2.dex */
public class x9 extends t0b {
    public final /* synthetic */ int a;
    public final /* synthetic */ Widget b;

    public x9(Widget widget, int i) {
        this.a = i;
        this.b = widget;
    }

    @Override // defpackage.t0b
    public int a() {
        switch (this.a) {
            case 0:
                return c();
            case 1:
                return c();
            case 2:
                return 0;
            case 3:
                MessageContextMenuBottomSheet messageContextMenuBottomSheet = (MessageContextMenuBottomSheet) this.b;
                rzb rzbVar = messageContextMenuBottomSheet.T0;
                if ((rzbVar == null || rzbVar.c.j() <= 8) && messageContextMenuBottomSheet.C0()) {
                    return 0;
                }
                return c();
            case 4:
                return 0;
            case 5:
                return StickerSetBottomSheet.w0((StickerSetBottomSheet) this.b);
            default:
                return 0;
        }
    }

    @Override // defpackage.t0b
    public int c() {
        int measuredHeight;
        View view;
        Widget widget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = AddLinkBottomSheet.A0;
                return ((AddLinkBottomSheet) widget).requireView().getMeasuredHeight() - f().getMeasuredHeight();
            case 1:
                bqc bqcVar = BaseBottomSheetWidget.X;
                BaseBottomSheetWidget baseBottomSheetWidget = (BaseBottomSheetWidget) widget;
                return baseBottomSheetWidget.requireView().getMeasuredHeight() - baseBottomSheetWidget.o0().getMeasuredHeight();
            case 2:
                k77[] k77VarArr2 = MediaBarWidget.h1;
                return me4.p(HttpStatus.SC_METHOD_NOT_ALLOWED, dh4.c().getDisplayMetrics().density, ((MediaBarWidget) widget).s0().getMeasuredHeight());
            case 3:
                k77[] k77VarArr3 = MessageContextMenuBottomSheet.d1;
                MessageContextMenuBottomSheet messageContextMenuBottomSheet = (MessageContextMenuBottomSheet) widget;
                if (messageContextMenuBottomSheet.C0()) {
                    measuredHeight = a24.X(350 * dh4.c().getDisplayMetrics().density);
                    RecyclerView recyclerView = messageContextMenuBottomSheet.S0;
                    b7c b7cVarN = recyclerView != null ? recyclerView.N(Long.MIN_VALUE) : null;
                    int iC = me4.c(120, dh4.c().getDisplayMetrics().density, (b7cVarN == null || (view = b7cVarN.a) == null) ? 0 : view.getMeasuredHeight());
                    RecyclerView recyclerView2 = messageContextMenuBottomSheet.S0;
                    int paddingBottom = iC + (recyclerView2 != null ? recyclerView2.getPaddingBottom() : 0);
                    if (paddingBottom >= measuredHeight) {
                        measuredHeight = paddingBottom;
                    }
                } else {
                    ViewGroup viewGroup = messageContextMenuBottomSheet.R0;
                    measuredHeight = (viewGroup != null ? viewGroup.getMeasuredHeight() : f().getMeasuredHeight()) + messageContextMenuBottomSheet.c1 + messageContextMenuBottomSheet.A0().getPaddingBottom();
                }
                int i = e87.a;
                return e87.b(e87.c) ? e87.a(messageContextMenuBottomSheet.getContext()) + (messageContextMenuBottomSheet.requireView().getMeasuredHeight() - measuredHeight) : messageContextMenuBottomSheet.requireView().getMeasuredHeight() - measuredHeight;
            case 4:
                return 0;
            case 5:
                return e();
            default:
                int iE = e();
                int i2 = iE / 2;
                k77[] k77VarArr4 = SuggestionsWidget.F0;
                SuggestionsWidget suggestionsWidget = (SuggestionsWidget) widget;
                q2e q2eVar = (q2e) suggestionsWidget.A0().H0.a.getValue();
                e3e e3eVarA0 = suggestionsWidget.A0();
                CharSequence charSequence = (CharSequence) e3eVarA0.K0.getValue();
                ((Number) e3eVarA0.L0.getValue()).intValue();
                if (charSequence == null || h0e.c0(charSequence)) {
                    return iE;
                }
                List list = q2eVar != null ? q2eVar.b : null;
                return (list == null || list.isEmpty()) ? me4.p(48, dh4.c().getDisplayMetrics().density, iE - suggestionsWidget.y0().getMeasuredHeight()) : Math.max(me4.p(20, dh4.c().getDisplayMetrics().density, iE) - suggestionsWidget.z0().getMeasuredHeight(), i2);
        }
    }

    @Override // defpackage.t0b
    public View d() {
        switch (this.a) {
            case 2:
                k77[] k77VarArr = MediaBarWidget.h1;
                return ((MediaBarWidget) this.b).q0();
            default:
                return super.d();
        }
    }

    @Override // defpackage.t0b
    public final int e() {
        Widget widget = this.b;
        switch (this.a) {
            case 0:
                View view = ((AddLinkBottomSheet) widget).getView();
                if (view != null) {
                    return view.getMeasuredHeight();
                }
                return 0;
            case 1:
                View view2 = ((BaseBottomSheetWidget) widget).getView();
                if (view2 != null) {
                    return view2.getMeasuredHeight();
                }
                return 0;
            case 2:
                k77[] k77VarArr = MediaBarWidget.h1;
                return ((MediaBarWidget) widget).s0().getMeasuredHeight();
            case 3:
                View view3 = ((MessageContextMenuBottomSheet) widget).getView();
                if (view3 != null) {
                    return view3.getMeasuredHeight();
                }
                return 0;
            case 4:
                k77[] k77VarArr2 = SelectAlbumWidget.Y;
                return -((SelectAlbumWidget) widget).l0().getMeasuredHeight();
            case 5:
                StickerSetBottomSheet stickerSetBottomSheet = (StickerSetBottomSheet) widget;
                View view4 = stickerSetBottomSheet.getView();
                return (view4 != null ? view4.getMeasuredHeight() : 0) - stickerSetBottomSheet.C0;
            default:
                k77[] k77VarArr3 = SuggestionsWidget.F0;
                return ((SuggestionsWidget) widget).o0().getMeasuredHeight();
        }
    }

    @Override // defpackage.t0b
    public final View f() {
        Widget widget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = AddLinkBottomSheet.A0;
                return ((AddLinkBottomSheet) widget).o0();
            case 1:
                return ((BaseBottomSheetWidget) widget).o0();
            case 2:
                k77[] k77VarArr2 = MediaBarWidget.h1;
                return ((MediaBarWidget) widget).s0();
            case 3:
                k77[] k77VarArr3 = MessageContextMenuBottomSheet.d1;
                return ((MessageContextMenuBottomSheet) widget).o0();
            case 4:
                k77[] k77VarArr4 = SelectAlbumWidget.Y;
                return ((SelectAlbumWidget) widget).l0();
            case 5:
                k77[] k77VarArr5 = StickerSetBottomSheet.E0;
                return ((StickerSetBottomSheet) widget).o0();
            default:
                k77[] k77VarArr6 = SuggestionsWidget.F0;
                return ((SuggestionsWidget) widget).o0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    @Override // defpackage.t0b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.x0b g(defpackage.x0b r4, defpackage.x0b r5) {
        /*
            r3 = this;
            one.me.sdk.arch.Widget r0 = r3.b
            int r3 = r3.a
            switch(r3) {
                case 1: goto L81;
                case 2: goto L24;
                case 3: goto L18;
                case 4: goto L7;
                case 5: goto L8;
                default: goto L7;
            }
        L7:
            return r5
        L8:
            x0b r3 = defpackage.x0b.a
            if (r5 != r3) goto L13
            x0b r0 = defpackage.x0b.c
            if (r4 != r0) goto L13
            x0b r4 = defpackage.x0b.b
            goto L17
        L13:
            if (r5 != r3) goto L16
            goto L17
        L16:
            r4 = r5
        L17:
            return r4
        L18:
            x0b r3 = defpackage.x0b.a
            if (r5 != r3) goto L23
            k77[] r3 = one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet.d1
            one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet r0 = (one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet) r0
            r0.getClass()
        L23:
            return r5
        L24:
            x0b r3 = defpackage.x0b.c
            one.me.chatscreen.mediabar.MediaBarWidget r0 = (one.me.chatscreen.mediabar.MediaBarWidget) r0
            if (r5 != r3) goto L3d
            k77[] r1 = one.me.chatscreen.mediabar.MediaBarWidget.h1
            i08 r1 = r0.A0()
            t0c r1 = r1.E0
            zqd r1 = r1.a
            java.lang.Object r1 = r1.getValue()
            p3b r2 = defpackage.p3b.b
            if (r1 != r2) goto L3d
            goto L6f
        L3d:
            if (r4 != r3) goto L5a
            x0b r3 = defpackage.x0b.b
            if (r5 != r3) goto L5a
            int r3 = defpackage.e87.a
            int r3 = defpackage.e87.c
            boolean r3 = defpackage.e87.b(r3)
            if (r3 != 0) goto L6f
            k77[] r3 = one.me.chatscreen.mediabar.MediaBarWidget.h1
            sgc r3 = r0.u0()
            boolean r3 = r3.n()
            if (r3 == 0) goto L5a
            goto L6f
        L5a:
            r5.getClass()
            x0b r3 = defpackage.x0b.a
            if (r5 == r3) goto L62
            goto L6e
        L62:
            k77[] r3 = one.me.chatscreen.mediabar.MediaBarWidget.h1
            i08 r3 = r0.A0()
            boolean r3 = r3.u()
            if (r3 == 0) goto L6f
        L6e:
            r4 = r5
        L6f:
            x0b r3 = defpackage.x0b.a
            if (r4 != r3) goto L80
            k77[] r3 = one.me.chatscreen.mediabar.MediaBarWidget.h1
            i08 r3 = r0.A0()
            rz7 r5 = defpackage.rz7.a
            l05 r3 = r3.A0
            defpackage.taf.o(r3, r5)
        L80:
            return r4
        L81:
            x0b r3 = defpackage.x0b.a
            if (r5 != r3) goto L8d
            one.me.sdk.bottomsheet.BaseBottomSheetWidget r0 = (one.me.sdk.bottomsheet.BaseBottomSheetWidget) r0
            boolean r3 = r0.q0()
            if (r3 == 0) goto L8e
        L8d:
            r4 = r5
        L8e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x9.g(x0b, x0b):x0b");
    }

    @Override // defpackage.t0b
    public void h() {
        Widget widget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = AddLinkBottomSheet.A0;
                ((AddLinkBottomSheet) widget).s0();
                break;
            case 1:
                ((BaseBottomSheetWidget) widget).s0();
                break;
            case 2:
                k77[] k77VarArr2 = MediaBarWidget.h1;
                MediaBarWidget mediaBarWidget = (MediaBarWidget) widget;
                mediaBarWidget.o0();
                i08 i08VarA0 = mediaBarWidget.A0();
                i08VarA0.x0.n(uy7.a);
                taf.o(i08VarA0.A0, qz7.a);
                m08 m08Var = mediaBarWidget.g1;
                if (m08Var != null) {
                    ((ChatScreen) m08Var).o.l();
                    break;
                }
                break;
            case 3:
                k77[] k77VarArr3 = MessageContextMenuBottomSheet.d1;
                ((MessageContextMenuBottomSheet) widget).s0();
                break;
            case 4:
                k77[] k77VarArr4 = SelectAlbumWidget.Y;
                qvc qvcVarN0 = ((SelectAlbumWidget) widget).n0();
                taf.o(qvcVarN0.o, hvc.a);
                break;
            case 6:
                rr3 rr3Var = (SuggestionsWidget) widget;
                rr3Var.getRouter().B(rr3Var);
                break;
        }
    }

    @Override // defpackage.t0b
    public void i() {
        switch (this.a) {
            case 2:
                k77[] k77VarArr = MediaBarWidget.h1;
                i08 i08VarA0 = ((MediaBarWidget) this.b).A0();
                taf.o(i08VarA0.A0, rz7.a);
                break;
        }
    }

    @Override // defpackage.t0b
    public boolean j() {
        switch (this.a) {
            case 2:
                k77[] k77VarArr = MediaBarWidget.h1;
                return ((MediaBarWidget) this.b).A0().u();
            default:
                return super.j();
        }
    }

    @Override // defpackage.t0b
    public void k() {
        switch (this.a) {
            case 2:
                k77[] k77VarArr = MediaBarWidget.h1;
                ((MediaBarWidget) this.b).p0();
                break;
        }
    }

    @Override // defpackage.t0b
    public void l(x0b x0bVar) {
        switch (this.a) {
            case 6:
                boolean z = x0bVar == x0b.c;
                k77[] k77VarArr = SuggestionsWidget.F0;
                SuggestionsWidget suggestionsWidget = (SuggestionsWidget) this.b;
                suggestionsWidget.w0().setVisibility(z ? 0 : 8);
                suggestionsWidget.x0().setVisibility(z ^ true ? 0 : 8);
                ty4 ty4VarZ0 = suggestionsWidget.z0();
                ViewGroup.LayoutParams layoutParams = ty4VarZ0.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = a24.X((z ? 0 : 20) * dh4.c().getDisplayMetrics().density);
                ty4VarZ0.setLayoutParams(marginLayoutParams);
                AppCompatTextView appCompatTextViewY0 = suggestionsWidget.y0();
                ViewGroup.LayoutParams layoutParams2 = appCompatTextViewY0.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = a24.X((z ? 0 : 8) * dh4.c().getDisplayMetrics().density);
                appCompatTextViewY0.setLayoutParams(marginLayoutParams2);
                n0c n0cVar = suggestionsWidget.x0;
                if (z) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) n0cVar.T0(suggestionsWidget, SuggestionsWidget.F0[1]);
                    float f = dh4.c().getDisplayMetrics().density * 0.0f;
                    constraintLayout.setClipToOutline(true);
                    constraintLayout.setOutlineProvider(new eu3(f));
                    return;
                }
                ConstraintLayout constraintLayout2 = (ConstraintLayout) n0cVar.T0(suggestionsWidget, SuggestionsWidget.F0[1]);
                float f2 = dh4.c().getDisplayMetrics().density * 20.0f;
                constraintLayout2.setClipToOutline(true);
                constraintLayout2.setOutlineProvider(new eu3(f2));
                return;
            default:
                return;
        }
    }

    @Override // defpackage.t0b
    public void m(int i) {
        ViewGroup viewGroup = null;
        Widget widget = this.b;
        switch (this.a) {
            case 2:
                k77[] k77VarArr = MediaBarWidget.h1;
                MediaBarWidget mediaBarWidget = (MediaBarWidget) widget;
                mediaBarWidget.getClass();
                float f = i;
                float fI = gwf.i(f / a24.X(48 * dh4.c().getDisplayMetrics().density), 0.0f, 1.0f);
                WindowInsets rootWindowInsets = mediaBarWidget.requireView().getRootWindowInsets();
                int i2 = rootWindowInsets != null ? nsf.f(null, rootWindowInsets).a.f(7).b : 0;
                k77[] k77VarArr2 = MediaBarWidget.h1;
                k77 k77Var = k77VarArr2[5];
                int measuredHeight = (i2 - ((FrameLayout) mediaBarWidget.A0.getValue()).getMeasuredHeight()) - i;
                if (measuredHeight < 0) {
                    measuredHeight = 0;
                }
                LinearLayout linearLayoutS0 = mediaBarWidget.s0();
                linearLayoutS0.setPadding(linearLayoutS0.getPaddingLeft(), measuredHeight, linearLayoutS0.getPaddingRight(), linearLayoutS0.getPaddingBottom());
                mediaBarWidget.P0.b = 12.0f * fI * dh4.c().getDisplayMetrics().density;
                mediaBarWidget.s0().invalidateOutline();
                k77 k77Var2 = k77VarArr2[4];
                ((FrameLayout) mediaBarWidget.z0.getValue()).setAlpha(fI);
                mediaBarWidget.z0().setShowDropdown(i <= 0);
                mediaBarWidget.J0 = f;
                MediaBarWidget.n0(mediaBarWidget);
                return;
            case 3:
                k77[] k77VarArr3 = MessageContextMenuBottomSheet.d1;
                MessageContextMenuBottomSheet messageContextMenuBottomSheet = (MessageContextMenuBottomSheet) widget;
                if (messageContextMenuBottomSheet.isAttached() && messageContextMenuBottomSheet.C0()) {
                    float fI2 = gwf.i(i / a24.X(76 * dh4.c().getDisplayMetrics().density), 0.0f, 1.0f);
                    if (fI2 == 1.0f) {
                        messageContextMenuBottomSheet.A0().getMeasuredHeight();
                    }
                    nea neaVar = (nea) messageContextMenuBottomSheet.findViewById(h9a.c);
                    if (neaVar != null) {
                        float f2 = 1 - fI2;
                        neaVar.setAlpha(f2);
                        int measuredHeight2 = (int) (f2 * neaVar.getMeasuredHeight());
                        RecyclerView recyclerView = messageContextMenuBottomSheet.S0;
                        if (recyclerView != null) {
                            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                            if (layoutParams == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            }
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.topMargin = measuredHeight2;
                            recyclerView.setLayoutParams(marginLayoutParams);
                        }
                        ViewGroup viewGroupA0 = messageContextMenuBottomSheet.A0();
                        ViewGroup.LayoutParams layoutParams2 = viewGroupA0.getLayoutParams();
                        if (layoutParams2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.topMargin = (int) (messageContextMenuBottomSheet.c1 * fI2);
                        viewGroupA0.setLayoutParams(marginLayoutParams2);
                    }
                    messageContextMenuBottomSheet.b1.b = 20.0f * fI2 * dh4.c().getDisplayMetrics().density;
                    messageContextMenuBottomSheet.A0().invalidateOutline();
                    sm4 sm4Var = messageContextMenuBottomSheet.x0;
                    if (sm4Var != null) {
                        sm4Var.setAlpha(fI2);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                k77[] k77VarArr4 = SelectAlbumWidget.Y;
                qvc qvcVarN0 = ((SelectAlbumWidget) widget).n0();
                int measuredHeight3 = f().getMeasuredHeight() + i;
                qvcVarN0.getClass();
                taf.o(qvcVarN0.o, new fvc(measuredHeight3));
                return;
            case 5:
                k77[] k77VarArr5 = StickerSetBottomSheet.E0;
                Object parentController = ((StickerSetBottomSheet) widget).getParentController();
                aud audVar = parentController instanceof aud ? (aud) parentController : null;
                if (audVar != null) {
                    StickerPreviewScreen stickerPreviewScreen = (StickerPreviewScreen) audVar;
                    viewGroup = (ViewGroup) stickerPreviewScreen.x0.T0(stickerPreviewScreen, StickerPreviewScreen.E0[4]);
                }
                if (viewGroup == null) {
                    return;
                }
                if (i <= viewGroup.getBottom()) {
                    viewGroup.setTranslationY(i - viewGroup.getBottom());
                    return;
                } else {
                    viewGroup.setTranslationY(0.0f);
                    return;
                }
            default:
                return;
        }
    }

    @Override // defpackage.t0b
    public boolean n(float f, float f2) {
        boolean zContains;
        b7e b7eVar;
        RecyclerView recyclerView;
        Widget widget = this.b;
        switch (this.a) {
            case 2:
                k77[] k77VarArr = MediaBarWidget.h1;
                MediaBarWidget mediaBarWidget = (MediaBarWidget) widget;
                if (mediaBarWidget.r0().D0) {
                    return false;
                }
                gba gbaVar = mediaBarWidget.y0;
                if (gbaVar == null || (b7eVar = (b7e) gbaVar.a.X) == null) {
                    zContains = false;
                } else {
                    Rect rect = mcf.a;
                    mcf.d(rect, b7eVar);
                    zContains = rect.contains((int) f, (int) f2);
                }
                if (zContains) {
                    return false;
                }
                if (mediaBarWidget.y0().getVisibility() == 0) {
                    return false;
                }
                rr3 rr3VarA = mediaBarWidget.x0().a();
                MediaGalleryWidget mediaGalleryWidget = rr3VarA instanceof MediaGalleryWidget ? (MediaGalleryWidget) rr3VarA : null;
                return !(mediaGalleryWidget != null ? mediaGalleryWidget.l0().canScrollVertically(-1) : false);
            case 3:
                MessageContextMenuBottomSheet messageContextMenuBottomSheet = (MessageContextMenuBottomSheet) widget;
                rzb rzbVar = messageContextMenuBottomSheet.T0;
                boolean zCanScrollVertically = (rzbVar == null || (recyclerView = rzbVar.d) == null) ? false : recyclerView.canScrollVertically(-1);
                RecyclerView recyclerView2 = messageContextMenuBottomSheet.S0;
                return ((recyclerView2 != null ? recyclerView2.canScrollVertically(-1) : false) || zCanScrollVertically) ? false : true;
            case 4:
                k77[] k77VarArr2 = SelectAlbumWidget.Y;
                return !((SelectAlbumWidget) widget).l0().canScrollVertically(1);
            case 5:
                k77[] k77VarArr3 = StickerSetBottomSheet.E0;
                StickerSetBottomSheet stickerSetBottomSheet = (StickerSetBottomSheet) widget;
                stickerSetBottomSheet.getClass();
                return ((RecyclerView) stickerSetBottomSheet.A0.T0(stickerSetBottomSheet, StickerSetBottomSheet.E0[2])).computeVerticalScrollOffset() == 0;
            case 6:
                k77[] k77VarArr4 = SuggestionsWidget.F0;
                return ((LinearLayoutManager) ((SuggestionsWidget) widget).z0().getLayoutManager()).T0() == 0;
            default:
                return super.n(f, f2);
        }
    }
}
