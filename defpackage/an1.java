package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ru.ok.android.externcalls.sdk.ui.TextureViewRenderer;

/* loaded from: classes.dex */
public final class an1 extends FrameLayout implements pka {
    public static final /* synthetic */ int D0 = 0;
    public final t97 A0;
    public boolean B0;
    public boolean C0;
    public final r7e a;
    public final Handler b;
    public TextureViewRenderer c;
    public ym1 o;
    public s16 w0;
    public hze x0;
    public boolean y0;
    public t8f z0;

    public an1(Context context) {
        f5f videoLayoutUpdatesController;
        super(context, null, 0);
        this.a = new r7e(new di1(18));
        this.b = new Handler(Looper.getMainLooper());
        this.A0 = ez3.O(3, new nl1(2, this));
        setClipChildren(false);
        setClipToPadding(false);
        addOnLayoutChangeListener(new mp0(3, this));
        if (!isLaidOut() || this.c == null || (videoLayoutUpdatesController = getVideoLayoutUpdatesController()) == null) {
            return;
        }
        videoLayoutUpdatesController.a(this, this.z0);
    }

    public static void a(an1 an1Var) {
        an1Var.b.post(an1Var.getUpdateWhenReadyRunnable());
    }

    private final FrameLayout.LayoutParams getParams() {
        if (this.B0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            return layoutParams;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        return layoutParams2;
    }

    private final Runnable getUpdateWhenReadyRunnable() {
        return (Runnable) this.A0.getValue();
    }

    private final qka getVideoController() {
        return (qka) this.a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f5f getVideoLayoutUpdatesController() {
        s16 s16Var = this.w0;
        if (s16Var != null) {
            return (f5f) s16Var.invoke();
        }
        return null;
    }

    public final void c() {
        TextureViewRenderer textureViewRenderer = this.c;
        if (textureViewRenderer != null) {
            t8f t8fVar = this.z0;
            if (t8fVar != null) {
                ((rka) getVideoController()).removeParticipantView(t8fVar.b, textureViewRenderer);
            }
            f5f videoLayoutUpdatesController = getVideoLayoutUpdatesController();
            if (videoLayoutUpdatesController != null) {
                videoLayoutUpdatesController.c(textureViewRenderer);
            }
            ((rka) getVideoController()).releaseParticipantView(textureViewRenderer);
            removeAllViews();
        }
        ym1 ym1Var = this.o;
        if (ym1Var != null) {
            ym1Var.a(false);
        }
        this.z0 = null;
        this.c = null;
        this.C0 = false;
        this.b.removeCallbacks(getUpdateWhenReadyRunnable());
        ((rka) getVideoController()).X.remove(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an1.d():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        f5f videoLayoutUpdatesController = getVideoLayoutUpdatesController();
        if (videoLayoutUpdatesController != null) {
            videoLayoutUpdatesController.a(this, this.z0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f5f videoLayoutUpdatesController = getVideoLayoutUpdatesController();
        if (videoLayoutUpdatesController != null) {
            videoLayoutUpdatesController.c(this);
        }
        c();
    }

    public final void setFullScreen(boolean z) {
        TextureViewRenderer textureViewRenderer = this.c;
        if (textureViewRenderer != null) {
            ViewGroup.LayoutParams layoutParams = textureViewRenderer.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            setLayoutParams(getParams());
            textureViewRenderer.setLayoutParams(layoutParams);
        }
        this.B0 = z;
    }

    public final void setListener(ym1 ym1Var) {
        this.o = ym1Var;
    }

    public final void setVideoLayoutUpdatesControllerProvider(s16 s16Var) {
        this.w0 = s16Var;
    }
}
