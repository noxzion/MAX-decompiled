package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class cf1 extends FrameLayout {
    public static final /* synthetic */ k77[] B0 = {new hc9(cf1.class, "boundariesOffset", "getBoundariesOffset()Lone/me/calls/ui/ui/pip/fake/boundaries/PipBoundariesOffset;"), c3d.g(m7c.a, cf1.class, "pipTheme", "getPipTheme()Lone/me/sdk/design/OneMeTheme;"), new hc9(cf1.class, "pipMode", "getPipMode()Lone/me/calls/ui/view/pip/CallPipView$Companion$PipMode;")};
    public final bf1 A0;
    public final t97 a;
    public final r7e b;
    public final t97 c;
    public rwa o;
    public final PointF w0;
    public final bf1 x0;
    public final bf1 y0;
    public af1 z0;

    public cf1(Context context) {
        super(context, null);
        this.a = ez3.O(3, new a01(22));
        this.b = new r7e(new b5(context, this));
        this.c = bh1.a.c();
        this.o = pwa.a;
        this.w0 = new PointF();
        this.x0 = new bf1(new ewa(0, 0), this);
        this.y0 = new bf1(this, 0);
        this.A0 = new bf1(this, 1);
        setLayoutParams(new FrameLayout.LayoutParams(a24.X(118 * dh4.c().getDisplayMetrics().density), a24.X(174 * dh4.c().getDisplayMetrics().density)));
        addView(getFakePipView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sm1 getFakePipView() {
        return (sm1) this.b.getValue();
    }

    private final int getFlag() {
        return ((Number) this.a.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l81 getPipPositionMediator() {
        return (l81) this.c.getValue();
    }

    public final void c(int i, int i2, int i3, int i4) {
        float f = i;
        float f2 = i2;
        this.o.q(f, f2, i3 - i, i4 - i2, getBoundariesOffset());
        PointF pointF = this.w0;
        if (!(!(pointF.x == 0.0f || pointF.y == 0.0f))) {
            pointF = null;
        }
        if (pointF == null) {
            return;
        }
        this.o.j(pointF.x - f, pointF.y - f2);
    }

    public final void d(bga bgaVar) {
        sm1 fakePipView = getFakePipView();
        CharSequence charSequence = bgaVar.j;
        k77[] k77VarArr = sm1.p1;
        fakePipView.K(null, charSequence);
        fakePipView.setAvatar(bgaVar.a);
        fakePipView.setButtonAction(bgaVar.h);
        fakePipView.I(bgaVar.d);
        fakePipView.G(bgaVar.f);
        fakePipView.setOpponentVideo(bgaVar.g);
    }

    public final af1 getApplicationPipDepended() {
        return this.z0;
    }

    public final ewa getBoundariesOffset() {
        k77 k77Var = B0[0];
        return (ewa) this.x0.b;
    }

    public final ze1 getPipMode() {
        k77 k77Var = B0[2];
        return (ze1) this.A0.b;
    }

    public final pda getPipTheme() {
        k77 k77Var = B0[1];
        return (pda) this.y0.b;
    }

    public final WindowManager.LayoutParams getWindowsViewLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(a24.X(118 * dh4.c().getDisplayMetrics().density), a24.X(174 * dh4.c().getDisplayMetrics().density), 1000, getFlag(), -3);
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.gravity = 51;
        return layoutParams;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.o.b(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c(i, i2, i3, i4);
    }

    public final void setApplicationPipDepended(af1 af1Var) {
        this.z0 = af1Var;
    }

    public final void setBackgroundCorners(float f) {
        getFakePipView().setBackgroundCorners(f);
    }

    public final void setBoundariesOffset(ewa ewaVar) {
        this.x0.o1(this, B0[0], ewaVar);
    }

    public final void setListener(pm1 pm1Var) {
        sm1 fakePipView = getFakePipView();
        fakePipView.l1 = le1.c;
        fakePipView.f1 = pm1Var;
    }

    public final void setPipMode(ze1 ze1Var) {
        this.A0.o1(this, B0[2], ze1Var);
    }

    public final void setPipTheme(pda pdaVar) {
        this.y0.o1(this, B0[1], pdaVar);
    }

    public final void setStartPosition(PointF pointF) {
        if (pointF != null) {
            float f = pointF.x;
            float f2 = pointF.y;
            PointF pointF2 = this.w0;
            pointF2.x = f;
            pointF2.y = f2;
        }
        c(getLeft(), getTop(), getRight(), getBottom());
    }

    public final void setVideoLayoutUpdatesControllerProvider(s16 s16Var) {
        getFakePipView().setVideoLayoutUpdatesControllerProvider(s16Var);
    }
}
