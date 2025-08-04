package one.me.chatmedia.viewer.photo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.a2a;
import defpackage.ah2;
import defpackage.b68;
import defpackage.ck5;
import defpackage.ez3;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k68;
import defpackage.k77;
import defpackage.khb;
import defpackage.lhd;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.ob7;
import defpackage.spa;
import defpackage.t97;
import defpackage.upa;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x54;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\f¨\u0006\u000e"}, d2 = {"Lone/me/chatmedia/viewer/photo/PhotoViewerWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "messageId", "", "attachId", "Linc;", "scopeId", "(JLjava/lang/String;Ljava/lang/String;Lx54;)V", "tpa", "chat-media-viewer_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PhotoViewerWidget extends Widget {
    public static final /* synthetic */ k77[] X;
    public final jr a;
    public final jr b;
    public final t97 c;
    public final n0c o;

    static {
        khb khbVar = new khb(PhotoViewerWidget.class, "msgId", "getMsgId()J", 0);
        n7c n7cVar = m7c.a;
        X = new k77[]{khbVar, wn6.e(n7cVar, PhotoViewerWidget.class, "localAttachId", "getLocalAttachId()Ljava/lang/String;", 0), wn6.f(PhotoViewerWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;", 0, n7cVar), wn6.f(PhotoViewerWidget.class, "photoView", "getPhotoView()Lone/me/chatmedia/viewer/photo/PhotoView;", 0, n7cVar)};
    }

    public PhotoViewerWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(Long.class, 0L, "chat.media.viewer.message_id");
        this.b = new jr(String.class, "", "chat.media.viewer.attach_id");
        jr jrVar = new jr(inc.class, new inc(getO0()), Widget.ARG_SCOPE_ID);
        k77 k77Var = X[2];
        this.c = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, ah2.class, null);
        this.o = viewBinding(a2a.h);
    }

    public final String l0() {
        k77 k77Var = X[1];
        return (String) this.b.a(this);
    }

    public final long m0() {
        k77 k77Var = X[0];
        return ((Number) this.a.a(this)).longValue();
    }

    public final spa n0() {
        return (spa) this.o.T0(this, X[3]);
    }

    public final ah2 o0() {
        return (ah2) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        spa spaVar = new spa(frameLayout.getContext());
        spaVar.setId(a2a.h);
        frameLayout.addView(spaVar);
        return frameLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        k68 k68VarY = o0().y(m0(), l0());
        b68 b68Var = k68VarY instanceof b68 ? (b68) k68VarY : null;
        if (b68Var == null) {
            return;
        }
        n0().setZoomEnabled(true);
        n0().setListener(new lhd(23, this));
        o0().A(m0(), l0());
        n0().r(b68Var.o, false);
        ez3.N(new ck5(wx3.e(o0().R0, getViewLifecycleOwner().R(), ob7.o), new upa(null, this), 5), getViewLifecycleScope());
    }

    public PhotoViewerWidget(long j, String str, String str2, x54 x54Var) {
        this(jjd.j(new wia("chat.media.viewer.message_id", Long.valueOf(j)), new wia("chat.media.viewer.attach_id", str), new wia(Widget.ARG_SCOPE_ID, new inc(str2))));
    }
}
