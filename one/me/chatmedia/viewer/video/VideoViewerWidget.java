package one.me.chatmedia.viewer.video;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.a2a;
import defpackage.ah2;
import defpackage.ck5;
import defpackage.ez3;
import defpackage.f9f;
import defpackage.i68;
import defpackage.i9f;
import defpackage.inc;
import defpackage.j9f;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k68;
import defpackage.k77;
import defpackage.k7f;
import defpackage.k9f;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mv4;
import defpackage.n0c;
import defpackage.n45;
import defpackage.n7c;
import defpackage.nva;
import defpackage.ob7;
import defpackage.q1f;
import defpackage.q6e;
import defpackage.r7f;
import defpackage.t0c;
import defpackage.t97;
import defpackage.tr6;
import defpackage.v2f;
import defpackage.vj4;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x54;
import defpackage.ydc;
import defpackage.ygd;
import kotlin.Metadata;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\f¨\u0006\u000e"}, d2 = {"Lone/me/chatmedia/viewer/video/VideoViewerWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "messageId", "", "attachId", "Linc;", "scopeId", "(JLjava/lang/String;Ljava/lang/String;Lx54;)V", "i9f", "chat-media-viewer_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class VideoViewerWidget extends Widget {
    public static final /* synthetic */ k77[] y0;
    public final n0c X;
    public final n0c Y;
    public ydc Z;
    public final String a;
    public final jr b;
    public final jr c;
    public final t97 o;
    public v2f w0;
    public final mv4 x0;

    static {
        khb khbVar = new khb(VideoViewerWidget.class, "msgId", "getMsgId()J", 0);
        n7c n7cVar = m7c.a;
        y0 = new k77[]{khbVar, wn6.e(n7cVar, VideoViewerWidget.class, "localAttachId", "getLocalAttachId()Ljava/lang/String;", 0), wn6.f(VideoViewerWidget.class, "parentScopeId", "getParentScopeId-IluPPks()Ljava/lang/String;", 0, n7cVar), wn6.f(VideoViewerWidget.class, "videoPreviewView", "getVideoPreviewView()Lone/me/chatmedia/viewer/video/VideoPreviewView;", 0, n7cVar), wn6.f(VideoViewerWidget.class, "videoView", "getVideoView()Lone/me/sdk/media/player/view/VideoView;", 0, n7cVar)};
    }

    public VideoViewerWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = VideoViewerWidget.class.getName();
        this.b = new jr(Long.class, 0L, "chat.media.viewer.message_id");
        this.c = new jr(String.class, "", "chat.media.viewer.attach_id");
        jr jrVar = new jr(inc.class, new inc(getO()), Widget.ARG_SCOPE_ID);
        k77 k77Var = y0[2];
        this.o = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, ah2.class, null);
        this.X = viewBinding(a2a.o);
        this.Y = viewBinding(a2a.p);
        this.x0 = new mv4(28, this);
    }

    public final String l0() {
        k77 k77Var = y0[1];
        return (String) this.c.a(this);
    }

    public final long m0() {
        k77 k77Var = y0[0];
        return ((Number) this.b.a(this)).longValue();
    }

    public final i9f n0() {
        Object targetController = getTargetController();
        if (targetController instanceof i9f) {
            return (i9f) targetController;
        }
        return null;
    }

    public final f9f o0() {
        return (f9f) this.Y.T0(this, y0[4]);
    }

    @Override // defpackage.rr3
    public final void onActivityStarted(Activity activity) {
        i9f i9fVarN0;
        k7f k7fVarZ0;
        super.onActivityStarted(activity);
        if (getView() == null || this.w0 == null || (i9fVarN0 = n0()) == null || (k7fVarZ0 = ((ChatMediaViewerScreen) i9fVarN0).z0()) == null) {
            return;
        }
        n45 n45Var = k7fVarZ0.o;
        if (n45Var.getPlaybackState() != 3 || n45Var.u()) {
            return;
        }
        o0().a(this.x0);
    }

    @Override // defpackage.rr3
    public final void onActivityStopped(Activity activity) {
        k7f k7fVarZ0;
        super.onActivityStopped(activity);
        if (getView() == null || this.w0 == null) {
            return;
        }
        i9f i9fVarN0 = n0();
        if (i9fVarN0 != null && (k7fVarZ0 = ((ChatMediaViewerScreen) i9fVarN0).z0()) != null) {
            k7fVarZ0.pause();
            k7fVarZ0.L0(null);
        }
        o0().b();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        nva nvaVar = new nva(getContext());
        nvaVar.setId(a2a.q);
        nvaVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        nvaVar.setTouchEventDelegate(new vj4(nvaVar.getContext(), nvaVar, new q6e(10, this), new ygd(this)));
        r7f r7fVar = new r7f(nvaVar.getContext());
        r7fVar.setId(a2a.o);
        r7fVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        nvaVar.addView(r7fVar);
        f9f f9fVar = new f9f(nvaVar.getContext());
        f9fVar.setId(a2a.p);
        f9fVar.setAlpha(0.0f);
        f9fVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        this.Z = new ydc(f9fVar);
        nvaVar.addView(f9fVar);
        return nvaVar;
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
        o0().b();
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t97 t97Var = this.o;
        t0c t0cVar = ((ah2) t97Var.getValue()).a1;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new j9f(null, this), 5), getViewLifecycleScope());
        k68 k68VarY = ((ah2) t97Var.getValue()).y(m0(), l0());
        i68 i68Var = k68VarY instanceof i68 ? (i68) k68VarY : null;
        if (i68Var == null) {
            return;
        }
        r7f r7fVar = (r7f) this.X.T0(this, y0[3]);
        q1f q1fVar = r7fVar.H0;
        q1f q1fVar2 = i68Var.o;
        boolean z = !q1fVar2.equals(q1fVar);
        r7fVar.H0 = q1fVar2;
        if (z) {
            r7fVar.o(tr6.a(q1fVar2.b), tr6.a(q1fVar2.h));
        }
        ez3.N(new ck5(wx3.e(((ah2) t97Var.getValue()).R0, getViewLifecycleOwner().R(), ob7Var), new k9f(null, this), 5), getViewLifecycleScope());
    }

    public VideoViewerWidget(long j, String str, String str2, x54 x54Var) {
        this(jjd.j(new wia("chat.media.viewer.message_id", Long.valueOf(j)), new wia("chat.media.viewer.attach_id", str), new wia(Widget.ARG_SCOPE_ID, new inc(str2))));
    }
}
