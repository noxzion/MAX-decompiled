package one.me.sdk.gallery.selectalbum;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.ck5;
import defpackage.e58;
import defpackage.ez3;
import defpackage.gwc;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.n7c;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.pzb;
import defpackage.qvc;
import defpackage.s16;
import defpackage.t0b;
import defpackage.t97;
import defpackage.tvc;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x0b;
import defpackage.x4a;
import defpackage.x54;
import defpackage.z0b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.gallery.selectalbum.SelectAlbumWidget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\n"}, d2 = {"Lone/me/sdk/gallery/selectalbum/SelectAlbumWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "parentScope", "(Ljava/lang/String;Lx54;)V", "x9", "media-gallery-widget_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class SelectAlbumWidget extends Widget {
    public static final /* synthetic */ k77[] Y;
    public final nl0 X;
    public final t97 a;
    public final t97 b;
    public final nl0 c;
    public final nl0 o;

    static {
        khb khbVar = new khb(SelectAlbumWidget.class, "parentScope", "getParentScope-IluPPks()Ljava/lang/String;", 0);
        n7c n7cVar = m7c.a;
        Y = new k77[]{khbVar, wn6.e(n7cVar, SelectAlbumWidget.class, "albumAdapter", "getAlbumAdapter()Lone/me/sdk/gallery/selectalbum/SelectedAlbumAdapter;", 0), wn6.f(SelectAlbumWidget.class, "contentContainer", "getContentContainer()Lone/me/sdk/gallery/selectalbum/SelectedAlbumRecyclerView;", 0, n7cVar), wn6.f(SelectAlbumWidget.class, "popupLayout", "getPopupLayout()Lone/me/sdk/uikit/common/views/PopupLayout;", 0, n7cVar)};
    }

    public SelectAlbumWidget(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    public final gwc l0() {
        k77 k77Var = Y[2];
        return (gwc) this.o.getValue();
    }

    public final z0b m0() {
        k77 k77Var = Y[3];
        return (z0b) this.X.getValue();
    }

    public final qvc n0() {
        return (qvc) this.a.getValue();
    }

    public final void o0() {
        View viewF;
        if (m0().getScrollState() != x0b.a) {
            m0().j(true);
            return;
        }
        t0b callback = m0().getCallback();
        if (callback == null || (viewF = callback.f()) == null || viewF.getHeight() != 0) {
            m0().k();
        } else {
            m0().post(new pzb(9, this));
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return m0();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(n0().X, getViewLifecycleOwner().R(), ob7.o), new tvc(null, this), 5), getViewLifecycleScope());
    }

    public SelectAlbumWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(inc.class, Widget.ARG_SCOPE_ID);
        k77 k77Var = Y[0];
        this.a = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, qvc.class, null);
        this.b = e58.a.getAccessor().d(x4a.class);
        final int i = 0;
        this.c = binding(new s16(this) { // from class: rvc
            public final /* synthetic */ SelectAlbumWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                Continuation continuation = null;
                int i2 = 3;
                SelectAlbumWidget selectAlbumWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = SelectAlbumWidget.Y;
                        fwc fwcVar = new fwc(new sic(i2, selectAlbumWidget), ((x4a) selectAlbumWidget.b.getValue()).a());
                        ez3.N(new ck5(wx3.e(selectAlbumWidget.n0().w0, selectAlbumWidget.getViewLifecycleOwner().R(), ob7.o), new svc(null, fwcVar), 5), selectAlbumWidget.getViewLifecycleScope());
                        return fwcVar;
                    case 1:
                        k77[] k77VarArr2 = SelectAlbumWidget.Y;
                        gwc gwcVar = new gwc(selectAlbumWidget.getContext(), null);
                        gwcVar.setId(s9a.d);
                        gwcVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                        gwcVar.getContext();
                        gwcVar.setLayoutManager(new LinearLayoutManager());
                        k77 k77Var2 = SelectAlbumWidget.Y[1];
                        gwcVar.setAdapter((fwc) selectAlbumWidget.c.getValue());
                        gwcVar.setOutlineProvider(new tp0(0, dh4.c().getDisplayMetrics().density * 20.0f));
                        urd.B(new wua(i2, continuation, 13), gwcVar);
                        return gwcVar;
                    default:
                        k77[] k77VarArr3 = SelectAlbumWidget.Y;
                        z0b z0bVar = new z0b(selectAlbumWidget.getContext());
                        z0bVar.setStackFromBottom(false);
                        z0bVar.setCallback(new x9(selectAlbumWidget, 4));
                        z0bVar.addView(selectAlbumWidget.l0());
                        urd.B(new pf0(i2, continuation, 14), z0bVar);
                        return z0bVar;
                }
            }
        });
        final int i2 = 1;
        this.o = binding(new s16(this) { // from class: rvc
            public final /* synthetic */ SelectAlbumWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                Continuation continuation = null;
                int i22 = 3;
                SelectAlbumWidget selectAlbumWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = SelectAlbumWidget.Y;
                        fwc fwcVar = new fwc(new sic(i22, selectAlbumWidget), ((x4a) selectAlbumWidget.b.getValue()).a());
                        ez3.N(new ck5(wx3.e(selectAlbumWidget.n0().w0, selectAlbumWidget.getViewLifecycleOwner().R(), ob7.o), new svc(null, fwcVar), 5), selectAlbumWidget.getViewLifecycleScope());
                        return fwcVar;
                    case 1:
                        k77[] k77VarArr2 = SelectAlbumWidget.Y;
                        gwc gwcVar = new gwc(selectAlbumWidget.getContext(), null);
                        gwcVar.setId(s9a.d);
                        gwcVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                        gwcVar.getContext();
                        gwcVar.setLayoutManager(new LinearLayoutManager());
                        k77 k77Var2 = SelectAlbumWidget.Y[1];
                        gwcVar.setAdapter((fwc) selectAlbumWidget.c.getValue());
                        gwcVar.setOutlineProvider(new tp0(0, dh4.c().getDisplayMetrics().density * 20.0f));
                        urd.B(new wua(i22, continuation, 13), gwcVar);
                        return gwcVar;
                    default:
                        k77[] k77VarArr3 = SelectAlbumWidget.Y;
                        z0b z0bVar = new z0b(selectAlbumWidget.getContext());
                        z0bVar.setStackFromBottom(false);
                        z0bVar.setCallback(new x9(selectAlbumWidget, 4));
                        z0bVar.addView(selectAlbumWidget.l0());
                        urd.B(new pf0(i22, continuation, 14), z0bVar);
                        return z0bVar;
                }
            }
        });
        final int i3 = 2;
        this.X = binding(new s16(this) { // from class: rvc
            public final /* synthetic */ SelectAlbumWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                Continuation continuation = null;
                int i22 = 3;
                SelectAlbumWidget selectAlbumWidget = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = SelectAlbumWidget.Y;
                        fwc fwcVar = new fwc(new sic(i22, selectAlbumWidget), ((x4a) selectAlbumWidget.b.getValue()).a());
                        ez3.N(new ck5(wx3.e(selectAlbumWidget.n0().w0, selectAlbumWidget.getViewLifecycleOwner().R(), ob7.o), new svc(null, fwcVar), 5), selectAlbumWidget.getViewLifecycleScope());
                        return fwcVar;
                    case 1:
                        k77[] k77VarArr2 = SelectAlbumWidget.Y;
                        gwc gwcVar = new gwc(selectAlbumWidget.getContext(), null);
                        gwcVar.setId(s9a.d);
                        gwcVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                        gwcVar.getContext();
                        gwcVar.setLayoutManager(new LinearLayoutManager());
                        k77 k77Var2 = SelectAlbumWidget.Y[1];
                        gwcVar.setAdapter((fwc) selectAlbumWidget.c.getValue());
                        gwcVar.setOutlineProvider(new tp0(0, dh4.c().getDisplayMetrics().density * 20.0f));
                        urd.B(new wua(i22, continuation, 13), gwcVar);
                        return gwcVar;
                    default:
                        k77[] k77VarArr3 = SelectAlbumWidget.Y;
                        z0b z0bVar = new z0b(selectAlbumWidget.getContext());
                        z0bVar.setStackFromBottom(false);
                        z0bVar.setCallback(new x9(selectAlbumWidget, 4));
                        z0bVar.addView(selectAlbumWidget.l0());
                        urd.B(new pf0(i22, continuation, 14), z0bVar);
                        return z0bVar;
                }
            }
        });
    }
}
