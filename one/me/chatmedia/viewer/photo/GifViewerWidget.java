package one.me.chatmedia.viewer.photo;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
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
import defpackage.f96;
import defpackage.f9f;
import defpackage.g96;
import defpackage.gvf;
import defpackage.i9f;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k68;
import defpackage.k77;
import defpackage.k7f;
import defpackage.khb;
import defpackage.l05;
import defpackage.m7c;
import defpackage.mod;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.ob7;
import defpackage.spa;
import defpackage.t97;
import defpackage.v2f;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x54;
import defpackage.ydc;
import kotlin.Metadata;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\f¨\u0006\r"}, d2 = {"Lone/me/chatmedia/viewer/photo/GifViewerWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "messageId", "", "attachId", "Linc;", "scopeId", "(JLjava/lang/String;Ljava/lang/String;Lx54;)V", "chat-media-viewer_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class GifViewerWidget extends Widget {
    public static final /* synthetic */ k77[] y0;
    public final n0c X;
    public final n0c Y;
    public ydc Z;
    public final String a;
    public final jr b;
    public final jr c;
    public final t97 o;
    public v2f w0;
    public final gvf x0;

    static {
        khb khbVar = new khb(GifViewerWidget.class, "msgId", "getMsgId()J", 0);
        n7c n7cVar = m7c.a;
        y0 = new k77[]{khbVar, wn6.e(n7cVar, GifViewerWidget.class, "localAttachId", "getLocalAttachId()Ljava/lang/String;", 0), wn6.f(GifViewerWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;", 0, n7cVar), wn6.f(GifViewerWidget.class, "photoView", "getPhotoView()Lone/me/chatmedia/viewer/photo/PhotoView;", 0, n7cVar), wn6.f(GifViewerWidget.class, "videoView", "getVideoView()Lone/me/sdk/media/player/view/VideoView;", 0, n7cVar)};
    }

    public GifViewerWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = GifViewerWidget.class.getName();
        this.b = new jr(Long.class, 0L, "chat.media.viewer.message_id");
        this.c = new jr(String.class, "", "chat.media.viewer.attach_id");
        jr jrVar = new jr(inc.class, new inc(getO0()), Widget.ARG_SCOPE_ID);
        k77 k77Var = y0[2];
        this.o = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, ah2.class, null);
        this.X = viewBinding(a2a.h);
        this.Y = viewBinding(a2a.f);
        this.x0 = new gvf(16, this);
    }

    public final String l0() {
        k77 k77Var = y0[1];
        return (String) this.c.a(this);
    }

    public final long m0() {
        k77 k77Var = y0[0];
        return ((Number) this.b.a(this)).longValue();
    }

    public final spa n0() {
        return (spa) this.X.T0(this, y0[3]);
    }

    public final k7f o0() {
        Object targetController = getTargetController();
        i9f i9fVar = targetController instanceof i9f ? (i9f) targetController : null;
        if (i9fVar != null) {
            return ((ChatMediaViewerScreen) i9fVar).z0();
        }
        return null;
    }

    @Override // defpackage.rr3
    public final void onActivityStarted(Activity activity) {
        super.onActivityStarted(activity);
        if (getView() == null || this.w0 == null) {
            return;
        }
        p0().a(this.x0);
        k7f k7fVarO0 = o0();
        if (k7fVarO0 != null) {
            k7fVarO0.play();
        }
    }

    @Override // defpackage.rr3
    public final void onActivityStopped(Activity activity) {
        super.onActivityStopped(activity);
        if (getView() == null || this.w0 == null) {
            return;
        }
        k7f k7fVarO0 = o0();
        if (k7fVarO0 != null) {
            k7fVarO0.pause();
            k7fVarO0.L0(null);
        }
        p0().b();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        spa spaVar = new spa(frameLayout.getContext());
        spaVar.setId(a2a.h);
        spaVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.addView(spaVar);
        f9f f9fVar = new f9f(frameLayout.getContext());
        f9fVar.setId(a2a.f);
        f9fVar.setAlpha(0.0f);
        f9fVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        this.Z = new ydc(f9fVar);
        frameLayout.addView(f9fVar);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ObjectAnimator objectAnimator;
        super.onDestroyView(view);
        ydc ydcVar = this.Z;
        if (ydcVar != null && (objectAnimator = (ObjectAnimator) ydcVar.c) != null) {
            objectAnimator.cancel();
        }
        this.Z = null;
        this.w0 = null;
        p0().b();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        k68 k68VarY = q0().y(m0(), l0());
        b68 b68Var = k68VarY instanceof b68 ? (b68) k68VarY : null;
        if (b68Var == null) {
            return;
        }
        n0().setZoomEnabled(false);
        n0().setListener(new mod(17, this));
        q0().A(m0(), l0());
        n0().r(b68Var.o, false);
        l05 l05Var = q0().R0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new f96(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(q0().a1, getViewLifecycleOwner().R(), ob7Var), new g96(null, this), 5), getViewLifecycleScope());
    }

    public final f9f p0() {
        return (f9f) this.Y.T0(this, y0[4]);
    }

    public final ah2 q0() {
        return (ah2) this.o.getValue();
    }

    public GifViewerWidget(long j, String str, String str2, x54 x54Var) {
        this(jjd.j(new wia("chat.media.viewer.message_id", Long.valueOf(j)), new wia("chat.media.viewer.attach_id", str), new wia(Widget.ARG_SCOPE_ID, new inc(str2))));
    }
}
