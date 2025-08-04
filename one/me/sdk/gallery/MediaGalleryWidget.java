package one.me.sdk.gallery;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import defpackage.c46;
import defpackage.c56;
import defpackage.ck5;
import defpackage.e07;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.f56;
import defpackage.g58;
import defpackage.h58;
import defpackage.hhd;
import defpackage.i58;
import defpackage.inc;
import defpackage.j56;
import defpackage.j58;
import defpackage.jjd;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.m66;
import defpackage.m7c;
import defpackage.my4;
import defpackage.nl0;
import defpackage.q46;
import defpackage.r7e;
import defpackage.rna;
import defpackage.s16;
import defpackage.t61;
import defpackage.t97;
import defpackage.t9a;
import defpackage.taf;
import defpackage.ty4;
import defpackage.udd;
import defpackage.vi2;
import defpackage.w84;
import defpackage.wia;
import defpackage.wn6;
import defpackage.x54;
import defpackage.zm1;
import defpackage.zu4;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.gallery.MediaGalleryWidget;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/sdk/gallery/MediaGalleryWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "Lq46;", "galleryMode", "(Ljava/lang/String;Lq46;Lx54;)V", "media-gallery-widget_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class MediaGalleryWidget extends Widget {
    public static final /* synthetic */ k77[] Z;
    public final nl0 X;
    public final t61 Y;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final r7e o;

    static {
        khb khbVar = new khb(MediaGalleryWidget.class, "galleryRecyclerView", "getGalleryRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView;", 0);
        m7c.a.getClass();
        Z = new k77[]{khbVar};
    }

    public MediaGalleryWidget(String str, q46 q46Var, x54 x54Var) {
        this(jjd.j(new wia("arg_scope_id", new inc(str)), new wia("arg_gallery_mode", q46Var)));
    }

    public final ty4 l0() {
        k77 k77Var = Z[0];
        return (ty4) this.X.getValue();
    }

    public final f56 m0() {
        return (f56) this.b.getValue();
    }

    public final m66 n0() {
        return (m66) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(l0());
        return frameLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) throws Resources.NotFoundException {
        int i = 3;
        int i2 = 1;
        super.onViewCreated(view);
        m66 m66VarN0 = n0();
        j56 j56VarA = hhd.a(m66VarN0.c);
        m66VarN0.C0 = j56VarA;
        udd.q("m66", "did recalculate uiOptions: " + j56VarA);
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new zm1(this, i2, view));
        } else {
            int i3 = n0().C0.c;
            int width = (view.getWidth() / i3) - (n0().C0.d - (n0().C0.d / i3));
            f56 f56VarM0 = m0();
            f56VarM0.getClass();
            taf.o(f56VarM0.c, new c56(width));
        }
        ty4 ty4VarL0 = l0();
        ty4VarL0.setPager(this.Y);
        ty4VarL0.setProgressView(t9a.a);
        ty4VarL0.setHasFixedSize(true);
        ty4VarL0.setThreshold(n0().C0.b);
        ty4VarL0.setAdapter((c46) this.o.getValue());
        ty4VarL0.getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(n0().C0.c);
        gridLayoutManager.C = n0().C0.c * 4;
        ty4VarL0.setLayoutManager(gridLayoutManager);
        ty4VarL0.j(new vi2(n0().C0.c, n0().C0.d, i));
        ty4VarL0.setItemAnimator(n0().C0.g ? new w84() : null);
        ty4VarL0.m(new my4(3, this));
        ez3.N(new ck5(n0().B0, new g58(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(n0().I0, new h58(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(n0().E0, new i58(this, null), 5), getViewLifecycleScope());
        e07.B(new ck5(m0().o, new j58(this, null), 5), getViewLifecycleScope());
    }

    public MediaGalleryWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = rna.a.b();
        Object objE = ek8.E(bundle, "arg_scope_id", inc.class);
        if (objE != null) {
            this.b = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, f56.class, null);
            this.c = createViewModelLazy(m66.class, new js5(19, new zu4(bundle, 13, this)));
            final int i = 0;
            this.o = new r7e(new s16(this) { // from class: f58
                public final /* synthetic */ MediaGalleryWidget b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    MediaGalleryWidget mediaGalleryWidget = this.b;
                    switch (i) {
                        case 0:
                            k77[] k77VarArr = MediaGalleryWidget.Z;
                            return new c46(mediaGalleryWidget.n0());
                        default:
                            k77[] k77VarArr2 = MediaGalleryWidget.Z;
                            ty4 ty4Var = new ty4(mediaGalleryWidget.getContext(), null);
                            ty4Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            return ty4Var;
                    }
                }
            });
            final int i2 = 1;
            this.X = binding(new s16(this) { // from class: f58
                public final /* synthetic */ MediaGalleryWidget b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    MediaGalleryWidget mediaGalleryWidget = this.b;
                    switch (i2) {
                        case 0:
                            k77[] k77VarArr = MediaGalleryWidget.Z;
                            return new c46(mediaGalleryWidget.n0());
                        default:
                            k77[] k77VarArr2 = MediaGalleryWidget.Z;
                            ty4 ty4Var = new ty4(mediaGalleryWidget.getContext(), null);
                            ty4Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                            return ty4Var;
                    }
                }
            });
            this.Y = new t61(this, 4);
            return;
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaGalleryWidget(String str, q46 q46Var, int i, x54 x54Var) {
        if ((i & 2) != 0) {
            Parcelable.Creator<q46> creator = q46.CREATOR;
            q46Var = q46.x0;
        }
        this(str, q46Var, null);
    }
}
